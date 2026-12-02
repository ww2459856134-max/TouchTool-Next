package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.Choreographer;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda2 implements Choreographer.FrameCallback {
    public final /* synthetic */ BlueprintCanvasView f$0;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda2(BlueprintCanvasView blueprintCanvasView) {
        this.f$0 = blueprintCanvasView;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        BlueprintCanvasView.assetFlushFrameCallback$lambda$0(this.f$0, j);
    }
}
