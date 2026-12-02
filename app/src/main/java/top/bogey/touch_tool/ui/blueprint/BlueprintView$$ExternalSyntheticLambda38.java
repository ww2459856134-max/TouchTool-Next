package top.bogey.touch_tool.ui.blueprint;

import android.view.View;
import java.util.Map;
import top.bogey.touch_tool.bean.task.Task;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda38 implements Runnable {
    public final /* synthetic */ BlueprintView f$0;
    public final /* synthetic */ Task f$1;
    public final /* synthetic */ CardLayoutHelper.CardSizeProvider f$2;
    public final /* synthetic */ View f$3;
    public final /* synthetic */ Map f$4;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda38(BlueprintView blueprintView, Task task, CardLayoutHelper.CardSizeProvider cardSizeProvider, View view, Map map) {
        this.f$0 = blueprintView;
        this.f$1 = task;
        this.f$2 = cardSizeProvider;
        this.f$3 = view;
        this.f$4 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onCreateView$25(this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
