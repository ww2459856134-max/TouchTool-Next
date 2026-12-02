package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class NetLabelDialog$$ExternalSyntheticLambda9 implements View.OnClickListener {
    public final /* synthetic */ BlueprintScene f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ Function0 f$2;
    public final /* synthetic */ BottomSheetDialog f$3;

    public /* synthetic */ NetLabelDialog$$ExternalSyntheticLambda9(BlueprintScene blueprintScene, Pin pin, Function0 function0, BottomSheetDialog bottomSheetDialog) {
        this.f$0 = blueprintScene;
        this.f$1 = pin;
        this.f$2 = function0;
        this.f$3 = bottomSheetDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NetLabelDialog.showAssignDialog$lambda$21$lambda$20(this.f$0, this.f$1, this.f$2, this.f$3, view);
    }
}
