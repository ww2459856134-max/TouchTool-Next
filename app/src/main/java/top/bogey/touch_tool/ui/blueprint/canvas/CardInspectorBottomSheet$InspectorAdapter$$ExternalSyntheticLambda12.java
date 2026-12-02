package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda12 implements View.OnClickListener {
    public final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ CardInspectorBottomSheet.VH f$2;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda12(CardInspectorBottomSheet.InspectorAdapter inspectorAdapter, Pin pin, CardInspectorBottomSheet.VH vh) {
        this.f$0 = inspectorAdapter;
        this.f$1 = pin;
        this.f$2 = vh;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.InspectorAdapter.onBindViewHolder$lambda$15$lambda$14(this.f$0, this.f$1, this.f$2, view);
    }
}
