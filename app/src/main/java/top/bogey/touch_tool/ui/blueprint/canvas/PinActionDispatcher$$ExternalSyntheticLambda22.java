package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Intent;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.utils.callback.ActivityResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda22 implements ActivityResultCallback {
    public final /* synthetic */ PinString f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ Task f$2;
    public final /* synthetic */ PinActionDispatcher f$3;
    public final /* synthetic */ CardNode f$4;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda22(PinString pinString, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = pinString;
        this.f$1 = pin;
        this.f$2 = task;
        this.f$3 = pinActionDispatcher;
        this.f$4 = cardNode;
    }

    @Override // top.bogey.touch_tool.utils.callback.ActivityResultCallback
    public final void onResult(int i, Intent intent) {
        PinActionDispatcher.launchRingtonePicker$lambda$47(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, i, intent);
    }
}
