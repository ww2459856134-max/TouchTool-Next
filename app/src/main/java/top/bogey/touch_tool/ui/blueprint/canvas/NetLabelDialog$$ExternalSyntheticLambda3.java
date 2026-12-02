package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.functions.Function1;
import top.bogey.touch_tool.bean.action.Action;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class NetLabelDialog$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ BottomSheetDialog f$0;
    public final /* synthetic */ Function1 f$1;
    public final /* synthetic */ Action f$2;

    public /* synthetic */ NetLabelDialog$$ExternalSyntheticLambda3(BottomSheetDialog bottomSheetDialog, Function1 function1, Action action) {
        this.f$0 = bottomSheetDialog;
        this.f$1 = function1;
        this.f$2 = action;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NetLabelDialog.showNetInspectorSheet$lambda$42$lambda$41(this.f$0, this.f$1, this.f$2, view);
    }
}
