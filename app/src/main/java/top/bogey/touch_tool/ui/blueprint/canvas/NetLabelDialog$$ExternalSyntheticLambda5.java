package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class NetLabelDialog$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ BlueprintScene f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ Function0 f$2;
    public final /* synthetic */ BottomSheetDialog f$3;
    public final /* synthetic */ Context f$4;

    public /* synthetic */ NetLabelDialog$$ExternalSyntheticLambda5(BlueprintScene blueprintScene, String str, Function0 function0, BottomSheetDialog bottomSheetDialog, Context context) {
        this.f$0 = blueprintScene;
        this.f$1 = str;
        this.f$2 = function0;
        this.f$3 = bottomSheetDialog;
        this.f$4 = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NetLabelDialog.showNetInspectorSheet$lambda$49$lambda$48(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, view);
    }
}
