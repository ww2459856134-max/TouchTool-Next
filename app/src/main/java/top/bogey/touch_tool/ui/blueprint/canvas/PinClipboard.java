package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinObject;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.utils.AppUtil;

/* JADX INFO: compiled from: PinClipboard.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/PinClipboard;", "", "<init>", "()V", "copiedValue", "Ltop/bogey/touch_tool/bean/pin/pin_objects/PinObject;", "hasValue", "", "canPasteTo", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "copyFrom", "pasteInto", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "clear", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class PinClipboard {
    public static final PinClipboard INSTANCE = new PinClipboard();
    static PinObject copiedValue;

    PinClipboard() {
    }

    public final boolean hasValue() {
        return copiedValue != null;
    }

    public final boolean canPasteTo(Pin pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        PinObject pinObject = copiedValue;
        if (pinObject == null) {
            return false;
        }
        return pin.isSameClass(pinObject);
    }

    public final boolean copyFrom(Pin pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        PinObject pinObject = (PinObject) pin.getValue();
        if (pinObject == null) {
            return false;
        }
        PinBase pinBaseCopy = pinObject.copy();
        PinObject pinObject2 = pinBaseCopy instanceof PinObject ? (PinObject) pinBaseCopy : null;
        copiedValue = pinObject2;
        return pinObject2 != null;
    }

    public final boolean pasteInto(Task task, Pin pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        PinObject pinObject = copiedValue;
        if (pinObject == null) {
            return false;
        }
        PinObject pinObject2 = pinObject;
        if (!pin.isSameClass(pinObject2)) {
            return false;
        }
        PinObject pinObject3 = (PinObject) pin.getValue();
        if (pinObject3 != null) {
            pinObject3.sync(pinObject2);
        }
        pin.notifyValueUpdated(task);
        copiedValue = null;
        return true;
    }

    public final void clear() {
        copiedValue = null;
    }
}
