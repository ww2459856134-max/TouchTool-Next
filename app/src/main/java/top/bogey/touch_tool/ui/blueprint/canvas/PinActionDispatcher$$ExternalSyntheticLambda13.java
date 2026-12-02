package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda13 implements Function2 {
    public final /* synthetic */ PinActionDispatcher f$0;
    public final /* synthetic */ CardNode f$1;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda13(PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = pinActionDispatcher;
        this.f$1 = cardNode;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return PinActionDispatcher.dispatchPinWidget$lambda$16(this.f$0, this.f$1, (Pin) obj, (Function0) obj2);
    }
}
