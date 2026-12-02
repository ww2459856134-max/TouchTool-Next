package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.button.MaterialButton;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.task.Variable;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ MaterialButton f$0;
    public final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter f$1;
    public final /* synthetic */ Variable f$2;
    public final /* synthetic */ Pin f$3;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda1(MaterialButton materialButton, CardInspectorBottomSheet.InspectorAdapter inspectorAdapter, Variable variable, Pin pin) {
        this.f$0 = materialButton;
        this.f$1 = inspectorAdapter;
        this.f$2 = variable;
        this.f$3 = pin;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.InspectorAdapter.bindCustomTypeBar$lambda$25$lambda$24(this.f$0, this.f$1, this.f$2, this.f$3, view);
    }
}
