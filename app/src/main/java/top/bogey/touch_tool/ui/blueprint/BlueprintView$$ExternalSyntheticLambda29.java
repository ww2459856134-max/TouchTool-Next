package top.bogey.touch_tool.ui.blueprint;

import java.util.Map;
import top.bogey.touch_tool.bean.task.Task;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda29 implements Runnable {
    public final /* synthetic */ BlueprintView f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ Task f$2;
    public final /* synthetic */ Map f$3;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda29(BlueprintView blueprintView, boolean z, Task task, Map map) {
        this.f$0 = blueprintView;
        this.f$1 = z;
        this.f$2 = task;
        this.f$3 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onCreateView$24(this.f$1, this.f$2, this.f$3);
    }
}
