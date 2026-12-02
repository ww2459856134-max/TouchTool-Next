package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class NetLabelDialog$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ BlueprintScene f$0;
    public final /* synthetic */ PinNode f$1;
    public final /* synthetic */ Function0 f$2;
    public final /* synthetic */ BottomSheetDialog f$3;

    public /* synthetic */ NetLabelDialog$$ExternalSyntheticLambda4(BlueprintScene blueprintScene, PinNode pinNode, Function0 function0, BottomSheetDialog bottomSheetDialog) {
        this.f$0 = blueprintScene;
        this.f$1 = pinNode;
        this.f$2 = function0;
        this.f$3 = bottomSheetDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NetLabelDialog.showNetInspectorSheet$lambda$47$lambda$46(this.f$0, this.f$1, this.f$2, this.f$3, view);
    }
}
