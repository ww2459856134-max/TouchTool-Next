package top.bogey.touch_tool.ui.blueprint.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EdgeGraphCache.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0003H\u0002J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u000bJ&\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fJ\b\u0010!\u001a\u00020\u0010H\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RJ\u0010\u0007\u001a>\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f0\bj\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/EdgeSpatialGrid;", "", "cellSize", "", "<init>", "(F)V", "safeCellSize", "buckets", "Ljava/util/HashMap;", "", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/engine/EdgeRecord;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "largeEdges", "currentStamp", "", "toCell", "v", "packKey", "cx", "cy", "clear", "", "estimateCellCount", "rect", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "insert", "edge", "remove", "update", "queryRect", "out", "nextStamp", "Companion", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class EdgeSpatialGrid {
    public static final long MAX_AXIS_SPAN = 12;
    public static final long MAX_CELLS_PER_EDGE = 24;
    public static final long MAX_QUERY_CELLS = 256;
    int currentStamp;
    final float safeCellSize;
    final HashMap<Long, ArrayList<EdgeRecord>> buckets = new HashMap<>(256);
    final ArrayList<EdgeRecord> largeEdges = new ArrayList<>(32);

    final long packKey(int cx, int cy) {
        return (((long) cy) & 4294967295L) | (((long) cx) << 32);
    }

    public EdgeSpatialGrid(float f) {
        this.safeCellSize = Math.max(16.0f, f);
    }

    final int toCell(float v) {
        return (int) Math.floor(v / this.safeCellSize);
    }

    public final void clear() {
        Iterator<ArrayList<EdgeRecord>> it = this.buckets.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.buckets.clear();
        this.largeEdges.clear();
        this.currentStamp = 0;
    }

    public final long estimateCellCount(BoxF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (rect.isEmpty()) {
            return 0L;
        }
        int cell = toCell(rect.left);
        int iMax = Math.max(cell, toCell(rect.right));
        int cell2 = toCell(rect.top);
        return ((((long) iMax) - ((long) cell)) + 1) * ((((long) Math.max(cell2, toCell(rect.bottom))) - ((long) cell2)) + 1);
    }

    public final void insert(EdgeRecord edge) {
        Intrinsics.checkNotNullParameter(edge, "edge");
        if (edge.worldBounds.isEmpty() || edge.pointCount < 2) {
            return;
        }
        int cell = toCell(edge.worldBounds.left);
        int iMax = Math.max(cell, toCell(edge.worldBounds.right));
        int cell2 = toCell(edge.worldBounds.top);
        int iMax2 = Math.max(cell2, toCell(edge.worldBounds.bottom));
        long j = (((long) iMax) - ((long) cell)) + 1;
        long j2 = (((long) iMax2) - ((long) cell2)) + 1;
        if (j > 12 || j2 > 12 || j * j2 > 24) {
            edge.isLargeEdge = true;
            edge.gridMinCx = Integer.MAX_VALUE;
            edge.gridMaxCx = Integer.MIN_VALUE;
            edge.gridMinCy = Integer.MAX_VALUE;
            edge.gridMaxCy = Integer.MIN_VALUE;
            this.largeEdges.add(edge);
            return;
        }
        edge.isLargeEdge = false;
        if (cell2 <= iMax2) {
            int i = cell2;
            while (true) {
                if (cell <= iMax) {
                    int i2 = cell;
                    while (true) {
                        long jPackKey = packKey(i2, i);
                        ArrayList<EdgeRecord> arrayList = this.buckets.get(Long.valueOf(jPackKey));
                        if (arrayList == null) {
                            arrayList = new ArrayList<>(4);
                            this.buckets.put(Long.valueOf(jPackKey), arrayList);
                        }
                        arrayList.add(edge);
                        if (i2 == iMax) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (i == iMax2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        edge.gridMinCx = cell;
        edge.gridMaxCx = iMax;
        edge.gridMinCy = cell2;
        edge.gridMaxCy = iMax2;
    }

    public final void remove(EdgeRecord edge) {
        Intrinsics.checkNotNullParameter(edge, "edge");
        if (edge.isLargeEdge) {
            this.largeEdges.remove(edge);
            edge.isLargeEdge = false;
            return;
        }
        if (edge.gridMinCx > edge.gridMaxCx || edge.gridMinCy > edge.gridMaxCy) {
            return;
        }
        int i = edge.gridMinCy;
        int i2 = edge.gridMaxCy;
        if (i <= i2) {
            while (true) {
                int i3 = edge.gridMinCx;
                int i4 = edge.gridMaxCx;
                if (i3 <= i4) {
                    while (true) {
                        long jPackKey = packKey(i3, i);
                        ArrayList<EdgeRecord> arrayList = this.buckets.get(Long.valueOf(jPackKey));
                        if (arrayList != null) {
                            arrayList.remove(edge);
                            if (arrayList.isEmpty()) {
                                this.buckets.remove(Long.valueOf(jPackKey));
                            }
                        }
                        if (i3 == i4) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        edge.gridMinCx = Integer.MAX_VALUE;
        edge.gridMaxCx = Integer.MIN_VALUE;
        edge.gridMinCy = Integer.MAX_VALUE;
        edge.gridMaxCy = Integer.MIN_VALUE;
    }

    public final void update(EdgeRecord edge) {
        Intrinsics.checkNotNullParameter(edge, "edge");
        if (edge.worldBounds.isEmpty() || edge.pointCount < 2) {
            remove(edge);
            return;
        }
        int cell = toCell(edge.worldBounds.left);
        int iMax = Math.max(cell, toCell(edge.worldBounds.right));
        int cell2 = toCell(edge.worldBounds.top);
        int iMax2 = Math.max(cell2, toCell(edge.worldBounds.bottom));
        long j = (((long) iMax) - ((long) cell)) + 1;
        long j2 = (((long) iMax2) - ((long) cell2)) + 1;
        boolean z = j > 12 || j2 > 12 || j * j2 > 24;
        if (z && edge.isLargeEdge) {
            return;
        }
        if (!z && !edge.isLargeEdge && cell == edge.gridMinCx && iMax == edge.gridMaxCx && cell2 == edge.gridMinCy && iMax2 == edge.gridMaxCy) {
            return;
        }
        remove(edge);
        insert(edge);
    }

    public final void queryRect(BoxF rect, ArrayList<EdgeRecord> out) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(out, "out");
        out.clear();
        if (rect.isEmpty()) {
            return;
        }
        int iNextStamp = nextStamp();
        if (!this.buckets.isEmpty()) {
            int cell = toCell(rect.left);
            int iMax = Math.max(cell, toCell(rect.right));
            int cell2 = toCell(rect.top);
            int iMax2 = Math.max(cell2, toCell(rect.bottom));
            if (cell2 <= iMax2) {
                while (true) {
                    if (cell <= iMax) {
                        int i = cell;
                        while (true) {
                            ArrayList<EdgeRecord> arrayList = this.buckets.get(Long.valueOf(packKey(i, cell2)));
                            if (arrayList != null) {
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    EdgeRecord edgeRecord = arrayList.get(i2);
                                    Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
                                    EdgeRecord edgeRecord2 = edgeRecord;
                                    if (edgeRecord2.queryStamp != iNextStamp) {
                                        edgeRecord2.queryStamp = iNextStamp;
                                        if (rect.intersects(edgeRecord2.worldBounds)) {
                                            out.add(edgeRecord2);
                                        }
                                    }
                                }
                            }
                            if (i == iMax) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    if (cell2 == iMax2) {
                        break;
                    } else {
                        cell2++;
                    }
                }
            }
        }
        int size2 = this.largeEdges.size();
        for (int i3 = 0; i3 < size2; i3++) {
            EdgeRecord edgeRecord3 = this.largeEdges.get(i3);
            Intrinsics.checkNotNullExpressionValue(edgeRecord3, "get(...)");
            EdgeRecord edgeRecord4 = edgeRecord3;
            if (edgeRecord4.queryStamp != iNextStamp) {
                edgeRecord4.queryStamp = iNextStamp;
                if (rect.intersects(edgeRecord4.worldBounds)) {
                    out.add(edgeRecord4);
                }
            }
        }
    }

    final int nextStamp() {
        int i = this.currentStamp + 1;
        this.currentStamp = i;
        if (i == Integer.MAX_VALUE) {
            this.currentStamp = 1;
            for (ArrayList<EdgeRecord> arrayList : this.buckets.values()) {
                Intrinsics.checkNotNullExpressionValue(arrayList, "next(...)");
                ArrayList<EdgeRecord> arrayList2 = arrayList;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList2.get(i2).queryStamp = 0;
                }
            }
            int size2 = this.largeEdges.size();
            for (int i3 = 0; i3 < size2; i3++) {
                this.largeEdges.get(i3).queryStamp = 0;
            }
        }
        return this.currentStamp;
    }
}
