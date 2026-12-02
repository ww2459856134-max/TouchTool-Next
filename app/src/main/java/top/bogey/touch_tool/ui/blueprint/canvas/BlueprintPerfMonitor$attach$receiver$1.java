package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintPerfMonitor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfMonitor$attach$receiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintPerfMonitor$attach$receiver$1 extends BroadcastReceiver {
    final /* synthetic */ Function0<Unit> $onConfigChanged;
    final /* synthetic */ BlueprintPerfMonitor this$0;

    BlueprintPerfMonitor$attach$receiver$1(BlueprintPerfMonitor blueprintPerfMonitor, Function0<Unit> function0) {
        this.this$0 = blueprintPerfMonitor;
        this.$onConfigChanged = function0;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !Intrinsics.areEqual(intent.getAction(), BlueprintPerfMonitor.ACTION_PERF_CONFIG)) {
            return;
        }
        boolean zApplyFromIntent = this.this$0.getConfig().applyFromIntent(intent);
        this.this$0.emit("CONFIG_UPDATED changed=" + zApplyFromIntent);
        if (zApplyFromIntent) {
            this.$onConfigChanged.invoke();
        }
    }
}
