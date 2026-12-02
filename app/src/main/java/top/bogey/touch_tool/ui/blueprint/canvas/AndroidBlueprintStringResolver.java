package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.ActionCheckResult;
import top.bogey.touch_tool.bean.action.ActionInfo;
import top.bogey.touch_tool.bean.action.PreviewableAction;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.PinInfo;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.save.task.TaskSaver;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver;
import top.bogey.touch_tool.ui.blueprint.engine.CardKind;
import top.bogey.touch_tool.ui.blueprint.engine.CardLayoutEngineKt;
import top.bogey.touch_tool.utils.AppUtil;

/* JADX INFO: compiled from: BlueprintThemePalette.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J$\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000e2\n\u0010\u001c\u001a\u00060\u001dj\u0002`\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010#\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010$\u001a\u00020%2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010&\u001a\u00020%2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010'\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020%H\u0016J\b\u0010+\u001a\u00020\fH\u0016J\u0010\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020%H\u0016J\b\u0010.\u001a\u00020\fH\u0016J\b\u0010/\u001a\u00020\fH\u0016R\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/AndroidBlueprintStringResolver;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintStringResolver;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "checkResult", "Ltop/bogey/touch_tool/bean/action/ActionCheckResult;", "getActionTitle", "", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "getActionIcon", "", "getCardKind", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardKind;", "getPinTitle", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "getPinTypeDisplayName", "pinBase", "Ltop/bogey/touch_tool/bean/pin/pin_objects/PinBase;", "checkAction", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "outMsg", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "formatDate", "millis", "", "formatTime", "formatDuration", "isPreviewSupported", "", "isTrialSupported", "getExecuteTaskTitle", "taskId", "getBoolText", "value", "getPickImageText", "getTouchText", "recorded", "getAppEmptyText", "getExecuteDefaultTitle", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class AndroidBlueprintStringResolver implements BlueprintStringResolver {
    final Context appContext;
    final ActionCheckResult checkResult;

    /* JADX INFO: compiled from: BlueprintThemePalette.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 0)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActionCheckResult.ResultType.values().length];
            try {
                iArr[ActionCheckResult.ResultType.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActionCheckResult.ResultType.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AndroidBlueprintStringResolver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
        this.checkResult = new ActionCheckResult();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getActionTitle(Action action) {
        String title;
        Intrinsics.checkNotNullParameter(action, "action");
        String title2 = action.getTitle();
        String str = title2;
        if (str != null && str.length() != 0) {
            return title2;
        }
        ActionInfo actionInfo = ActionInfo.getActionInfo(action.getType());
        return (actionInfo == null || (title = actionInfo.getTitle()) == null) ? action.getType().name() : title;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public int getActionIcon(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ActionInfo actionInfo = ActionInfo.getActionInfo(action.getType());
        if (actionInfo != null) {
            return actionInfo.getIcon();
        }
        return 0;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public CardKind getCardKind(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return CardLayoutEngineKt.resolveCardKindByActionType(action);
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getPinTitle(Pin pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        String title = pin.getTitle();
        return title == null ? "" : title;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getPinTypeDisplayName(PinBase pinBase) {
        PinInfo pinInfo;
        String title;
        return (pinBase == null || (pinInfo = PinInfo.getPinInfo(pinBase)) == null || (title = pinInfo.getTitle()) == null) ? "" : title;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public int checkAction(Task task, Action action, StringBuilder outMsg) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(outMsg, "outMsg");
        ActionCheckResult actionCheckResult = new ActionCheckResult();
        action.check(actionCheckResult, task);
        ActionCheckResult.Result importantResult = actionCheckResult.getImportantResult();
        if (importantResult == null) {
            return 0;
        }
        outMsg.append(this.appContext.getString(importantResult.msg()));
        ActionCheckResult.ResultType resultTypeType = importantResult.type();
        int i = resultTypeType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[resultTypeType.ordinal()];
        if (i != 1) {
            return i != 2 ? 1 : 2;
        }
        return 3;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String formatDate(long millis) {
        String date = AppUtil.formatDate(this.appContext, millis, true);
        Intrinsics.checkNotNullExpressionValue(date, "formatDate(...)");
        return date;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String formatTime(long millis) {
        String time = AppUtil.formatTime(this.appContext, millis, true);
        Intrinsics.checkNotNullExpressionValue(time, "formatTime(...)");
        return time;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String formatDuration(long millis) {
        String duration = AppUtil.formatDuration(this.appContext, millis);
        Intrinsics.checkNotNullExpressionValue(duration, "formatDuration(...)");
        return duration;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public boolean isPreviewSupported(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action instanceof PreviewableAction;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public boolean isTrialSupported(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action instanceof ExecuteAction;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getExecuteTaskTitle(Task task, String taskId) {
        Task taskUpFindTask;
        String title;
        Intrinsics.checkNotNullParameter(task, "task");
        String str = taskId;
        return (str == null || str.length() == 0 || (taskUpFindTask = TaskSaver.getInstance().upFindTask(task, taskId)) == null || (title = taskUpFindTask.getTitle()) == null) ? "" : title;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getBoolText(boolean value) {
        String string = this.appContext.getString(value ? R.string.blueprint_pin_on : R.string.blueprint_pin_off);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getPickImageText() {
        String string = this.appContext.getString(R.string.blueprint_pin_pick_image);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getTouchText(boolean recorded) {
        String string = this.appContext.getString(recorded ? R.string.blueprint_pin_touch_recorded : R.string.blueprint_pin_touch_empty);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getAppEmptyText() {
        String string = this.appContext.getString(R.string.blueprint_pin_app_empty);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintStringResolver
    public String getExecuteDefaultTitle() {
        String string = this.appContext.getString(R.string.pin_execute);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
