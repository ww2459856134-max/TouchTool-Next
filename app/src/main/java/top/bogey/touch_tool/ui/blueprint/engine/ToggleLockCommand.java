package top.bogey.touch_tool.ui.blueprint.engine;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintCommandStack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/ToggleLockCommand;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintCommand;", "actionIds", "", "", "oldStates", "", "newLocked", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "undo", "", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "redo", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class ToggleLockCommand implements BlueprintCommand {
    final List<String> actionIds;
    final boolean newLocked;
    final List<Boolean> oldStates;

    public ToggleLockCommand(List<String> actionIds, List<Boolean> oldStates, boolean z) {
        Intrinsics.checkNotNullParameter(actionIds, "actionIds");
        Intrinsics.checkNotNullParameter(oldStates, "oldStates");
        this.actionIds = actionIds;
        this.oldStates = oldStates;
        this.newLocked = z;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintCommand
    public void undo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int size = this.actionIds.size();
        for (int i = 0; i < size; i++) {
            scene.setCardLockedInternal$touchtool_release(this.actionIds.get(i), this.oldStates.get(i).booleanValue());
        }
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintCommand
    public void redo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int size = this.actionIds.size();
        for (int i = 0; i < size; i++) {
            scene.setCardLockedInternal$touchtool_release(this.actionIds.get(i), this.newLocked);
        }
    }
}
