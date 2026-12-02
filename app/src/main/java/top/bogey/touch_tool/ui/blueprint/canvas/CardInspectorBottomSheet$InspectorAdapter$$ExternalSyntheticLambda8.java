package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.ListPopupWindow;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.task.Variable;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda8 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ Variable f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter f$2;
    public final /* synthetic */ ListPopupWindow f$3;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda8(Variable variable, Pin pin, CardInspectorBottomSheet.InspectorAdapter inspectorAdapter, ListPopupWindow listPopupWindow) {
        this.f$0 = variable;
        this.f$1 = pin;
        this.f$2 = inspectorAdapter;
        this.f$3 = listPopupWindow;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        CardInspectorBottomSheet.InspectorAdapter.bindCustomTypeBar$lambda$25$lambda$24$lambda$23(this.f$0, this.f$1, this.f$2, this.f$3, adapterView, view, i, j);
    }
}
