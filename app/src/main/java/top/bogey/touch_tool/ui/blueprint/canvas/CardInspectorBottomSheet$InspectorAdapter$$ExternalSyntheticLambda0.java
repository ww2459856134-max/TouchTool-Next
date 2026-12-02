package top.bogey.touch_tool.ui.blueprint.canvas;

import com.google.android.material.button.MaterialButton;
import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ MaterialButton f$0;
    public final /* synthetic */ Pin f$1;
    public final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter f$2;

    public /* synthetic */ CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda0(MaterialButton materialButton, Pin pin, CardInspectorBottomSheet.InspectorAdapter inspectorAdapter) {
        this.f$0 = materialButton;
        this.f$1 = pin;
        this.f$2 = inspectorAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return CardInspectorBottomSheet.InspectorAdapter.onBindViewHolder$lambda$12$lambda$11$lambda$10(this.f$0, this.f$1, this.f$2);
    }
}
