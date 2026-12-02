package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.Choreographer;
import kotlin.Metadata;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine;

/* JADX INFO: compiled from: BlueprintCanvasView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$prewarmFrameCallback$1", "Landroid/view/Choreographer$FrameCallback;", "doFrame", "", "frameTimeNanos", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintCanvasView$prewarmFrameCallback$1 implements Choreographer.FrameCallback {
    final /* synthetic */ BlueprintCanvasView this$0;

    BlueprintCanvasView$prewarmFrameCallback$1(BlueprintCanvasView blueprintCanvasView) {
        this.this$0 = blueprintCanvasView;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long frameTimeNanos) {
        if (!this.this$0.prewarmActive || !this.this$0.isAttachedToWindow() || this.this$0.isFlinging || this.this$0.isActivelyScaling() || this.this$0.gestureMachine.getState() != BlueprintGestureMachine.State.NONE) {
            this.this$0.prewarmActive = false;
            return;
        }
        long jNanoTime = System.nanoTime();
        if (this.this$0.prewarmTilesFirst) {
            this.this$0.drainCardPrewarmQueue(jNanoTime, this.this$0.drainTilePrewarmQueue(jNanoTime, 0));
        } else {
            this.this$0.drainTilePrewarmQueue(jNanoTime, this.this$0.drainCardPrewarmQueue(jNanoTime, 0));
        }
        if (!this.this$0.tilePrewarmQueue.isEmpty() || !this.this$0.prewarmQueue.isEmpty()) {
            this.this$0.choreographer.postFrameCallback(this);
        } else {
            this.this$0.prewarmActive = false;
        }
    }
}
