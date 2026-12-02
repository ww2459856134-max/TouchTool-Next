package top.bogey.touch_tool.ui.blueprint.canvas;

import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinNodePathTextString;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.utils.callback.StringResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda2 implements StringResultCallback {
    public final /* synthetic */ PinNodePathTextString f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ Task f$2;
    public final /* synthetic */ PinActionDispatcher f$3;
    public final /* synthetic */ CardNode f$4;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda2(PinNodePathTextString pinNodePathTextString, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = pinNodePathTextString;
        this.f$1 = pin;
        this.f$2 = task;
        this.f$3 = pinActionDispatcher;
        this.f$4 = cardNode;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(String str) {
        PinActionDispatcher.dispatchPinPicker$lambda$14(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, str);
    }
}
