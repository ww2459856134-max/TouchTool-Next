package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.widget.FrameLayout;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinInlineEditPopup$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ FrameLayout f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ boolean f$2;
    public final /* synthetic */ Context f$3;

    public /* synthetic */ PinInlineEditPopup$$ExternalSyntheticLambda4(FrameLayout frameLayout, Pin pin, boolean z, Context context) {
        this.f$0 = frameLayout;
        this.f$1 = pin;
        this.f$2 = z;
        this.f$3 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PinInlineEditPopup.show$lambda$14(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
