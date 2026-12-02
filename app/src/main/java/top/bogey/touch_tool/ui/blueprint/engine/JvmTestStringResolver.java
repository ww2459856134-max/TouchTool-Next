package top.bogey.touch_tool.ui.blueprint.engine;

import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.base.Identity;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinType;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.utils.AppUtil;

/* JADX INFO: compiled from: CardLayoutEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\u0015\u001a\u00060\u0016j\u0002`\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010 \u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u001eH\u0016J\b\u0010$\u001a\u00020\u0005H\u0016J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001eH\u0016J\b\u0010'\u001a\u00020\u0005H\u0016J\b\u0010(\u001a\u00020\u0005H\u0016¨\u0006)"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/JvmTestStringResolver;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintStringResolver;", "<init>", "()V", "getActionTitle", "", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "getActionIcon", "", "getCardKind", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardKind;", "getPinTitle", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "getPinTypeDisplayName", "pinBase", "Ltop/bogey/touch_tool/bean/pin/pin_objects/PinBase;", "checkAction", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "outMsg", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "formatDate", "millis", "", "formatTime", "formatDuration", "isPreviewSupported", "", "isTrialSupported", "getExecuteTaskTitle", "taskId", "getBoolText", "value", "getPickImageText", "getTouchText", "recorded", "getAppEmptyText", "getExecuteDefaultTitle", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class JvmTestStringResolver implements BlueprintStringResolver {
    public static final JvmTestStringResolver INSTANCE = new JvmTestStringResolver();

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public int checkAction(Task task, Action action, StringBuilder outMsg) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(outMsg, "outMsg");
        return 0;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public int getActionIcon(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return 0;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public boolean isPreviewSupported(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return false;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public boolean isTrialSupported(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return false;
    }

    JvmTestStringResolver() {
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getActionTitle(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        String title = null;
        try {
            Field declaredField = Identity.class.getDeclaredField("title");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(action);
            if (obj instanceof String) title = (String) obj;
        } catch (Throwable ignored) {
        }
        return (title == null || title.length() == 0) ? action.getType().name() : title;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public CardKind getCardKind(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return CardLayoutEngineKt.resolveCardKindByActionType(action);
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getPinTitle(Pin pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        try {
            Field declaredField = Identity.class.getDeclaredField("title");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(pin);
            if (obj instanceof String && !((String) obj).isEmpty()) return (String) obj;
        } catch (Throwable ignored) {
        }
        return pin.getTitle();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getPinTypeDisplayName(PinBase pinBase) {
        PinType type;
        String strName;
        return (pinBase == null || (type = pinBase.getType()) == null || (strName = type.name()) == null) ? "" : strName;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String formatDate(long millis) {
        return String.valueOf(millis);
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String formatTime(long millis) {
        return String.valueOf(millis);
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String formatDuration(long millis) {
        return millis + "ms";
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getExecuteTaskTitle(Task task, String taskId) {
        Intrinsics.checkNotNullParameter(task, "task");
        return taskId == null ? "" : taskId;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getBoolText(boolean value) {
        return value ? "ON" : "OFF";
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getPickImageText() {
        return "Image";
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getTouchText(boolean recorded) {
        return recorded ? "Path" : "Empty";
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getAppEmptyText() {
        return "App";
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getExecuteDefaultTitle() {
        return "Exec";
    }
}
