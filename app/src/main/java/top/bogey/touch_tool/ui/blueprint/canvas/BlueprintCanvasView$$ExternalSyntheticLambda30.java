package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.Map;
import kotlin.jvm.internal.Ref;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda30 implements Runnable {
    public final /* synthetic */ Ref.BooleanRef f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ Map f$2;
    public final /* synthetic */ BlueprintCanvasView f$3;
    public final /* synthetic */ Pin f$4;
    public final /* synthetic */ PinNode f$5;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda30(Ref.BooleanRef booleanRef, boolean z, Map map, BlueprintCanvasView blueprintCanvasView, Pin pin, PinNode pinNode) {
        this.f$0 = booleanRef;
        this.f$1 = z;
        this.f$2 = map;
        this.f$3 = blueprintCanvasView;
        this.f$4 = pin;
        this.f$5 = pinNode;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BlueprintCanvasView.showActionSelectorForDroppedPin$lambda$34(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
