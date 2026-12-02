package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.Choreographer;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlueprintCanvasView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$edgeFrameCallback$1", "Landroid/view/Choreographer$FrameCallback;", "doFrame", "", "frameTimeNanos", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintCanvasView$edgeFrameCallback$1 implements Choreographer.FrameCallback {
    final /* synthetic */ BlueprintCanvasView this$0;

    BlueprintCanvasView$edgeFrameCallback$1(BlueprintCanvasView blueprintCanvasView) {
        this.this$0 = blueprintCanvasView;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long frameTimeNanos) {
        float fCoerceIn;
        float fCoerceIn2;
        if (this.this$0.edgeScrollActive && this.this$0.isAttachedToWindow()) {
            float width = this.this$0.getWidth();
            float height = this.this$0.getHeight();
            if (width <= 0.0f || height <= 0.0f) {
                this.this$0.edgeScrollActive = false;
                return;
            }
            float f = this.this$0.gridSize * 3.0f;
            float f2 = this.this$0.gridSize * 1.4f;
            if (this.this$0.edgeLastScreenX < f) {
                fCoerceIn = RangesKt.coerceIn((f - this.this$0.edgeLastScreenX) / f, 0.0f, 1.0f) * f2;
            } else {
                float f3 = width - f;
                fCoerceIn = this.this$0.edgeLastScreenX > f3 ? RangesKt.coerceIn((this.this$0.edgeLastScreenX - f3) / f, 0.0f, 1.0f) * (-f2) : 0.0f;
            }
            if (this.this$0.edgeLastScreenY < f) {
                fCoerceIn2 = f2 * RangesKt.coerceIn((f - this.this$0.edgeLastScreenY) / f, 0.0f, 1.0f);
            } else {
                float f4 = height - f;
                if (this.this$0.edgeLastScreenY > f4) {
                    fCoerceIn2 = (-f2) * RangesKt.coerceIn((this.this$0.edgeLastScreenY - f4) / f, 0.0f, 1.0f);
                } else {
                    fCoerceIn2 = 0.0f;
                }
            }
            if (fCoerceIn != 0.0f || fCoerceIn2 != 0.0f) {
                this.this$0.gestureMachine.onEdgeScrollTick(fCoerceIn, fCoerceIn2);
                this.this$0.choreographer.postFrameCallback(this);
            } else {
                this.this$0.edgeScrollActive = false;
            }
        }
    }
}
