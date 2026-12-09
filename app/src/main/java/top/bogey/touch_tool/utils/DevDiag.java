package top.bogey.touch_tool.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


/**
 * 调试期诊断探针（只在 debug 包生效）。
 *
 * 作用：
 * 1. 把关键日志写到 /sdcard/Download/DSH-Go/dev-diag.log，方便外部读取；
 * 2. 主线程卡住超过 2.5 秒时，把主线程堆栈和最近的标记写进同一个文件；
 * 3. 可以按需把某个 View 截成 PNG，用来确认自绘画布到底画出了什么。
 *
 * 正式包（BuildConfig.DEBUG == false）里所有方法都是空操作。
 */
public final class DevDiag {
    private static final String TAG = "DevDiag";
    private static final String OUT_DIR = "/sdcard/Download/DSH-Go";
    private static final String OUT_FILE = "dev-diag";
    private static final long BEAT_MS = 500;
    private static final long STALL_MS = 2500;

    private static final Object WRITE_LOCK = new Object();
    private static final SimpleDateFormat TIME = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);

    private static volatile boolean debuggable = false;
    private static volatile boolean started = false;
    private static volatile boolean stallReported = false;
    private static volatile long lastBeatMs = 0;
    private static volatile String lastMark = "start";
    private static int captureCount = 0;

    private static Handler mainHandler;
    private static File outFile;

    private DevDiag() {
    }

    /** 只有可调试包（debug 构建）才启用。 */
    public static boolean enabled() {
        return debuggable;
    }

    public static void init(Context context) {
        debuggable = (context.getApplicationInfo().flags & android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0;
        if (!enabled() || started) return;
        started = true;
        outFile = openOutputFile(context);
        mainHandler = new Handler(Looper.getMainLooper());
        log("app", "start pkg=" + context.getPackageName()
                + " sdk=" + Build.VERSION.SDK_INT
                + " device=" + Build.MANUFACTURER + " " + Build.MODEL);
        lastBeatMs = SystemClock.uptimeMillis();
        startHeartbeat();
        startWatchdog();
    }

    /** 优先写共享目录（需要“所有文件访问”权限），失败则退回应用外部目录。 */
    private static File openOutputFile(Context context) {
        File file = prepareFile(new File(OUT_DIR));
        if (file == null) {
            File fallback = context.getExternalFilesDir(null);
            if (fallback != null) file = prepareFile(fallback);
        }
        if (file != null) {
            Log.i(TAG, "diag log -> " + file.getAbsolutePath());
        }
        return file;
    }

    private static File prepareFile(File dir) {
        try {
            if (!dir.exists()) dir.mkdirs();
            String stamp = new SimpleDateFormat("MMdd-HHmmss", Locale.US).format(new Date());
            File file = new File(dir, "dev-diag-" + stamp + ".log");
            if (file.exists() && !file.delete()) return null;
            try (FileWriter writer = new FileWriter(file, true)) {
                writer.write("# dev diag " + TIME.format(new Date()) + "\n");
            }
            return file;
        } catch (Throwable throwable) {
            return null;
        }
    }

    private static void startHeartbeat() {
        Runnable beat = new Runnable() {
            @Override
            public void run() {
                lastBeatMs = SystemClock.uptimeMillis();
                stallReported = false;
                mainHandler.postDelayed(this, BEAT_MS);
            }
        };
        mainHandler.postDelayed(beat, BEAT_MS);
    }

    private static void startWatchdog() {
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(BEAT_MS);
                    } catch (InterruptedException e) {
                        return;
                    }
                    long delta = SystemClock.uptimeMillis() - lastBeatMs;
                    if (delta > STALL_MS && !stallReported) {
                        stallReported = true;
                        dumpStall(delta);
                    }
                }
            }
        }, "DevDiag-Watchdog");
        thread.setDaemon(true);
        thread.start();
    }

    private static void dumpStall(long delta) {
        StringBuilder sb = new StringBuilder();
        sb.append("MAIN_THREAD_STALL ").append(delta).append("ms, lastMark=").append(lastMark).append('\n');
        Thread main = Looper.getMainLooper().getThread();
        for (StackTraceElement element : main.getStackTrace()) {
            sb.append("    at ").append(element).append('\n');
        }
        log("stall", sb.toString());
    }

    /** 标记当前进行到哪一步，卡死时能从 lastMark 看出卡在哪。 */
    public static void mark(String mark) {
        if (!enabled()) return;
        lastMark = mark;
    }

    public static void log(String category, String message) {
        if (!enabled()) return;
        if (message == null) message = "null";
        Log.i(TAG, category + " | " + message);
        if (outFile == null) return;
        String line = TIME.format(new Date()) + " [" + category + "] " + message;
        synchronized (WRITE_LOCK) {
            try {
                // 大小轮转：超过 2MB 滚动到 .old（覆盖上一代），防止长期挂机日志文件无限膨胀
                if (outFile.length() > 2 * 1024 * 1024) {
                    File old = new File(outFile.getParentFile(), outFile.getName() + ".old");
                    if (old.exists()) //noinspection ResultOfMethodCallIgnored
                        old.delete();
                    //noinspection ResultOfMethodCallIgnored
                    outFile.renameTo(old);
                }
            } catch (Throwable ignored) {
            }
            try (FileWriter writer = new FileWriter(outFile, true)) {
                writer.write(line);
                if (!line.endsWith("\n")) writer.write("\n");
            } catch (Throwable ignored) {
            }
        }
    }

    /** 把 View 画到 PNG，用来确认自绘结果。最多保存 6 张。 */
    public static void capture(final View view, final String name) {
        if (!enabled() || view == null || mainHandler == null) return;
        if (captureCount >= 6) return;
        captureCount++;
        view.postDelayed(new Runnable() {
            @Override
            public void run() {
                try {
                    if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                        log("shot", name + " skipped, size=" + view.getWidth() + "x" + view.getHeight());
                        return;
                    }
                    Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    view.draw(canvas);
                    File dir = new File(OUT_DIR, "shots");
                    if (!dir.exists()) dir.mkdirs();
                    File file = new File(dir, name + ".png");
                    try (FileOutputStream stream = new FileOutputStream(file)) {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
                    }
                    bitmap.recycle();
                    log("shot", name + " -> " + file.getAbsolutePath());
                } catch (Throwable throwable) {
                    log("shot", name + " failed: " + Log.getStackTraceString(throwable));
                }
            }
        }, 1500);
    }
}
