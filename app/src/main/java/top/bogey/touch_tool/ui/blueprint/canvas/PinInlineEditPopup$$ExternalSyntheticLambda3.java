package top.bogey.touch_tool.ui.blueprint.canvas;

import android.widget.FrameLayout;
import android.widget.PopupWindow;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinInlineEditPopup$$ExternalSyntheticLambda3 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ PopupWindow f$0;
    public final /* synthetic */ Function1 f$1;
    public final /* synthetic */ Pin f$2;
    public final /* synthetic */ FrameLayout f$3;
    public final /* synthetic */ Function0 f$4;

    public /* synthetic */ PinInlineEditPopup$$ExternalSyntheticLambda3(PopupWindow popupWindow, Function1 function1, Pin pin, FrameLayout frameLayout, Function0 function0) {
        this.f$0 = popupWindow;
        this.f$1 = function1;
        this.f$2 = pin;
        this.f$3 = frameLayout;
        this.f$4 = function0;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        PinInlineEditPopup.show$lambda$13(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
