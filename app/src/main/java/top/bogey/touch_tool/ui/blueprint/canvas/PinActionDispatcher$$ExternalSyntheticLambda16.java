package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda16 implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context f$0;
    public final /* synthetic */ Bitmap f$1;
    public final /* synthetic */ PinImage f$2;
    public final /* synthetic */ Pin f$3;
    public final /* synthetic */ Task f$4;
    public final /* synthetic */ PinActionDispatcher f$5;
    public final /* synthetic */ CardNode f$6;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda16(Context context, Bitmap bitmap, PinImage pinImage, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = context;
        this.f$1 = bitmap;
        this.f$2 = pinImage;
        this.f$3 = pin;
        this.f$4 = task;
        this.f$5 = pinActionDispatcher;
        this.f$6 = cardNode;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        PinActionDispatcher.dispatchPinWidget$lambda$21(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, dialogInterface, i);
    }
}
