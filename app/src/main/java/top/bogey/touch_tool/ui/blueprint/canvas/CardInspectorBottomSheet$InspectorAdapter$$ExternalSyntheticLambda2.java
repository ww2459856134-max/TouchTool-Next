package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.button.MaterialButton;
import java.util.Map;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.task.Variable;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ MaterialButton f$0;
    public final /* synthetic */ Variable f$1;
    public final /* synthetic */ Pin f$2;
    public final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter f$3;
    public final /* synthetic */ Map f$4;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda2(MaterialButton materialButton, Variable variable, Pin pin, CardInspectorBottomSheet.InspectorAdapter inspectorAdapter, Map map) {
        this.f$0 = materialButton;
        this.f$1 = variable;
        this.f$2 = pin;
        this.f$3 = inspectorAdapter;
        this.f$4 = map;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.InspectorAdapter.bindCustomTypeBar$lambda$28$lambda$27(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, view);
    }
}
