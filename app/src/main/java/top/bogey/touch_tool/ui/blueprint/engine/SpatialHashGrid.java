package top.bogey.touch_tool.ui.blueprint.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpatialHashGrid.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000bJ\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000bJ&\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fJ.\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fJ\b\u0010\"\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RJ\u0010\u0007\u001a>\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f0\bj\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/SpatialHashGrid;", "", "cellSize", "", "<init>", "(F)V", "safeCellSize", "buckets", "Ljava/util/HashMap;", "", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "currentStamp", "", "toCell", "v", "packKey", "cx", "cy", "clear", "", "insert", "node", "remove", "update", "queryRect", "rect", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "out", "queryPoint", "wx", "wy", "nextStamp", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class SpatialHashGrid {
    final HashMap<Long, ArrayList<CardNode>> buckets = new HashMap<>(128);
    final float cellSize;
    int currentStamp;
    final float safeCellSize;

    final long packKey(int cx, int cy) {
        return (((long) cy) & 4294967295L) | (((long) cx) << 32);
    }

    public SpatialHashGrid(float f) {
        this.cellSize = f;
        this.safeCellSize = Math.max(16.0f, f);
    }

    final int toCell(float v) {
        return (int) Math.floor(v / this.safeCellSize);
    }

    public final void clear() {
        Iterator<ArrayList<CardNode>> it = this.buckets.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.buckets.clear();
        this.currentStamp = 0;
    }

    public final void insert(CardNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int cell = toCell(node.worldRect.left);
        int iMax = Math.max(cell, toCell(node.worldRect.right));
        int cell2 = toCell(node.worldRect.top);
        int iMax2 = Math.max(cell2, toCell(node.worldRect.bottom));
        if (cell2 <= iMax2) {
            int i = cell2;
            while (true) {
                if (cell <= iMax) {
                    int i2 = cell;
                    while (true) {
                        long jPackKey = packKey(i2, i);
                        ArrayList<CardNode> arrayList = this.buckets.get(Long.valueOf(jPackKey));
                        if (arrayList == null) {
                            arrayList = new ArrayList<>(4);
                            this.buckets.put(Long.valueOf(jPackKey), arrayList);
                        }
                        arrayList.add(node);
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
        node.gridMinCx = cell;
        node.gridMaxCx = iMax;
        node.gridMinCy = cell2;
        node.gridMaxCy = iMax2;
    }

    public final void remove(CardNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.gridMinCx > node.gridMaxCx || node.gridMinCy > node.gridMaxCy) {
            return;
        }
        int i = node.gridMinCy;
        int i2 = node.gridMaxCy;
        if (i <= i2) {
            while (true) {
                int i3 = node.gridMinCx;
                int i4 = node.gridMaxCx;
                if (i3 <= i4) {
                    while (true) {
                        long jPackKey = packKey(i3, i);
                        ArrayList<CardNode> arrayList = this.buckets.get(Long.valueOf(jPackKey));
                        if (arrayList != null) {
                            arrayList.remove(node);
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
        node.gridMinCx = Integer.MAX_VALUE;
        node.gridMaxCx = Integer.MIN_VALUE;
        node.gridMinCy = Integer.MAX_VALUE;
        node.gridMaxCy = Integer.MIN_VALUE;
    }

    public final void update(CardNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int cell = toCell(node.worldRect.left);
        int iMax = Math.max(cell, toCell(node.worldRect.right));
        int cell2 = toCell(node.worldRect.top);
        int iMax2 = Math.max(cell2, toCell(node.worldRect.bottom));
        if (cell == node.gridMinCx && iMax == node.gridMaxCx && cell2 == node.gridMinCy && iMax2 == node.gridMaxCy) {
            return;
        }
        remove(node);
        insert(node);
    }

    public final void queryRect(BoxF rect, ArrayList<CardNode> out) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(out, "out");
        out.clear();
        if (rect.isEmpty() || this.buckets.isEmpty()) {
            return;
        }
        int cell = toCell(rect.left);
        int iMax = Math.max(cell, toCell(rect.right));
        int cell2 = toCell(rect.top);
        int iMax2 = Math.max(cell2, toCell(rect.bottom));
        int iNextStamp = nextStamp();
        if (cell2 > iMax2) {
            return;
        }
        while (true) {
            if (cell <= iMax) {
                int i = cell;
                while (true) {
                    ArrayList<CardNode> arrayList = this.buckets.get(Long.valueOf(packKey(i, cell2)));
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            CardNode cardNode = arrayList.get(i2);
                            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
                            CardNode cardNode2 = cardNode;
                            if (cardNode2.queryStamp != iNextStamp) {
                                cardNode2.queryStamp = iNextStamp;
                                out.add(cardNode2);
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
                return;
            } else {
                cell2++;
            }
        }
    }

    public final void queryPoint(float wx, float wy, ArrayList<CardNode> out) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.clear();
        if (this.buckets.isEmpty()) {
            return;
        }
        ArrayList<CardNode> arrayList = this.buckets.get(Long.valueOf(packKey(toCell(wx), toCell(wy))));
        if (arrayList == null) {
            return;
        }
        int iNextStamp = nextStamp();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            CardNode cardNode = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            if (cardNode2.queryStamp != iNextStamp) {
                cardNode2.queryStamp = iNextStamp;
                out.add(cardNode2);
            }
        }
    }

    final int nextStamp() {
        int i = this.currentStamp + 1;
        this.currentStamp = i;
        if (i == Integer.MAX_VALUE) {
            this.currentStamp = 1;
            for (ArrayList<CardNode> arrayList : this.buckets.values()) {
                Intrinsics.checkNotNullExpressionValue(arrayList, "next(...)");
                ArrayList<CardNode> arrayList2 = arrayList;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList2.get(i2).queryStamp = 0;
                }
            }
        }
        return this.currentStamp;
    }
}
