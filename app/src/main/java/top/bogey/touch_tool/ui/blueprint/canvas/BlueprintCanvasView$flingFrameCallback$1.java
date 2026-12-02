package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.Choreographer;
import kotlin.Metadata;

/* JADX INFO: compiled from: BlueprintCanvasView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$flingFrameCallback$1", "Landroid/view/Choreographer$FrameCallback;", "doFrame", "", "frameTimeNanos", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintCanvasView$flingFrameCallback$1 implements Choreographer.FrameCallback {
    final /* synthetic */ BlueprintCanvasView this$0;

    BlueprintCanvasView$flingFrameCallback$1(BlueprintCanvasView blueprintCanvasView) {
        this.this$0 = blueprintCanvasView;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long frameTimeNanos) {
        if (!this.this$0.isFlinging || !this.this$0.isAttachedToWindow()) {
            this.this$0.isFlinging = false;
            return;
        }
        if (!this.this$0.overScroller.computeScrollOffset()) {
            this.this$0.finishFlingCleanup();
            return;
        }
        this.this$0.getCamera().tx = this.this$0.overScroller.getCurrX();
        this.this$0.getCamera().ty = this.this$0.overScroller.getCurrY();
        this.this$0.invalidate();
        this.this$0.choreographer.postFrameCallback(this);
    }
}
