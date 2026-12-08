package top.bogey.touch_tool.service.display;

import android.graphics.Bitmap;
import android.graphics.PixelFormat;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;

import java.nio.ByteBuffer;

import top.bogey.touch_tool.service.super_user.ISuperUser;
import top.bogey.touch_tool.service.super_user.SuperUser;
import top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser;

/**
 * 真正的虚拟屏会话：在 shell 进程里用隐藏 API 建屏，画面经 ImageReader 回传。
 *
 * 与「overlay_display_devices」那套的区别是这块屏有可读的 Surface，
 * 所以能显示画面、也能被截帧；代价是需要 Shizuku 用户服务里跑反射代码。
 */
public class MirrorDisplaySession {
    public interface FrameListener {
        void onFrame(Bitmap bitmap, long timestampMs);

        void onError(String message);
    }

    /**
     * 只建“私有”屏：OWN_CONTENT_ONLY|SUPPORTS_TOUCH|ROTATES_WITH_CONTENT|TRUSTED|OWN_DISPLAY_GROUP|ALWAYS_UNLOCKED|TOUCH_FEEDBACK_DISABLED。
     * 不带 PUBLIC——带了会被系统当成可叠加显示，MIUI 上直接以“叠加视图”盖在主屏上。
     */
    private static final int BASE_FLAGS = 15560;
    private static final int PUBLIC_FLAG = 1;

    private static int baseFlags() {
        boolean isPublic = top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_PUBLIC.get();
        return isPublic ? (BASE_FLAGS | PUBLIC_FLAG) : BASE_FLAGS;
    }
    private static final int FLAG_OWN_FOCUS = 16384;

    private ImageReader imageReader;
    private HandlerThread callbackThread;
    private int displayId = -1;
    private volatile boolean running = false;
    private long lastFrameTs = 0L;
    /** 上次快照拷贝时间：缓存拷贝与预览帧率解耦，恒 ≤10fps。 */
    private long lastCacheTs = 0L;
    private long lastAuxTs = 0L;
    private int frameCount = 0;
    private volatile FrameListener listener;
    /** 辅助监听（管理页缩略图等）：按 key 注册，收到的帧是独立软件拷贝，不影响主监听。 */
    private final java.util.Map<Integer, FrameListener> auxListeners = new java.util.concurrent.ConcurrentHashMap<>();

    /** 注册辅助帧监听（收独立拷贝，可与其他消费者并存）。 */
    public void setAuxListener(int key, FrameListener l) {
        if (l != null) auxListeners.put(key, l);
        else auxListeners.remove(key);
    }

    public void removeAuxListener(int key) {
        auxListeners.remove(key);
    }

    /** 最近一帧缓存：供虚拟屏截图（任务目标屏路由）按需取用；帧位图由 GC 回收 */
    private volatile Bitmap lastFrameCache;
    /** 预览帧率上限，默认 12fps（ImageReader 路径每帧要拷一份 Bitmap）。 */
    private int maxFps = 30;
    /** 是否用 HardwareBuffer 零拷贝出帧（API 29+）。 */
    private boolean hardwareBuffers = false;
    private Surface surface;
    /** ImageReader 的输出 Surface：直渲预览切换 Surface 后恢复用。 */
    private Surface readerSurface;
    private int width;
    private int height;
    private int dpi;

    public void setMaxFps(int fps) {
        this.maxFps = Math.max(1, fps);
    }

    /** AQ4：副屏独立帧率上限（0=不限）。作用于合成提示与预览/缓存节流。 */
    private volatile int fpsCap = 0;

    /** 设置本副屏帧率上限：同时提示合成器按该帧率跑，并约束预览/缓存节流。 */
    public void setFpsCap(int fps) {
        fpsCap = Math.max(0, fps);
        try {
            if (readerSurface != null && fpsCap > 0) {
                readerSurface.setFrameRate(fpsCap, android.view.Surface.FRAME_RATE_COMPATIBILITY_DEFAULT);
            }
        } catch (Throwable ignored) {
        }
    }

    public int getFpsCap() {
        return fpsCap;
    }

    public void setFrameListener(FrameListener frameListener) {
        this.listener = frameListener;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getDpi() {
        return dpi;
    }

    public int getDisplayId() {
        return displayId;
    }

    public boolean isRunning() {
        return running;
    }

    public int getFrameCount() {
        return frameCount;
    }

    /** ImageReader 输出 Surface（直渲预览退出时恢复输出用），未走 ImageReader 路径时为 null。 */
    public Surface getReaderSurface() {
        return readerSurface;
    }

    /**
     * 热替换虚拟屏输出 Surface：预览页 SurfaceTexture 直渲时切过去，退出时换回。
     * 返回空串表示成功。切换期间 ImageReader 不再出帧，listener 自动停摆；
     * 换回后帧自动恢复，无需重设 listener。
     */
    public String switchSurface(Surface target) {
        if (displayId <= 0) return "display 未创建";
        if (!(SuperUser.getInstance() instanceof ShizukuSuperUser)) return "非 Shizuku 通道";
        return ((ShizukuSuperUser) SuperUser.getInstance()).setVirtualDisplaySurface(displayId, target);
    }

    private Bitmap copySnapshot(Bitmap src) {
        try {
            if (src == null || src.isRecycled()) return null;
            return src.copy(Bitmap.Config.ARGB_8888, false);
        } catch (Throwable ignored) {
            return null;
        }
    }

    /** P3：截图缓存拷贝的专用低优先级线程——12MB 全屏拷贝挪出收帧线程，
     *  滑动高峰期不再插在帧处理中间拉长单帧耗时。硬件位图在 image.close() 后
     *  仍持原生缓冲引用，线程池里拷贝安全；池化软件帧最坏拷出撕裂的一帧，无碍。 */
    private static final java.util.concurrent.ExecutorService CACHE_POOL =
            java.util.concurrent.Executors.newSingleThreadExecutor(r -> {
                Thread t = new Thread(r, "vd-cache");
                t.setPriority(Thread.MIN_PRIORITY);
                t.setDaemon(true);
                return t;
            });

    /**
     * 统一帧分发：主监听收原件（可 recycle），aux 监听收独立软件拷贝；
     * 有任何消费者存在时按 10fps 上限维护最近帧缓存（缩略图开局显示用），
     * 纯目标屏（无人观看）也照常维护缓存供截图路由。
     * C1：此前 start() 的回调副本漏掉 aux 分发与空检查放宽，管理页缩略图收不到新画面。
     */
    private void dispatchFrame(Bitmap bitmap, long now, boolean target) {
        if (bitmap == null || bitmap.isRecycled()) return;
        FrameListener current = listener;
        boolean anyConsumer = current != null || !auxListeners.isEmpty();
        if (anyConsumer || target) {
            if (now - lastCacheTs >= 100L) {
                lastCacheTs = now;
                Bitmap frameRef = bitmap;
                CACHE_POOL.execute(() -> {
                    Bitmap snap = copySnapshot(frameRef);
                    if (snap != null) lastFrameCache = snap;
                });
            }
        }
        if (!anyConsumer) return;
        try {
            current.onFrame(bitmap, now);
        } catch (Throwable ignored) {
        }
        if (!auxListeners.isEmpty()) {
            // 辅助监听（管理页缩略图）独立限速 15fps 且拷贝降采样到 ≤480px：
            // 主帧率放开 120fps 后 aux 若跟随，每块屏就是 120次/秒的 12MB 全分辨率软拷贝，
            // 应用切换动画（GPU 最忙时刻）会被挤掉帧——缩略图根本不需要全分辨率
            if (now - lastAuxTs >= 66L) {
                lastAuxTs = now;
                Bitmap scaled = scaledSnapshot(bitmap, 480);
                if (scaled != null) {
                    for (FrameListener aux : auxListeners.values()) {
                        try {
                            aux.onFrame(scaled, now);
                        } catch (Throwable ignored) {
                        }
                    }
                }
            }
        }
    }

    /** 降采样快照：最长边 ≤ maxSide，省拷贝带宽；失败返回 null。 */
    private Bitmap scaledSnapshot(Bitmap src, int maxSide) {
        try {
            if (src == null || src.isRecycled()) return null;
            int w = src.getWidth(), h = src.getHeight();
            int longSide = Math.max(w, h);
            if (longSide <= maxSide) return copySnapshot(src);
            float ratio = maxSide / (float) longSide;
            return Bitmap.createScaledBitmap(src,
                    Math.max(1, (int) (w * ratio)), Math.max(1, (int) (h * ratio)), true);
        } catch (Throwable ignored) {
            return null;
        }
    }

    /** 取最近一帧的拷贝（软件位图），调用方可安全持有/绘制；M1：拷贝失败返回 null，绝不交出缓存原件 */
    public Bitmap getLastFrame() {
        Bitmap b = lastFrameCache;
        if (b == null || b.isRecycled()) return null;
        return copySnapshot(b);
    }

    public long getLastFrameTs() {
        return lastFrameTs;
    }

    /**
     * 用外部 Surface 建屏（例如 TextureView 的 SurfaceTexture）。
     * 画面由系统直接渲染到这块 Surface，不经过 Bitmap 拷贝，帧率高得多。
     */
    public void startWithSurface(int width, int height, int dpi, Surface surface) {
        stop();
        this.width = width;
        this.height = height;
        this.dpi = dpi;
        this.surface = surface;
        if (!ShizukuVirtualDisplayManager.ensureShizuku(null)) {
            throw new IllegalStateException("Shizuku 未授权");
        }
        ISuperUser superUser = SuperUser.getInstance();
        if (!(superUser instanceof ShizukuSuperUser)) {
            throw new IllegalStateException("当前不是 Shizuku 通道");
        }
        int flags = baseFlags();
        if (android.os.Build.VERSION.SDK_INT >= 34) flags |= FLAG_OWN_FOCUS;
        try {
            // 提示合成器这块 Surface 期望 120Hz——此前 60Hz 提示会让 MIUI 把虚拟屏
            // 输出划进低帧率合成组，是滑动掉帧/刷新率上不去的直接原因之一
            surface.setFrameRate(120.0f, android.view.Surface.FRAME_RATE_COMPATIBILITY_DEFAULT);
        } catch (Throwable ignored) {
        }
        int id = ((ShizukuSuperUser) superUser).createVirtualDisplay(width, height, dpi, flags, surface);
        if (id <= 0) {
            String reason = "";
            if (superUser instanceof ShizukuSuperUser shizuku) {
                reason = shizuku.getLastVirtualDisplayError();
            }
            throw new IllegalStateException("建屏失败 displayId=" + id + (reason.isEmpty() ? "" : "：" + reason));
        }
        this.displayId = id;
        this.running = true;
    }

    /** P1：帧处理调度器（Mika 式补帧）——来帧时不足间隔不丢帧，
     *  postDelayed 到下一个时间槽再取一次最新帧，节奏均匀不扔尾帧。 */
    private Handler frameHandler;
    private boolean framePending = false;
    private final Runnable frameProcessor = this::processLatestFrame;

    private void scheduleFrameWork() {
        if (framePending || !running || frameHandler == null) return;
        long now = System.currentTimeMillis();
        int effectiveFps = listener != null ? maxFps : 10;
        if (fpsCap > 0 && fpsCap < effectiveFps) effectiveFps = fpsCap;
        long minInterval = 1000L / Math.max(1, effectiveFps);
        long wait = Math.max(0L, lastFrameTs + minInterval - now);
        framePending = true;
        frameHandler.postDelayed(frameProcessor, wait);
    }

    /** 帧线程上取最新一帧并分发（两处 ImageReader 共用）。 */
    private void processLatestFrame() {
        framePending = false;
        ImageReader reader = imageReader;
        if (reader == null || !running) return;
        Image image = null;
        try {
            image = reader.acquireLatestImage();
            if (image == null || !running) return;
            boolean target = ShizukuVirtualDisplayManager.isTaskTarget(displayId);
            if (listener == null && auxListeners.isEmpty() && !target) {
                // 没人看且非任务目标屏才直接丢弃；目标屏即使没开预览也要
                // 持续缓存最近帧供图像识别/截图路由使用
                return;
            }
            long now = System.currentTimeMillis();
            int effectiveFps = listener != null ? maxFps : 10;
            if (fpsCap > 0 && fpsCap < effectiveFps) effectiveFps = fpsCap;
            int minInterval = 1000 / Math.max(1, effectiveFps);
            if (now - lastFrameTs < minInterval) {
                // P1：不丢帧——到下一个时间槽再取一次最新帧（acquireLatestImage 届时拿最新）
                if (frameHandler != null && running) {
                    framePending = true;
                    frameHandler.postDelayed(frameProcessor, Math.max(1L, lastFrameTs + minInterval - now));
                }
                return;
            }
            Bitmap bitmap = hardwareBuffers ? wrapHardware(image) : toBitmap(image);
            if (bitmap == null) return;
            frameCount++;
            lastFrameTs = now;
            // 统一分发：主/辅监听 + 缓存（目标屏无人观看时也维护缓存）
            dispatchFrame(bitmap, now, target);
        } catch (Throwable throwable) {
            if (listener != null) listener.onError(String.valueOf(throwable));
        } finally {
            if (image != null) image.close();
        }
    }

    /** 建屏并开始收帧，必须在后台线程调用。 */
    public void start(int width, int height, int dpi, FrameListener frameListener) {
        stop();
        this.width = width;
        this.height = height;
        this.dpi = dpi;
        this.listener = frameListener;
        if (!ShizukuVirtualDisplayManager.ensureShizuku(null)) {
            if (listener != null) listener.onError("Shizuku 未授权");
            return;
        }
        ISuperUser superUser = SuperUser.getInstance();
        if (!(superUser instanceof ShizukuSuperUser)) {
            if (listener != null) listener.onError("当前不是 Shizuku 通道");
            return;
        }
        try {
            hardwareBuffers = android.os.Build.VERSION.SDK_INT >= 29;
            if (hardwareBuffers) {
                try {
                    // usage=USAGE_GPU_SAMPLED_IMAGE：帧可以直接包成硬件 Bitmap，省掉每帧 4MB 拷贝
                    imageReader = ImageReader.newInstance(width, height, PixelFormat.RGBA_8888, 4,
                            android.hardware.HardwareBuffer.USAGE_GPU_SAMPLED_IMAGE);
                } catch (Throwable throwable) {
                    hardwareBuffers = false;
                }
            }
            if (imageReader == null) {
                imageReader = ImageReader.newInstance(width, height, PixelFormat.RGBA_8888, 2);
            }
            Surface surface = imageReader.getSurface();
            readerSurface = surface;
            // #5：提示 SurfaceFlinger 按 120Hz 合成这块屏，避免被划进 60Hz 合成组
            try {
                surface.setFrameRate(120.0f, android.view.Surface.FRAME_RATE_COMPATIBILITY_DEFAULT);
            } catch (Throwable ignored) {
            }
            callbackThread = new HandlerThread("vd-frames");
            callbackThread.start();
            frameHandler = new Handler(callbackThread.getLooper());
            // #4：收帧线程提优先级，防主屏 UI 繁忙时被排后。
            int[] priorities = {android.os.Process.THREAD_PRIORITY_URGENT_DISPLAY,
                    android.os.Process.THREAD_PRIORITY_DISPLAY,
                    android.os.Process.THREAD_PRIORITY_DEFAULT};
            for (int priority : priorities) {
                try {
                    android.os.Process.setThreadPriority(callbackThread.getThreadId(), priority);
                    break;
                } catch (Throwable ignored) {
                }
            }
            int flags = baseFlags();
            if (android.os.Build.VERSION.SDK_INT >= 34) flags |= FLAG_OWN_FOCUS;

            displayId = ((ShizukuSuperUser) superUser).createVirtualDisplay(width, height, dpi, flags, surface);
            if (displayId <= 0) {
                String reason = ((ShizukuSuperUser) superUser).getLastVirtualDisplayError();
                releaseQuietly();
                if (listener != null) listener.onError("建屏失败 displayId=" + displayId + (reason == null || reason.isEmpty() ? "" : "：" + reason));
                throw new IllegalStateException("建屏失败 displayId=" + displayId
                        + (reason == null || reason.isEmpty() ? "" : "：" + reason));
            }
            running = true;
            frameCount = 0;

            imageReader.setOnImageAvailableListener(reader -> scheduleFrameWork(), frameHandler);
        } catch (Throwable throwable) {
            if (listener != null) listener.onError(String.valueOf(throwable));
            releaseQuietly();
        }
    }

    /**
     * AQ1：热改虚拟屏分辨率——虚拟屏尺寸跟随输出 Surface 的 buffer 尺寸，
     * 新建目标尺寸 ImageReader 后走 switchSurface 热替换即可，不销毁屏、应用不闪退。
     * DPI 无热改通道（建屏配置里固定），保持原值。必须在后台线程调用。
     * 返回空串表示成功，否则为错误信息。
     */
    public String resizeTo(int newW, int newH) {
        if (displayId <= 0 || !running) return "display 未创建";
        if (newW < 120 || newH < 120 || newW > 4096 || newH > 4096) return "分辨率超出范围";
        if (newW == width && newH == height) return "";
        ImageReader oldReader = imageReader;
        Surface oldReaderSurface = readerSurface;
        try {
            ImageReader newReader;
            boolean hw = android.os.Build.VERSION.SDK_INT >= 29;
            if (hw) {
                try {
                    newReader = ImageReader.newInstance(newW, newH, PixelFormat.RGBA_8888, 4,
                            android.hardware.HardwareBuffer.USAGE_GPU_SAMPLED_IMAGE);
                } catch (Throwable throwable) {
                    hw = false;
                    newReader = ImageReader.newInstance(newW, newH, PixelFormat.RGBA_8888, 2);
                }
            } else {
                newReader = ImageReader.newInstance(newW, newH, PixelFormat.RGBA_8888, 2);
            }
            hardwareBuffers = hw;
            Surface newSurface = newReader.getSurface();
            try {
                newSurface.setFrameRate(fpsCap > 0 ? fpsCap : 120.0f, android.view.Surface.FRAME_RATE_COMPATIBILITY_DEFAULT);
            } catch (Throwable ignored) {
            }
            String err = switchSurface(newSurface);
            if (err != null && !err.isEmpty()) {
                try {
                    newReader.close();
                } catch (Throwable ignored) {
                }
                return "热切换失败：" + err;
            }
            // M2：验证 ROM 是否让虚拟屏跟随新 Surface 尺寸——display metrics 更新是异步的，
            // 轮询最多 2 秒；始终不匹配说明该机型不跟随（分辨率没变但坐标基准已错），回滚
            boolean matched = false;
            for (int i = 0; i < 10 && running; i++) {
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e) {
                    break;
                }
                android.util.DisplayMetrics dm = new android.util.DisplayMetrics();
                android.hardware.display.DisplayManager manager = (android.hardware.display.DisplayManager)
                        top.bogey.touch_tool.MainApplication.getInstance().getSystemService(android.content.Context.DISPLAY_SERVICE);
                android.view.Display display = manager == null ? null : manager.getDisplay(displayId);
                if (display == null) break;
                display.getRealMetrics(dm);
                if ((dm.widthPixels == newW && dm.heightPixels == newH)
                        || (dm.widthPixels == newH && dm.heightPixels == newW)) {
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                // 回滚：切回旧 reader，引用还原，新 reader 退役
                switchSurface(oldReaderSurface);
                imageReader = oldReader;
                readerSurface = oldReaderSurface;
                try {
                    newReader.close();
                } catch (Throwable ignored) {
                }
                return "该机型不支持热调分辨率（display 尺寸未跟随），已回滚原分辨率";
            }
            // 切换成功：新 reader 接管监听，旧 reader 退役
            imageReader = newReader;
            readerSurface = newSurface;
            if (callbackThread != null) {
                newReader.setOnImageAvailableListener(reader -> scheduleFrameWork(), frameHandler);
            }
            width = newW;
            height = newH;
            try {
                if (oldReader != null) oldReader.close();
            } catch (Throwable ignored) {
            }
            frameCount = 0;
            return "";
        } catch (Throwable throwable) {
            // 失败回滚引用
            imageReader = oldReader;
            readerSurface = oldReaderSurface;
            return String.valueOf(throwable);
        }
    }

    /** 零拷贝：把 HardwareBuffer 直接包成 Bitmap，由 GPU 采样显示。 */
    private Bitmap wrapHardware(Image image) {
        try {
            android.hardware.HardwareBuffer buffer = image.getHardwareBuffer();
            if (buffer == null) return toBitmap(image);
            Bitmap bitmap = Bitmap.wrapHardwareBuffer(buffer, null);
            buffer.close();
            return bitmap;
        } catch (Throwable throwable) {
            return toBitmap(image);
        }
    }

    /** 软件帧双缓冲（帧线程专用）：轮换写入，消费者拿走一份后下一帧写另一份，
     *  被消费者 recycle 就地重建——稳态下零分配，消掉每帧 12MB createBitmap 的 GC 压力
     *  （借鉴 Mika AgentDisplay 的 fullFrame 复用）。 */
    private Bitmap swBufA;
    private Bitmap swBufB;
    private boolean swFlip = false;
    /** 末行不带行填充时垫底用的等长缓冲（复用，只在需要更大时重建）。 */
    private ByteBuffer swScratch;

    private Bitmap toBitmap(Image image) {
        Image.Plane plane = image.getPlanes()[0];
        ByteBuffer buffer = plane.getBuffer();
        int pixelStride = plane.getPixelStride();
        int rowStride = plane.getRowStride();
        int width = rowStride / pixelStride;
        int height = image.getHeight();
        int need = width * height * pixelStride;
        ByteBuffer src = buffer;
        // 末行可能不带填充：缓冲比整幅位图短，直接拷会越界——垫一份等长缓冲再拷（Mika 踩过的坑）
        if (buffer.remaining() < need) {
            if (swScratch == null || swScratch.capacity() < need) {
                swScratch = ByteBuffer.allocateDirect(need);
            }
            swScratch.clear();
            swScratch.put(buffer);
            while (swScratch.position() < need) swScratch.put((byte) 0);
            swScratch.flip();
            src = swScratch;
        }
        boolean useB = swFlip;
        swFlip = !swFlip;
        Bitmap b = useB ? swBufB : swBufA;
        if (b == null || b.isRecycled() || b.getWidth() != width || b.getHeight() != height) {
            b = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            if (useB) swBufB = b;
            else swBufA = b;
        }
        src.rewind();
        b.copyPixelsFromBuffer(src);
        return b;
    }

    public void stop() {
        running = false;
        if (displayId > 0) {
            ISuperUser superUser = SuperUser.getInstance();
            if (superUser instanceof ShizukuSuperUser) {
                ((ShizukuSuperUser) superUser).releaseVirtualDisplay(displayId);
            }
            displayId = -1;
        }
        releaseQuietly();
        try {
            if (surface != null) {
                surface.release();
                surface = null;
            }
        } catch (Throwable ignored) {
        }
    }

    private void releaseQuietly() {
        try {
            if (imageReader != null) {
                imageReader.setOnImageAvailableListener(null, null);
                imageReader.close();
                imageReader = null;
            }
        } catch (Throwable ignored) {
        }
        // 双缓冲随之退役（帧线程已停，无并发）
        try {
            if (swBufA != null) swBufA.recycle();
            if (swBufB != null) swBufB.recycle();
        } catch (Throwable ignored) {
        }
        swBufA = null;
        swBufB = null;
        swScratch = null;
        if (frameHandler != null) {
            frameHandler.removeCallbacks(frameProcessor);
            frameHandler = null;
        }
        framePending = false;
        try {
            if (callbackThread != null) {
                callbackThread.quitSafely();
                callbackThread = null;
            }
        } catch (Throwable ignored) {
        }
    }
}
