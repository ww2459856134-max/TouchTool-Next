package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.View;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda13 implements View.OnClickListener {
    public final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter f$0;
    public final /* synthetic */ Pin f$1;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda13(CardInspectorBottomSheet.InspectorAdapter inspectorAdapter, Pin pin) {
        this.f$0 = inspectorAdapter;
        this.f$1 = pin;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInspectorBottomSheet.InspectorAdapter.onBindViewHolder$lambda$17$lambda$16(this.f$0, this.f$1, view);
    }
}
