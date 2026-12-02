package top.bogey.touch_tool.ui.blueprint.engine;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintScene$$ExternalSyntheticLambda3 implements Comparator {
    public final /* synthetic */ Function2 f$0;

    public /* synthetic */ BlueprintScene$$ExternalSyntheticLambda3(Function2 function2) {
        this.f$0 = function2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return BlueprintScene.hitTest$lambda$11(this.f$0, obj, obj2);
    }
}
