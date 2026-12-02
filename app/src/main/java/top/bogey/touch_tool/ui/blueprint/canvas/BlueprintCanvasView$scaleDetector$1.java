package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.ScaleGestureDetector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintCanvasView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$scaleDetector$1", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "onScaleBegin", "", "detector", "Landroid/view/ScaleGestureDetector;", "onScale", "onScaleEnd", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintCanvasView$scaleDetector$1 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    final /* synthetic */ BlueprintCanvasView this$0;

    BlueprintCanvasView$scaleDetector$1(BlueprintCanvasView blueprintCanvasView) {
        this.this$0 = blueprintCanvasView;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.this$0.isScaling = true;
        this.this$0.mainHandler.removeCallbacks(this.this$0.scaleSettleRunnable);
        this.this$0.cancelCameraAnimations();
        this.this$0.lastScaleFocusX = detector.getFocusX();
        this.this$0.lastScaleFocusY = detector.getFocusY();
        this.this$0.gestureMachine.onScaleBegin();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        float focusX = detector.getFocusX();
        float focusY = detector.getFocusY();
        float f = focusX - this.this$0.lastScaleFocusX;
        float f2 = focusY - this.this$0.lastScaleFocusY;
        this.this$0.lastScaleFocusX = focusX;
        this.this$0.lastScaleFocusY = focusY;
        this.this$0.getCamera().zoomAround(detector.getScaleFactor(), focusX, focusY, f, f2);
        this.this$0.invalidate();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.this$0.isScaling = false;
        this.this$0.persistCurrentScale();
        this.this$0.mainHandler.removeCallbacks(this.this$0.scaleSettleRunnable);
        this.this$0.mainHandler.postDelayed(this.this$0.scaleSettleRunnable, 80L);
    }
}
