package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: CardRenderCache.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u000b\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0003J0\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00032\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u001dJ\u001e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0003J8\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0003JB\u0010$\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u001dH\u0003J8\u0010%\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00032\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u001dJJ\u0010&\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u001dH\u0003J\u000e\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020\u0010J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\t¨\u0006."}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/CardRenderCache;", "", "baseMaxEntries", "", "<init>", "(I)V", "value", "currentMaxEntries", "getCurrentMaxEntries", "()I", "entries", "top/bogey/touch_tool/ui/blueprint/canvas/CardRenderCache$entries$1", "Ltop/bogey/touch_tool/ui/blueprint/canvas/CardRenderCache$entries$1;", "remainingCapacity", "getRemainingCapacity", "ensureCapacityForVisibleCount", "", "visibleCount", "trimToMaxEntries", "isSupported", "", "canvas", "Landroid/graphics/Canvas;", "hasValidCache", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "themeVersion", "prewarmCard", "directDrawLocal", "Lkotlin/Function2;", "drawCachedOnly", "drawEntryIfValid", "entry", "Ltop/bogey/touch_tool/ui/blueprint/canvas/CardRenderCache$CacheEntry;", "w", "h", "recordIntoRenderNode", "drawCard", "drawWithRenderNode", "invalidateCard", "actionId", "", "clear", "discardEntry", "Companion", "CacheEntry", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CardRenderCache {
    public static final int HARD_MAX_ENTRIES = 1200;
    final int baseMaxEntries;
    int currentMaxEntries;
    final CardRenderCache$entries$1 entries;

    public CardRenderCache() {
        this(0, 1, null);
    }

    public CardRenderCache(int i) {
        this.baseMaxEntries = i;
        this.currentMaxEntries = i;
        this.entries = new CardRenderCache$entries$1(this);
    }

    public /* synthetic */ CardRenderCache(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 512 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CardRenderCache.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011¨\u0006\u001c"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/CardRenderCache$CacheEntry;", "", "node", "renderVersion", "", "selected", "", "themeVersion", "widthPx", "heightPx", "<init>", "(Ljava/lang/Object;IZIII)V", "getNode", "()Ljava/lang/Object;", "getRenderVersion", "()I", "setRenderVersion", "(I)V", "getSelected", "()Z", "setSelected", "(Z)V", "getThemeVersion", "setThemeVersion", "getWidthPx", "setWidthPx", "getHeightPx", "setHeightPx", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    static final class CacheEntry {
        int heightPx;
        final Object node;
        int renderVersion;
        boolean selected;
        int themeVersion;
        int widthPx;

        public CacheEntry(Object node, int i, boolean z, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(node, "node");
            this.node = node;
            this.renderVersion = i;
            this.selected = z;
            this.themeVersion = i2;
            this.widthPx = i3;
            this.heightPx = i4;
        }

        public /* synthetic */ CacheEntry(Object obj, int i, boolean z, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i5 & 2) != 0 ? -1 : i, (i5 & 4) != 0 ? false : z, (i5 & 8) == 0 ? i2 : -1, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) == 0 ? i4 : 0);
        }

        public final Object getNode() {
            return this.node;
        }

        public final int getRenderVersion() {
            return this.renderVersion;
        }

        public final void setRenderVersion(int i) {
            this.renderVersion = i;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final void setSelected(boolean z) {
            this.selected = z;
        }

        public final int getThemeVersion() {
            return this.themeVersion;
        }

        public final void setThemeVersion(int i) {
            this.themeVersion = i;
        }

        public final int getWidthPx() {
            return this.widthPx;
        }

        public final void setWidthPx(int i) {
            this.widthPx = i;
        }

        public final int getHeightPx() {
            return this.heightPx;
        }

        public final void setHeightPx(int i) {
            this.heightPx = i;
        }
    }

    public final int getCurrentMaxEntries() {
        return this.currentMaxEntries;
    }

    public final int getRemainingCapacity() {
        return RangesKt.coerceAtLeast(this.currentMaxEntries - this.entries.size(), 0);
    }

    public final void ensureCapacityForVisibleCount(int visibleCount) {
        int iMax = Math.max(this.baseMaxEntries, Math.min(HARD_MAX_ENTRIES, visibleCount + 64));
        if (iMax != this.currentMaxEntries) {
            this.currentMaxEntries = iMax;
            trimToMaxEntries();
        }
    }

    final void trimToMaxEntries() {
        if (this.entries.size() <= this.currentMaxEntries) {
            return;
        }
        Iterator<Map.Entry<String, CacheEntry>> it = this.entries.entrySet().iterator();
        while (this.entries.size() > this.currentMaxEntries && it.hasNext()) {
            Map.Entry<String, CacheEntry> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            discardEntry(next.getValue());
            it.remove();
        }
    }

    public final boolean isSupported(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        return Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated();
    }

    public final boolean hasValidCache(CardNode card, int themeVersion) {
        CacheEntry cacheEntry;
        Intrinsics.checkNotNullParameter(card, "card");
        if (Build.VERSION.SDK_INT < 29 || card.isMemo || (cacheEntry = (CacheEntry) this.entries.get((Object) card.actionId)) == null) {
            return false;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(card.worldRect.getWidth()), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) Math.ceil(card.worldRect.getHeight()), 1);
        Object node = cacheEntry.getNode();
        RenderNode renderNode = node instanceof RenderNode ? (RenderNode) node : null;
        return renderNode != null && cacheEntry.getRenderVersion() == card.renderVersion && cacheEntry.getSelected() == card.selected && cacheEntry.getThemeVersion() == themeVersion && cacheEntry.getWidthPx() == iCoerceAtLeast && cacheEntry.getHeightPx() == iCoerceAtLeast2 && renderNode.hasDisplayList();
    }

    public final boolean prewarmCard(CardNode card, int themeVersion, Function2<Canvas, CardNode, Unit> directDrawLocal) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(directDrawLocal, "directDrawLocal");
        if (Build.VERSION.SDK_INT >= 29 && !card.isMemo) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(card.worldRect.getWidth()), 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) Math.ceil(card.worldRect.getHeight()), 1);
            if (iCoerceAtLeast <= 2048 && iCoerceAtLeast2 <= 2048) {
                return recordIntoRenderNode(card, iCoerceAtLeast, iCoerceAtLeast2, themeVersion, directDrawLocal);
            }
        }
        return false;
    }

    public final boolean drawCachedOnly(Canvas canvas, CardNode card, int themeVersion) {
        CacheEntry cacheEntry;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(card, "card");
        if (!isSupported(canvas) || card.isMemo || (cacheEntry = (CacheEntry) this.entries.get((Object) card.actionId)) == null) {
            return false;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(card.worldRect.getWidth()), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) Math.ceil(card.worldRect.getHeight()), 1);
        if (iCoerceAtLeast <= 2048 && iCoerceAtLeast2 <= 2048) {
            return drawEntryIfValid(canvas, card, cacheEntry, iCoerceAtLeast, iCoerceAtLeast2, themeVersion);
        }
        return false;
    }

    final boolean drawEntryIfValid(Canvas canvas, CardNode card, CacheEntry entry, int w, int h, int themeVersion) {
        Object node = entry.getNode();
        RenderNode renderNode = node instanceof RenderNode ? (RenderNode) node : null;
        if (renderNode == null || entry.getRenderVersion() != card.renderVersion || entry.getSelected() != card.selected || entry.getThemeVersion() != themeVersion || entry.getWidthPx() != w || entry.getHeightPx() != h || !renderNode.hasDisplayList()) {
            return false;
        }
        canvas.save();
        canvas.translate(card.worldRect.left, card.worldRect.top);
        canvas.drawRenderNode(renderNode);
        canvas.restore();
        return true;
    }

    final boolean recordIntoRenderNode(CardNode card, int w, int h, int themeVersion, Function2<Canvas, CardNode, Unit> directDrawLocal) {
        RenderNode renderNode;
        CacheEntry cacheEntry = (CacheEntry) this.entries.get((Object) card.actionId);
        if (cacheEntry == null) {
            RenderNode renderNode2 = new RenderNode("card_" + card.actionId);
            CacheEntry cacheEntry2 = new CacheEntry(renderNode2, 0, false, 0, 0, 0, 62, null);
            this.entries.put(card.actionId, cacheEntry2);
            renderNode = renderNode2;
            cacheEntry = cacheEntry2;
        } else {
            Object node = cacheEntry.getNode();
            Intrinsics.checkNotNull(node, "null cannot be cast to non-null type android.graphics.RenderNode");
            renderNode = (RenderNode) node;
        }
        if (cacheEntry.getRenderVersion() == card.renderVersion && cacheEntry.getSelected() == card.selected && cacheEntry.getThemeVersion() == themeVersion && cacheEntry.getWidthPx() == w && cacheEntry.getHeightPx() == h && renderNode.hasDisplayList()) {
            return false;
        }
        renderNode.setPosition(0, 0, w, h);
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording(w, h);
        Intrinsics.checkNotNullExpressionValue(recordingCanvasBeginRecording, "beginRecording(...)");
        try {
            directDrawLocal.invoke(recordingCanvasBeginRecording, card);
            renderNode.endRecording();
            cacheEntry.setRenderVersion(card.renderVersion);
            cacheEntry.setSelected(card.selected);
            cacheEntry.setThemeVersion(themeVersion);
            cacheEntry.setWidthPx(w);
            cacheEntry.setHeightPx(h);
            return true;
        } catch (Throwable th) {
            renderNode.endRecording();
            throw th;
        }
    }

    public final void drawCard(Canvas canvas, CardNode card, int themeVersion, Function2<Canvas, CardNode, Unit> directDrawLocal) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(directDrawLocal, "directDrawLocal");
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(card.worldRect.getWidth()), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) Math.ceil(card.worldRect.getHeight()), 1);
        if (!isSupported(canvas) || card.isMemo || iCoerceAtLeast > 2048 || iCoerceAtLeast2 > 2048) {
            canvas.save();
            canvas.translate(card.worldRect.left, card.worldRect.top);
            directDrawLocal.invoke(canvas, card);
            canvas.restore();
            return;
        }
        drawWithRenderNode(canvas, card, iCoerceAtLeast, iCoerceAtLeast2, themeVersion, directDrawLocal);
    }

    final void drawWithRenderNode(Canvas canvas, CardNode card, int w, int h, int themeVersion, Function2<Canvas, CardNode, Unit> directDrawLocal) {
        recordIntoRenderNode(card, w, h, themeVersion, directDrawLocal);
        CacheEntry cacheEntry = (CacheEntry) this.entries.get((Object) card.actionId);
        if (cacheEntry == null) {
            return;
        }
        Object node = cacheEntry.getNode();
        RenderNode renderNode = node instanceof RenderNode ? (RenderNode) node : null;
        if (renderNode != null && renderNode.hasDisplayList()) {
            canvas.save();
            canvas.translate(card.worldRect.left, card.worldRect.top);
            canvas.drawRenderNode(renderNode);
            canvas.restore();
        }
    }

    public final void invalidateCard(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        CacheEntry cacheEntry = (CacheEntry) this.entries.remove((Object) actionId);
        if (cacheEntry == null) {
            return;
        }
        discardEntry(cacheEntry);
    }

    public final void clear() {
        for (CacheEntry cacheEntry : this.entries.values()) {
            Intrinsics.checkNotNullExpressionValue(cacheEntry, "next(...)");
            discardEntry(cacheEntry);
        }
        this.entries.clear();
        this.currentMaxEntries = this.baseMaxEntries;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void discardEntry(CacheEntry entry) {
        if (Build.VERSION.SDK_INT >= 29) {
            Object node = entry.getNode();
            RenderNode renderNode = node instanceof RenderNode ? (RenderNode) node : null;
            if (renderNode != null) {
                renderNode.discardDisplayList();
            }
        }
    }
}
