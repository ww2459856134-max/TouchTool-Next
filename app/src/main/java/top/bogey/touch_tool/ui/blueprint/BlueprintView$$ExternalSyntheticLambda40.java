package top.bogey.touch_tool.ui.blueprint;

import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.utils.callback.ResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda40 implements ResultCallback {
    public final /* synthetic */ BlueprintView f$0;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda40(BlueprintView blueprintView) {
        this.f$0 = blueprintView;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(Object obj) {
        this.f$0.lambda$onCreateView$22((Action) obj);
    }
}
