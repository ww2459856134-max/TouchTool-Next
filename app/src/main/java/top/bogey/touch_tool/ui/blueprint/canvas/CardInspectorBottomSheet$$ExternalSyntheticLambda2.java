package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import top.bogey.touch_tool.bean.action.Action;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ Action f$0;
    public final /* synthetic */ Function0 f$1;
    public final /* synthetic */ ArrayList f$2;
    public final /* synthetic */ Ref.ObjectRef f$3;

    public /* synthetic */ CardInspectorBottomSheet$$ExternalSyntheticLambda2(Action action, Function0 function0, ArrayList arrayList, Ref.ObjectRef objectRef) {
        this.f$0 = action;
        this.f$1 = function0;
        this.f$2 = arrayList;
        this.f$3 = objectRef;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.show$lambda$14$lambda$13(this.f$0, this.f$1, this.f$2, this.f$3, view);
    }
}
