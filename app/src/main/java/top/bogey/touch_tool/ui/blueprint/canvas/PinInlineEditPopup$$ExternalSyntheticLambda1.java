package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.task.Task;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinInlineEditPopup$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ Pin f$0;
    public final /* synthetic */ Task f$1;
    public final /* synthetic */ Function0 f$2;
    public final /* synthetic */ FrameLayout f$3;
    public final /* synthetic */ Context f$4;
    public final /* synthetic */ Action f$5;
    public final /* synthetic */ boolean f$6;
    public final /* synthetic */ boolean f$7;

    public /* synthetic */ PinInlineEditPopup$$ExternalSyntheticLambda1(Pin pin, Task task, Function0 function0, FrameLayout frameLayout, Context context, Action action, boolean z, boolean z2) {
        this.f$0 = pin;
        this.f$1 = task;
        this.f$2 = function0;
        this.f$3 = frameLayout;
        this.f$4 = context;
        this.f$5 = action;
        this.f$6 = z;
        this.f$7 = z2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PinInlineEditPopup.show$lambda$9$lambda$8(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, view);
    }
}
