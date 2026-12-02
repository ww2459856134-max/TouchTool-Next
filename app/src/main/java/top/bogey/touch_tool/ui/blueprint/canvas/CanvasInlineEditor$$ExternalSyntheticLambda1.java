package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Rect;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinArea;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CanvasInlineEditor$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ PinArea f$0;
    public final /* synthetic */ Rect f$1;

    public /* synthetic */ CanvasInlineEditor$$ExternalSyntheticLambda1(PinArea pinArea, Rect rect) {
        this.f$0 = pinArea;
        this.f$1 = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.setValue(this.f$1);
    }
}
