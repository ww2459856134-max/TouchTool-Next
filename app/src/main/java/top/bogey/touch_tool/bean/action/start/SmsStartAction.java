package top.bogey.touch_tool.bean.action.start;

import android.Manifest;
import android.content.pm.PackageManager;

import com.google.gson.JsonObject;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinTime;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleLineString;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.pin.special_pin.NotLinkAblePin;
import top.bogey.touch_tool.service.TaskInfoSummary;
import top.bogey.touch_tool.service.TaskRunnable;

/**
 * 短信触发：收到新短信时执行任务，可按发件人、关键词过滤。
 * 需要在设置页开启短信监听权限（RECEIVE_SMS）。
 */
public class SmsStartAction extends StartAction {
    private final transient Pin senderPin = new NotLinkAblePin(new PinSingleLineString(), R.string.sms_start_action_sender_filter);
    private final transient Pin keywordPin = new NotLinkAblePin(new PinSingleLineString(), R.string.sms_start_action_keyword);
    private final transient Pin senderPinOut = new Pin(new PinString(), R.string.sms_start_action_sender, true);
    private final transient Pin contentPin = new Pin(new PinString(), R.string.sms_start_action_content, true);
    private final transient Pin timePin = new Pin(new PinTime(), R.string.sms_start_action_time, true);

    public SmsStartAction() {
        super(ActionType.SMS_START);
        addPins(senderPin, keywordPin, senderPinOut, contentPin, timePin);
    }

    public SmsStartAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(senderPin, keywordPin, senderPinOut, contentPin, timePin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        super.execute(runnable, pin);
        TaskInfoSummary.SmsInfo info = TaskInfoSummary.getInstance().getSmsInfo();
        if (info == null) return;

        senderPinOut.getValue(PinString.class).setValue(info.sender() == null ? "" : info.sender());
        contentPin.getValue(PinString.class).setValue(info.content() == null ? "" : info.content());
        timePin.getValue(PinTime.class).setValue(System.currentTimeMillis());
        executeNext(runnable, executePin);
    }

    @Override
    public boolean ready() {
        if (!hasSmsPermission()) return false;
        TaskInfoSummary.SmsInfo info = TaskInfoSummary.getInstance().getSmsInfo();
        if (info == null) return false;

        String sender = senderPin.getValue(PinString.class).getValue();
        if (sender != null && !sender.isEmpty()) {
            String from = info.sender() == null ? "" : info.sender();
            if (!from.contains(sender) && !sender.contains(from)) return false;
        }

        String keyword = keywordPin.getValue(PinString.class).getValue();
        if (keyword != null && !keyword.isEmpty()) {
            String content = info.content() == null ? "" : info.content();
            if (!content.contains(keyword)) return false;
        }
        return true;
    }

    public static boolean hasSmsPermission() {
        return MainApplication.getInstance().checkSelfPermission(Manifest.permission.RECEIVE_SMS) == PackageManager.PERMISSION_GRANTED;
    }
}
