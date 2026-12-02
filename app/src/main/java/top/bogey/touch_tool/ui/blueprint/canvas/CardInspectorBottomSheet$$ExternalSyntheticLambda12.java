package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.task.Task;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$$ExternalSyntheticLambda12 implements View.OnClickListener {
    public final /* synthetic */ MaterialButton f$0;
    public final /* synthetic */ Action f$1;
    public final /* synthetic */ Task f$2;
    public final /* synthetic */ Function0 f$3;
    public final /* synthetic */ Context f$4;
    public final /* synthetic */ Map f$5;

    public /* synthetic */ CardInspectorBottomSheet$$ExternalSyntheticLambda12(MaterialButton materialButton, Action action, Task task, Function0 function0, Context context, Map map) {
        this.f$0 = materialButton;
        this.f$1 = action;
        this.f$2 = task;
        this.f$3 = function0;
        this.f$4 = context;
        this.f$5 = map;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.addCreateListButtons$lambda$35(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, view);
    }
}
