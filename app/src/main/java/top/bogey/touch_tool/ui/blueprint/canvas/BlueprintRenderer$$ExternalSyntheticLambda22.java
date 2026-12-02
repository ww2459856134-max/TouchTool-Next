package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Canvas;
import kotlin.jvm.functions.Function2;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintRenderer$$ExternalSyntheticLambda22 implements Function2 {
    public final /* synthetic */ BlueprintRenderer f$0;
    public final /* synthetic */ float f$1;

    public /* synthetic */ BlueprintRenderer$$ExternalSyntheticLambda22(BlueprintRenderer blueprintRenderer, float f) {
        this.f$0 = blueprintRenderer;
        this.f$1 = f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return BlueprintRenderer.drawStaticRegularCardsAndFlags$lambda$21(this.f$0, this.f$1, (Canvas) obj, (CardNode) obj2);
    }
}
