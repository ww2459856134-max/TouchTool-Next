package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Map;
import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;

/* JADX INFO: compiled from: BlueprintTileCache.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017*\u0002\u001a\u001d\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001@B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010!\u001a\u00020\u0004J\u0006\u0010\"\u001a\u00020\u0004J\u000e\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0004J\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010&2\u0006\u0010'\u001a\u00020\u0017J\u0016\u0010(\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010&2\u0006\u0010'\u001a\u00020\u0017J\u000e\u0010)\u001a\u00020*2\u0006\u0010'\u001a\u00020\u0017J\u001e\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013J+\u0010/\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00028\u0000¢\u0006\u0002\u00103J\u0016\u00104\u001a\u00020*2\u0006\u0010'\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u0013J\u001e\u00106\u001a\u00020\t2\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000&2\u0006\u0010-\u001a\u00020\u0013H\u0002J\u001e\u00108\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0004J\u000e\u00109\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u0013J\u000e\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020*J\u0006\u0010<\u001a\u00020\tJ\b\u0010=\u001a\u00020\tH\u0002J\b\u0010>\u001a\u00020\tH\u0002J\u0016\u0010?\u001a\u00020\t2\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b \u0010\u000f¨\u0006A"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/TileLruIndex;", "T", "", "baseMaxBitmapTiles", "", "hardMaxBitmapTiles", "maxEmptySentinels", "onEvict", "Lkotlin/Function1;", "", "<init>", "(IIILkotlin/jvm/functions/Function1;)V", "value", "currentMaxBitmapTiles", "getCurrentMaxBitmapTiles", "()I", "tmpRange", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTilePolicy$TileRange;", "tmpInterBox", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "tmpTileWorldBox", "keysToRemove", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "bitmapEntries", "top/bogey/touch_tool/ui/blueprint/canvas/TileLruIndex$bitmapEntries$1", "Ltop/bogey/touch_tool/ui/blueprint/canvas/TileLruIndex$bitmapEntries$1;", "emptyKeys", "top/bogey/touch_tool/ui/blueprint/canvas/TileLruIndex$emptyKeys$1", "Ltop/bogey/touch_tool/ui/blueprint/canvas/TileLruIndex$emptyKeys$1;", "remainingBitmapCapacity", "getRemainingBitmapCapacity", "bitmapCount", "emptyCount", "ensureBitmapCapacity", "visibleEstimate", "getFresh", "Ltop/bogey/touch_tool/ui/blueprint/canvas/TileLruIndex$Entry;", "key", "getAnyIncludingStale", "isKnownEmpty", "", "areVisibleIntersectingTilesFresh", "bucket", "worldRect", "viewportWorld", "putBitmap", "tx", "ty", "payload", "(IIILjava/lang/Object;)V", "getPartialDirtyWorldRect", "out", "markEntryDirtyWithWorldRect", "entry", "putEmpty", "invalidateWorldRect", "invalidateAll", "dropBitmaps", "clear", "trimBitmapEntries", "clearEntriesOnly", "notifyEvict", "Entry", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class TileLruIndex<T> {
    final int baseMaxBitmapTiles;
    final TileLruIndex$bitmapEntries$1<T> bitmapEntries;
    int currentMaxBitmapTiles;
    final TileLruIndex$emptyKeys$1 emptyKeys;
    /** 空瓦片哨兵时间戳，超过过期时长后自动失效允许重查 */
    final java.util.LinkedHashMap<Long, Long> emptyTimes;
    /** 空瓦片哨兵过期时长（毫秒） */
    private static final long EMPTY_SENTINEL_EXPIRE_MS = 3000;
    final int hardMaxBitmapTiles;
    final ArrayList<Long> keysToRemove;
    final int maxEmptySentinels;
    final Function1<T, Unit> onEvict;
    final BoxF tmpInterBox;
    final BlueprintTilePolicy.TileRange tmpRange;
    final BoxF tmpTileWorldBox;

    public TileLruIndex() {
        this(0, 0, 0, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TileLruIndex(int i, int i2, int i3, Function1<T, Unit> function1) {
        this.baseMaxBitmapTiles = i;
        this.hardMaxBitmapTiles = i2;
        this.maxEmptySentinels = i3;
        this.onEvict = function1;
        this.currentMaxBitmapTiles = RangesKt.coerceAtLeast(i, 4);
        this.tmpRange = new BlueprintTilePolicy.TileRange(0, 0, 0, 0, 15, null);
        this.tmpInterBox = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.tmpTileWorldBox = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.keysToRemove = new ArrayList<>(16);
        this.bitmapEntries = new TileLruIndex$bitmapEntries$1(this);
        this.emptyKeys = new TileLruIndex$emptyKeys$1(this);
        this.emptyTimes = new LinkedHashMap<>(128, 0.75f, true);
    }

    public /* synthetic */ TileLruIndex(int i, int i2, int i3, Function1 function1, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 36 : i, (i4 & 2) != 0 ? 56 : i2, (i4 & 4) != 0 ? 256 : i3, (i4 & 8) != 0 ? null : function1);
    }

    /* JADX INFO: compiled from: BlueprintTileCache.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002BO\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0001\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001e\u0010\t\u001a\u0004\u0018\u00018\u0001X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/TileLruIndex$Entry;", "T", "", "key", "", "bucket", "", "tx", "ty", "payload", "dirty", "", "fullDirty", "dirtyWorldRect", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "<init>", "(JIIILjava/lang/Object;ZZLtop/bogey/touch_tool/ui/blueprint/engine/BoxF;)V", "getKey", "()J", "getBucket", "()I", "getTx", "getTy", "getPayload", "()Ljava/lang/Object;", "setPayload", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getDirty", "()Z", "setDirty", "(Z)V", "getFullDirty", "setFullDirty", "getDirtyWorldRect", "()Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class Entry<T> {
        final int bucket;
        boolean dirty;
        final BoxF dirtyWorldRect;
        boolean fullDirty;
        final long key;
        T payload;
        final int tx;
        final int ty;

        public Entry(long j, int i, int i2, int i3, T t, boolean z, boolean z2, BoxF dirtyWorldRect) {
            Intrinsics.checkNotNullParameter(dirtyWorldRect, "dirtyWorldRect");
            this.key = j;
            this.bucket = i;
            this.tx = i2;
            this.ty = i3;
            this.payload = t;
            this.dirty = z;
            this.fullDirty = z2;
            this.dirtyWorldRect = dirtyWorldRect;
        }

        public final long getKey() {
            return this.key;
        }

        public final int getBucket() {
            return this.bucket;
        }

        public final int getTx() {
            return this.tx;
        }

        public final int getTy() {
            return this.ty;
        }

        public final T getPayload() {
            return this.payload;
        }

        public final void setPayload(T t) {
            this.payload = t;
        }

        public final boolean getDirty() {
            return this.dirty;
        }

        public final void setDirty(boolean z) {
            this.dirty = z;
        }

        public final boolean getFullDirty() {
            return this.fullDirty;
        }

        public final void setFullDirty(boolean z) {
            this.fullDirty = z;
        }

        public /* synthetic */ Entry(long j, int i, int i2, int i3, T obj, boolean z, boolean z2, BoxF boxF, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, i2, i3, obj, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? false : z2, (i4 & 128) != 0 ? new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null) : boxF);
        }

        public final BoxF getDirtyWorldRect() {
            return this.dirtyWorldRect;
        }
    }

    public final int getCurrentMaxBitmapTiles() {
        return this.currentMaxBitmapTiles;
    }

    public final int getRemainingBitmapCapacity() {
        return RangesKt.coerceAtLeast(this.currentMaxBitmapTiles - this.bitmapEntries.size(), 0);
    }

    public final int bitmapCount() {
        return this.bitmapEntries.size();
    }

    public final int emptyCount() {
        return this.emptyKeys.size();
    }

    public final void ensureBitmapCapacity(int visibleEstimate) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.baseMaxBitmapTiles, 4);
        int iMax = Math.max(iCoerceAtLeast, Math.min(Math.max(iCoerceAtLeast, this.hardMaxBitmapTiles), visibleEstimate + 8));
        if (iMax != this.currentMaxBitmapTiles) {
            this.currentMaxBitmapTiles = iMax;
            trimBitmapEntries();
        }
    }

    public final Entry<T> getFresh(long key) {
        Entry<T> entry = (Entry) this.bitmapEntries.get((Object) Long.valueOf(key));
        if (entry == null) {
            return null;
        }
        if (entry.getDirty() || entry.getPayload() == null) {
            return null;
        }
        return entry;
    }

    public final Entry<T> getAnyIncludingStale(long key) {
        Entry<T> entry = (Entry) this.bitmapEntries.get((Object) Long.valueOf(key));
        if (entry == null || entry.getPayload() == null) {
            return null;
        }
        return entry;
    }

    public final boolean isKnownEmpty(long key) {
        if (!Intrinsics.areEqual(this.emptyKeys.get((Object) Long.valueOf(key)), (Object) true)) {
            return false;
        }
        // 哨兵过期：允许重新查询并重烘焙，防止瞬态误判导致永久空白
        Long ts = this.emptyTimes.get((Object) Long.valueOf(key));
        if (ts == null || SystemClock.elapsedRealtime() - ts.longValue() > EMPTY_SENTINEL_EXPIRE_MS) {
            this.emptyKeys.remove((Object) Long.valueOf(key));
            this.emptyTimes.remove((Object) Long.valueOf(key));
            return false;
        }
        return true;
    }

    public final boolean areVisibleIntersectingTilesFresh(int bucket, BoxF worldRect, BoxF viewportWorld) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(worldRect, "worldRect");
        Intrinsics.checkNotNullParameter(viewportWorld, "viewportWorld");
        if (!worldRect.isEmpty() && !viewportWorld.isEmpty()) {
            float fMax = Math.max(worldRect.left, viewportWorld.left);
            float fMax2 = Math.max(worldRect.top, viewportWorld.top);
            float fMin = Math.min(worldRect.right, viewportWorld.right);
            float fMin2 = Math.min(worldRect.bottom, viewportWorld.bottom);
            if (fMax < fMin && fMax2 < fMin2) {
                this.tmpInterBox.set(fMax, fMax2, fMin, fMin2);
                BlueprintTilePolicy.INSTANCE.computeTileRange(this.tmpInterBox, bucket, this.tmpRange);
                if (!this.tmpRange.isEmpty() && (i = this.tmpRange.minTy) <= (i2 = this.tmpRange.maxTy)) {
                    while (true) {
                        int i3 = this.tmpRange.minTx;
                        int i4 = this.tmpRange.maxTx;
                        if (i3 <= i4) {
                            while (true) {
                                long jPackTileKey = BlueprintTilePolicy.INSTANCE.packTileKey(bucket, i3, i);
                                if (getFresh(jPackTileKey) == null && !isKnownEmpty(jPackTileKey)) {
                                    return false;
                                }
                                if (i3 == i4) {
                                    break;
                                }
                                i3++;
                            }
                        }
                        if (i == i2) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return true;
    }

    public final void putBitmap(int bucket, int tx, int ty, T payload) {
        Function1<T, Unit> function1;
        long jPackTileKey = BlueprintTilePolicy.INSTANCE.packTileKey(bucket, tx, ty);
        this.emptyKeys.remove((Object) Long.valueOf(jPackTileKey));
        Entry entry = (Entry) this.bitmapEntries.get((Object) Long.valueOf(jPackTileKey));
        if (entry != null) {
            Object payload2 = entry.getPayload();
            entry.setPayload(payload);
            entry.setDirty(false);
            entry.setFullDirty(false);
            entry.getDirtyWorldRect().setEmpty();
            if (payload2 == null || payload2 == payload || (function1 = this.onEvict) == null) {
                return;
            }
            function1.invoke((T) payload2);
            return;
        }
        this.bitmapEntries.put(Long.valueOf(jPackTileKey), new Entry(jPackTileKey, bucket, tx, ty, payload, false, false, null, 128, null));
    }

    public final boolean getPartialDirtyWorldRect(long key, BoxF out) {
        Intrinsics.checkNotNullParameter(out, "out");
        Entry entry = (Entry) this.bitmapEntries.get((Object) Long.valueOf(key));
        if (entry == null || !entry.getDirty() || entry.getFullDirty() || entry.getPayload() == null || entry.getDirtyWorldRect().isEmpty()) {
            return false;
        }
        out.set(entry.getDirtyWorldRect());
        return true;
    }

    final void markEntryDirtyWithWorldRect(Entry<T> entry, BoxF worldRect) {
        entry.setDirty(true);
        if (entry.getFullDirty()) {
            return;
        }
        BlueprintTilePolicy.INSTANCE.fillTileWorldRect(entry.getBucket(), entry.getTx(), entry.getTy(), this.tmpTileWorldBox);
        float fMax = Math.max(worldRect.left, this.tmpTileWorldBox.left);
        float fMax2 = Math.max(worldRect.top, this.tmpTileWorldBox.top);
        float fMin = Math.min(worldRect.right, this.tmpTileWorldBox.right);
        float fMin2 = Math.min(worldRect.bottom, this.tmpTileWorldBox.bottom);
        if (fMax >= fMin || fMax2 >= fMin2) {
            return;
        }
        float width = this.tmpTileWorldBox.getWidth() * this.tmpTileWorldBox.getHeight();
        float f = (fMin - fMax) * (fMin2 - fMax2);
        if (width > 0.0f && f >= width * 0.65f) {
            entry.setFullDirty(true);
            entry.getDirtyWorldRect().setEmpty();
            return;
        }
        entry.getDirtyWorldRect().union(fMax, fMax2, fMin, fMin2);
        float width2 = entry.getDirtyWorldRect().getWidth() * entry.getDirtyWorldRect().getHeight();
        if (width <= 0.0f || width2 < width * 0.65f) {
            return;
        }
        entry.setFullDirty(true);
        entry.getDirtyWorldRect().setEmpty();
    }

    public final void putEmpty(int bucket, int tx, int ty) {
        long jPackTileKey = BlueprintTilePolicy.INSTANCE.packTileKey(bucket, tx, ty);
        Entry<T> entry = (Entry) this.bitmapEntries.remove((Object) Long.valueOf(jPackTileKey));
        if (entry != null) {
            notifyEvict(entry);
        }
        this.emptyKeys.put(Long.valueOf(jPackTileKey), true);
        this.emptyTimes.put(Long.valueOf(jPackTileKey), SystemClock.elapsedRealtime());
    }

    public final void invalidateWorldRect(BoxF worldRect) {
        Intrinsics.checkNotNullParameter(worldRect, "worldRect");
        if (worldRect.isEmpty()) {
            return;
        }
        if (this.bitmapEntries.isEmpty() && this.emptyKeys.isEmpty()) {
            return;
        }
        // 双桶都要失效：反编译版只失效 bucket0，导致远桶（bucket1）贴出过期内容——
        // 卡片移动/编辑后在远视角消失或残影，近视角正常，症状与缩放区间强相关
        int bucket = 0;
        while (bucket <= 1) {
            BlueprintTilePolicy.INSTANCE.computeTileRange(worldRect, bucket, this.tmpRange);
            if (!this.tmpRange.isEmpty()) {
                long cols = ((long) this.tmpRange.maxTx) - ((long) this.tmpRange.minTx) + 1;
                long rows = ((long) this.tmpRange.maxTy) - ((long) this.tmpRange.minTy) + 1;
                if (cols * rows <= 256) {
                    int ty = this.tmpRange.minTy;
                    while (ty <= this.tmpRange.maxTy) {
                        int tx = this.tmpRange.minTx;
                        while (tx <= this.tmpRange.maxTx) {
                            long key = BlueprintTilePolicy.INSTANCE.packTileKey(bucket, tx, ty);
                            this.emptyKeys.remove((Object) Long.valueOf(key));
                            Entry<T> entry = (Entry) this.bitmapEntries.get((Object) Long.valueOf(key));
                            if (entry != null) {
                                markEntryDirtyWithWorldRect(entry, worldRect);
                            }
                            tx++;
                        }
                        ty++;
                    }
                } else {
                    // 范围过大：线性扫描该桶的位图与空哨兵逐个失效
                    int minTx = this.tmpRange.minTx;
                    int maxTx = this.tmpRange.maxTx;
                    int minTy = this.tmpRange.minTy;
                    int maxTy = this.tmpRange.maxTy;
                    for (Entry<T> entry2 : this.bitmapEntries.values()) {
                        Intrinsics.checkNotNullExpressionValue(entry2, "next(...)");
                        Entry<T> entry3 = entry2;
                        if (entry3.getBucket() == bucket) {
                            int tx2 = entry3.getTx();
                            if (minTx <= tx2 && tx2 <= maxTx) {
                                int ty2 = entry3.getTy();
                                if (minTy <= ty2 && ty2 <= maxTy) {
                                    markEntryDirtyWithWorldRect(entry3, worldRect);
                                }
                            }
                        }
                    }
                    this.keysToRemove.clear();
                    for (Long l : this.emptyKeys.keySet()) {
                        Intrinsics.checkNotNullExpressionValue(l, "next(...)");
                        long key2 = l.longValue();
                        if (BlueprintTilePolicy.INSTANCE.unpackBucket(key2) == bucket) {
                            int tx3 = BlueprintTilePolicy.INSTANCE.unpackTx(key2);
                            if (minTx <= tx3 && tx3 <= maxTx) {
                                int ty3 = BlueprintTilePolicy.INSTANCE.unpackTy(key2);
                                if (minTy <= ty3 && ty3 <= maxTy) {
                                    this.keysToRemove.add(Long.valueOf(key2));
                                }
                            }
                        }
                    }
                    int size = this.keysToRemove.size();
                    for (int i = 0; i < size; i++) {
                        this.emptyKeys.remove((Object) this.keysToRemove.get(i));
                    }
                    this.keysToRemove.clear();
                }
            }
            bucket++;
        }
    }

    public final void invalidateAll(boolean dropBitmaps) {
        this.emptyKeys.clear();
        this.emptyTimes.clear();
        if (dropBitmaps) {
            clearEntriesOnly();
            this.currentMaxBitmapTiles = RangesKt.coerceAtLeast(this.baseMaxBitmapTiles, 4);
            return;
        }
        for (Entry<T> entry : this.bitmapEntries.values()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            Entry<T> entry2 = entry;
            entry2.setDirty(true);
            entry2.setFullDirty(true);
            entry2.getDirtyWorldRect().setEmpty();
        }
    }

    public final void clear() {
        this.emptyKeys.clear();
        this.emptyTimes.clear();
        clearEntriesOnly();
        this.currentMaxBitmapTiles = RangesKt.coerceAtLeast(this.baseMaxBitmapTiles, 4);
    }

    final void trimBitmapEntries() {
        if (this.bitmapEntries.size() <= this.currentMaxBitmapTiles) {
            return;
        }
        Iterator<Map.Entry<Long, Entry<T>>> it = this.bitmapEntries.entrySet().iterator();
        while (this.bitmapEntries.size() > this.currentMaxBitmapTiles && it.hasNext()) {
            Map.Entry<Long, Entry<T>> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            notifyEvict(next.getValue());
            it.remove();
        }
    }

    final void clearEntriesOnly() {
        for (Entry<T> entry : this.bitmapEntries.values()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            notifyEvict(entry);
        }
        this.bitmapEntries.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyEvict(Entry<T> entry) {
        Function1<T, Unit> function1;
        T payload = entry.getPayload();
        entry.setPayload(null);
        if (payload == null || (function1 = this.onEvict) == null) {
            return;
        }
        function1.invoke(payload);
    }
}
