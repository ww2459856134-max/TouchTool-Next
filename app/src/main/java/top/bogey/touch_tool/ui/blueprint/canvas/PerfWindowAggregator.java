package top.bogey.touch_tool.ui.blueprint.canvas;

import androidx.camera.video.AudioStats;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlueprintPerfMonitor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u00109\u001a\u0004\u0018\u00010(2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020<J@\u0010=\u001a\u0004\u0018\u00010(2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u0003J\u0006\u0010D\u001a\u00020EJ\u0010\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\u0003H\u0002J\u0010\u0010H\u001a\u00020E2\u0006\u0010G\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/PerfWindowAggregator;", "", "windowMs", "", "jankThresholdMs", "", "<init>", "(JD)V", "lock", "jankThresholdNs", "uiWindowStartMs", "uiFrameCount", "", "uiSlowCount", "uiSumTotalNs", "uiMaxTotalNs", "uiSumGridNs", "uiSumEdgeFlushNs", "uiSumEdgesNs", "uiSumCardsQueryNs", "uiSumCardsDrawNs", "uiSumNetFlagsNs", "uiSumMinimapNs", "lastTotalCards", "lastVisibleCards", "lastCacheHits", "lastColdRecords", "lastDirectDraws", "lastTotalEdges", "lastVisibleEdges", "lastLod", "lastMinimapCacheHit", "", "lastTileMode", "lastTileHits", "lastTileBakes", "lastTileFallbacks", "lastScale", "", "lastGestureState", "", "hwWindowStartMs", "hwFrameCount", "hwSlowCount", "hwSumTotalNs", "hwMaxTotalNs", "hwSumDrawNs", "hwMaxDrawNs", "hwSumSyncNs", "hwMaxSyncNs", "hwSumIssueNs", "hwMaxIssueNs", "hwSumSwapNs", "hwMaxSwapNs", "hwGpuValidCount", "hwSumGpuNs", "hwMaxGpuNs", "recordUiFrame", "nowMs", "stats", "Ltop/bogey/touch_tool/ui/blueprint/canvas/UiFrameStats;", "recordHwFrame", "totalNs", "drawNs", "syncNs", "issueCmdNs", "swapNs", "gpuNs", "reset", "", "resetUiWindow", "nextStartMs", "resetHwWindow", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class PerfWindowAggregator {
    int hwFrameCount;
    int hwGpuValidCount;
    long hwMaxDrawNs;
    long hwMaxGpuNs;
    long hwMaxIssueNs;
    long hwMaxSwapNs;
    long hwMaxSyncNs;
    long hwMaxTotalNs;
    int hwSlowCount;
    long hwSumDrawNs;
    long hwSumGpuNs;
    long hwSumIssueNs;
    long hwSumSwapNs;
    long hwSumSyncNs;
    long hwSumTotalNs;
    long hwWindowStartMs;
    final double jankThresholdMs;
    final long jankThresholdNs;
    int lastCacheHits;
    int lastColdRecords;
    int lastDirectDraws;
    String lastGestureState;
    int lastLod;
    boolean lastMinimapCacheHit;
    float lastScale;
    int lastTileBakes;
    int lastTileCold;
    int lastTileFallbacks;
    int lastTileHits;
    boolean lastTileMode;
    int lastTotalCards;
    int lastTotalEdges;
    int lastVisibleCards;
    int lastVisibleEdges;
    final Object lock;
    int uiFrameCount;
    long uiMaxTotalNs;
    int uiSlowCount;
    long uiSumCardsDrawNs;
    long uiSumCardsQueryNs;
    long uiSumEdgeFlushNs;
    long uiSumEdgesNs;
    long uiSumGridNs;
    long uiSumMinimapNs;
    long uiSumNetFlagsNs;
    long uiSumTotalNs;
    long uiWindowStartMs;
    final long windowMs;

    public PerfWindowAggregator() {
        this(0L, AudioStats.AUDIO_AMPLITUDE_NONE, 3, null);
    }

    public PerfWindowAggregator(long j, double d) {
        this.windowMs = j;
        this.jankThresholdMs = d;
        this.lock = new Object();
        this.jankThresholdNs = (long) (d * 1000000.0d);
        this.uiWindowStartMs = -1L;
        this.lastScale = 1.0f;
        this.lastGestureState = "NONE";
        this.hwWindowStartMs = -1L;
    }

    public /* synthetic */ PerfWindowAggregator(long j, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1000L : j, (i & 2) != 0 ? 16.6d : d);
    }

    public final String recordUiFrame(long nowMs, UiFrameStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        synchronized (this.lock) {
            try {
                if (this.uiWindowStartMs < 0) {
                    this.uiWindowStartMs = nowMs;
                }
                this.uiFrameCount++;
                if (stats.totalDrawNs >= this.jankThresholdNs) {
                    this.uiSlowCount++;
                }
                this.uiSumTotalNs += stats.totalDrawNs;
                if (stats.totalDrawNs > this.uiMaxTotalNs) {
                    this.uiMaxTotalNs = stats.totalDrawNs;
                }
                this.uiSumGridNs += stats.gridNs;
                this.uiSumEdgeFlushNs += stats.edgeFlushNs;
                this.uiSumEdgesNs += stats.edgesNs;
                this.uiSumCardsQueryNs += stats.cardsQueryNs;
                this.uiSumCardsDrawNs += stats.cardsDrawNs;
                this.uiSumNetFlagsNs += stats.netFlagsNs;
                this.uiSumMinimapNs += stats.minimapNs;
                this.lastTotalCards = stats.totalCards;
                this.lastVisibleCards = stats.visibleCards;
                this.lastCacheHits = stats.cacheHits;
                this.lastColdRecords = stats.coldRecords;
                this.lastDirectDraws = stats.directDraws;
                this.lastTotalEdges = stats.totalEdges;
                this.lastVisibleEdges = stats.visibleEdges;
                this.lastLod = stats.lod;
                this.lastMinimapCacheHit = stats.minimapCacheHit;
                this.lastTileMode = stats.tileMode;
                this.lastTileHits = stats.tileHits;
                this.lastTileBakes = stats.tileBakes;
                this.lastTileCold = stats.tileCold;
                this.lastTileFallbacks = stats.tileFallbacks;
                this.lastScale = stats.scale;
                this.lastGestureState = stats.gestureState;
                if (nowMs - this.uiWindowStartMs >= this.windowMs) {
                    double dCoerceAtLeast = RangesKt.coerceAtLeast(this.uiFrameCount, 1);
                    try {
                        String str = String.format(Locale.US, "UI frames=%d slow=%d totalAvg=%.2fms max=%.2fms | grid=%.2f flush=%.2f edges=%.2f query=%.2f cards=%.2f net=%.2f map=%.2f | visCards=%d/%d hit=%d cold=%d direct=%d visEdges=%d/%d mapHit=%s scale=%.2f lod=%d state=%s tile=%d(%d/%d/%d) cold=%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.uiFrameCount), Integer.valueOf(this.uiSlowCount), Double.valueOf((this.uiSumTotalNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf(this.uiMaxTotalNs / 1000000.0d), Double.valueOf((this.uiSumGridNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf((this.uiSumEdgeFlushNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf((this.uiSumEdgesNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf((this.uiSumCardsQueryNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf((this.uiSumCardsDrawNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf((this.uiSumNetFlagsNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf((this.uiSumMinimapNs / dCoerceAtLeast) / 1000000.0d), Integer.valueOf(this.lastVisibleCards), Integer.valueOf(this.lastTotalCards), Integer.valueOf(this.lastCacheHits), Integer.valueOf(this.lastColdRecords), Integer.valueOf(this.lastDirectDraws), Integer.valueOf(this.lastVisibleEdges), Integer.valueOf(this.lastTotalEdges), this.lastMinimapCacheHit ? "1" : "0", Float.valueOf(this.lastScale), Integer.valueOf(this.lastLod), this.lastGestureState, Integer.valueOf(this.lastTileMode ? 1 : 0), Integer.valueOf(this.lastTileHits), Integer.valueOf(this.lastTileBakes), Integer.valueOf(this.lastTileFallbacks), Integer.valueOf(this.lastTileCold)}, 27));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        resetUiWindow(nowMs);
                        return str;
                    } catch (Throwable th) {
                        return null;
                    }
                }
            } catch (Throwable th2) {
                return null;
            }
        }
        return null;
    }

    public final String recordHwFrame(long nowMs, long totalNs, long drawNs, long syncNs, long issueCmdNs, long swapNs, long gpuNs) {
        synchronized (this.lock) {
            if (this.hwWindowStartMs < 0) {
                this.hwWindowStartMs = nowMs;
            }
            long jMax = Math.max(0L, totalNs);
            long jMax2 = Math.max(0L, drawNs);
            long jMax3 = Math.max(0L, syncNs);
            long jMax4 = Math.max(0L, issueCmdNs);
            long jMax5 = Math.max(0L, swapNs);
            int i = this.hwFrameCount + 1;
            this.hwFrameCount = i;
            if (jMax >= this.jankThresholdNs) {
                this.hwSlowCount++;
            }
            this.hwSumTotalNs += jMax;
            if (jMax > this.hwMaxTotalNs) {
                this.hwMaxTotalNs = jMax;
            }
            this.hwSumDrawNs += jMax2;
            if (jMax2 > this.hwMaxDrawNs) {
                this.hwMaxDrawNs = jMax2;
            }
            this.hwSumSyncNs += jMax3;
            if (jMax3 > this.hwMaxSyncNs) {
                this.hwMaxSyncNs = jMax3;
            }
            this.hwSumIssueNs += jMax4;
            if (jMax4 > this.hwMaxIssueNs) {
                this.hwMaxIssueNs = jMax4;
            }
            this.hwSumSwapNs += jMax5;
            if (jMax5 > this.hwMaxSwapNs) {
                this.hwMaxSwapNs = jMax5;
            }
            if (1 <= gpuNs && gpuNs < 2000000001) {
                this.hwGpuValidCount++;
                this.hwSumGpuNs += gpuNs;
                if (gpuNs > this.hwMaxGpuNs) {
                    this.hwMaxGpuNs = gpuNs;
                }
            }
            if (nowMs - this.hwWindowStartMs < this.windowMs) {
                return null;
            }
            double dCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
            int i2 = this.hwGpuValidCount;
            double d = i2 > 0 ? (this.hwSumGpuNs / ((double) i2)) / 1000000.0d : -1.0d;
            double d2 = i2 > 0 ? this.hwMaxGpuNs / 1000000.0d : -1.0d;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "HWUI frames=%d slow=%d totalAvg=%.2fms max=%.2fms | uiDraw=%.2f(max=%.2f) sync=%.2f(max=%.2f) issueCmd=%.2f(max=%.2f) swap=%.2f(max=%.2f) gpu=%.2f(max=%.2f,valid=%d)", Arrays.copyOf(new Object[]{Integer.valueOf(this.hwFrameCount), Integer.valueOf(this.hwSlowCount), Double.valueOf((this.hwSumTotalNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf(this.hwMaxTotalNs / 1000000.0d), Double.valueOf((this.hwSumDrawNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf(this.hwMaxDrawNs / 1000000.0d), Double.valueOf((this.hwSumSyncNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf(this.hwMaxSyncNs / 1000000.0d), Double.valueOf((this.hwSumIssueNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf(this.hwMaxIssueNs / 1000000.0d), Double.valueOf((this.hwSumSwapNs / dCoerceAtLeast) / 1000000.0d), Double.valueOf(this.hwMaxSwapNs / 1000000.0d), Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(this.hwGpuValidCount)}, 15));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            resetHwWindow(nowMs);
            return str;
        }
    }

    public final void reset() {
        synchronized (this.lock) {
            resetUiWindow(-1L);
            resetHwWindow(-1L);
            Unit unit = Unit.INSTANCE;
        }
    }

    final void resetUiWindow(long nextStartMs) {
        this.uiWindowStartMs = nextStartMs;
        this.uiFrameCount = 0;
        this.uiSlowCount = 0;
        this.uiSumTotalNs = 0L;
        this.uiMaxTotalNs = 0L;
        this.uiSumGridNs = 0L;
        this.uiSumEdgeFlushNs = 0L;
        this.uiSumEdgesNs = 0L;
        this.uiSumCardsQueryNs = 0L;
        this.uiSumCardsDrawNs = 0L;
        this.uiSumNetFlagsNs = 0L;
        this.uiSumMinimapNs = 0L;
    }

    final void resetHwWindow(long nextStartMs) {
        this.hwWindowStartMs = nextStartMs;
        this.hwFrameCount = 0;
        this.hwSlowCount = 0;
        this.hwSumTotalNs = 0L;
        this.hwMaxTotalNs = 0L;
        this.hwSumDrawNs = 0L;
        this.hwMaxDrawNs = 0L;
        this.hwSumSyncNs = 0L;
        this.hwMaxSyncNs = 0L;
        this.hwSumIssueNs = 0L;
        this.hwMaxIssueNs = 0L;
        this.hwSumSwapNs = 0L;
        this.hwMaxSwapNs = 0L;
        this.hwGpuValidCount = 0;
        this.hwSumGpuNs = 0L;
        this.hwMaxGpuNs = 0L;
    }
}
