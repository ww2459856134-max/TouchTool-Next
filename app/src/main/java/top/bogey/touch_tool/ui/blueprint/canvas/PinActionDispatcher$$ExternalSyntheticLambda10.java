package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;
import java.util.Calendar;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinTime;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda10 implements View.OnClickListener {
    public final /* synthetic */ Calendar f$0;
    public final /* synthetic */ MaterialTimePicker f$1;
    public final /* synthetic */ PinTime f$2;
    public final /* synthetic */ Pin f$3;
    public final /* synthetic */ Task f$4;
    public final /* synthetic */ PinActionDispatcher f$5;
    public final /* synthetic */ CardNode f$6;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda10(Calendar calendar, MaterialTimePicker materialTimePicker, PinTime pinTime, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = calendar;
        this.f$1 = materialTimePicker;
        this.f$2 = pinTime;
        this.f$3 = pin;
        this.f$4 = task;
        this.f$5 = pinActionDispatcher;
        this.f$6 = cardNode;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PinActionDispatcher.showTimePicker$lambda$45(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, view);
    }
}
