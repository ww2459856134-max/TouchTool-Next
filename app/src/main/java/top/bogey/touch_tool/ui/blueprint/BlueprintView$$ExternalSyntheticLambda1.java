package top.bogey.touch_tool.ui.blueprint;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ BlueprintView f$0;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda1(BlueprintView blueprintView) {
        this.f$0 = blueprintView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.scheduleAutoSave();
    }
}
