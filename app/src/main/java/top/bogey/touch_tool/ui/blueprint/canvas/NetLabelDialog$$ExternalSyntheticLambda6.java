package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class NetLabelDialog$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ BottomSheetDialog f$0;
    public final /* synthetic */ View f$1;
    public final /* synthetic */ BlueprintScene f$2;
    public final /* synthetic */ CardNode f$3;
    public final /* synthetic */ PinNode f$4;
    public final /* synthetic */ Function0 f$5;

    public /* synthetic */ NetLabelDialog$$ExternalSyntheticLambda6(BottomSheetDialog bottomSheetDialog, View view, BlueprintScene blueprintScene, CardNode cardNode, PinNode pinNode, Function0 function0) {
        this.f$0 = bottomSheetDialog;
        this.f$1 = view;
        this.f$2 = blueprintScene;
        this.f$3 = cardNode;
        this.f$4 = pinNode;
        this.f$5 = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NetLabelDialog.showNetInspectorSheet$lambda$51$lambda$50(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, view);
    }
}
