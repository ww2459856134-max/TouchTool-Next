package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Bitmap;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda30 implements Runnable {
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ PinImage f$1;
    public final /* synthetic */ Bitmap f$2;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda30(boolean z, PinImage pinImage, Bitmap bitmap) {
        this.f$0 = z;
        this.f$1 = pinImage;
        this.f$2 = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PinActionDispatcher.pickImageForPin$lambda$38$lambda$37(this.f$0, this.f$1, this.f$2);
    }
}
