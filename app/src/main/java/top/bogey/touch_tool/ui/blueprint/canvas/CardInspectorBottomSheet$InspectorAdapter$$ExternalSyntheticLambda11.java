package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import com.google.android.material.button.MaterialButton;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda11 implements View.OnClickListener {
    public final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ CardInspectorBottomSheet.RowItem f$2;
    public final /* synthetic */ MaterialButton f$3;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda11(CardInspectorBottomSheet.InspectorAdapter inspectorAdapter, Pin pin, CardInspectorBottomSheet.RowItem rowItem, MaterialButton materialButton) {
        this.f$0 = inspectorAdapter;
        this.f$1 = pin;
        this.f$2 = rowItem;
        this.f$3 = materialButton;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.InspectorAdapter.onBindViewHolder$lambda$12$lambda$11(this.f$0, this.f$1, this.f$2, this.f$3, view);
    }
}
