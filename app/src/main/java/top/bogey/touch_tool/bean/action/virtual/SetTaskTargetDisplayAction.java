package top.bogey.touch_tool.bean.action.virtual;

import com.google.gson.JsonObject;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.bean.save.setting.SettingSaver;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/**
 * 设置任务的识别/点击/截图目标屏。编号 0 表示切回主屏。
 * 任务里所有找图、OCR、点击、控件操作都会路由到这块屏。
 */
public class SetTaskTargetDisplayAction extends ExecuteAction {
    private final transient Pin displayIdPin = new Pin(new PinInteger(0), R.string.vd_pin_display_id_0);
    private final transient Pin elsePin = new Pin(new PinExecute(), R.string.vd_pin_fail, true);

    public SetTaskTargetDisplayAction() {
        super(ActionType.VD_SET_TARGET);
        addPins(displayIdPin, elsePin);
    }

    public SetTaskTargetDisplayAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(displayIdPin, elsePin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        int displayId = ((PinInteger) getPinValue(runnable, displayIdPin)).intValue();
        // 非主屏且屏不存在视为失败，避免任务整体静默回落主屏
        if (displayId != 0 && ShizukuVirtualDisplayManager.getSession(displayId) == null) {
            executeNext(runnable, elsePin);
            return;
        }
        SettingSaver.TARGET_DISPLAY_ID.set(displayId);
        executeNext(runnable, outPin);
    }
}
