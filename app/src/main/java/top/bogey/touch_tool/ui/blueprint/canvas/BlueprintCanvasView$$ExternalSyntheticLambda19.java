package top.bogey.touch_tool.ui.blueprint.canvas;

import top.bogey.touch_tool.bean.task.Task;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda19 implements Runnable {
    public final /* synthetic */ BlueprintCanvasView f$0;
    public final /* synthetic */ Task f$1;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda19(BlueprintCanvasView blueprintCanvasView, Task task) {
        this.f$0 = blueprintCanvasView;
        this.f$1 = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onCreate(this.f$1);
    }
}
