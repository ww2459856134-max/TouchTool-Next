package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.jvm.functions.Function1;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ PinActionDispatcher f$0;
    public final /* synthetic */ PinNode f$1;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda5(PinActionDispatcher pinActionDispatcher, PinNode pinNode) {
        this.f$0 = pinActionDispatcher;
        this.f$1 = pinNode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return PinActionDispatcher.openInlinePopup$lambda$25(this.f$0, this.f$1, ((Boolean) obj).booleanValue());
    }
}
