package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class NetLabelDialog$$ExternalSyntheticLambda8 implements View.OnClickListener {
    public final /* synthetic */ TextInputEditText f$0;
    public final /* synthetic */ Context f$1;
    public final /* synthetic */ BlueprintScene f$2;
    public final /* synthetic */ Pin f$3;
    public final /* synthetic */ Function0 f$4;
    public final /* synthetic */ BottomSheetDialog f$5;
    public final /* synthetic */ PinNode f$6;
    public final /* synthetic */ CardNode f$7;

    public /* synthetic */ NetLabelDialog$$ExternalSyntheticLambda8(TextInputEditText textInputEditText, Context context, BlueprintScene blueprintScene, Pin pin, Function0 function0, BottomSheetDialog bottomSheetDialog, PinNode pinNode, CardNode cardNode) {
        this.f$0 = textInputEditText;
        this.f$1 = context;
        this.f$2 = blueprintScene;
        this.f$3 = pin;
        this.f$4 = function0;
        this.f$5 = bottomSheetDialog;
        this.f$6 = pinNode;
        this.f$7 = cardNode;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NetLabelDialog.showAssignDialog$lambda$17$lambda$16(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, view);
    }
}
