package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.bean.action.Action;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$$ExternalSyntheticLambda13 implements View.OnClickListener {
    public final /* synthetic */ Action f$0;
    public final /* synthetic */ Function0 f$1;

    public /* synthetic */ CardInspectorBottomSheet$$ExternalSyntheticLambda13(Action action, Function0 function0) {
        this.f$0 = action;
        this.f$1 = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.addCreateListButtons$lambda$39$lambda$38(this.f$0, this.f$1, view);
    }
}
