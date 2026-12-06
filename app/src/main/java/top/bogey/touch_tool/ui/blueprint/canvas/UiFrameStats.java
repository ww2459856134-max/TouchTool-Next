package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.Metadata;

/* JADX INFO: compiled from: BlueprintPerfMonitor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010 \u001a\u00020!R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/UiFrameStats;", "", "<init>", "()V", "totalDrawNs", "", "gridNs", "edgeFlushNs", "edgesNs", "cardsQueryNs", "cardsDrawNs", "netFlagsNs", "minimapNs", "totalCards", "", "visibleCards", "cacheHits", "coldRecords", "directDraws", "totalEdges", "visibleEdges", "lod", "minimapCacheHit", "", "tileMode", "tileHits", "tileBakes", "tileFallbacks", "scale", "", "gestureState", "", "resetFrame", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class UiFrameStats {
    public int cacheHits;
    public long cardsDrawNs;
    public long cardsQueryNs;
    public int coldRecords;
    public int directDraws;
    public long edgeFlushNs;
    public long edgesNs;
    public long gridNs;
    public int lod;
    public boolean minimapCacheHit;
    public long minimapNs;
    public long netFlagsNs;
    public int tileBakes;
    public int tileCold;
    public int tileFallbacks;
    public int tileHits;
    public boolean tileMode;
    public int totalCards;
    public long totalDrawNs;
    public int totalEdges;
    public int visibleCards;
    public int visibleEdges;
    public float scale = 1.0f;
    public String gestureState = "NONE";

    public final void resetFrame() {
        this.totalDrawNs = 0L;
        this.gridNs = 0L;
        this.edgeFlushNs = 0L;
        this.edgesNs = 0L;
        this.cardsQueryNs = 0L;
        this.cardsDrawNs = 0L;
        this.netFlagsNs = 0L;
        this.minimapNs = 0L;
        this.totalCards = 0;
        this.visibleCards = 0;
        this.cacheHits = 0;
        this.coldRecords = 0;
        this.directDraws = 0;
        this.totalEdges = 0;
        this.visibleEdges = 0;
        this.lod = 0;
        this.minimapCacheHit = false;
        this.tileMode = false;
        this.tileHits = 0;
        this.tileBakes = 0;
        this.tileCold = 0;
        this.tileFallbacks = 0;
        this.scale = 1.0f;
        this.gestureState = "NONE";
    }
}
