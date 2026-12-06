package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;

/* JADX INFO: compiled from: BlueprintTileCache.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001<B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019J \u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0005J\u001e\u0010&\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J\u000e\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0011J\u000e\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0011J\u000e\u0010,\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0011J&\u0010-\u001a\u00020.2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010/\u001a\u000200J\u001e\u00101\u001a\u00020.2\u0006\u00102\u001a\u0002002\u0006\u0010$\u001a\u00020\u00052\u0006\u0010/\u001a\u000203J&\u00104\u001a\u00020.2\u0006\u00105\u001a\u0002002\u0006\u00106\u001a\u0002002\u0006\u0010$\u001a\u00020\u00052\u0006\u0010/\u001a\u000203J8\u00107\u001a\u00020.2\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00052\u0006\u0010/\u001a\u000203H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTilePolicy;", "", "<init>", "()V", "TILE_SIZE_PX", "", "TILE_MAX_SCALE", "", "MAX_CLIPRECT_COLD_TILES", "PARTIAL_PATCH_MAX_AREA_RATIO", "BUCKET_0", "TILE_SCALE", "BUCKET_0_SCALE", "MAX_BAKES_PER_FRAME_IDLE", "MAX_BAKES_PER_FRAME_INTERACTIVE", "MAX_BAKES_PER_FRAME_FLING", "BAKE_BUDGET_NS", "", "SCALE_SETTLE_DEBOUNCE_MS", "DEFAULT_MAX_BITMAP_TILES", "HARD_MAX_BITMAP_TILES", "MAX_EMPTY_SENTINELS", "KEY_COORD_BIAS", "KEY_COORD_MASK", "shouldUseTileMode", "", "scale", "lod", "forceLod0", "disableTileCache", "shouldStayInTileModeWhileScaling", "readyCount", "coldNonEmptyCount", "maxClipRectColdTiles", "resolveBucket", "bucketScale", "bucket", "tileWorldSize", "packTileKey", "tx", "ty", "unpackBucket", "key", "unpackTx", "unpackTy", "fillTileWorldRect", "", "out", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "computeTileRange", "worldRect", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTilePolicy$TileRange;", "computeClippedTileRange", "viewportWorld", "contentBounds", "computeTileRangeRaw", "left", "top", "right", "bottom", "TileRange", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintTilePolicy {
    public static final long BAKE_BUDGET_NS = 4500000;
    public static final int BUCKET_0 = 0;
    public static final float BUCKET_0_SCALE = 0.36f;
    public static final int DEFAULT_MAX_BITMAP_TILES = 36;
    public static final int HARD_MAX_BITMAP_TILES = 56;
    public static final BlueprintTilePolicy INSTANCE = new BlueprintTilePolicy();
    static final long KEY_COORD_BIAS = 536870912;
    static final long KEY_COORD_MASK = 1073741823;
    public static final int MAX_BAKES_PER_FRAME_FLING = 1;
    public static final int MAX_BAKES_PER_FRAME_IDLE = 3;
    public static final int MAX_BAKES_PER_FRAME_INTERACTIVE = 2;
    public static final int MAX_CLIPRECT_COLD_TILES = 3;
    public static final int MAX_EMPTY_SENTINELS = 256;
    public static final float PARTIAL_PATCH_MAX_AREA_RATIO = 0.65f;
    public static final long SCALE_SETTLE_DEBOUNCE_MS = 80;
    public static final float TILE_MAX_SCALE = 0.5f;
    public static final float TILE_SCALE = 0.36f;
    public static final int TILE_SIZE_PX = 512;

    public final float bucketScale(int bucket) {
        // 双桶金字塔：bucket0 = 0.36（中距），bucket1 = 0.18（远距，一张覆盖 4 张 bucket0）
        return bucket == 1 ? 0.18f : 0.36f;
    }

    public final long packTileKey(int bucket, int tx, int ty) {
        long j = (((long) bucket) & 15) << 60;
        return (((((long) tx) + KEY_COORD_BIAS) & 1073741823) << 30) | j | ((((long) ty) + KEY_COORD_BIAS) & 1073741823);
    }

    // 桶选择滞回：低于 0.30 切远桶 bucket1，超过 0.33 切回 bucket0，避免边界抖动
    private int activeBucket = 0;

    public final int resolveBucket(float scale) {
        if (activeBucket == 0 && scale < 0.30f) {
            activeBucket = 1;
        } else if (activeBucket == 1 && scale > 0.33f) {
            activeBucket = 0;
        }
        return activeBucket;
    }

    public final boolean shouldStayInTileModeWhileScaling(int readyCount, int coldNonEmptyCount, int maxClipRectColdTiles) {
        if (coldNonEmptyCount <= 0) {
            return true;
        }
        return readyCount > 0 && coldNonEmptyCount <= maxClipRectColdTiles;
    }

    // 瓦片模式滞回阈值：进入 0.5，退出要超过 0.55，避免缩放在 0.5 附近来回抖动
    private static final float TILE_EXIT_SCALE = 0.55f;
    private boolean tileModeActive = false;

    public final boolean shouldUseTileMode(float scale, int lod, boolean forceLod0, boolean disableTileCache) {
        // 远视角（0.5 以下）重新启用瓦片模式：瓦片按 LOD0 全细节烘焙，滑动流畅且不丢细节；
        // 配合空瓦片哨兵收紧 + 空白帧兜底（见 Renderer）防止漏卡片
        if (disableTileCache || forceLod0) {
            tileModeActive = false;
            return false;
        }
        float threshold = tileModeActive ? TILE_EXIT_SCALE : TILE_MAX_SCALE;
        boolean use = scale <= threshold;
        tileModeActive = use;
        return use;
    }

    public final int unpackBucket(long key) {
        return (int) ((key >>> 60) & 15);
    }

    public final int unpackTx(long key) {
        return (int) (((key >>> 30) & 1073741823) - KEY_COORD_BIAS);
    }

    public final int unpackTy(long key) {
        return (int) ((key & 1073741823) - KEY_COORD_BIAS);
    }

    BlueprintTilePolicy() {
    }

    /* JADX INFO: compiled from: BlueprintTileCache.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J1\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b¨\u0006\u0016"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTilePolicy$TileRange;", "", "minTx", "", "maxTx", "minTy", "maxTy", "<init>", "(IIII)V", "isEmpty", "", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class TileRange {
        public int maxTx;
        public int maxTy;
        public int minTx;
        public int minTy;

        public TileRange() {
            this(0, 0, 0, 0, 15, null);
        }

        public static /* synthetic */ TileRange copy$default(TileRange tileRange, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = tileRange.minTx;
            }
            if ((i5 & 2) != 0) {
                i2 = tileRange.maxTx;
            }
            if ((i5 & 4) != 0) {
                i3 = tileRange.minTy;
            }
            if ((i5 & 8) != 0) {
                i4 = tileRange.maxTy;
            }
            return tileRange.copy(i, i2, i3, i4);
        }

        

        

        

        

        public final TileRange copy(int minTx, int maxTx, int minTy, int maxTy) {
            return new TileRange(minTx, maxTx, minTy, maxTy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TileRange)) {
                return false;
            }
            TileRange tileRange = (TileRange) other;
            return this.minTx == tileRange.minTx && this.maxTx == tileRange.maxTx && this.minTy == tileRange.minTy && this.maxTy == tileRange.maxTy;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.minTx) * 31) + Integer.hashCode(this.maxTx)) * 31) + Integer.hashCode(this.minTy)) * 31) + Integer.hashCode(this.maxTy);
        }

        public String toString() {
            return "TileRange(minTx=" + this.minTx + ", maxTx=" + this.maxTx + ", minTy=" + this.minTy + ", maxTy=" + this.maxTy + ")";
        }

        public TileRange(int i, int i2, int i3, int i4) {
            this.minTx = i;
            this.maxTx = i2;
            this.minTy = i3;
            this.maxTy = i4;
        }

        public /* synthetic */ TileRange(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? -1 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? -1 : i4);
        }

        public final boolean isEmpty() {
            return this.minTx > this.maxTx || this.minTy > this.maxTy;
        }
    }

    public static /* synthetic */ boolean shouldStayInTileModeWhileScaling$default(BlueprintTilePolicy blueprintTilePolicy, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 3;
        }
        return blueprintTilePolicy.shouldStayInTileModeWhileScaling(i, i2, i3);
    }

    public final float tileWorldSize(int bucket) {
        return 512 / bucketScale(bucket);
    }

    public final void fillTileWorldRect(int bucket, int tx, int ty, BoxF out) {
        Intrinsics.checkNotNullParameter(out, "out");
        float fTileWorldSize = tileWorldSize(bucket);
        out.set(tx * fTileWorldSize, ty * fTileWorldSize, (tx + 1) * fTileWorldSize, (ty + 1) * fTileWorldSize);
    }

    public final void computeTileRange(BoxF worldRect, int bucket, TileRange out) {
        Intrinsics.checkNotNullParameter(worldRect, "worldRect");
        Intrinsics.checkNotNullParameter(out, "out");
        if (worldRect.isEmpty()) {
            out.minTx = 0;
            out.maxTx = -1;
            out.minTy = 0;
            out.maxTy = -1;
            return;
        }
        computeTileRangeRaw(worldRect.left, worldRect.top, worldRect.right, worldRect.bottom, bucket, out);
    }

    public final void computeClippedTileRange(BoxF viewportWorld, BoxF contentBounds, int bucket, TileRange out) {
        Intrinsics.checkNotNullParameter(viewportWorld, "viewportWorld");
        Intrinsics.checkNotNullParameter(contentBounds, "contentBounds");
        Intrinsics.checkNotNullParameter(out, "out");
        if (viewportWorld.isEmpty() || contentBounds.isEmpty()) {
            out.minTx = 0;
            out.maxTx = -1;
            out.minTy = 0;
            out.maxTy = -1;
            return;
        }
        float fMax = Math.max(viewportWorld.left, contentBounds.left);
        float fMax2 = Math.max(viewportWorld.top, contentBounds.top);
        float fMin = Math.min(viewportWorld.right, contentBounds.right);
        float fMin2 = Math.min(viewportWorld.bottom, contentBounds.bottom);
        if (fMax >= fMin || fMax2 >= fMin2) {
            out.minTx = 0;
            out.maxTx = -1;
            out.minTy = 0;
            out.maxTy = -1;
            return;
        }
        computeTileRangeRaw(fMax, fMax2, fMin, fMin2, bucket, out);
    }

    final void computeTileRangeRaw(float left, float top2, float right, float bottom, int bucket, TileRange out) {
        float fTileWorldSize = tileWorldSize(bucket);
        int iFloor = (int) Math.floor(left / fTileWorldSize);
        int iMax = Math.max(iFloor, ((int) Math.ceil(right / fTileWorldSize)) - 1);
        int iFloor2 = (int) Math.floor(top2 / fTileWorldSize);
        int iMax2 = Math.max(iFloor2, ((int) Math.ceil(bottom / fTileWorldSize)) - 1);
        out.minTx = iFloor;
        out.maxTx = iMax;
        out.minTy = iFloor2;
        out.maxTy = iMax2;
    }
}
