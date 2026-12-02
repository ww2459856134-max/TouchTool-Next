package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.ListPopupWindow;
import java.util.ArrayList;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardButtonHit;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda21 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ ArrayList f$0;
    public final /* synthetic */ Action f$1;
    public final /* synthetic */ Task f$2;
    public final /* synthetic */ CardButtonHit f$3;
    public final /* synthetic */ PinActionDispatcher f$4;
    public final /* synthetic */ CardNode f$5;
    public final /* synthetic */ ListPopupWindow f$6;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda21(ArrayList arrayList, Action action, Task task, CardButtonHit cardButtonHit, PinActionDispatcher pinActionDispatcher, CardNode cardNode, ListPopupWindow listPopupWindow) {
        this.f$0 = arrayList;
        this.f$1 = action;
        this.f$2 = task;
        this.f$3 = cardButtonHit;
        this.f$4 = pinActionDispatcher;
        this.f$5 = cardNode;
        this.f$6 = listPopupWindow;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        PinActionDispatcher.showCreateListTypePopup$lambda$36(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, adapterView, view, i, j);
    }
}
