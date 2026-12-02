package top.bogey.touch_tool.ui.blueprint.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.action.Action;

/* JADX INFO: compiled from: BlueprintCommandStack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/RemoveActionsCommand;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintCommand;", "removedActions", "", "Ltop/bogey/touch_tool/bean/action/Action;", "restoredLinks", "Ltop/bogey/touch_tool/ui/blueprint/engine/LinkEndpointPair;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "undo", "", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "redo", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class RemoveActionsCommand implements BlueprintCommand {
    final List<Action> removedActions;
    final List<LinkEndpointPair> restoredLinks;

    /* JADX WARN: Multi-variable type inference failed */
    public RemoveActionsCommand(List<Action> removedActions, List<LinkEndpointPair> restoredLinks) {
        Intrinsics.checkNotNullParameter(removedActions, "removedActions");
        Intrinsics.checkNotNullParameter(restoredLinks, "restoredLinks");
        this.removedActions = removedActions;
        this.restoredLinks = restoredLinks;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintCommand
    public void undo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        scene.restoreActionsInternal$touchtool_release(this.removedActions, this.restoredLinks);
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintCommand
    public void redo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        List<Action> list = this.removedActions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<Action> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Action) it.next()).getId());
        }
        scene.removeActionsInternal$touchtool_release(arrayList, false);
    }
}
