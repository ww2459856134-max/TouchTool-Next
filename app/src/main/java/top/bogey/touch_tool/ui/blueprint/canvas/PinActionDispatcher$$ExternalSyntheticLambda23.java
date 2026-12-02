package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Ref;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.utils.callback.ResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda23 implements ResultCallback {
    public final /* synthetic */ Ref.ObjectRef f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ Task f$2;
    public final /* synthetic */ PinActionDispatcher f$3;
    public final /* synthetic */ CardNode f$4;
    public final /* synthetic */ PinImage f$5;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda23(Ref.ObjectRef objectRef, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, PinImage pinImage) {
        this.f$0 = objectRef;
        this.f$1 = pin;
        this.f$2 = task;
        this.f$3 = pinActionDispatcher;
        this.f$4 = cardNode;
        this.f$5 = pinImage;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(Object obj) {
        PinActionDispatcher.pickImageForPin$lambda$38(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (Bitmap) obj);
    }
}
