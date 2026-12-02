package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda11 implements View.OnTouchListener {
    public final /* synthetic */ BlueprintCanvasView f$0;
    public final /* synthetic */ Ref.FloatRef f$1;
    public final /* synthetic */ Ref.FloatRef f$2;
    public final /* synthetic */ Ref.BooleanRef f$3;
    public final /* synthetic */ BlueprintCanvasView.CachedPinEntry f$4;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda11(BlueprintCanvasView blueprintCanvasView, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.BooleanRef booleanRef, BlueprintCanvasView.CachedPinEntry cachedPinEntry) {
        this.f$0 = blueprintCanvasView;
        this.f$1 = floatRef;
        this.f$2 = floatRef2;
        this.f$3 = booleanRef;
        this.f$4 = cachedPinEntry;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return BlueprintCanvasView.addCachedPinEntry$lambda$37(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, view, motionEvent);
    }
}
