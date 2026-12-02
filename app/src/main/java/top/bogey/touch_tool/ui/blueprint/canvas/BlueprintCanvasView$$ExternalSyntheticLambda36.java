package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda36 implements Function0 {
    public final /* synthetic */ BlueprintCanvasView f$0;
    public final /* synthetic */ CardNode f$1;
    public final /* synthetic */ float f$2;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda36(BlueprintCanvasView blueprintCanvasView, CardNode cardNode, float f) {
        this.f$0 = blueprintCanvasView;
        this.f$1 = cardNode;
        this.f$2 = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return BlueprintCanvasView.focusCard$lambda$25(this.f$0, this.f$1, this.f$2);
    }
}
