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

    /** 取最近一帧的拷贝（软件位图），调用方可安全持有/绘制 */
    public Bitmap getLastFrame() {
        Bitmap b = lastFrameCache;
        if (b == null || b.isRecycled()) return null;
        Bitmap snapshot = copySnapshot(b);
        return snapshot != null ? snapshot : b;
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
            // 提示合成器这块 Surface 期望 60Hz，避免被判成低帧率内容
            surface.setFrameRate(60.0f, android.view.Surface.FRAME_RATE_COMPATIBILITY_DEFAULT);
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
            // #4：收帧线程提优先级，防主屏 UI 繁忙时被排后。
            // 应用进程不允许把线程提到 -8（内核 RLIMIT_NICE 限制），逐级降级尝试，全部失败也不影响建屏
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
            Handler handler = new Handler(callbackThread.getLooper());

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

            imageReader.setOnImageAvailableListener(reader -> {
                Image image = null;
                try {
                    image = reader.acquireLatestImage();
                    if (image == null || !running) return;
                    FrameListener current = listener;
                    boolean target = ShizukuVirtualDisplayManager.isTaskTarget(displayId);
                    if (current == null && !target) {
                        // 没人看且非任务目标屏才直接丢弃；目标屏即使没开预览也要
                        // 持续缓存最近帧供图像识别/截图路由使用（此前在这里提前
                        // 返回导致预览关闭时缓存不更新，副屏截图永远是空）
                        return;
                    }
                    long now = System.currentTimeMillis();
                    // 预览限速：有监听者用 maxFps（受 fpsCap 约束）；无监听者恒 10fps（缓存足够用）
                    int effectiveFps = current != null ? maxFps : 10;
                    if (fpsCap > 0 && fpsCap < effectiveFps) effectiveFps = fpsCap;
                    int minInterval = 1000 / Math.max(1, effectiveFps);
                    if (now - lastFrameTs < minInterval) return;
                    // 快照拷贝与预览帧率解耦：全屏 ARGB 软件拷贝约 12MB，
                    // 跟着预览 90fps 跑会吃掉 ~1GB/s 内存带宽并造成 GC 抖动；
                    // 图像识别 10fps 足够，拷贝恒 ≤10fps
                    boolean needCache = target && now - lastCacheTs >= 100L;
                    Bitmap bitmap = hardwareBuffers ? wrapHardware(image) : toBitmap(image);
                    if (bitmap == null) return;
                    frameCount++;
                    lastFrameTs = now;
                    // 目标屏时存一份独立软件拷贝（UI 路径会 recycle 原始帧位图，
                    // 缓存必须与 UI 实例隔离）；无人观看且非目标屏时维持原有的省拷贝行为
                    if (needCache) {
                        lastCacheTs = now;
                        Bitmap snapshot = copySnapshot(bitmap);
                        if (snapshot != null) lastFrameCache = snapshot;
                    }
                    if (current != null) {
                        current.onFrame(bitmap, now);
                    }
                } catch (Throwable throwable) {
                    if (listener != null) listener.onError(throwable.getMessage());
                } finally {
                    if (image != null) image.close();
                }
            }, handler);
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
                newReader.setOnImageAvailableListener(reader -> {
                    Image image = null;
                    try {
                        image = reader.acquireLatestImage();
                        if (image == null || !running) return;
                        FrameListener current = listener;
                        boolean target = ShizukuVirtualDisplayManager.isTaskTarget(displayId);
                        if (current == null && auxListeners.isEmpty() && !target) return;
                        long now = System.currentTimeMillis();
                        int effectiveFps = current != null ? maxFps : 10;
                        if (fpsCap > 0 && fpsCap < effectiveFps) effectiveFps = fpsCap;
                        int minInterval = 1000 / Math.max(1, effectiveFps);
                        if (now - lastFrameTs < minInterval) return;
                        boolean needCache = target && now - lastCacheTs >= 100L;
                        Bitmap bitmap = hardwareBuffers ? wrapHardware(image) : toBitmap(image);
                        if (bitmap == null) return;
                        frameCount++;
                        lastFrameTs = now;
                        if (needCache) {
                            lastCacheTs = now;
                            Bitmap snapshot = copySnapshot(bitmap);
                            if (snapshot != null) lastFrameCache = snapshot;
                        }
                        if (current != null) current.onFrame(bitmap, now);
                        // 辅助监听收独立拷贝（主监听可能 recycle 原件）
                        if (!auxListeners.isEmpty()) {
                            for (FrameListener aux : auxListeners.values()) {
                                Bitmap copy = copySnapshot(bitmap);
                                if (copy != null) aux.onFrame(copy, now);
                            }
                        }
                    } catch (Throwable throwable) {
                        if (listener != null) listener.onError(throwable.getMessage());
                    } finally {
                        if (image != null) image.close();
                    }
                }, new Handler(callbackThread.getLooper()));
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

    private Bitmap toBitmap(Image image) {
        Image.Plane plane = image.getPlanes()[0];
        ByteBuffer buffer = plane.getBuffer();
        int pixelStride = plane.getPixelStride();
        int rowStride = plane.getRowStride();
        int width = rowStride / pixelStride;
        int height = image.getHeight();
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        buffer.rewind();
        bitmap.copyPixelsFromBuffer(buffer);
        return bitmap;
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
        try {
            if (callbackThread != null) {
                callbackThread.quitSafely();
                callbackThread = null;
            }
        } catch (Throwable ignored) {
        }
    }
}
