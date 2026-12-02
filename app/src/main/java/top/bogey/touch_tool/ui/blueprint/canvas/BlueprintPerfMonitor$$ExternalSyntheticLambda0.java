package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.FrameMetrics;
import android.view.Window;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintPerfMonitor$$ExternalSyntheticLambda0 implements Window.OnFrameMetricsAvailableListener {
    public final /* synthetic */ BlueprintPerfMonitor f$0;

    public /* synthetic */ BlueprintPerfMonitor$$ExternalSyntheticLambda0(BlueprintPerfMonitor blueprintPerfMonitor) {
        this.f$0 = blueprintPerfMonitor;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        BlueprintPerfMonitor.attach$lambda$0(this.f$0, window, frameMetrics, i);
    }
}
