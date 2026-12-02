package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.Map;
import kotlin.jvm.internal.Ref;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.utils.callback.ResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintCanvasView$$ExternalSyntheticLambda31 implements ResultCallback {
    public final /* synthetic */ Ref.BooleanRef f$0;
    public final /* synthetic */ BlueprintCanvasView f$1;
    public final /* synthetic */ float f$2;
    public final /* synthetic */ float f$3;
    public final /* synthetic */ Task f$4;
    public final /* synthetic */ Pin f$5;
    public final /* synthetic */ boolean f$6;
    public final /* synthetic */ Pin f$7;
    public final /* synthetic */ Map f$8;

    public /* synthetic */ BlueprintCanvasView$$ExternalSyntheticLambda31(Ref.BooleanRef booleanRef, BlueprintCanvasView blueprintCanvasView, float f, float f2, Task task, Pin pin, boolean z, Pin pin2, Map map) {
        this.f$0 = booleanRef;
        this.f$1 = blueprintCanvasView;
        this.f$2 = f;
        this.f$3 = f2;
        this.f$4 = task;
        this.f$5 = pin;
        this.f$6 = z;
        this.f$7 = pin2;
        this.f$8 = map;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(Object obj) {
        BlueprintCanvasView.showActionSelectorForDroppedPin$lambda$35(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (Action) obj);
    }
}
