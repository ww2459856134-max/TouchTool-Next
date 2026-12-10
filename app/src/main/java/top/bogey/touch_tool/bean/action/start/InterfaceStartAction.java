package top.bogey.touch_tool.bean.action.start;

import android.graphics.Rect;

import com.google.gson.JsonObject;

import java.util.List;
import java.util.regex.Pattern;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBoolean;
import top.bogey.touch_tool.bean.pin.pin_objects.PinSubType;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_application.PinApplication;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinApplications;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinTime;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleLineString;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.pin.special_pin.NotLinkAblePin;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.service.TaskInfoSummary;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.VariableInterpolation;

/**
 * 界面内容触发：目标界面出现匹配文本时执行任务。
 * 匹配文本必填（防误触发风暴），支持 | 分隔多关键词任意命中、正则开关、{变量名} 插值；
 * 可选区域限定、排除文本、控件ID过滤、应用筛选、最小触发间隔、仅触发一次。
 */
public class InterfaceStartAction extends StartAction {
    private final transient Pin appPin = new NotLinkAblePin(new PinApplications(PinSubType.MULTI_APP, MainApplication.getInstance().getString(R.string.pin_app)), R.string.interface_start_action_app);
    private final transient Pin textPin = new NotLinkAblePin(new PinSingleLineString(), R.string.interface_start_action_text);
    private final transient Pin regexPin = new NotLinkAblePin(new PinBoolean(false), R.string.interface_start_action_regex);
    private final transient Pin excludePin = new NotLinkAblePin(new PinSingleLineString(), R.string.interface_start_action_exclude);
    private final transient Pin idPin = new NotLinkAblePin(new PinSingleLineString(), R.string.interface_start_action_id);
    private final transient Pin areaPin = new NotLinkAblePin(new PinArea(), R.string.pin_area);
    private final transient Pin cooldownPin = new NotLinkAblePin(new PinInteger(0), R.string.interface_start_action_cooldown);
    private final transient Pin oncePin = new NotLinkAblePin(new PinBoolean(false), R.string.interface_start_action_once);
    private final transient Pin triggerAppPin = new Pin(new PinApplication(PinSubType.SINGLE_APP), R.string.interface_start_action_trigger_app, true);
    private final transient Pin triggerTextPin = new Pin(new PinString(), R.string.interface_start_action_trigger_text, true);
    private final transient Pin classPin = new Pin(new PinString(), R.string.interface_start_action_class, true);
    private final transient Pin timePin = new Pin(new PinTime(), R.string.interface_start_action_time, true);

    /** 仅触发一次：已运行标记（服务存活期内） */
    private transient boolean fired = false;
    /** 冷却计时：上次实际运行的时间戳 */
    private transient long lastFiredTs = 0L;

    public InterfaceStartAction() {
        super(ActionType.INTERFACE_START);
        addPins(appPin, textPin, regexPin, excludePin, idPin, areaPin, cooldownPin, oncePin, triggerAppPin, triggerTextPin, classPin, timePin);
    }

    public InterfaceStartAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(appPin, textPin, regexPin, excludePin, idPin, areaPin, cooldownPin, oncePin, triggerAppPin, triggerTextPin, classPin, timePin);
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

        fired = true;
        lastFiredTs = System.currentTimeMillis();
        executeNext(runnable, executePin);
    }

    @Override
    public boolean ready() {
        return ready(null);
    }

    @Override
    public boolean ready(Task task) {
        if (fired && oncePin.getValue(PinBoolean.class).getValue()) return false;
        if (cooldownPin.getValue(PinInteger.class).getValue() > 0
                && System.currentTimeMillis() - lastFiredTs < cooldownPin.getValue(PinInteger.class).getValue()) return false;

        TaskInfoSummary.UiEventInfo info = TaskInfoSummary.getInstance().getUiEventInfo();
        if (info == null || info.packageName() == null) return false;

        // 应用筛选：未设置则不限
        PinApplications apps = appPin.getValue(PinApplications.class);
        if (apps != null && !apps.isEmpty()) {
            if (!apps.contains(new PinApplication(info.packageName()))) return false;
        }

        // 匹配/排除词支持 {变量名} 运行时插值（无任务上下文时原样使用）
        String matchText = textPin.getValue(PinString.class).getValue();
        String excludeText = excludePin.getValue(PinString.class).getValue();
        String idFilter = idPin.getValue(PinString.class).getValue();
        if (task != null) {
            matchText = VariableInterpolation.interpolate(task, matchText);
            excludeText = VariableInterpolation.interpolate(task, excludeText);
            idFilter = VariableInterpolation.interpolate(task, idFilter);
        }
        if (matchText == null || matchText.isEmpty()) return false;
        boolean useRegex = regexPin.getValue(PinBoolean.class).getValue();

        // 区域限定：区域有效时只匹配区域内节点文本
        Rect area = areaPin.getValue(PinArea.class).getValue();
        boolean areaValid = area != null && !area.isEmpty();

        // 匹配文本：| 分隔多关键词任意命中；正则解析失败回退子串
        boolean matched = false;
        if (areaValid && info.lines() != null) {
            for (TaskInfoSummary.UiLineInfo line : info.lines()) {
                if (line.text() == null || !intersects(line.bounds(), area)) continue;
                if (matchAny(line.text(), matchText, useRegex)) {
                    matched = true;
                    break;
                }
            }
        } else {
            matched = matchAny(info.text() == null ? "" : info.text(), matchText, useRegex);
        }
        if (!matched) return false;

        // 排除文本：| 分隔，整屏文本任一子串命中即不触发
        if (excludeText != null && !excludeText.isEmpty()) {
            String lowerText = (info.text() == null ? "" : info.text()).toLowerCase();
            for (String needle : excludeText.split("\\|")) {
                if (!needle.isEmpty() && lowerText.contains(needle.toLowerCase())) return false;
            }
        }

        // 控件ID过滤：| 分隔，任一子串命中采集到的控件ID即通过（未设置则不限）
        if (idFilter != null && !idFilter.isEmpty()) {
            String ids = info.ids() == null ? "" : info.ids();
            boolean idMatched = false;
            for (String needle : idFilter.split("\\|")) {
                if (!needle.isEmpty() && ids.contains(needle)) {
                    idMatched = true;
                    break;
                }
            }
            if (!idMatched) return false;
        }
        return true;
    }

    private boolean intersects(Rect bounds, Rect area) {
        return bounds != null && Rect.intersects(bounds, area);
    }

    /** 单段文本是否命中任一关键词（正则或子串） */
    private boolean matchAny(String text, String matchText, boolean useRegex) {
        String lowerText = text == null ? "" : text.toLowerCase();
        for (String needle : matchText.split("\\|")) {
            if (needle.isEmpty()) continue;
            if (useRegex) {
                Pattern pattern = AppUtil.getPattern(needle);
                if (pattern != null) {
                    if (pattern.matcher(text).find()) return true;
                    continue;
                }
                // 正则写错时回退子串匹配
            }
            if (lowerText.contains(needle.toLowerCase())) return true;
        }
        return false;
    }
}
