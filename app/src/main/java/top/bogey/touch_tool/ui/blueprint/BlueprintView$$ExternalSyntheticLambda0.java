package top.bogey.touch_tool.ui.blueprint;

import top.bogey.touch_tool.bean.action.Action;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ BlueprintView f$0;
    public final /* synthetic */ Action f$1;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda0(BlueprintView blueprintView, Action action) {
        this.f$0 = blueprintView;
        this.f$1 = action;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.canvas.focusCard(this.f$1.getId());
    }
}
