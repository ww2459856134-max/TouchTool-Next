package top.bogey.touch_tool.ui.blueprint.canvas;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda24 implements Runnable {
    public final /* synthetic */ BlueprintCanvasView f$0;
    public final /* synthetic */ String f$1;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda24(BlueprintCanvasView blueprintCanvasView, String str) {
        this.f$0 = blueprintCanvasView;
        this.f$1 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.focusCard(this.f$1);
    }
}
