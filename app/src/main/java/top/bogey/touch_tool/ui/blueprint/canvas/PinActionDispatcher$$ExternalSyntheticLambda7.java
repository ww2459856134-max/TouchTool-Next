package top.bogey.touch_tool.ui.blueprint.canvas;

import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.utils.callback.StringResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda7 implements StringResultCallback {
    public final /* synthetic */ Action f$0;
    public final /* synthetic */ PinActionDispatcher f$1;
    public final /* synthetic */ CardNode f$2;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda7(Action action, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = action;
        this.f$1 = pinActionDispatcher;
        this.f$2 = cardNode;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(String str) {
        PinActionDispatcher.dispatchCardButton$lambda$0(this.f$0, this.f$1, this.f$2, str);
    }
}
