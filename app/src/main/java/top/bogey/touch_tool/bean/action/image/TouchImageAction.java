package top.bogey.touch_tool.bean.action.image;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;

import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.ActionCheckResult;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.action.TestRunAble;
import top.bogey.touch_tool.bean.action.TestRunResult;
import top.bogey.touch_tool.bean.action.system.SwitchCaptureAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBoolean;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinValueArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinNumber;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.bean.pin.special_pin.NotLinkAblePin;
import top.bogey.touch_tool.bean.pin.special_pin.ShowAblePin;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.service.MainAccessibilityService;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.ui.custom.float_view.TouchPathFloatView;
import top.bogey.touch_tool.utils.DisplayUtil;
import top.bogey.touch_tool.utils.HidClient;
import top.bogey.touch_tool.utils.MatchResult;
import top.bogey.touch_tool.utils.RecognitionLearner;

public class TouchImageAction extends ExecuteAction implements TestRunAble {
    private final transient Pin templatePin = new Pin(new PinImage(), R.string.touch_image_action_template);
    // 已废弃的「点击前延迟」：只为兼容旧存档而保留占位，读取后直接丢弃，不加入针脚列表
    private final transient Pin legacyDelayPin = new Pin(new PinValueArea(0, 0), R.string.touch_image_action_delay, false, false, true);
    private final transient Pin typePin = new NotLinkAblePin(new PinSingleSelect(R.array.touch_image_click_type), R.string.touch_image_action_type);
    private final transient Pin durationPin = new DurationShowablePin(new PinInteger(800), R.string.touch_image_action_duration, false, false, true);
    private final transient Pin repeatPin = new RepeatShowablePin(new PinInteger(3), R.string.touch_image_action_repeat, false, false, true);
    private final transient Pin intervalPin = new IntervalShowablePin(new PinInteger(100), R.string.touch_image_action_click_interval, false, false, true);
    private final transient Pin similarityPin = new Pin(new PinInteger(85), R.string.touch_image_action_similarity);
    private final transient Pin areaPin = new Pin(new PinArea(), R.string.touch_image_action_area, false, false, false);
    private final transient Pin scalePin = new Pin(new PinSingleSelect(R.array.match_image_scale, 0), R.string.image_action_scale, false, false, true);
    private final transient Pin cannyPin = new Pin(new PinBoolean(false), R.string.image_action_canny, false, false, true);
    private final transient Pin randomPin = new Pin(new PinBoolean(), R.string.touch_image_action_offset, false, false, true);
    private final transient Pin offsetXPin = new Pin(new PinInteger(0), R.string.touch_image_action_offset_x, false, false, true);
    private final transient Pin offsetYPin = new Pin(new PinInteger(0), R.string.touch_image_action_offset_y, false, false, true);
    private final transient Pin timeoutPin = new NotLinkAblePin(new PinInteger(5000), R.string.wait_if_action_timeout, false, false, true);
    private final transient Pin retryIntervalPin = new NotLinkAblePin(new PinInteger(200), R.string.find_execute_action_interval, false, false, true);
    private final transient Pin elsePin = new Pin(new PinExecute(), R.string.if_action_else, true);
    // 执行通道：无障碍 / HID 触摸（ESP32 蓝牙 HID，无需无障碍注入，地址取全局设置）
    private final transient Pin channelPin = new NotLinkAblePin(new PinSingleSelect(R.array.touch_image_channel), R.string.touch_image_channel);

    // 动态 ROI 记忆：仅存活于内存（transient），等待重试时优先在附近搜索
    private final transient Rect lastMatchArea = new Rect();

    public TouchImageAction() {
        super(ActionType.TOUCH_IMAGE);
        addPins(storageOrderPins());
    }

    public TouchImageAction(JsonObject jsonObject) {
        super(jsonObject);
        // 针脚是「按位置」反序列化的（Action.reAddPin 逐个消费 tmpPins），
        // 所以读取时必须沿用历史顺序，哪怕显示顺序已经重排过。
        // legacyDelayPin 只为吃掉旧存档里的「点击前延迟」，读完即弃。
        reAddCompat(legacyOrderPins());
        cannyPin.setHide(true);
        randomPin.setHide(true);
        offsetXPin.setHide(true);
        offsetYPin.setHide(true);
        timeoutPin.setHide(true);
        retryIntervalPin.setHide(true);
    }

    // 存档顺序：必须与历史版本保持一致，改动会导致老任务针脚错位（值静默串号）
    private Pin[] storageOrderPins() {
        return new Pin[]{
                templatePin, typePin, durationPin, repeatPin, intervalPin,
                similarityPin, areaPin, scalePin, cannyPin, randomPin,
                offsetXPin, offsetYPin, timeoutPin, retryIntervalPin, elsePin, channelPin
        };
    }

    // 历史顺序：含已废弃的点击前延迟，仅用于读取旧存档
    private Pin[] legacyOrderPins() {
        return new Pin[]{
                templatePin, legacyDelayPin, typePin, durationPin, repeatPin, intervalPin,
                similarityPin, areaPin, scalePin, cannyPin, randomPin,
                offsetXPin, offsetYPin, timeoutPin, retryIntervalPin, elsePin, channelPin
        };
    }

    // 逐位对齐：类型相同才消费旧针脚，不同则跳过（用于旧存档没有该针脚的情况）
    private void reAddCompat(Pin[] defs) {
        for (Pin def : defs) {
            if (!tmpPins.isEmpty() && def.isSameClass(tmpPins.get(0))) {
                def.sync(tmpPins.remove(0));
                if (def != legacyDelayPin) addPin(def);
            } else if (def != legacyDelayPin) {
                // 顺序对不上时宁可保留默认值，也不能错位消费后面的针脚
                addPin(def);
            }
        }
        tmpPins.clear();
    }

    // 面板显示顺序：与存档顺序完全解耦，按实际调参路径排
    @Override
    public List<Pin> getDisplayPins() {
        List<Pin> rest = new ArrayList<>(super.getPins());
        List<Pin> ordered = new ArrayList<>(rest.size());
        Pin[] display = new Pin[]{
                getPreDelayPin(), templatePin, similarityPin, scalePin, areaPin,
                timeoutPin, retryIntervalPin, cannyPin,
                randomPin, offsetXPin, offsetYPin,
                typePin, durationPin, repeatPin, intervalPin,
                inPin, outPin, channelPin, elsePin
        };
        for (Pin pin : display) {
            if (rest.remove(pin)) ordered.add(pin);
        }
        ordered.addAll(rest);
        return ordered;
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        MainAccessibilityService service = MainApplication.getInstance().getService();

        PinImage template = getPinValue(runnable, templatePin);
        PinNumber<?> similarity = getPinValue(runnable, similarityPin);
        PinArea area = getPinValue(runnable, areaPin);
        PinSingleSelect scale = getPinValue(runnable, scalePin);
        PinBoolean random = getPinValue(runnable, randomPin);
        PinBoolean canny = getPinValue(runnable, cannyPin);
        int offsetX = 0;
        if (getPinValue(runnable, offsetXPin) instanceof PinInteger pinInteger) offsetX = pinInteger.getValue();
        int offsetY = 0;
        if (getPinValue(runnable, offsetYPin) instanceof PinInteger pinInteger) offsetY = pinInteger.getValue();
        // 等待图片出现：超时时间内每间隔重新截图匹配，0 为仅匹配一次
        long timeout = 0;
        if (getPinValue(runnable, timeoutPin) instanceof PinInteger pinInteger) timeout = Math.max(0, pinInteger.getValue());
        long retryInterval = 200;
        if (getPinValue(runnable, retryIntervalPin) instanceof PinInteger pinInteger) retryInterval = Math.max(50, pinInteger.getValue());

        long startTime = System.currentTimeMillis();
        Bitmap bitmap;
        MatchResult match = null;
        // 「越用越准」学习器：Q6 热度图 / Q1 负样本降权 / Q3 分数统计，全部本地数据，不进存档
        RecognitionLearner learner = RecognitionLearner.getInstance();
        String learnKey = learner.key(template.getImage());
        while (true) {
            bitmap = service.tryGetScreenShot();
            if (bitmap != null) {
                Rect userArea = area.getValue();
                // Q6 热度优先：历史命中集中的区域先扫，界面稳定后省掉大部分全图扫描
                if (match == null && learnKey != null) {
                    Rect hotRoi = learner.hotRoi(learnKey, bitmap.getWidth(), bitmap.getHeight());
                    if (hotRoi != null) {
                        if (userArea != null && !userArea.isEmpty()) hotRoi.intersect(userArea);
                        if (!hotRoi.isEmpty()) {
                            match = DisplayUtil.matchTemplateResult(bitmap, template.getImage(), hotRoi, similarity.intValue(), scale.getIndex(), canny.getValue());
                        }
                    }
                }
                // 动态 ROI：上次命中附近
                if (match == null && !lastMatchArea.isEmpty()) {
                    Rect roi = DisplayUtil.expandRoi(lastMatchArea, 2f, bitmap.getWidth(), bitmap.getHeight());
                    if (userArea != null && !userArea.isEmpty()) roi.intersect(userArea);
                    match = DisplayUtil.matchTemplateResult(bitmap, template.getImage(), roi, similarity.intValue(), scale.getIndex(), canny.getValue());
                }
                // 全图：带 Q1 负样本软降权，干扰候选让位给真目标
                if (match == null) {
                    match = learner.matchWithLearning(learnKey, bitmap, template.getImage(), userArea, similarity.intValue(), scale.getIndex(), canny.getValue());
                }
            }
            if (match != null && !match.area.isEmpty()) {
                lastMatchArea.set(match.area);
                if (learnKey != null) {
                    learner.recordHit(learnKey, match, bitmap.getWidth(), bitmap.getHeight());
                    learner.recordScore(learnKey, match.value * 100);
                }
                break;
            }
            match = null;
            if (runnable.isCurrentInterrupt()) return;
            if (System.currentTimeMillis() - startTime >= timeout) break;
            runnable.sleep(retryInterval);
        }
        if (match == null || match.area.isEmpty()) {
            // Q1 自动学习：超时失败时把最接近命中的候选记为疑似干扰（软降权，不否决）
            if (learnKey != null && bitmap != null) {
                learner.recordFailure(learnKey, bitmap, template.getImage(), area.getValue(), similarity.intValue(), scale.getIndex(), canny.getValue());
            }
            // 诊断日志：失败时探测真实相似度，帮助定位是分数不够还是截图/模板问题
            try {
                Bitmap probeBitmap = bitmap != null ? bitmap : service.tryGetScreenShot();
                android.graphics.Bitmap tmpl = template.getImage();
                if (probeBitmap == null) {
                    runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                            new top.bogey.touch_tool.bean.other.log.NormalLog("[点击图片诊断] 截图获取失败（请检查是否已授予屏幕捕获权限）")), 0);
                } else if (tmpl == null || tmpl.getWidth() == 0) {
                    runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                            new top.bogey.touch_tool.bean.other.log.NormalLog("[点击图片诊断] 模板图片为空（请重新截取目标图）")), 0);
                } else {
                    Rect diagArea = area.getValue();
                    Rect full = new Rect(0, 0, probeBitmap.getWidth(), probeBitmap.getHeight());
                    if (diagArea == null || diagArea.isEmpty()) diagArea = full;
                    Rect clipped = new Rect(diagArea); clipped.intersect(full);
                    StringBuilder sb = new StringBuilder("[点击图片诊断] 截图 ").append(probeBitmap.getWidth()).append("x").append(probeBitmap.getHeight())
                            .append("，模板 ").append(tmpl.getWidth()).append("x").append(tmpl.getHeight())
                            .append("，区域 ").append(clipped.toShortString()).append("，阈值 ").append(similarity.intValue());
                    if (clipped.width() < tmpl.getWidth() || clipped.height() < tmpl.getHeight()) {
                        sb.append("；⚠️区域比模板还小，放大区域限制或清空");
                    } else {
                        int[] speeds = {0, 1, 2, 3};
                        String[] names = {"原图", "两倍", "四倍", "特征点"};
                        for (int i = 0; i < speeds.length; i++) {
                            top.bogey.touch_tool.utils.MatchResult probe =
                                    top.bogey.touch_tool.utils.DisplayUtil.matchTemplateResult(probeBitmap, tmpl, clipped, 0, speeds[i], false);
                            double score = probe == null ? 0 : probe.value * 100;
                            sb.append(String.format(java.util.Locale.US, "，%s %.1f%%", names[i], score));
                        }
                    }
                    runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                            new top.bogey.touch_tool.bean.other.log.NormalLog(sb.toString())), 0);
                }
            } catch (Exception ignored) {
            }
            markUnachieved();
            executeNext(runnable, elsePin);
            return;
        }
        Rect rect = match.area;
        int x;
        int y;
        if (random.getValue()) {
            x = rect.left + (int) (Math.random() * rect.width()) + offsetX;
            y = rect.top + (int) (Math.random() * rect.height()) + offsetY;
        } else {
            x = rect.centerX() + offsetX;
            y = rect.centerY() + offsetY;
        }

        // 按点击方式执行：单击 / 长按 / 双击 / 重复点击
        PinSingleSelect type = getPinValue(runnable, typePin);
        // 执行通道：HID 触摸优先，发送失败自动回退无障碍
        PinSingleSelect channel = getPinValue(runnable, channelPin);
        boolean hid = channel != null && channel.getIndex() == 1;
        if (hid) hid = runHidGesture(runnable, x, y, type.getIndex());
        if (hid) {
            TouchPathFloatView.showGesture(x, y);
            executeNext(runnable, outPin);
            return;
        }
        switch (type.getIndex()) {
            case 1 -> {
                // 长按
                int duration = 800;
                if (getPinValue(runnable, durationPin) instanceof PinInteger pinInteger) duration = Math.max(100, pinInteger.getValue());
                service.runGesture(x, y, duration, null);
            }
            case 2 -> {
                // 双击：两次快速点击
                service.runGesture(x, y, 50, null);
                runnable.sleep(getClickInterval(runnable));
                service.runGesture(x, y, 50, null);
            }
            case 3 -> {
                // 重复点击
                int repeat = 3;
                if (getPinValue(runnable, repeatPin) instanceof PinInteger pinInteger) repeat = Math.max(1, pinInteger.getValue());
                int interval = getClickInterval(runnable);
                for (int i = 0; i < repeat; i++) {
                    service.runGesture(x, y, 50, null);
                    if (i < repeat - 1) runnable.sleep(interval);
                }
            }
            default -> service.runGesture(x, y, 50, null);
        }
        TouchPathFloatView.showGesture(x, y);
        executeNext(runnable, outPin);
    }

    private int getClickInterval(TaskRunnable runnable) {
        int interval = 100;
        if (getPinValue(runnable, intervalPin) instanceof PinInteger pinInteger) interval = Math.max(50, pinInteger.getValue());
        return interval;
    }

    // 通过 ESP32 HID 执行点击手势，返回是否全部发送成功
    private boolean runHidGesture(TaskRunnable runnable, int x, int y, int type) {
        // 设备地址取全局设置（设置页配置）
        String host = HidClient.getConfigHost();
        int port = HidClient.getConfigPort();
        // 只判"是否配置"：BLE 模式看 MAC，UDP 模式看 IP
        if (!HidClient.isConfigured()) {
            runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                    new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] " + HidClient.configHint() + "，回退无障碍")), 0);
            return false;
        }
        // 设备不可达（关机/断网/IP 变了）时直接回退无障碍，不再傻等超时
        if (!HidClient.isOnlineStrict()) {
            runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                    new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] 设备不可达，回退无障碍")), 0);
            return false;
        }

        long duration = 50;
        int repeat = 1;
        int interval = 100;
        if (type == 1) {
            // 长按
            if (getPinValue(runnable, durationPin) instanceof PinInteger pinInteger) duration = Math.max(100, pinInteger.getValue());
        } else if (type == 2) {
            // 双击
            repeat = 2;
        } else if (type == 3) {
            // 重复点击
            if (getPinValue(runnable, repeatPin) instanceof PinInteger pinInteger) repeat = Math.max(1, pinInteger.getValue());
            interval = getClickInterval(runnable);
        }

        Point point = new Point(x, y);
        boolean allOk = true;
        for (int i = 0; i < repeat; i++) {
            StringBuilder hexLog = new StringBuilder();
            // a 数组：按下与抬起同一点
            boolean ok = HidClient.sendGesture(host, port, java.util.Arrays.asList(point, point), duration, hexLog);
            if (!ok) {
                runnable.addLog(new top.bogey.touch_tool.bean.other.log.LogInfo(
                        new top.bogey.touch_tool.bean.other.log.NormalLog("[HID] 发送失败，回退无障碍: " + hexLog)), 0);
                allOk = false;
                break;
            }
            // 等待固件播完本次手势
            runnable.sleep((int) (duration + 30));
            if (i < repeat - 1) runnable.sleep(interval);
        }
        return allOk;
    }

    // 单卡试跑（E2）：截屏执行一次匹配，返回标注结果，不点击、不记录学习数据
    @Override
    public TestRunResult testRun() {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null) return null;
        Bitmap frame = service.tryGetScreenShot();
        if (frame == null) return null;
        PinImage template = templatePin.getValue(PinImage.class);
        if (template == null || template.getImage() == null) return null;

        int similarity = 85;
        if (similarityPin.getValue(PinInteger.class) != null) similarity = similarityPin.getValue(PinInteger.class).getValue();
        int speed = 0;
        if (scalePin.getValue(PinSingleSelect.class) != null) speed = scalePin.getValue(PinSingleSelect.class).getIndex();
        boolean cannyOn = cannyPin.getValue(PinBoolean.class) != null && cannyPin.getValue(PinBoolean.class).getValue();
        Rect areaRect = null;
        if (areaPin.getValue(PinArea.class) != null) areaRect = areaPin.getValue(PinArea.class).getValue();

        long start = System.currentTimeMillis();
        // 相似度传 0 拿全局最高分，命中与否由阈值判定
        MatchResult match = DisplayUtil.matchTemplateResult(frame, template.getImage(), areaRect, 0, speed, cannyOn);
        long cost = System.currentTimeMillis() - start;
        if (match == null) return null;

        String learnKey = RecognitionLearner.getInstance().key(template.getImage());
        int suggest = learnKey != null ? RecognitionLearner.getInstance().suggestThreshold(learnKey, similarity) : -1;
        return TestRunResult.build(frame, match.area, (int) (match.value * 100), similarity, cost, suggest);
    }

    // 一键采纳阈值建议（LE2）：写入相似度针脚并触发卡片刷新与存档
    @Override
    public boolean adoptThreshold(Task task, int value) {
        PinInteger sim = similarityPin.getValue(PinInteger.class);
        if (sim == null) return false;
        sim.setValue(value);
        similarityPin.notifyValueUpdated(task);
        return true;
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

    // 长按时长针脚：仅长按模式显示
    private static class DurationShowablePin extends ShowAblePin {
        public DurationShowablePin(PinBase value, int titleId, boolean out, boolean dynamic, boolean hide) {
            super(value, titleId, out, dynamic, hide);
        }

        @Override
        public boolean showAble(Task context) {
            if (!(context.getAction(getOwnerId()) instanceof TouchImageAction action)) return false;
            PinSingleSelect type = action.typePin.getValue();
            return type != null && type.getIndex() == 1;
        }
    }

    // 重复次数针脚：仅重复点击模式显示
    private static class RepeatShowablePin extends ShowAblePin {
        public RepeatShowablePin(PinBase value, int titleId, boolean out, boolean dynamic, boolean hide) {
            super(value, titleId, out, dynamic, hide);
        }

        @Override
        public boolean showAble(Task context) {
            if (!(context.getAction(getOwnerId()) instanceof TouchImageAction action)) return false;
            PinSingleSelect type = action.typePin.getValue();
            return type != null && type.getIndex() == 3;
        }
    }

    // 点击间隔针脚：双击和重复点击模式显示
    private static class IntervalShowablePin extends ShowAblePin {
        public IntervalShowablePin(PinBase value, int titleId, boolean out, boolean dynamic, boolean hide) {
            super(value, titleId, out, dynamic, hide);
        }

        @Override
        public boolean showAble(Task context) {
            if (!(context.getAction(getOwnerId()) instanceof TouchImageAction action)) return false;
            PinSingleSelect type = action.typePin.getValue();
            return type != null && (type.getIndex() == 2 || type.getIndex() == 3);
        }
    }
}
