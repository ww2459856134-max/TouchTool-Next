package top.bogey.touch_tool.bean.action.image;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;

import com.google.gson.JsonObject;

import java.util.List;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.ActionCheckResult;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.action.system.SwitchCaptureAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBoolean;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinNumber;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.bean.pin.special_pin.NotLinkAblePin;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.service.MainAccessibilityService;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.ui.custom.float_view.TouchPathFloatView;
import top.bogey.touch_tool.utils.DisplayUtil;

public class TouchImageAction extends ExecuteAction {
    private final transient Pin templatePin = new Pin(new PinImage(), R.string.touch_image_action_template);
    private final transient Pin similarityPin = new Pin(new PinInteger(80), R.string.touch_image_action_similarity);
    private final transient Pin areaPin = new Pin(new PinArea(), R.string.touch_image_action_area, false, false, true);
    private final transient Pin scalePin = new Pin(new PinSingleSelect(R.array.match_image_scale, 1), R.string.image_action_scale, false, false, true);
    private final transient Pin cannyPin = new Pin(new PinBoolean(false), R.string.image_action_canny);
    private final transient Pin randomPin = new Pin(new PinBoolean(), R.string.touch_image_action_offset);
    private final transient Pin elsePin = new Pin(new PinExecute(), R.string.if_action_else, true);
    // 执行通道：无障碍 / HID 触摸（ESP32，取设置页全局配置），失败自动回退无障碍
    private final transient Pin channelPin = new NotLinkAblePin(new PinSingleSelect(R.array.touch_image_channel), R.string.touch_image_channel);

    public TouchImageAction() {
        super(ActionType.TOUCH_IMAGE);
        addPins(templatePin, similarityPin, areaPin, scalePin, cannyPin, randomPin, elsePin, channelPin);
    }

    public TouchImageAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(templatePin, similarityPin, areaPin, scalePin, cannyPin, randomPin, elsePin, channelPin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        Bitmap bitmap = service.tryGetScreenShot();

        PinImage template = getPinValue(runnable, templatePin);
        PinNumber<?> similarity = getPinValue(runnable, similarityPin);
        PinArea area = getPinValue(runnable, areaPin);
        PinSingleSelect scale = getPinValue(runnable, scalePin);
        PinBoolean random = getPinValue(runnable, randomPin);
        PinBoolean canny = getPinValue(runnable, cannyPin);

        Rect rect = DisplayUtil.matchTemplate(bitmap, template.getImage(), area.getValue(), similarity.intValue(), scale.getIndex(), canny.getValue());
        if (rect == null || rect.isEmpty()) {
            executeNext(runnable, elsePin);
            return;
        }
        // 点击位置（随机偏移优先）
        android.graphics.Point point;
        if (random.getValue()) {
            point = new android.graphics.Point(rect.left + (int) (Math.random() * rect.width()),
                    rect.top + (int) (Math.random() * rect.height()));
        } else {
            point = new android.graphics.Point(rect.centerX(), rect.centerY());
        }

        // 执行通道：HID 触摸优先，发送失败自动回退无障碍
        PinSingleSelect channel = getPinValue(runnable, channelPin);
        if (channel != null && channel.getIndex() == 1) {
            boolean ok = touchByHid(point);
            if (ok) {
                executeNext(runnable, outPin);
                return;
            }
            runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                    new top.bogey.touch_tool.bean.other.log.NormalLog("[HID触摸图片] 回退无障碍执行")), 0);
        }

        service.runGesture(point.x, point.y, 50, null);
        TouchPathFloatView.showGesture(point.x, point.y);
        executeNext(runnable, outPin);
    }

    // 通过 ESP32 HID 执行单击，成功返回 true
    private boolean touchByHid(android.graphics.Point point) {
        if (point == null) return false;
        if (!top.bogey.touch_tool.utils.HidClient.isConfigured()) return false;
        if (!top.bogey.touch_tool.utils.HidClient.isOnlineStrict()) return false;
        String host = top.bogey.touch_tool.utils.HidClient.getConfigHost();
        int port = top.bogey.touch_tool.utils.HidClient.getConfigPort();
        StringBuilder hexLog = new StringBuilder();
        return top.bogey.touch_tool.utils.HidClient.sendGesture(host, port,
                java.util.Arrays.asList(point, point), 50, hexLog);
    }

    @Override
    public void check(ActionCheckResult result, Task task) {
        super.check(result, task);
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
            List<Action> actions = task.getActions(SwitchCaptureAction.class);
            if (actions.isEmpty()) {
                result.addResult(ActionCheckResult.ResultType.WARNING, R.string.check_need_capture_warning);
            }
        }
    }

    public Pin getTemplatePin() {
        return templatePin;
    }
}
