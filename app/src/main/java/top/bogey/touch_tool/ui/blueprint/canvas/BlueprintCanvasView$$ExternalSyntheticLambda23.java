package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda23 implements Function0 {
    public final /* synthetic */ BlueprintCanvasView f$0;
    public final /* synthetic */ float f$1;
    public final /* synthetic */ BoxF f$2;
    public final /* synthetic */ float f$3;
    public final /* synthetic */ float f$4;
    public final /* synthetic */ float f$5;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda23(BlueprintCanvasView blueprintCanvasView, float f, BoxF boxF, float f2, float f3, float f4) {
        this.f$0 = blueprintCanvasView;
        this.f$1 = f;
        this.f$2 = boxF;
        this.f$3 = f2;
        this.f$4 = f3;
        this.f$5 = f4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return BlueprintCanvasView.ensureWorldRectVisibleForEdit$lambda$38(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
