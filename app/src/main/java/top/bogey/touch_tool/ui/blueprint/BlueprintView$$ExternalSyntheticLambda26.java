package top.bogey.touch_tool.ui.blueprint;

import android.view.View;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda26 implements View.OnClickListener {
    public final /* synthetic */ BlueprintView f$0;
    public final /* synthetic */ List f$1;
    public final /* synthetic */ AtomicInteger f$2;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda26(BlueprintView blueprintView, List list, AtomicInteger atomicInteger) {
        this.f$0 = blueprintView;
        this.f$1 = list;
        this.f$2 = atomicInteger;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f$0.lambda$onCreateView$10(this.f$1, this.f$2, view);
    }
}
