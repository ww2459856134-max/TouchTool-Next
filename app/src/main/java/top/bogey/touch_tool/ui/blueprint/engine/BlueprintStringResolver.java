package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.utils.AppUtil;

/* JADX INFO: compiled from: CardLayoutEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J$\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u001cH&J\b\u0010\"\u001a\u00020\u0003H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u001cH&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006'À\u0006\u0001"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintStringResolver;", "", "getActionTitle", "", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "getActionIcon", "", "getCardKind", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardKind;", "getPinTitle", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "getPinTypeDisplayName", "pinBase", "Ltop/bogey/touch_tool/bean/pin/pin_objects/PinBase;", "checkAction", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "outMsg", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "formatDate", "millis", "", "formatTime", "formatDuration", "isPreviewSupported", "", "isTrialSupported", "getExecuteTaskTitle", "taskId", "getBoolText", "value", "getPickImageText", "getTouchText", "recorded", "getAppEmptyText", "getExecuteDefaultTitle", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public interface BlueprintStringResolver {
    int checkAction(Task task, Action action, StringBuilder outMsg);

    String formatDate(long millis);

    String formatDuration(long millis);

    String formatTime(long millis);

    int getActionIcon(Action action);

    String getActionTitle(Action action);

    String getAppEmptyText();

    String getBoolText(boolean value);

    CardKind getCardKind(Action action);

    String getExecuteDefaultTitle();

    String getExecuteTaskTitle(Task task, String taskId);

    String getPickImageText();

    String getPinTitle(Pin pin);

    String getPinTypeDisplayName(PinBase pinBase);

    String getTouchText(boolean recorded);

    boolean isPreviewSupported(Action action);

    boolean isTrialSupported(Action action);
}
