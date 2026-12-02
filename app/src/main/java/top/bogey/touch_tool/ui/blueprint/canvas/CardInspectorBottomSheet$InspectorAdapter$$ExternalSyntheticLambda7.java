package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.jvm.functions.Function1;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.PinInfo;
import top.bogey.touch_tool.bean.task.Variable;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ Variable f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter f$2;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda7(Variable variable, Pin pin, CardInspectorBottomSheet.InspectorAdapter inspectorAdapter) {
        this.f$0 = variable;
        this.f$1 = pin;
        this.f$2 = inspectorAdapter;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return CardInspectorBottomSheet.InspectorAdapter.bindCustomTypeBar$lambda$31$lambda$30$lambda$29(this.f$0, this.f$1, this.f$2, (PinInfo) obj);
    }
}
