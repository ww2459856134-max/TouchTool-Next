package top.bogey.touch_tool.ui.blueprint;

import java.util.function.Consumer;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.task.Task;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda36 implements Consumer {
    public final /* synthetic */ Task f$0;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda36(Task task) {
        this.f$0 = task;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.addAction((Action) obj);
    }
}
