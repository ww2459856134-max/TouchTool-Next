package top.bogey.touch_tool.bean.action.point;

import android.os.Build;

import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinFloat;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinNumber;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinTouchPath;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.bean.pin.special_pin.NotLinkAblePin;
import top.bogey.touch_tool.service.MainAccessibilityService;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.ui.custom.float_view.TouchPathFloatView;
import top.bogey.touch_tool.utils.EAnchor;
import top.bogey.touch_tool.utils.HidClient;

public class TouchAction extends ExecuteAction {
    private final transient Pin touchPin = new Pin(new PinTouchPath(), R.string.pin_touch);
    private final transient Pin timePin = new Pin(new PinFloat(1), R.string.touch_action_time, false, false, true);
    private final transient Pin offsetPin = new Pin(new PinInteger(), R.string.touch_action_offset);
    // 执行通道：无障碍 / HID 触摸（ESP32，取设置页全局配置），失败自动回退无障碍
    private final transient Pin channelPin = new NotLinkAblePin(new PinSingleSelect(R.array.touch_image_channel), R.string.touch_image_channel);

    public TouchAction() {
        super(ActionType.TOUCH);
        addPins(touchPin, timePin, offsetPin, channelPin);
    }

    public TouchAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(touchPin, timePin, offsetPin, channelPin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        PinTouchPath path = getPinValue(runnable, touchPin);
        PinNumber<?> time = getPinValue(runnable, timePin);
        PinNumber<?> offset = getPinValue(runnable, offsetPin);
        PinSingleSelect channel = getPinValue(runnable, channelPin);

        int offsetValue = offset.intValue();
        int offsetX = (int) (Math.random() * offsetValue * 2 - offsetValue);
        int offsetY = (int) (Math.random() * offsetValue * 2 - offsetValue);

        // HID 通道：把路径关键帧插值成坐标序列发给 ESP32
        if (channel != null && channel.getIndex() == 1) {
            if (runHidGesture(runnable, path, time.floatValue(), offsetX, offsetY)) {
                executeNext(runnable, outPin);
                return;
            }
        }

        AtomicBoolean pause = new AtomicBoolean(true);
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            service.runGesture(path.getStrokesList(time.floatValue(), offsetX, offsetY), result -> {
                pause.set(false);
                runnable.resume();
            });
        } else {
            service.runGesture(path.getStrokes(time.floatValue(), offsetX, offsetY), result -> {
                pause.set(false);
                runnable.resume();
            });
        }

        List<PinTouchPath.PathPart> pathParts = path.getPathParts(EAnchor.TOP_LEFT);
        pathParts.forEach(pathPart -> pathPart.offset(offsetX, offsetY));
        TouchPathFloatView.showGesture(pathParts, time.floatValue());
        if (pause.get()) runnable.await();
        executeNext(runnable, outPin);
    }

    public Pin getTouchPin() {
        return touchPin;
    }

    // 通过 ESP32 HID 执行手势路径，成功返回 true；失败回退无障碍并记日志
    private boolean runHidGesture(TaskRunnable runnable, PinTouchPath path, float timeScale, int offsetX, int offsetY) {
        String host = HidClient.getConfigHost();
        int port = HidClient.getConfigPort();
        // 只判"是否配置"，不要求必须有 IP——纯蓝牙模式 host 为 null 是正常状态
        if (!HidClient.isConfigured()) {
            runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                    new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] " + HidClient.configHint() + "，回退无障碍")), 0);
            return false;
        }
        // 设备不可达时直接回退无障碍，不再傻等超时
        if (!HidClient.isOnlineStrict()) {
            runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                    new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] 设备不可达，回退无障碍")), 0);
            return false;
        }
        // 手势按时间切片存储：同一根手指（点 id 相同）的点分散在连续 PathPart 中，按序聚合出每根手指的轨迹
        List<PinTouchPath.PathPart> parts = path.getPathParts(EAnchor.TOP_LEFT);
        if (parts.isEmpty()) {
            runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                    new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] 手势路径为空，回退无障碍")), 0);
            return false;
        }
        java.util.Map<Integer, List<android.graphics.Point>> fingerMap = new java.util.LinkedHashMap<>();
        long totalTime = 0;
        for (PinTouchPath.PathPart part : parts) {
            totalTime += part.getTime();
            for (PinTouchPath.PathPoint p : part.getPoints()) {
                List<android.graphics.Point> track = fingerMap.computeIfAbsent(p.getId(), k -> new java.util.ArrayList<>());
                track.add(new android.graphics.Point(p.x + offsetX, p.y + offsetY));
            }
        }
        // 取采样点最多的手指作为主轨迹（单指手势即唯一轨迹）
        List<android.graphics.Point> keyFrames = null;
        for (List<android.graphics.Point> track : fingerMap.values()) {
            if (keyFrames == null || track.size() > keyFrames.size()) keyFrames = track;
        }
        if (keyFrames == null || keyFrames.size() < 2) {
            runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                    new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] 手势关键帧不足(" + (keyFrames == null ? 0 : keyFrames.size())
                            + "个, 笔画" + parts.size() + "条)，回退无障碍")), 0);
            return false;
        }

        // 通道点数上限：UDP 走大包可达固件上限 199 对坐标；BLE 受 MTU 限制保守用 120（方案 B）
        int limit = (host != null && !host.trim().isEmpty()) ? 199 : 120;

        // 关键帧间线性插值（每段最多 8 个采样点），不加中途截断，先完整展开
        List<android.graphics.Point> points = new java.util.ArrayList<>();
        int perSeg = Math.max(1, Math.min(8, limit / Math.max(1, keyFrames.size())));
        for (int i = 0; i < keyFrames.size() - 1; i++) {
            android.graphics.Point a = keyFrames.get(i);
            android.graphics.Point b = keyFrames.get(i + 1);
            for (int s = 0; s < perSeg; s++) {
                double t = (double) s / perSeg;
                points.add(new android.graphics.Point(
                        (int) Math.round(a.x + (b.x - a.x) * t),
                        (int) Math.round(a.y + (b.y - a.y) * t)));
            }
        }
        points.add(keyFrames.get(keyFrames.size() - 1));

        // 方案 A：超上限时按弧长均匀抽稀（保首尾、保形状），替代原先的硬截断丢后半段
        if (points.size() > limit) {
            int original = points.size();
            points = resampleByArcLength(points, limit);
            runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                    new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] 轨迹 " + original + " 点超通道上限 "
                            + limit + "，已均匀抽稀至 " + limit + " 点")), 0);
        }

        // 时长取录制路径各时间片之和，除以手势速度
        long duration = totalTime > 0
                ? (long) (totalTime / Math.max(0.05f, timeScale))
                : (long) (Math.max(0.05, timeScale) * 1000);
        duration = Math.max(50, Math.min(60000, duration));
        StringBuilder hexLog = new StringBuilder();
        boolean ok = HidClient.sendGesture(host, port, points, duration, hexLog);
        if (!ok) {
            runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                    new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] 发送失败，回退无障碍: " + hexLog)), 0);
            return false;
        }
        runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] 手势已发送: " + points.size() + "点 " + duration + "ms -> " + host + ":" + port)), 0);
        runnable.sleep((int) Math.min(duration + 100, 60000));
        return true;
    }

    // 按弧长均匀重采样：把任意长度轨迹抽稀为 target 个点，首尾点保持原坐标（方案 A）
    private static List<android.graphics.Point> resampleByArcLength(List<android.graphics.Point> src, int target) {
        if (target < 2 || src.size() <= target) return new ArrayList<>(src);
        int n = src.size();
        double[] cum = new double[n];
        for (int i = 1; i < n; i++) {
            double dx = src.get(i).x - src.get(i - 1).x;
            double dy = src.get(i).y - src.get(i - 1).y;
            cum[i] = cum[i - 1] + Math.hypot(dx, dy);
        }
        double total = cum[n - 1];
        List<android.graphics.Point> out = new ArrayList<>(target);
        if (total <= 0) {
            // 所有点重合：保留首尾即可
            out.add(new android.graphics.Point(src.get(0)));
            out.add(new android.graphics.Point(src.get(n - 1)));
            return out;
        }
        int seg = 1;
        for (int k = 0; k < target; k++) {
            double t = total * k / (target - 1);
            while (seg < n - 1 && cum[seg] < t) seg++;
            double d = cum[seg] - cum[seg - 1];
            double f = d <= 0 ? 0 : (t - cum[seg - 1]) / d;
            android.graphics.Point a = src.get(seg - 1);
            android.graphics.Point b = src.get(seg);
            out.add(new android.graphics.Point(
                    (int) Math.round(a.x + (b.x - a.x) * f),
                    (int) Math.round(a.y + (b.y - a.y) * f)));
        }
        return out;
    }
}
