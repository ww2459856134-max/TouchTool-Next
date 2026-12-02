package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.ListPopupWindow;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda6 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ Function1 f$0;
    public final /* synthetic */ ArrayList f$1;
    public final /* synthetic */ ListPopupWindow f$2;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda6(Function1 function1, ArrayList arrayList, ListPopupWindow listPopupWindow) {
        this.f$0 = function1;
        this.f$1 = arrayList;
        this.f$2 = listPopupWindow;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        CardInspectorBottomSheet.InspectorAdapter.bindCustomTypeBar$showPinTypeDialog$lambda$21(this.f$0, this.f$1, this.f$2, adapterView, view, i, j);
    }
}
