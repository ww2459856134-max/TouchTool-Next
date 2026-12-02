package top.bogey.touch_tool.ui.blueprint.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: EdgeGraphCache.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\bH\u0002J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\bH\u0002J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\bH\u0002J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\fJ\u0016\u0010$\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\fJ\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010&2\u0006\u0010\u001f\u001a\u00020\fJ\u0016\u0010'\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u0003J4\u0010)\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u00032\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0+2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003J&\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u0002002\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tJ,\u00102\u001a\u00020\u00172\f\u00103\u001a\b\u0012\u0004\u0012\u00020\f0+2\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tJ\b\u00104\u001a\u00020\u0015H\u0002J>\u00105\u001a\u0002062\u0006\u0010 \u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u00032\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010+2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003R \u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b`\rX\u0082\u0004¢\u0006\u0002\n\u0000RJ\u0010\u000e\u001a>\u0012\u0004\u0012\u00020\f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t0\u000bj\u001e\u0012\u0004\u0012\u00020\f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/EdgeGraphCache;", "", "cellSize", "", "<init>", "(F)V", "edges", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/engine/EdgeRecord;", "Lkotlin/collections/ArrayList;", "edgeById", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "cardToEdges", "spatialGrid", "Ltop/bogey/touch_tool/ui/blueprint/engine/EdgeSpatialGrid;", "dirtyEdges", "router", "Ltop/bogey/touch_tool/ui/blueprint/engine/LinkRouter;", "currentCollectStamp", "", "clear", "", "rebuildAll", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "addOutgoingEdgesForCard", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "attachAdjacency", "actionId", "edge", "enqueueDirty", "removeEdgeRecord", "markCardEdgesDirty", "syncCardTopology", "getEdgesForCard", "", "flushDirtyGeometries", "gridSize", "updateDraggingEdges", "draggingIds", "", "dragOffsetX", "dragOffsetY", "queryVisibleEdges", "rect", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "out", "collectEdgesForCards", "cardIds", "nextCollectStamp", "ensureGeometry", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class EdgeGraphCache {
    final HashMap<String, ArrayList<EdgeRecord>> cardToEdges;
    int currentCollectStamp;
    final ArrayList<EdgeRecord> dirtyEdges;
    final HashMap<String, EdgeRecord> edgeById;
    public final ArrayList<EdgeRecord> edges;
    final LinkRouter router;
    final EdgeSpatialGrid spatialGrid;

    public EdgeGraphCache() {
        this(0.0f, 1, null);
    }

    public EdgeGraphCache(float f) {
        this.edges = new ArrayList<>(128);
        this.edgeById = new HashMap<>(128);
        this.cardToEdges = new HashMap<>(64);
        this.spatialGrid = new EdgeSpatialGrid(f);
        this.dirtyEdges = new ArrayList<>(64);
        this.router = new LinkRouter();
    }

    public /* synthetic */ EdgeGraphCache(float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1152.0f : f);
    }

    public final void clear() {
        this.edges.clear();
        this.edgeById.clear();
        this.cardToEdges.clear();
        this.spatialGrid.clear();
        this.dirtyEdges.clear();
        this.currentCollectStamp = 0;
    }

    public final void rebuildAll(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        clear();
        for (CardNode cardNode : scene.nodeMap.values()) {
            Intrinsics.checkNotNullExpressionValue(cardNode, "next(...)");
            addOutgoingEdgesForCard(scene, cardNode);
        }
    }

    final void addOutgoingEdgesForCard(BlueprintScene scene, CardNode card) {
        PinNode pinNode;
        PinNode pinNode2;
        List<Pin> pins = card.action.getPins();
        int size = pins.size();
        int i = 0;
        while (i < size) {
            Pin pin = pins.get(i);
            if (pin != null && pin.isOut() && (pinNode = card.pinNodeMap.get(pin.getId())) != null) {
                Map<String, String> links = pin.getLinks();
                if (!links.isEmpty()) {
                    Intrinsics.checkNotNull(links);
                    for (Map.Entry<String, String> entry : links.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        CardNode cardNode = scene.nodeMap.get(value);
                        if (cardNode != null && (pinNode2 = cardNode.pinNodeMap.get(key)) != null) {
                            String str = card.actionId + ":" + pin.getId() + "->" + value + ":" + key;
                            if (!this.edgeById.containsKey(str)) {
                                String str2 = card.actionId;
                                String id = pin.getId();
                                List<Pin> list = pins;
                                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                                Intrinsics.checkNotNull(value);
                                Intrinsics.checkNotNull(key);
                                int i2 = size;
                                Pin pin2 = pin;
                                EdgeRecord edgeRecord = new EdgeRecord(str, str2, id, value, key, pin.isVertical(), pinNode2.pin.isSameClass(pin));
                                edgeRecord.startColorKey = pinNode.pinColorKey;
                                edgeRecord.endColorKey = pinNode2.pinColorKey;
                                edgeRecord.dirty = true;
                                edgeRecord.listIndex = this.edges.size();
                                this.edges.add(edgeRecord);
                                this.edgeById.put(str, edgeRecord);
                                attachAdjacency(card.actionId, edgeRecord);
                                if (!Intrinsics.areEqual(value, card.actionId)) {
                                    attachAdjacency(value, edgeRecord);
                                }
                                enqueueDirty(edgeRecord);
                                pins = list;
                                pin = pin2;
                                size = i2;
                            }
                        }
                    }
                }
            }
            i++;
            pins = pins;
            size = size;
        }
    }

    final void attachAdjacency(String actionId, EdgeRecord edge) {
        ArrayList<EdgeRecord> arrayList = this.cardToEdges.get(actionId);
        if (arrayList == null) {
            arrayList = new ArrayList<>(4);
            this.cardToEdges.put(actionId, arrayList);
        }
        arrayList.add(edge);
    }

    final void enqueueDirty(EdgeRecord edge) {
        if (edge.inDirtyQueue) {
            return;
        }
        edge.inDirtyQueue = true;
        this.dirtyEdges.add(edge);
    }

    final void removeEdgeRecord(EdgeRecord edge) {
        this.edgeById.remove(edge.id);
        this.spatialGrid.remove(edge);
        int i = edge.listIndex;
        int size = this.edges.size() - 1;
        if (i >= 0 && i <= size && this.edges.get(i) == edge) {
            if (i != size) {
                EdgeRecord edgeRecord = this.edges.get(size);
                Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
                EdgeRecord edgeRecord2 = edgeRecord;
                this.edges.set(i, edgeRecord2);
                edgeRecord2.listIndex = i;
            }
            Intrinsics.checkNotNull(this.edges.remove(size));
        } else {
            int iIndexOf = this.edges.indexOf(edge);
            if (iIndexOf >= 0) {
                this.edges.remove(iIndexOf);
                int size2 = this.edges.size();
                while (iIndexOf < size2) {
                    this.edges.get(iIndexOf).listIndex = iIndexOf;
                    iIndexOf++;
                }
            }
        }
        edge.listIndex = -1;
        edge.dirty = false;
        edge.inDirtyQueue = false;
    }

    public final void markCardEdgesDirty(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        ArrayList<EdgeRecord> arrayList = this.cardToEdges.get(actionId);
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            EdgeRecord edgeRecord = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
            EdgeRecord edgeRecord2 = edgeRecord;
            edgeRecord2.dirty = true;
            enqueueDirty(edgeRecord2);
        }
    }

    public final void syncCardTopology(BlueprintScene scene, String actionId) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        ArrayList<EdgeRecord> arrayListRemove = this.cardToEdges.remove(actionId);
        HashSet hashSet = new HashSet(4);
        hashSet.add(actionId);
        if (arrayListRemove != null) {
            int size = arrayListRemove.size();
            for (int i = 0; i < size; i++) {
                EdgeRecord edgeRecord = arrayListRemove.get(i);
                Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
                EdgeRecord edgeRecord2 = edgeRecord;
                removeEdgeRecord(edgeRecord2);
                String str = Intrinsics.areEqual(edgeRecord2.fromActionId, actionId) ? edgeRecord2.toActionId : edgeRecord2.fromActionId;
                ArrayList<EdgeRecord> arrayList = this.cardToEdges.get(str);
                if (arrayList != null) {
                    arrayList.remove(edgeRecord2);
                }
                hashSet.add(str);
            }
        }
        CardNode cardNode = scene.nodeMap.get(actionId);
        if (cardNode != null) {
            List<Pin> pins = cardNode.action.getPins();
            int size2 = pins.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Pin pin = pins.get(i2);
                if (pin != null && !pin.isOut() && !pin.getLinks().isEmpty()) {
                    Map<String, String> links = pin.getLinks();
                    Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
                    Iterator<Map.Entry<String, String>> it = links.entrySet().iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().getValue());
                    }
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            CardNode cardNode2 = scene.nodeMap.get((String) next);
            if (cardNode2 != null) {
                addOutgoingEdgesForCard(scene, cardNode2);
            }
        }
    }

    public final List<EdgeRecord> getEdgesForCard(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        return this.cardToEdges.get(actionId);
    }

    public final void flushDirtyGeometries(BlueprintScene scene, float gridSize) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.dirtyEdges.isEmpty()) {
            return;
        }
        int size = this.dirtyEdges.size();
        for (int i = 0; i < size; i++) {
            EdgeRecord edgeRecord = this.dirtyEdges.get(i);
            Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
            EdgeRecord edgeRecord2 = edgeRecord;
            if (edgeRecord2.listIndex < 0 || this.edgeById.get(edgeRecord2.id) != edgeRecord2) {
                edgeRecord2.inDirtyQueue = false;
            } else if (edgeRecord2.dirty) {
                ensureGeometry(edgeRecord2, scene, gridSize, null, 0.0f, 0.0f);
            } else {
                edgeRecord2.inDirtyQueue = false;
            }
        }
        this.dirtyEdges.clear();
    }

    public final void updateDraggingEdges(BlueprintScene scene, float gridSize, Set<String> draggingIds, float dragOffsetX, float dragOffsetY) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(draggingIds, "draggingIds");
        if (draggingIds.isEmpty()) {
            return;
        }
        int iNextCollectStamp = nextCollectStamp();
        Iterator<String> it = draggingIds.iterator();
        while (it.hasNext()) {
            ArrayList<EdgeRecord> arrayList = this.cardToEdges.get(it.next());
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    EdgeRecord edgeRecord = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
                    EdgeRecord edgeRecord2 = edgeRecord;
                    if (edgeRecord2.collectStamp != iNextCollectStamp) {
                        edgeRecord2.collectStamp = iNextCollectStamp;
                        ensureGeometry(edgeRecord2, scene, gridSize, draggingIds, dragOffsetX, dragOffsetY);
                    }
                }
            }
        }
    }

    public final void queryVisibleEdges(BoxF rect, ArrayList<EdgeRecord> out) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(out, "out");
        out.clear();
        if (rect.isEmpty() || this.edges.isEmpty()) {
            return;
        }
        if (this.edges.size() <= 48 || this.spatialGrid.estimateCellCount(rect) > 256) {
            int size = this.edges.size();
            for (int i = 0; i < size; i++) {
                EdgeRecord edgeRecord = this.edges.get(i);
                Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
                EdgeRecord edgeRecord2 = edgeRecord;
                if (edgeRecord2.pointCount >= 2 && rect.intersects(edgeRecord2.worldBounds)) {
                    out.add(edgeRecord2);
                }
            }
            return;
        }
        this.spatialGrid.queryRect(rect, out);
    }

    public final void collectEdgesForCards(Set<String> cardIds, ArrayList<EdgeRecord> out) {
        Intrinsics.checkNotNullParameter(cardIds, "cardIds");
        Intrinsics.checkNotNullParameter(out, "out");
        out.clear();
        if (cardIds.isEmpty()) {
            return;
        }
        int iNextCollectStamp = nextCollectStamp();
        Iterator<String> it = cardIds.iterator();
        while (it.hasNext()) {
            ArrayList<EdgeRecord> arrayList = this.cardToEdges.get(it.next());
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    EdgeRecord edgeRecord = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
                    EdgeRecord edgeRecord2 = edgeRecord;
                    if (edgeRecord2.collectStamp != iNextCollectStamp) {
                        edgeRecord2.collectStamp = iNextCollectStamp;
                        out.add(edgeRecord2);
                    }
                }
            }
        }
    }

    final int nextCollectStamp() {
        int i = this.currentCollectStamp + 1;
        this.currentCollectStamp = i;
        if (i == Integer.MAX_VALUE) {
            this.currentCollectStamp = 1;
            int size = this.edges.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.edges.get(i2).collectStamp = 0;
            }
        }
        return this.currentCollectStamp;
    }

    public final boolean ensureGeometry(EdgeRecord edge, BlueprintScene scene, float gridSize, Set<String> draggingIds, float dragOffsetX, float dragOffsetY) {
        HashMap<String, PinNode> map;
        HashMap<String, PinNode> map2;
        Intrinsics.checkNotNullParameter(edge, "edge");
        Intrinsics.checkNotNullParameter(scene, "scene");
        CardNode cardNode = scene.nodeMap.get(edge.fromActionId);
        CardNode cardNode2 = scene.nodeMap.get(edge.toActionId);
        PinNode pinNode = null;
        PinNode pinNode2 = (cardNode == null || (map2 = cardNode.pinNodeMap) == null) ? null : map2.get(edge.fromPinId);
        if (cardNode2 != null && (map = cardNode2.pinNodeMap) != null) {
            pinNode = map.get(edge.toPinId);
        }
        if (cardNode == null || cardNode2 == null || pinNode2 == null || pinNode == null) {
            edge.pointCount = 0;
            edge.worldBounds.setEmpty();
            edge.dirty = false;
            edge.inDirtyQueue = false;
            this.spatialGrid.remove(edge);
            return false;
        }
        boolean z = draggingIds != null && draggingIds.contains(edge.fromActionId);
        boolean z2 = draggingIds != null && draggingIds.contains(edge.toActionId);
        if (!edge.dirty && !z && !z2) {
            return edge.pointCount > 0;
        }
        float f = cardNode.worldRect.left + pinNode2.slotLocalX + (z ? dragOffsetX : 0.0f);
        float f2 = cardNode.worldRect.top + pinNode2.slotLocalY + (z ? dragOffsetY : 0.0f);
        float f3 = cardNode2.worldRect.left + pinNode.slotLocalX + (z2 ? dragOffsetX : 0.0f);
        float f4 = cardNode2.worldRect.top + pinNode.slotLocalY + (z2 ? dragOffsetY : 0.0f);
        edge.startWorldX = f;
        edge.startWorldY = f2;
        edge.endWorldX = f3;
        edge.endWorldY = f4;
        edge.startColorKey = pinNode2.pinColorKey;
        edge.endColorKey = pinNode.pinColorKey;
        edge.pointCount = this.router.route(gridSize, f, f2, f3, f4, edge.isVertical, edge.coords);
        edge.geomVersion++;
        this.router.computeBounds(edge.coords, edge.pointCount, 6 * gridSize, edge.worldBounds);
        this.spatialGrid.update(edge);
        edge.dirty = z || z2;
        if (edge.dirty) {
            enqueueDirty(edge);
        } else {
            edge.inDirtyQueue = false;
        }
        return edge.pointCount > 0;
    }
}
