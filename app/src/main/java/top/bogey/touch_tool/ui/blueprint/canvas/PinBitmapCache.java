package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinIconExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;
import top.bogey.touch_tool.service.TaskInfoSummary;

/* JADX INFO: compiled from: PinBitmapCache.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010*\u0002\u0015\u0018\u0018\u0000 82\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"J\u001e\u0010$\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020&2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"J0\u0010'\u001a\u0004\u0018\u00010\u001d2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\b2\u0006\u0010+\u001a\u00020\u00132\f\u0010,\u001a\b\u0012\u0004\u0012\u00020#0\"J\u0006\u0010-\u001a\u00020#J\u0006\u0010.\u001a\u00020#J\u0006\u0010/\u001a\u00020#J\u001e\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002J\b\u00103\u001a\u00020#H\u0002J\u0012\u00104\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u001a\u00105\u001a\u0004\u0018\u00010\u001d2\u0006\u00106\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/PinBitmapCache;", "", "<init>", "()V", "mainHandler", "Landroid/os/Handler;", "decodeQueue", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BoundedLifoDecodeQueue;", "", "activeWorkers", "Ljava/util/concurrent/atomic/AtomicInteger;", "workerSeq", "disposed", "", "decodeExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "thumbCacheLimitKb", "", "pinImageThumbCache", "top/bogey/touch_tool/ui/blueprint/canvas/PinBitmapCache$pinImageThumbCache$1", "Ltop/bogey/touch_tool/ui/blueprint/canvas/PinBitmapCache$pinImageThumbCache$1;", "appIconCache", "top/bogey/touch_tool/ui/blueprint/canvas/PinBitmapCache$appIconCache$1", "Ltop/bogey/touch_tool/ui/blueprint/canvas/PinBitmapCache$appIconCache$1;", "workerDrainRunnable", "Ljava/lang/Runnable;", "getPinImageBitmap", "Landroid/graphics/Bitmap;", "cacheKey", "pinImage", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_scale_able/PinImage;", "onDecoded", "Lkotlin/Function0;", "", "getExecuteIconBitmap", "pinIcon", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_execute/PinIconExecute;", "getAppIcon", "context", "Landroid/content/Context;", "packageName", "targetSizePx", "onLoaded", "cancelPendingTasks", "clear", "dispose", "enqueueDecode", "key", "block", "dispatchWorkerIfNeeded", "decodePinImageThumbnail", "downscaleToThumbnail", "src", "recycleSource", "Companion", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class PinBitmapCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    static final int DECODE_THREAD_COUNT = 2;
    static final int MAX_CACHE_KB = 32768;
    static final int MIN_CACHE_KB = 12288;
    public static final int THUMB_MAX_HEIGHT = 120;
    public static final int THUMB_MAX_WIDTH = 160;
    final PinBitmapCache$appIconCache$1 appIconCache;
    volatile boolean disposed;
    final PinBitmapCache$pinImageThumbCache$1 pinImageThumbCache;
    final int thumbCacheLimitKb;
    final Runnable workerDrainRunnable;
    final Handler mainHandler = new Handler(Looper.getMainLooper());
    final BoundedLifoDecodeQueue<String> decodeQueue = new BoundedLifoDecodeQueue<>(48);
    final AtomicInteger activeWorkers = new AtomicInteger(0);
    final AtomicInteger workerSeq = new AtomicInteger(0);
    final ExecutorService decodeExecutor = Executors.newFixedThreadPool(2, new PinBitmapCache$$ExternalSyntheticLambda6(this));

    /* JADX INFO: compiled from: PinBitmapCache.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/PinBitmapCache$Companion;", "", "<init>", "()V", "THUMB_MAX_WIDTH", "", "THUMB_MAX_HEIGHT", "DECODE_THREAD_COUNT", "MIN_CACHE_KB", "MAX_CACHE_KB", "computeInSampleSize", "srcW", "srcH", "reqW", "reqH", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        Companion() {
        }

        public final int computeInSampleSize(int srcW, int srcH, int reqW, int reqH) {
            int i = 1;
            if (srcW > 0 && srcH > 0 && reqW > 0 && reqH > 0 && (srcH > reqH || srcW > reqW)) {
                int i2 = srcH / 2;
                int i3 = srcW / 2;
                while (i2 / i >= reqH && i3 / i >= reqW) {
                    i *= 2;
                }
            }
            return i;
        }
    }

    public PinBitmapCache() {
        int iCoerceIn = RangesKt.coerceIn((int) ((Runtime.getRuntime().maxMemory() / 1024) / 12), MIN_CACHE_KB, 32768);
        this.thumbCacheLimitKb = iCoerceIn;
        this.pinImageThumbCache = new PinBitmapCache$pinImageThumbCache$1(iCoerceIn);
        this.appIconCache = new PinBitmapCache$appIconCache$1();
        this.workerDrainRunnable = new PinBitmapCache$$ExternalSyntheticLambda7(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread decodeExecutor$lambda$1(PinBitmapCache pinBitmapCache, Runnable runnable) {
        Thread thread = new Thread(runnable, "Blueprint-ThumbDecode-" + pinBitmapCache.workerSeq.incrementAndGet());
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void workerDrainRunnable$lambda$2(PinBitmapCache pinBitmapCache) {
        BoundedLifoDecodeQueue.QueueItem<String> queueItemPoll;
        BoundedLifoDecodeQueue<String> boundedLifoDecodeQueue;
        while (!pinBitmapCache.disposed && !Thread.currentThread().isInterrupted() && (queueItemPoll = pinBitmapCache.decodeQueue.poll()) != null) {
            try {
                try {
                    queueItemPoll.getTask().run();
                    boundedLifoDecodeQueue = pinBitmapCache.decodeQueue;
                } catch (Throwable unused) {
                    boundedLifoDecodeQueue = pinBitmapCache.decodeQueue;
                }
                boundedLifoDecodeQueue.markDone(queueItemPoll);
            } catch (Throwable th) {
                pinBitmapCache.activeWorkers.decrementAndGet();
                if (!pinBitmapCache.disposed && pinBitmapCache.decodeQueue.pendingCount() > 0) {
                    pinBitmapCache.dispatchWorkerIfNeeded();
                }
                throw th;
            }
        }
        pinBitmapCache.activeWorkers.decrementAndGet();
        if (pinBitmapCache.disposed || pinBitmapCache.decodeQueue.pendingCount() <= 0) {
            return;
        }
        pinBitmapCache.dispatchWorkerIfNeeded();
    }

    public final Bitmap getPinImageBitmap(String cacheKey, PinImage pinImage, Function0<Unit> onDecoded) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(pinImage, "pinImage");
        Intrinsics.checkNotNullParameter(onDecoded, "onDecoded");
        if (this.disposed) {
            return null;
        }
        String str = "img:" + cacheKey;
        Bitmap bitmap = this.pinImageThumbCache.get(str);
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        if (!pinImage.hasImageData()) {
            return null;
        }
        enqueueDecode(str, new PinBitmapCache$$ExternalSyntheticLambda1(this, pinImage, str, onDecoded));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPinImageBitmap$lambda$4(PinBitmapCache pinBitmapCache, PinImage pinImage, String str, Function0 function0) {
        Bitmap bitmapDecodePinImageThumbnail = pinBitmapCache.decodePinImageThumbnail(pinImage);
        if (!pinBitmapCache.disposed && bitmapDecodePinImageThumbnail != null && !bitmapDecodePinImageThumbnail.isRecycled()) {
            pinBitmapCache.pinImageThumbCache.put(str, bitmapDecodePinImageThumbnail);
            pinBitmapCache.mainHandler.post(new PinBitmapCache$$ExternalSyntheticLambda3(function0));
        }
        return Unit.INSTANCE;
    }

    public final Bitmap getExecuteIconBitmap(PinIconExecute pinIcon, Function0<Unit> onDecoded) {
        Intrinsics.checkNotNullParameter(pinIcon, "pinIcon");
        Intrinsics.checkNotNullParameter(onDecoded, "onDecoded");
        if (this.disposed) {
            return null;
        }
        Bitmap cachedImage = pinIcon.getCachedImage();
        if (cachedImage != null && !cachedImage.isRecycled()) {
            return cachedImage;
        }
        enqueueDecode("exec:" + System.identityHashCode(pinIcon), new PinBitmapCache$$ExternalSyntheticLambda5(pinIcon, this, onDecoded));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getExecuteIconBitmap$lambda$6(PinIconExecute pinIconExecute, PinBitmapCache pinBitmapCache, Function0 function0) {
        Bitmap image = pinIconExecute.getImage();
        if (!pinBitmapCache.disposed && image != null && !image.isRecycled()) {
            pinBitmapCache.mainHandler.post(new PinBitmapCache$$ExternalSyntheticLambda2(function0));
        }
        return Unit.INSTANCE;
    }

    public final Bitmap getAppIcon(Context context, String packageName, int targetSizePx, Function0<Unit> onLoaded) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onLoaded, "onLoaded");
        if (!this.disposed && (str = packageName) != null && str.length() != 0) {
            Bitmap bitmap = this.appIconCache.get(packageName);
            if (bitmap != null && !bitmap.isRecycled()) {
                return bitmap;
            }
            enqueueDecode("app:" + packageName, new PinBitmapCache$$ExternalSyntheticLambda8(packageName, context.getApplicationContext(), RangesKt.coerceIn(targetSizePx, 24, 96), this, onLoaded));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAppIcon$lambda$8(String str, Context context, int i, PinBitmapCache pinBitmapCache, Function0 function0) {
        Drawable drawableLoadIcon;
        PackageInfo appInfo = TaskInfoSummary.getInstance().getAppInfo(str);
        ApplicationInfo applicationInfo = appInfo != null ? appInfo.applicationInfo : null;
        if (applicationInfo != null && (drawableLoadIcon = applicationInfo.loadIcon(context.getPackageManager())) != null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableLoadIcon.setBounds(0, 0, i, i);
            drawableLoadIcon.draw(canvas);
            if (!pinBitmapCache.disposed) {
                pinBitmapCache.appIconCache.put(str, bitmapCreateBitmap);
                pinBitmapCache.mainHandler.post(new PinBitmapCache$$ExternalSyntheticLambda4(function0));
            } else {
                bitmapCreateBitmap.recycle();
            }
        }
        return Unit.INSTANCE;
    }

    public final void cancelPendingTasks() {
        this.decodeQueue.clear();
        this.mainHandler.removeCallbacksAndMessages(null);
    }

    public final void clear() {
        this.decodeQueue.clear();
        this.pinImageThumbCache.evictAll();
        this.appIconCache.evictAll();
        this.mainHandler.removeCallbacksAndMessages(null);
    }

    public final void dispose() {
        this.disposed = true;
        clear();
        this.decodeExecutor.shutdownNow();
    }

    final void enqueueDecode(String key, Function0<Unit> block) {
        if (!this.disposed && this.decodeQueue.enqueue(key, new PinBitmapCache$$ExternalSyntheticLambda0(block))) {
            dispatchWorkerIfNeeded();
        }
    }

    /**
     * 启动一个解码 worker：最多 2 个并发，CAS 抢占名额。
     * 原 APK 的这个方法反编译失败，这里按伪码补回实现。
     */
    final void dispatchWorkerIfNeeded() {
        if (this.disposed) return;
        while (true) {
            int current = this.activeWorkers.get();
            if (current >= 2) return;
            if (!this.activeWorkers.compareAndSet(current, current + 1)) continue;
            try {
                this.decodeExecutor.execute(this.workerDrainRunnable);
            } catch (java.util.concurrent.RejectedExecutionException e) {
                this.activeWorkers.decrementAndGet();
            }
            return;
        }
    }

    final Bitmap decodePinImageThumbnail(PinImage pinImage) {
        Bitmap bitmapDecodeByteArray;
        Bitmap cachedImage = pinImage.getCachedImage();
        if (cachedImage != null && !cachedImage.isRecycled()) {
            return downscaleToThumbnail(cachedImage, false);
        }
        String rawBase64ForThumbnail = pinImage.getRawBase64ForThumbnail();
        if (rawBase64ForThumbnail == null || rawBase64ForThumbnail.length() == 0) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(rawBase64ForThumbnail, 2);
            Intrinsics.checkNotNull(bArrDecode);
            if (bArrDecode.length == 0) {
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            if (i > 0 && i2 > 0) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = INSTANCE.computeInSampleSize(i, i2, 160, 120);
                try {
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options2);
                } catch (Throwable unused) {
                    bitmapDecodeByteArray = null;
                }
                if (bitmapDecodeByteArray == null) {
                    return null;
                }
                return downscaleToThumbnail(bitmapDecodeByteArray, true);
            }
            return null;
        } catch (Throwable unused2) {
        }
        return null;
    }

    final Bitmap downscaleToThumbnail(Bitmap src, boolean recycleSource) {
        int width = src.getWidth();
        int height = src.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        if (width <= 160 && height <= 120) {
            if (recycleSource) {
                return src;
            }
            Bitmap.Config config = src.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            return src.copy(config, false);
        }
        float f = width;
        float f2 = height;
        float fMin = Math.min(160.0f / f, 120.0f / f2);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(src, Math.max(1, (int) (f * fMin)), Math.max(1, (int) (f2 * fMin)), true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        if (recycleSource && bitmapCreateScaledBitmap != src) {
            src.recycle();
        }
        return bitmapCreateScaledBitmap;
    }
}
