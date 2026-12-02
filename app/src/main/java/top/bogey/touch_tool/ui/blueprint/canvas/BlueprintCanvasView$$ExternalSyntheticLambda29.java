package top.bogey.touch_tool.ui.blueprint.canvas;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda29 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ BlueprintCanvasView f$0;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda29(BlueprintCanvasView blueprintCanvasView) {
        this.f$0 = blueprintCanvasView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BlueprintCanvasView.animateCameraToTarget$lambda$40$lambda$39(this.f$0, valueAnimator);
    }
}
