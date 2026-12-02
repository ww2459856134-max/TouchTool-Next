package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda27 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ ViewGroup f$0;
    public final /* synthetic */ View f$1;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda27(ViewGroup viewGroup, View view) {
        this.f$0 = viewGroup;
        this.f$1 = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f$0.removeView(this.f$1);
    }
}
