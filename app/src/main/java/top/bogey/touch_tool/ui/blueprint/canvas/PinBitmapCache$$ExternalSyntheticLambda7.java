package top.bogey.touch_tool.ui.blueprint.canvas;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinBitmapCache$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ PinBitmapCache f$0;

    public /* synthetic */ PinBitmapCache$$ExternalSyntheticLambda7(PinBitmapCache pinBitmapCache) {
        this.f$0 = pinBitmapCache;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PinBitmapCache.workerDrainRunnable$lambda$2(this.f$0);
    }
}
