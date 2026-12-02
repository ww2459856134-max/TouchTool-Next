package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Canvas;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintRenderer$$ExternalSyntheticLambda19 implements Function1 {
    public final /* synthetic */ float f$0;
    public final /* synthetic */ BlueprintRenderer f$1;
    public final /* synthetic */ BlueprintScene f$2;
    public final /* synthetic */ float f$3;
    public final /* synthetic */ Ref.BooleanRef f$4;

    public /* synthetic */ BlueprintRenderer$$ExternalSyntheticLambda19(float f, BlueprintRenderer blueprintRenderer, BlueprintScene blueprintScene, float f2, Ref.BooleanRef booleanRef) {
        this.f$0 = f;
        this.f$1 = blueprintRenderer;
        this.f$2 = blueprintScene;
        this.f$3 = f2;
        this.f$4 = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return BlueprintRenderer.bakeTileAt$lambda$16(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Canvas) obj);
    }
}
