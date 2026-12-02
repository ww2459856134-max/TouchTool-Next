package top.bogey.touch_tool.ui.blueprint.canvas;

import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_application.PinApplication;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinApplications;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.utils.callback.BooleanResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda35 implements BooleanResultCallback {
    public final /* synthetic */ PinApplications f$0;
    public final /* synthetic */ PinApplication f$1;
    public final /* synthetic */ Pin f$2;
    public final /* synthetic */ Task f$3;
    public final /* synthetic */ PinActionDispatcher f$4;
    public final /* synthetic */ CardNode f$5;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda35(PinApplications pinApplications, PinApplication pinApplication, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = pinApplications;
        this.f$1 = pinApplication;
        this.f$2 = pin;
        this.f$3 = task;
        this.f$4 = pinActionDispatcher;
        this.f$5 = cardNode;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(Boolean bool) {
        PinActionDispatcher.dispatchPinPicker$lambda$11(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, bool);
    }
}
