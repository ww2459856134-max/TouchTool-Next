package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import androidx.appcompat.widget.ListPopupWindow;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda28 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ PinSingleSelect f$0;
    public final /* synthetic */ ArrayAdapter f$1;
    public final /* synthetic */ PinNode f$2;
    public final /* synthetic */ Task f$3;
    public final /* synthetic */ PinActionDispatcher f$4;
    public final /* synthetic */ CardNode f$5;
    public final /* synthetic */ ListPopupWindow f$6;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda28(PinSingleSelect pinSingleSelect, ArrayAdapter arrayAdapter, PinNode pinNode, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, ListPopupWindow listPopupWindow) {
        this.f$0 = pinSingleSelect;
        this.f$1 = arrayAdapter;
        this.f$2 = pinNode;
        this.f$3 = task;
        this.f$4 = pinActionDispatcher;
        this.f$5 = cardNode;
        this.f$6 = listPopupWindow;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        PinActionDispatcher.showSingleSelectPopup$lambda$28(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, adapterView, view, i, j);
    }
}
