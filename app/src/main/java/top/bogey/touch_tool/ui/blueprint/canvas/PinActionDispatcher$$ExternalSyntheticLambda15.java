package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.DialogInterface;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinMultiSelect;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.ui.blueprint.selecter.multi_select.MultiSelectDialog;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda15 implements DialogInterface.OnClickListener {
    public final /* synthetic */ PinMultiSelect f$0;
    public final /* synthetic */ MultiSelectDialog f$1;
    public final /* synthetic */ Pin f$2;
    public final /* synthetic */ Task f$3;
    public final /* synthetic */ PinActionDispatcher f$4;
    public final /* synthetic */ CardNode f$5;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda15(PinMultiSelect pinMultiSelect, MultiSelectDialog multiSelectDialog, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = pinMultiSelect;
        this.f$1 = multiSelectDialog;
        this.f$2 = pin;
        this.f$3 = task;
        this.f$4 = pinActionDispatcher;
        this.f$5 = cardNode;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        PinActionDispatcher.dispatchPinWidget$lambda$19(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, dialogInterface, i);
    }
}
