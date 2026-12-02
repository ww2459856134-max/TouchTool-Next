package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.DialogInterface;
import java.util.Map;
import kotlin.jvm.internal.Ref;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda32 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ Ref.BooleanRef f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ Map f$2;
    public final /* synthetic */ BlueprintCanvasView f$3;
    public final /* synthetic */ Pin f$4;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda32(Ref.BooleanRef booleanRef, boolean z, Map map, BlueprintCanvasView blueprintCanvasView, Pin pin) {
        this.f$0 = booleanRef;
        this.f$1 = z;
        this.f$2 = map;
        this.f$3 = blueprintCanvasView;
        this.f$4 = pin;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        BlueprintCanvasView.showActionSelectorForDroppedPin$lambda$36(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, dialogInterface);
    }
}
