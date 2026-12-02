package top.bogey.touch_tool.ui.blueprint;

import android.view.View;
import top.bogey.touch_tool.bean.task.Task;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ BlueprintView f$0;
    public final /* synthetic */ Task f$1;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda6(BlueprintView blueprintView, Task task) {
        this.f$0 = blueprintView;
        this.f$1 = task;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f$0.lambda$onCreateView$21(this.f$1, view);
    }
}
