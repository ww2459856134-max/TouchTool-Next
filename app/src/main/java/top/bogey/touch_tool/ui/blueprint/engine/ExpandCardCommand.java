package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.action.Action;

/* JADX INFO: compiled from: BlueprintCommandStack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/ExpandCardCommand;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintCommand;", "actionId", "", "oldType", "Ltop/bogey/touch_tool/bean/action/Action$ExpandType;", "newType", "<init>", "(Ljava/lang/String;Ltop/bogey/touch_tool/bean/action/Action$ExpandType;Ltop/bogey/touch_tool/bean/action/Action$ExpandType;)V", "undo", "", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "redo", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class ExpandCardCommand implements BlueprintCommand {
    final String actionId;
    final Action.ExpandType newType;
    final Action.ExpandType oldType;

    public ExpandCardCommand(String actionId, Action.ExpandType oldType, Action.ExpandType newType) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(oldType, "oldType");
        Intrinsics.checkNotNullParameter(newType, "newType");
        this.actionId = actionId;
        this.oldType = oldType;
        this.newType = newType;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintCommand
    public void undo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        scene.setCardExpandInternal(this.actionId, this.oldType);
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintCommand
    public void redo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        scene.setCardExpandInternal(this.actionId, this.newType);
    }
}
