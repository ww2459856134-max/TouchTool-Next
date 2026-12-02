package top.bogey.touch_tool.ui.blueprint.canvas;

import com.google.android.material.button.MaterialButton;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.PinInfo;
import top.bogey.touch_tool.bean.task.Task;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ MaterialButton f$0;
    public final /* synthetic */ Action f$1;
    public final /* synthetic */ Task f$2;
    public final /* synthetic */ Function0 f$3;

    public /* synthetic */ CardInspectorBottomSheet$$ExternalSyntheticLambda9(MaterialButton materialButton, Action action, Task task, Function0 function0) {
        this.f$0 = materialButton;
        this.f$1 = action;
        this.f$2 = task;
        this.f$3 = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return CardInspectorBottomSheet.addCreateListButtons$lambda$35$lambda$34(this.f$0, this.f$1, this.f$2, this.f$3, (PinInfo) obj);
    }
}
