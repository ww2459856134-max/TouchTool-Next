package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Point;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinPoint;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CanvasInlineEditor$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ PinPoint f$0;
    public final /* synthetic */ Point f$1;

    public /* synthetic */ CanvasInlineEditor$$ExternalSyntheticLambda2(PinPoint pinPoint, Point point) {
        this.f$0 = pinPoint;
        this.f$1 = point;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.setValue(this.f$1);
    }
}
