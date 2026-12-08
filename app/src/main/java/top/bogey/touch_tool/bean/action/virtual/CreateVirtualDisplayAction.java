package top.bogey.touch_tool.bean.action.virtual;

import com.google.gson.JsonObject;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionCheckResult;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;
import top.bogey.touch_tool.service.super_user.SuperUser;

/**
 * 创建一块虚拟屏。分辨率配置格式与虚拟屏管理页一致：宽x高/DPI，如 1080x1920/320。
 * 成功输出新的 displayId；失败（Shizuku 未连接、创建失败）走失败分支。
 */
public class CreateVirtualDisplayAction extends ExecuteAction {
    private final transient Pin presetPin = new Pin(new PinString("1080x1920/320"), R.string.vd_pin_preset);
    private final transient Pin displayIdPin = new Pin(new PinInteger(), R.string.vd_pin_display_id, true);
    private final transient Pin elsePin = new Pin(new PinExecute(), R.string.vd_pin_fail, true);

    public CreateVirtualDisplayAction() {
        super(ActionType.VD_CREATE);
        addPins(presetPin, displayIdPin, elsePin);
    }

    public CreateVirtualDisplayAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(presetPin, displayIdPin, elsePin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        PinString preset = getPinValue(runnable, presetPin);
        String spec = preset.getValue() == null ? "" : preset.getValue().trim();
        if (spec.isEmpty()) spec = ShizukuVirtualDisplayManager.PRESET_PORTRAIT_1080;

        if (!SuperUser.getInstance().isValid()) {
            SuperUser.getInstance().init(result -> {
            });
            executeNext(runnable, elsePin);
            return;
        }

        try {
            int displayId = ShizukuVirtualDisplayManager.createDisplay(spec);
            if (displayId > 0) {
                displayIdPin.getValue(PinInteger.class).setValue(displayId);
                executeNext(runnable, outPin);
                return;
            }
        } catch (Exception ignored) {
        }
        executeNext(runnable, elsePin);
    }

    @Override
    public void check(ActionCheckResult result, Task task) {
        super.check(result, task);
        if (!SuperUser.getInstance().isValid()) {
            result.addResult(ActionCheckResult.ResultType.ERROR, R.string.check_need_super_user_error);
        }
    }
}
