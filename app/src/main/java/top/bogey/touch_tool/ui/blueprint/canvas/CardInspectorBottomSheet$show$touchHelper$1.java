package top.bogey.touch_tool.ui.blueprint.canvas;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.utils.ui.DragViewHolderHelper;

/* JADX INFO: compiled from: CardInspectorBottomSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/CardInspectorBottomSheet$show$touchHelper$1", "Ltop/bogey/touch_tool/utils/ui/DragViewHolderHelper;", "getMovementFlags", "", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "vh", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CardInspectorBottomSheet$show$touchHelper$1 extends DragViewHolderHelper {
    final /* synthetic */ ArrayList<CardInspectorBottomSheet.RowItem> $rows;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CardInspectorBottomSheet$show$touchHelper$1(ArrayList<CardInspectorBottomSheet.RowItem> arrayList, CardInspectorBottomSheet.InspectorAdapter inspectorAdapter) {
        super(3, inspectorAdapter);
        this.$rows = arrayList;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.SimpleCallback, androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView rv, RecyclerView.ViewHolder vh) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(vh, "vh");
        int bindingAdapterPosition = vh.getBindingAdapterPosition();
        if (bindingAdapterPosition < 0 || bindingAdapterPosition >= this.$rows.size() || !this.$rows.get(bindingAdapterPosition).getDraggable()) {
            return DragViewHolderHelper.makeMovementFlags(0, 0);
        }
        return super.getMovementFlags(rv, vh);
    }
}
