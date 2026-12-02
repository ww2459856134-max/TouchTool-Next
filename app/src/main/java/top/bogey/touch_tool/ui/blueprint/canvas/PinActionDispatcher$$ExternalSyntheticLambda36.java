package top.bogey.touch_tool.ui.blueprint.canvas;

import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.utils.callback.BooleanResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda36 implements BooleanResultCallback {
    public final /* synthetic */ Pin f$0;
    public final /* synthetic */ Task f$1;
    public final /* synthetic */ PinActionDispatcher f$2;
    public final /* synthetic */ CardNode f$3;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda36(Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = pin;
        this.f$1 = task;
        this.f$2 = pinActionDispatcher;
        this.f$3 = cardNode;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(Boolean bool) {
        PinActionDispatcher.dispatchPinPicker$lambda$12(this.f$0, this.f$1, this.f$2, this.f$3, bool);
    }
}
