package top.bogey.touch_tool.ui.blueprint.canvas;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda22 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ BlueprintCanvasView f$0;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda22(BlueprintCanvasView blueprintCanvasView) {
        this.f$0 = blueprintCanvasView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BlueprintCanvasView.startFocusHighlight$lambda$42$lambda$41(this.f$0, valueAnimator);
    }
}
