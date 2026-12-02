package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: BlueprintTileCache.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 G2\u00020\u0001:\u0001GB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000eJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000eJ\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\"J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0003J \u0010&\u001a\u0004\u0018\u00010\t2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003J \u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003J\u001e\u0010+\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003J\u001e\u0010,\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003J<\u0010-\u001a\u0004\u0018\u00010\t2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u001d2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020$00J&\u00102\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0016JB\u00104\u001a\u0004\u0018\u00010\t2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00162\u0018\u00106\u001a\u0014\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020$07J\u000e\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020\u0016J\u000e\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020\u001dJ\u0006\u0010<\u001a\u00020$J\u0016\u0010=\u001a\u00020$2\u0006\u0010>\u001a\u00020?2\u0006\u0010\u001f\u001a\u00020\u000eJ\u0016\u0010@\u001a\u00020$2\u0006\u0010>\u001a\u00020?2\u0006\u0010\u001f\u001a\u00020\u000eJ$\u0010A\u001a\u00020$2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000e0\"2\u0006\u0010>\u001a\u00020?2\u0006\u0010C\u001a\u00020DJ\u001e\u0010E\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010>\u001a\u00020?2\u0006\u0010F\u001a\u00020\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0012j\b\u0012\u0004\u0012\u00020\u000e`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0012j\b\u0012\u0004\u0012\u00020\u000e`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006H"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTileCache;", "", "baseMaxBitmapTiles", "", "hardMaxBitmapTiles", "<init>", "(II)V", "index", "Ltop/bogey/touch_tool/ui/blueprint/canvas/TileLruIndex;", "Landroid/graphics/Bitmap;", "tileSrcRect", "Landroid/graphics/Rect;", "excludedCardIds", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "settlingCardIds", "settledTmpIds", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "diffTmpIds", "dirtyTmpBox", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "patchTileWorld", "patchClipWorld", "remainingBitmapCapacity", "getRemainingBitmapCapacity", "()I", "hasExcludedCards", "", "isExcluded", "actionId", "isSettling", "getSettlingCardIds", "", "ensureBitmapCapacity", "", "visibleEstimate", "getFreshTile", "bucket", "tx", "ty", "getStaleTile", "isKnownEmpty", "markEmpty", "bakeTile", "isEmptyRegion", "drawContent", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "hasPartialDirtyPatch", "outDirtyWorld", "patchTile", "dirtyWorld", "drawPatch", "Lkotlin/Function2;", "invalidateWorldRect", "worldRect", "invalidateAll", "dropBitmaps", "clear", "invalidateCardBounds", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "invalidateCardAndEdges", "syncExcludedCards", "currentDynamicIds", "gridSize", "", "pruneSettledCards", "viewportWorld", "Companion", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintTileCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    final ArrayList<String> diffTmpIds;
    final BoxF dirtyTmpBox;
    final HashSet<String> excludedCardIds;
    final TileLruIndex<Bitmap> index;
    final BoxF patchClipWorld;
    final BoxF patchTileWorld;
    final ArrayList<String> settledTmpIds;
    final HashSet<String> settlingCardIds;
    public final Rect tileSrcRect;

    public BlueprintTileCache() {
        this(0, 0, 3, null);
    }

    public BlueprintTileCache(int i, int i2) {
        this.index = new TileLruIndex<>(i, i2, 0, null, 12, null);
        this.tileSrcRect = new Rect(0, 0, 512, 512);
        this.excludedCardIds = new HashSet<>(16);
        this.settlingCardIds = new HashSet<>(16);
        this.settledTmpIds = new ArrayList<>(16);
        this.diffTmpIds = new ArrayList<>(16);
        this.dirtyTmpBox = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.patchTileWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.patchClipWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public /* synthetic */ BlueprintTileCache(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? INSTANCE.computeRecommendedBaseTiles() : i, (i3 & 2) != 0 ? 56 : i2);
    }

    /* JADX INFO: compiled from: BlueprintTileCache.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTileCache$Companion;", "", "<init>", "()V", "computeRecommendedBaseTiles", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int computeRecommendedBaseTiles() {
            return Runtime.getRuntime().maxMemory() / 1048576 <= 256 ? 24 : 36;
        }
    }

    public final int getRemainingBitmapCapacity() {
        return this.index.getRemainingBitmapCapacity();
    }

    public final boolean hasExcludedCards() {
        return !this.excludedCardIds.isEmpty();
    }

    public final boolean isExcluded(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        return this.excludedCardIds.contains(actionId);
    }

    public final boolean isSettling(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        return this.settlingCardIds.contains(actionId);
    }

    public final Set<String> getSettlingCardIds() {
        return this.settlingCardIds;
    }

    public final void ensureBitmapCapacity(int visibleEstimate) {
        this.index.ensureBitmapCapacity(visibleEstimate);
    }

    public final Bitmap getFreshTile(int bucket, int tx, int ty) {
        TileLruIndex.Entry<Bitmap> fresh = this.index.getFresh(BlueprintTilePolicy.INSTANCE.packTileKey(bucket, tx, ty));
        Bitmap payload = fresh != null ? fresh.getPayload() : null;
        if (payload == null || payload.isRecycled()) {
            return null;
        }
        return payload;
    }

    public final Bitmap getStaleTile(int bucket, int tx, int ty) {
        TileLruIndex.Entry<Bitmap> anyIncludingStale = this.index.getAnyIncludingStale(BlueprintTilePolicy.INSTANCE.packTileKey(bucket, tx, ty));
        Bitmap payload = anyIncludingStale != null ? anyIncludingStale.getPayload() : null;
        if (payload == null || payload.isRecycled()) {
            return null;
        }
        return payload;
    }

    public final boolean isKnownEmpty(int bucket, int tx, int ty) {
        return this.index.isKnownEmpty(BlueprintTilePolicy.INSTANCE.packTileKey(bucket, tx, ty));
    }

    public final void markEmpty(int bucket, int tx, int ty) {
        this.index.putEmpty(bucket, tx, ty);
    }

    public final Bitmap bakeTile(int bucket, int tx, int ty, boolean isEmptyRegion, Function1<Canvas, Unit> drawContent) {
        Intrinsics.checkNotNullParameter(drawContent, "drawContent");
        if (isEmptyRegion) {
            this.index.putEmpty(bucket, tx, ty);
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNull(bitmapCreateBitmap);
            try {
                bitmapCreateBitmap.setHasMipMap(true);
            } catch (Throwable unused) {
            }
            bitmapCreateBitmap.eraseColor(0);
            drawContent.invoke(new Canvas(bitmapCreateBitmap));
            this.index.putBitmap(bucket, tx, ty, bitmapCreateBitmap);
            return bitmapCreateBitmap;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final boolean hasPartialDirtyPatch(int bucket, int tx, int ty, BoxF outDirtyWorld) {
        Bitmap payload;
        Intrinsics.checkNotNullParameter(outDirtyWorld, "outDirtyWorld");
        long jPackTileKey = BlueprintTilePolicy.INSTANCE.packTileKey(bucket, tx, ty);
        TileLruIndex.Entry<Bitmap> anyIncludingStale = this.index.getAnyIncludingStale(jPackTileKey);
        if (anyIncludingStale == null || (payload = anyIncludingStale.getPayload()) == null || payload.isRecycled()) {
            return false;
        }
        return this.index.getPartialDirtyWorldRect(jPackTileKey, outDirtyWorld);
    }

    public final Bitmap patchTile(int bucket, int tx, int ty, BoxF dirtyWorld, Function2<Canvas, BoxF, Unit> drawPatch) {
        Bitmap payload;
        Intrinsics.checkNotNullParameter(dirtyWorld, "dirtyWorld");
        Intrinsics.checkNotNullParameter(drawPatch, "drawPatch");
        TileLruIndex.Entry<Bitmap> anyIncludingStale = this.index.getAnyIncludingStale(BlueprintTilePolicy.INSTANCE.packTileKey(bucket, tx, ty));
        if (anyIncludingStale == null || (payload = anyIncludingStale.getPayload()) == null || payload.isRecycled()) {
            return null;
        }
        try {
            Bitmap bitmapCopy = payload.copy(Bitmap.Config.ARGB_8888, true);
            if (bitmapCopy == null) {
                return null;
            }
            try {
                bitmapCopy.setHasMipMap(true);
            } catch (Throwable unused) {
            }
            BlueprintTilePolicy.INSTANCE.fillTileWorldRect(bucket, tx, ty, this.patchTileWorld);
            float fBucketScale = BlueprintTilePolicy.INSTANCE.bucketScale(bucket);
            int iMax = Math.max(0, ((int) Math.floor((dirtyWorld.left - this.patchTileWorld.left) * fBucketScale)) - 2);
            int iMax2 = Math.max(0, ((int) Math.floor((dirtyWorld.top - this.patchTileWorld.top) * fBucketScale)) - 2);
            int iMin = Math.min(512, ((int) Math.ceil((dirtyWorld.right - this.patchTileWorld.left) * fBucketScale)) + 2);
            int iMin2 = Math.min(512, ((int) Math.ceil((dirtyWorld.bottom - this.patchTileWorld.top) * fBucketScale)) + 2);
            if (iMax >= iMin || iMax2 >= iMin2) {
                this.index.putBitmap(bucket, tx, ty, bitmapCopy);
                return bitmapCopy;
            }
            this.patchClipWorld.set(this.patchTileWorld.left + (iMax / fBucketScale), this.patchTileWorld.top + (iMax2 / fBucketScale), this.patchTileWorld.left + (iMin / fBucketScale), this.patchTileWorld.top + (iMin2 / fBucketScale));
            Canvas canvas = new Canvas(bitmapCopy);
            canvas.save();
            canvas.clipRect(iMax, iMax2, iMin, iMin2);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.scale(fBucketScale, fBucketScale);
            canvas.translate(-this.patchTileWorld.left, -this.patchTileWorld.top);
            drawPatch.invoke(canvas, this.patchClipWorld);
            canvas.restore();
            this.index.putBitmap(bucket, tx, ty, bitmapCopy);
            return bitmapCopy;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final void invalidateWorldRect(BoxF worldRect) {
        Intrinsics.checkNotNullParameter(worldRect, "worldRect");
        this.index.invalidateWorldRect(worldRect);
    }

    public final void invalidateAll(boolean dropBitmaps) {
        if (dropBitmaps) {
            this.settlingCardIds.clear();
        }
        this.index.invalidateAll(dropBitmaps);
    }

    public final void clear() {
        this.excludedCardIds.clear();
        this.settlingCardIds.clear();
        this.index.clear();
    }

    public final void invalidateCardBounds(BlueprintScene scene, String actionId) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        CardNode cardNode = scene.nodeMap.get(actionId);
        if (cardNode == null || cardNode.isMemo) {
            return;
        }
        float f = scene.gridSize * (cardNode.hasVisibleNetFlags ? 14.0f : 2.0f);
        this.dirtyTmpBox.set(cardNode.worldRect);
        float f2 = -f;
        this.dirtyTmpBox.inset(f2, f2);
        this.index.invalidateWorldRect(this.dirtyTmpBox);
    }

    public final void invalidateCardAndEdges(BlueprintScene scene, String actionId) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        invalidateCardBounds(scene, actionId);
    }

    public final void syncExcludedCards(Set<String> currentDynamicIds, BlueprintScene scene, float gridSize) {
        Intrinsics.checkNotNullParameter(currentDynamicIds, "currentDynamicIds");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.excludedCardIds.isEmpty() && currentDynamicIds.isEmpty()) {
            return;
        }
        this.diffTmpIds.clear();
        Iterator<String> it = this.excludedCardIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            CardNode cardNode = scene.nodeMap.get(str);
            if (!currentDynamicIds.contains(str) || (cardNode != null && cardNode.isMemo)) {
                this.diffTmpIds.add(str);
                if (cardNode != null && !cardNode.isMemo) {
                    this.settlingCardIds.add(str);
                }
            }
        }
        for (String str2 : currentDynamicIds) {
            CardNode cardNode2 = scene.nodeMap.get(str2);
            if (cardNode2 == null || !cardNode2.isMemo) {
                if (!this.excludedCardIds.contains(str2)) {
                    this.diffTmpIds.add(str2);
                    this.settlingCardIds.remove(str2);
                }
            }
        }
        if (this.diffTmpIds.isEmpty()) {
            return;
        }
        int size = this.diffTmpIds.size();
        for (int i = 0; i < size; i++) {
            String str3 = this.diffTmpIds.get(i);
            Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
            CardNode cardNode3 = scene.nodeMap.get(str3);
            if (cardNode3 != null && !cardNode3.isMemo) {
                float f = cardNode3.hasVisibleNetFlags ? 14.0f : 2.0f;
                this.dirtyTmpBox.set(cardNode3.worldRect);
                float f2 = -(f * gridSize);
                this.dirtyTmpBox.inset(f2, f2);
                this.index.invalidateWorldRect(this.dirtyTmpBox);
            }
        }
        this.diffTmpIds.clear();
        this.excludedCardIds.clear();
        for (String str4 : currentDynamicIds) {
            CardNode cardNode4 = scene.nodeMap.get(str4);
            if (cardNode4 == null || !cardNode4.isMemo) {
                this.excludedCardIds.add(str4);
            }
        }
    }

    public final void pruneSettledCards(int bucket, BlueprintScene scene, BoxF viewportWorld) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(viewportWorld, "viewportWorld");
        if (this.settlingCardIds.isEmpty()) {
            return;
        }
        this.settledTmpIds.clear();
        Iterator<String> it = this.settlingCardIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            CardNode cardNode = scene.nodeMap.get(str);
            if (cardNode == null || this.index.areVisibleIntersectingTilesFresh(bucket, cardNode.worldRect, viewportWorld)) {
                this.settledTmpIds.add(str);
            }
        }
        int size = this.settledTmpIds.size();
        for (int i = 0; i < size; i++) {
            this.settlingCardIds.remove(this.settledTmpIds.get(i));
        }
        this.settledTmpIds.clear();
    }
}
