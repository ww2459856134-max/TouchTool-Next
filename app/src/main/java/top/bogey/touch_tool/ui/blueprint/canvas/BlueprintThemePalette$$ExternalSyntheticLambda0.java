package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintThemePalette$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ BlueprintThemePalette f$0;
    public final /* synthetic */ Context f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ BlueprintThemePalette$$ExternalSyntheticLambda0(BlueprintThemePalette blueprintThemePalette, Context context, int i) {
        this.f$0 = blueprintThemePalette;
        this.f$1 = context;
        this.f$2 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.getIconDrawable(this.f$1, this.f$2);
    }
}
