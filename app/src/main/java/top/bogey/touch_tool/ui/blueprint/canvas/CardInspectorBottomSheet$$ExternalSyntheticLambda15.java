package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import top.bogey.touch_tool.bean.action.Action;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$$ExternalSyntheticLambda15 implements View.OnClickListener {
    public final /* synthetic */ Action f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ Function0 f$2;
    public final /* synthetic */ ArrayList f$3;
    public final /* synthetic */ Ref.ObjectRef f$4;

    public /* synthetic */ CardInspectorBottomSheet$$ExternalSyntheticLambda15(Action action, boolean z, Function0 function0, ArrayList arrayList, Ref.ObjectRef objectRef) {
        this.f$0 = action;
        this.f$1 = z;
        this.f$2 = function0;
        this.f$3 = arrayList;
        this.f$4 = objectRef;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.show$lambda$8$lambda$7(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, view);
    }
}
