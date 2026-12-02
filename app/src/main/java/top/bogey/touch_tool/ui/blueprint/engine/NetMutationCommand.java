package top.bogey.touch_tool.ui.blueprint.engine;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintCommandStack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/NetMutationCommand;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintCommand;", "netChanges", "", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNetChange;", "removedLinks", "Ltop/bogey/touch_tool/ui/blueprint/engine/LinkEndpointPair;", "addedLinks", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "undo", "", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "redo", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class NetMutationCommand implements BlueprintCommand {
    final List<LinkEndpointPair> addedLinks;
    final List<PinNetChange> netChanges;
    final List<LinkEndpointPair> removedLinks;

    public NetMutationCommand(List<PinNetChange> netChanges, List<LinkEndpointPair> removedLinks, List<LinkEndpointPair> addedLinks) {
        Intrinsics.checkNotNullParameter(netChanges, "netChanges");
        Intrinsics.checkNotNullParameter(removedLinks, "removedLinks");
        Intrinsics.checkNotNullParameter(addedLinks, "addedLinks");
        this.netChanges = netChanges;
        this.removedLinks = removedLinks;
        this.addedLinks = addedLinks;
    }

    public /* synthetic */ NetMutationCommand(List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3);
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintCommand
    public void undo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        scene.applyNetMutation$touchtool_release(this.netChanges, this.addedLinks, this.removedLinks, true);
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintCommand
    public void redo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        scene.applyNetMutation$touchtool_release(this.netChanges, this.removedLinks, this.addedLinks, false);
    }
}
