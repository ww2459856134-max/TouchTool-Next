package top.bogey.touch_tool.bean.action.virtual;

import com.google.gson.JsonObject;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinSubType;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_application.PinApplication;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/**
 * 往指定虚拟屏上启动应用。
 */
public class LaunchAppOnDisplayAction extends ExecuteAction {
    private final transient Pin appPin = new Pin(new PinApplication(PinSubType.SINGLE_APP), R.string.pin_app);
    private final transient Pin displayIdPin = new Pin(new PinInteger(), R.string.vd_pin_display_id);
    private final transient Pin elsePin = new Pin(new PinExecute(), R.string.vd_pin_fail, true);

    public LaunchAppOnDisplayAction() {
        super(ActionType.VD_LAUNCH_APP);
        addPins(appPin, displayIdPin, elsePin);
    }

    public LaunchAppOnDisplayAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(appPin, displayIdPin, elsePin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        PinApplication app = getPinValue(runnable, appPin);
        String packageName = app.getPackageName();
        int displayId = ((PinInteger) getPinValue(runnable, displayIdPin)).intValue();

        if (packageName == null || packageName.isEmpty() || ShizukuVirtualDisplayManager.getSession(displayId) == null) {
            executeNext(runnable, elsePin);
            return;
        }

        String err = ShizukuVirtualDisplayManager.launchAppReliable(displayId, packageName);
        if (err == null || err.isEmpty()) {
            executeNext(runnable, outPin);
        } else {
            executeNext(runnable, elsePin);
        }
    }
}
