package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Canvas;
import kotlin.jvm.functions.Function2;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintRenderer$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ BlueprintRenderer f$0;
    public final /* synthetic */ float f$1;
    public final /* synthetic */ BlueprintScene f$2;

    public /* synthetic */ BlueprintRenderer$$ExternalSyntheticLambda0(BlueprintRenderer blueprintRenderer, float f, BlueprintScene blueprintScene) {
        this.f$0 = blueprintRenderer;
        this.f$1 = f;
        this.f$2 = blueprintScene;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return BlueprintRenderer.bakeTileAt$lambda$12(this.f$0, this.f$1, this.f$2, (Canvas) obj, (BoxF) obj2);
    }
}
