package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class NetLabelDialog$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ BlueprintScene f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ String f$2;
    public final /* synthetic */ Function0 f$3;
    public final /* synthetic */ BottomSheetDialog f$4;

    public /* synthetic */ NetLabelDialog$$ExternalSyntheticLambda7(BlueprintScene blueprintScene, Pin pin, String str, Function0 function0, BottomSheetDialog bottomSheetDialog) {
        this.f$0 = blueprintScene;
        this.f$1 = pin;
        this.f$2 = str;
        this.f$3 = function0;
        this.f$4 = bottomSheetDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NetLabelDialog.showAssignDialog$lambda$12$lambda$11(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, view);
    }
}
