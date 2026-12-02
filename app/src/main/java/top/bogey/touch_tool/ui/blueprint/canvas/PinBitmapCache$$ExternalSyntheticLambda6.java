package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinBitmapCache$$ExternalSyntheticLambda6 implements ThreadFactory {
    public final /* synthetic */ PinBitmapCache f$0;

    public /* synthetic */ PinBitmapCache$$ExternalSyntheticLambda6(PinBitmapCache pinBitmapCache) {
        this.f$0 = pinBitmapCache;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return PinBitmapCache.decodeExecutor$lambda$1(this.f$0, runnable);
    }
}
