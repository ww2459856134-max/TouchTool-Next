package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import top.bogey.touch_tool.bean.action.Action;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ Function0 f$0;
    public final /* synthetic */ ArrayList f$1;
    public final /* synthetic */ Action f$2;
    public final /* synthetic */ Ref.ObjectRef f$3;

    public /* synthetic */ CardInspectorBottomSheet$$ExternalSyntheticLambda5(Function0 function0, ArrayList arrayList, Action action, Ref.ObjectRef objectRef) {
        this.f$0 = function0;
        this.f$1 = arrayList;
        this.f$2 = action;
        this.f$3 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return CardInspectorBottomSheet.show$lambda$22(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
