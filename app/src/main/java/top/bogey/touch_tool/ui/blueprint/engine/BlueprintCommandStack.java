package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintCommandStack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0003J\u0006\u0010\u0015\u001a\u00020\u0003J\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintCommandStack;", "", "maxDepth", "", "<init>", "(I)V", "undoStack", "Lkotlin/collections/ArrayDeque;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintCommand;", "redoStack", "onStackChanged", "Lkotlin/Function0;", "", "getOnStackChanged", "()Lkotlin/jvm/functions/Function0;", "setOnStackChanged", "(Lkotlin/jvm/functions/Function0;)V", "canUndo", "", "canRedo", "undoSize", "redoSize", "push", "command", "undo", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "redo", "clear", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintCommandStack {
    final int maxDepth;
    Function0<Unit> onStackChanged;
    final ArrayDeque<BlueprintCommand> redoStack;
    final ArrayDeque<BlueprintCommand> undoStack;

    public BlueprintCommandStack() {
        this(0, 1, null);
    }

    public BlueprintCommandStack(int i) {
        this.maxDepth = i;
        this.undoStack = new ArrayDeque<>();
        this.redoStack = new ArrayDeque<>();
    }

    public /* synthetic */ BlueprintCommandStack(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 50 : i);
    }

    public final Function0<Unit> getOnStackChanged() {
        return this.onStackChanged;
    }

    public final void setOnStackChanged(Function0<Unit> function0) {
        this.onStackChanged = function0;
    }

    public final boolean canUndo() {
        return !this.undoStack.isEmpty();
    }

    public final boolean canRedo() {
        return !this.redoStack.isEmpty();
    }

    public final int undoSize() {
        return this.undoStack.size();
    }

    public final int redoSize() {
        return this.redoStack.size();
    }

    public final void push(BlueprintCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.undoStack.addLast(command);
        while (this.undoStack.size() > this.maxDepth) {
            this.undoStack.removeFirst();
        }
        this.redoStack.clear();
        Function0<Unit> function0 = this.onStackChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean undo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.undoStack.isEmpty()) {
            return false;
        }
        BlueprintCommand blueprintCommandRemoveLast = this.undoStack.removeLast();
        blueprintCommandRemoveLast.undo(scene);
        this.redoStack.addLast(blueprintCommandRemoveLast);
        Function0<Unit> function0 = this.onStackChanged;
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    public final boolean redo(BlueprintScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.redoStack.isEmpty()) {
            return false;
        }
        BlueprintCommand blueprintCommandRemoveLast = this.redoStack.removeLast();
        blueprintCommandRemoveLast.redo(scene);
        this.undoStack.addLast(blueprintCommandRemoveLast);
        Function0<Unit> function0 = this.onStackChanged;
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    public final void clear() {
        this.undoStack.clear();
        this.redoStack.clear();
        Function0<Unit> function0 = this.onStackChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
