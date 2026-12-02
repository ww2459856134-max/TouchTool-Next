package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ PinActionDispatcher f$0;
    public final /* synthetic */ CardNode f$1;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda9(PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = pinActionDispatcher;
        this.f$1 = cardNode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return PinActionDispatcher.dispatchCardButton$lambda$4(this.f$0, this.f$1);
    }
}
