package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$$ExternalSyntheticLambda6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ CardInspectorBottomSheet$$ExternalSyntheticLambda6(Function0 function0) {
        this.f$0 = function0;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f$0.invoke();
    }
}
