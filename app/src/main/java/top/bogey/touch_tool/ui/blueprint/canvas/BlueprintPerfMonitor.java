package top.bogey.touch_tool.ui.blueprint.canvas;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import androidx.core.content.ContextCompat;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import top.bogey.touch_tool.utils.AppLog;

/* JADX INFO: compiled from: BlueprintPerfMonitor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bJ\u000e\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001d\u001a\u00020\u0017H\u0002J&\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u000bH\u0002J\u0014\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfMonitor;", "", "<init>", "()V", "config", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfConfig;", "getConfig", "()Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfConfig;", "aggregator", "Ltop/bogey/touch_tool/ui/blueprint/canvas/PerfWindowAggregator;", "currentTaskTitle", "", "lastSlowDetailMs", "", "attachedWindow", "Landroid/view/Window;", "frameMetricsListener", "Landroid/view/Window$OnFrameMetricsAvailableListener;", "configReceiver", "Landroid/content/BroadcastReceiver;", "receiverRegistered", "", "attach", "", "hostView", "Landroid/view/View;", "onConfigChanged", "Lkotlin/Function0;", "detach", "detachFrameMetrics", "logTaskLoad", "taskTitle", "totalCards", "", "totalEdges", "loadMs", "", "recordUiFrame", "stats", "Ltop/bogey/touch_tool/ui/blueprint/canvas/UiFrameStats;", "emit", "body", "findActivity", "Landroid/app/Activity;", "ctx", "Landroid/content/Context;", "Companion", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintPerfMonitor {
    public static final String ACTION_PERF_CONFIG = "top.bogey.touch_tool.BLUEPRINT_PERF_CONFIG";
    static final long SLOW_FRAME_DETAIL_MIN_INTERVAL_MS = 200;
    static final long SLOW_FRAME_DETAIL_THRESHOLD_NS = 16600000;
    public static final String TAG = "BlueprintPerf";
    static volatile Handler perfHandler;
    Window attachedWindow;
    BroadcastReceiver configReceiver;
    Window.OnFrameMetricsAvailableListener frameMetricsListener;
    long lastSlowDetailMs;
    boolean receiverRegistered;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    static final Object perfThreadLock = new Object();
    final BlueprintPerfConfig config = new BlueprintPerfConfig();
    final PerfWindowAggregator aggregator = new PerfWindowAggregator(1000, 16.6d);
    volatile String currentTaskTitle = "";

    /* JADX INFO: compiled from: BlueprintPerfMonitor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfMonitor$Companion;", "", "<init>", "()V", "TAG", "", "ACTION_PERF_CONFIG", "SLOW_FRAME_DETAIL_THRESHOLD_NS", "", "SLOW_FRAME_DETAIL_MIN_INTERVAL_MS", "perfThreadLock", "perfHandler", "Landroid/os/Handler;", "getPerfHandler", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Handler getPerfHandler() {
            Handler handler = BlueprintPerfMonitor.perfHandler;
            if (handler != null) {
                return handler;
            }
            synchronized (BlueprintPerfMonitor.perfThreadLock) {
                Handler handler2 = BlueprintPerfMonitor.perfHandler;
                if (handler2 != null) {
                    return handler2;
                }
                HandlerThread handlerThread = new HandlerThread("VGB-BlueprintPerf");
                handlerThread.setDaemon(true);
                handlerThread.start();
                Handler handler3 = new Handler(handlerThread.getLooper());
                Companion companion = BlueprintPerfMonitor.INSTANCE;
                BlueprintPerfMonitor.perfHandler = handler3;
                return handler3;
            }
        }
    }

    public final BlueprintPerfConfig getConfig() {
        return this.config;
    }

    public final void attach(View hostView, Function0<Unit> onConfigChanged) {
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Intrinsics.checkNotNullParameter(onConfigChanged, "onConfigChanged");
        this.aggregator.reset();
        Activity activityFindActivity = findActivity(hostView.getContext());
        Window window = activityFindActivity != null ? activityFindActivity.getWindow() : null;
        if (window != null && this.attachedWindow != window) {
            detachFrameMetrics();
            BlueprintPerfMonitor$$ExternalSyntheticLambda0 blueprintPerfMonitor$$ExternalSyntheticLambda0 = new BlueprintPerfMonitor$$ExternalSyntheticLambda0(this);
            window.addOnFrameMetricsAvailableListener(blueprintPerfMonitor$$ExternalSyntheticLambda0, INSTANCE.getPerfHandler());
            this.attachedWindow = window;
            this.frameMetricsListener = blueprintPerfMonitor$$ExternalSyntheticLambda0;
        }
        if (this.receiverRegistered) {
            return;
        }
        BlueprintPerfMonitor$attach$receiver$1 blueprintPerfMonitor$attach$receiver$1 = new BlueprintPerfMonitor$attach$receiver$1(this, onConfigChanged);
        try {
            ContextCompat.registerReceiver(hostView.getContext(), blueprintPerfMonitor$attach$receiver$1, new IntentFilter(ACTION_PERF_CONFIG), 2);
            this.configReceiver = blueprintPerfMonitor$attach$receiver$1;
            this.receiverRegistered = true;
        } catch (Throwable th) {
            emit("CONFIG_RECEIVER_ERR " + th.getClass().getSimpleName() + ":" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$0(BlueprintPerfMonitor blueprintPerfMonitor, Window window, FrameMetrics frameMetrics, int i) {
        String strRecordHwFrame = blueprintPerfMonitor.aggregator.recordHwFrame(SystemClock.uptimeMillis(), frameMetrics.getMetric(8), frameMetrics.getMetric(4), frameMetrics.getMetric(5), frameMetrics.getMetric(6), frameMetrics.getMetric(7), Build.VERSION.SDK_INT >= 31 ? frameMetrics.getMetric(12) : -1L);
        if (strRecordHwFrame != null) {
            blueprintPerfMonitor.emit(strRecordHwFrame);
        }
    }

    public final void detach(View hostView) {
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        detachFrameMetrics();
        if (this.receiverRegistered && this.configReceiver != null) {
            try {
                hostView.getContext().unregisterReceiver(this.configReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.configReceiver = null;
            this.receiverRegistered = false;
        }
        this.aggregator.reset();
    }

    final void detachFrameMetrics() {
        Window window = this.attachedWindow;
        Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener = this.frameMetricsListener;
        if (window != null && onFrameMetricsAvailableListener != null) {
            try {
                window.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener);
            } catch (Throwable unused) {
            }
        }
        this.attachedWindow = null;
        this.frameMetricsListener = null;
    }

    public final void logTaskLoad(String taskTitle, int totalCards, int totalEdges, double loadMs) {
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        this.currentTaskTitle = taskTitle;
        this.aggregator.reset();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "TASK_LOAD cards=%d edges=%d loadMs=%.2f", Arrays.copyOf(new Object[]{Integer.valueOf(totalCards), Integer.valueOf(totalEdges), Double.valueOf(loadMs)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        emit(str);
    }

    public final void recordUiFrame(UiFrameStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        long jUptimeMillis = SystemClock.uptimeMillis();
        String strRecordUiFrame = this.aggregator.recordUiFrame(jUptimeMillis, stats);
        if (strRecordUiFrame != null) {
            emit(strRecordUiFrame);
        }
        if (!this.config.logSlowFrameDetail || stats.totalDrawNs < SLOW_FRAME_DETAIL_THRESHOLD_NS || jUptimeMillis - this.lastSlowDetailMs < SLOW_FRAME_DETAIL_MIN_INTERVAL_MS) {
            return;
        }
        this.lastSlowDetailMs = jUptimeMillis;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "UI_SLOW total=%.2fms grid=%.2f flush=%.2f edges=%.2f query=%.2f cards=%.2f net=%.2f map=%.2f visCards=%d/%d hit=%d cold=%d direct=%d visEdges=%d/%d state=%s", Arrays.copyOf(new Object[]{Double.valueOf(stats.totalDrawNs / 1000000.0d), Double.valueOf(stats.gridNs / 1000000.0d), Double.valueOf(stats.edgeFlushNs / 1000000.0d), Double.valueOf(stats.edgesNs / 1000000.0d), Double.valueOf(stats.cardsQueryNs / 1000000.0d), Double.valueOf(stats.cardsDrawNs / 1000000.0d), Double.valueOf(stats.netFlagsNs / 1000000.0d), Double.valueOf(stats.minimapNs / 1000000.0d), Integer.valueOf(stats.visibleCards), Integer.valueOf(stats.totalCards), Integer.valueOf(stats.cacheHits), Integer.valueOf(stats.coldRecords), Integer.valueOf(stats.directDraws), Integer.valueOf(stats.visibleEdges), Integer.valueOf(stats.totalEdges), stats.gestureState}, 16));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        emit(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emit(String body) {
        String str = "sdk=" + Build.VERSION.SDK_INT + " task=" + this.currentTaskTitle + " flags=" + this.config.summary() + " | " + body;
        Log.i(TAG, str);
        AppLog.add("蓝图性能", TAG, str);
        top.bogey.touch_tool.utils.DevDiag.log("perf", str);
    }

    final Activity findActivity(Context ctx) {
        while (ctx instanceof ContextWrapper) {
            if (ctx instanceof Activity) {
                return (Activity) ctx;
            }
            ctx = ((ContextWrapper) ctx).getBaseContext();
        }
        return null;
    }
}
