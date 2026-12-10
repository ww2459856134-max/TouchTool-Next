package top.bogey.touch_tool.bean.action.start;

import com.google.gson.JsonObject;

import java.util.Locale;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinSubType;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_application.PinApplication;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinApplications;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinTime;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleLineString;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.pin.special_pin.NotLinkAblePin;
import top.bogey.touch_tool.service.TaskInfoSummary;
import top.bogey.touch_tool.service.TaskRunnable;

/**
 * 界面内容触发：目标界面出现匹配文本时执行任务。
 * 匹配文本必填（防误触发风暴），应用筛选可选。
 */
public class InterfaceStartAction extends StartAction {
    private final transient Pin appPin = new NotLinkAblePin(new PinApplications(PinSubType.MULTI_APP, MainApplication.getInstance().getString(R.string.pin_app)), R.string.interface_start_action_app);
    private final transient Pin textPin = new NotLinkAblePin(new PinSingleLineString(), R.string.interface_start_action_text);
    private final transient Pin triggerAppPin = new Pin(new PinApplication(PinSubType.SINGLE_APP), R.string.interface_start_action_trigger_app, true);
    private final transient Pin triggerTextPin = new Pin(new PinString(), R.string.interface_start_action_trigger_text, true);
    private final transient Pin classPin = new Pin(new PinString(), R.string.interface_start_action_class, true);
    private final transient Pin timePin = new Pin(new PinTime(), R.string.interface_start_action_time, true);

    public InterfaceStartAction() {
        super(ActionType.INTERFACE_START);
        addPins(appPin, textPin, triggerAppPin, triggerTextPin, classPin, timePin);
    }

    public InterfaceStartAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(appPin, textPin, triggerAppPin, triggerTextPin, classPin, timePin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        super.execute(runnable, pin);
        TaskInfoSummary.UiEventInfo info = TaskInfoSummary.getInstance().getUiEventInfo();
        if (info == null) return;

        triggerAppPin.setValue(new PinApplication(info.packageName()));
        triggerTextPin.getValue(PinString.class).setValue(info.text() == null ? "" : info.text());
        classPin.getValue(PinString.class).setValue(info.className() == null ? "" : info.className());
        timePin.getValue(PinTime.class).setValue(System.currentTimeMillis());
        executeNext(runnable, executePin);
    }

    @Override
    public boolean ready() {
        TaskInfoSummary.UiEventInfo info = TaskInfoSummary.getInstance().getUiEventInfo();
        if (info == null || info.packageName() == null) return false;

        String matchText = textPin.getValue(PinString.class).getValue();
        if (matchText == null || matchText.isEmpty()) return false;

        // 应用筛选：未设置则不限
        PinApplications apps = appPin.getValue(PinApplications.class);
        if (apps != null && !apps.isEmpty()) {
            if (!apps.contains(new PinApplication(info.packageName()))) return false;
        }

        String eventText = info.text() == null ? "" : info.text().toLowerCase(Locale.ROOT);
        String needle = matchText.toLowerCase(Locale.ROOT);
        return eventText.contains(needle);
    }
}
