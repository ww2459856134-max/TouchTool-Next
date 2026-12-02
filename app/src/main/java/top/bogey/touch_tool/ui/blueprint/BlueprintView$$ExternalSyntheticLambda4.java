package top.bogey.touch_tool.ui.blueprint;

import com.google.android.material.button.MaterialButton;
import java.util.List;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda4 implements MaterialButton.OnCheckedChangeListener {
    public final /* synthetic */ BlueprintView f$0;
    public final /* synthetic */ List f$1;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda4(BlueprintView blueprintView, List list) {
        this.f$0 = blueprintView;
        this.f$1 = list;
    }

    @Override // com.google.android.material.button.MaterialButton.OnCheckedChangeListener
    public final void onCheckedChanged(MaterialButton materialButton, boolean z) {
        this.f$0.lambda$onCreateView$14(this.f$1, materialButton, z);
    }
}
