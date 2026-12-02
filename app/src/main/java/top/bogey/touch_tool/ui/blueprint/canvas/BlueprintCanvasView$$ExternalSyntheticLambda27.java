package top.bogey.touch_tool.ui.blueprint.canvas;

import top.bogey.touch_tool.utils.callback.ResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda27 implements Runnable {
    public final /* synthetic */ ResultCallback f$0;
    public final /* synthetic */ BlueprintCanvasView f$1;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda27(ResultCallback resultCallback, BlueprintCanvasView blueprintCanvasView) {
        this.f$0 = resultCallback;
        this.f$1 = blueprintCanvasView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BlueprintCanvasView.takeTaskCaptureAsync$lambda$27(this.f$0, this.f$1);
    }
}
