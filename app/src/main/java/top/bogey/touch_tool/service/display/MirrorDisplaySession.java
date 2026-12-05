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
    private int frameCount = 0;
    private volatile FrameListener listener;
    /** 预览帧率上限，默认 12fps（ImageReader 路径每帧要拷一份 Bitmap）。 */
    private int maxFps = 30;
    /** 是否用 HardwareBuffer 零拷贝出帧（API 29+）。 */
    private boolean hardwareBuffers = false;
    private Surface surface;
    private int width;
    private int height;
    private int dpi;

    public void setMaxFps(int fps) {
        this.maxFps = Math.max(1, fps);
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
            callbackThread = new HandlerThread("vd-frames");
            callbackThread.start();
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
                    if (current == null) {
                        // 没人看画面就直接丢弃，省掉 4MB 拷贝
                        return;
                    }
                    long now = System.currentTimeMillis();
                    int minInterval = 1000 / Math.max(1, maxFps);
                    if (now - lastFrameTs < minInterval) return;
                    Bitmap bitmap = hardwareBuffers ? wrapHardware(image) : toBitmap(image);
                    if (bitmap == null) return;
                    frameCount++;
                    lastFrameTs = now;
                    current.onFrame(bitmap, now);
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
