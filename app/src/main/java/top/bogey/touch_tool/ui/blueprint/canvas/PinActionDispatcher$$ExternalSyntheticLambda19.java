package top.bogey.touch_tool.ui.blueprint.canvas;

import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.utils.callback.ResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda19 implements ResultCallback {
    public final /* synthetic */ Task f$0;
    public final /* synthetic */ PinString f$1;
    public final /* synthetic */ Pin f$2;
    public final /* synthetic */ Action f$3;
    public final /* synthetic */ PinActionDispatcher f$4;
    public final /* synthetic */ CardNode f$5;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda19(Task task, PinString pinString, Pin pin, Action action, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = task;
        this.f$1 = pinString;
        this.f$2 = pin;
        this.f$3 = action;
        this.f$4 = pinActionDispatcher;
        this.f$5 = cardNode;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(Object obj) {
        PinActionDispatcher.dispatchPinWidget$lambda$24(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (Action) obj);
    }
}
