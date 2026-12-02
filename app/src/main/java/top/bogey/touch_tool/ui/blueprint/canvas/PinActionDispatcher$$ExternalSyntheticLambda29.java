package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinPeriodic;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda29 implements View.OnClickListener {
    public final /* synthetic */ PinPeriodic f$0;
    public final /* synthetic */ MaterialTimePicker f$1;
    public final /* synthetic */ Pin f$2;
    public final /* synthetic */ Task f$3;
    public final /* synthetic */ PinActionDispatcher f$4;
    public final /* synthetic */ CardNode f$5;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda29(PinPeriodic pinPeriodic, MaterialTimePicker materialTimePicker, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = pinPeriodic;
        this.f$1 = materialTimePicker;
        this.f$2 = pin;
        this.f$3 = task;
        this.f$4 = pinActionDispatcher;
        this.f$5 = cardNode;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PinActionDispatcher.showPeriodicPicker$lambda$46(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, view);
    }
}
