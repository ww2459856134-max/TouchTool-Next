package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintHitResult;
import top.bogey.touch_tool.ui.blueprint.engine.CardKind;

/* JADX INFO: compiled from: BlueprintCanvasView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$gestureDetector$1", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "onFling", "", "e1", "Landroid/view/MotionEvent;", "e2", "velocityX", "", "velocityY", "onDoubleTap", "e", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintCanvasView$gestureDetector$1 extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ BlueprintCanvasView this$0;

    BlueprintCanvasView$gestureDetector$1(BlueprintCanvasView blueprintCanvasView) {
        this.this$0 = blueprintCanvasView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (!this.this$0.allowFlingThisGesture || this.this$0.isScaling) {
            return false;
        }
        this.this$0.cancelIdlePrewarm();
        this.this$0.stopFling();
        this.this$0.overScroller.fling(MathKt.roundToInt(this.this$0.getCamera().tx), MathKt.roundToInt(this.this$0.getCamera().ty), this.this$0.applyFlingGain(velocityX), this.this$0.applyFlingGain(velocityY), -1073741824, LockFreeTaskQueueCore.MAX_CAPACITY_MASK, -1073741824, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
        if (!this.this$0.pendingAssetInvalidations.isEmpty()) {
            this.this$0.deferredAssetInvalidations.addAll(this.this$0.pendingAssetInvalidations);
            this.this$0.pendingAssetInvalidations.clear();
        }
        if (this.this$0.assetFlushScheduled) {
            this.this$0.assetFlushScheduled = false;
            this.this$0.choreographer.removeFrameCallback(this.this$0.assetFlushFrameCallback);
        }
        this.this$0.isFlinging = true;
        this.this$0.choreographer.postFrameCallback(this.this$0.flingFrameCallback);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.this$0.cancelCameraAnimations();
        BlueprintHitResult blueprintHitResultHitTest = this.this$0.getScene().hitTest(this.this$0.getCamera().screenToWorldX(e.getX()), this.this$0.getCamera().screenToWorldY(e.getY()), true, false);
        if (blueprintHitResultHitTest instanceof BlueprintHitResult.CardBody) {
            BlueprintHitResult.CardBody cardBody = (BlueprintHitResult.CardBody) blueprintHitResultHitTest;
            if (cardBody.getCard().kind == CardKind.SHOW_TEXT && this.this$0.editable && !cardBody.getCard().action.isLocked()) {
                this.this$0.actionDispatcher.dispatchMemoEdit(cardBody.getCard());
                return true;
            }
        }
        return false;
    }
}
