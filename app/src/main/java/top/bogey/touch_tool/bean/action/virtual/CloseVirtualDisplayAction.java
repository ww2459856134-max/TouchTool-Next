package top.bogey.touch_tool.bean.action.virtual;

import com.google.gson.JsonObject;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.bean.save.setting.SettingSaver;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/**
 * 关闭一块虚拟屏。关闭的屏若是当前任务目标屏，目标自动切回主屏。
 */
public class CloseVirtualDisplayAction extends ExecuteAction {
    private final transient Pin displayIdPin = new Pin(new PinInteger(), R.string.vd_pin_display_id);
    private final transient Pin elsePin = new Pin(new PinExecute(), R.string.vd_pin_fail, true);

    public CloseVirtualDisplayAction() {
        super(ActionType.VD_CLOSE);
        addPins(displayIdPin, elsePin);
    }

    public CloseVirtualDisplayAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(displayIdPin, elsePin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        int displayId = ((PinInteger) getPinValue(runnable, displayIdPin)).intValue();
        ShizukuVirtualDisplayManager.Session session = ShizukuVirtualDisplayManager.getSession(displayId);
        if (session == null) {
            executeNext(runnable, elsePin);
            return;
        }
        ShizukuVirtualDisplayManager.closeDisplay(displayId);
        if (SettingSaver.TARGET_DISPLAY_ID.get() == displayId) {
            SettingSaver.TARGET_DISPLAY_ID.set(0);
        }
        executeNext(runnable, outPin);
    }
}
