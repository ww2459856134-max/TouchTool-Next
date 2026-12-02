package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.button.MaterialButton;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ Pin f$0;
    public final /* synthetic */ MaterialButton f$1;
    public final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter f$2;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda4(Pin pin, MaterialButton materialButton, CardInspectorBottomSheet.InspectorAdapter inspectorAdapter) {
        this.f$0 = pin;
        this.f$1 = materialButton;
        this.f$2 = inspectorAdapter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.InspectorAdapter.bindCustomTypeBar$lambda$33$lambda$32(this.f$0, this.f$1, this.f$2, view);
    }
}
