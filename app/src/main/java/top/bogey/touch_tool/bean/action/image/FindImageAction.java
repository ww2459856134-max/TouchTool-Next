package top.bogey.touch_tool.bean.action.image;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;

import com.google.gson.JsonObject;

import java.util.List;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.ActionCheckResult;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.FindExecuteAction;
import top.bogey.touch_tool.bean.action.TestRunAble;
import top.bogey.touch_tool.bean.action.TestRunResult;
import top.bogey.touch_tool.bean.action.system.SwitchCaptureAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBoolean;
import top.bogey.touch_tool.bean.pin.pin_objects.PinValueArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinNumber;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinPoint;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.service.MainAccessibilityService;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.utils.DisplayUtil;
import top.bogey.touch_tool.utils.MatchResult;
import top.bogey.touch_tool.utils.RecognitionLearner;

public class FindImageAction extends FindExecuteAction implements TestRunAble {
    private final transient Pin sourcePin = new Pin(new PinImage(), R.string.pin_image_full, false, false, true);
    private final transient Pin templatePin = new Pin(new PinImage(), R.string.find_image_action_template);
    private final transient Pin delayPin = new Pin(new PinValueArea(0, 0), R.string.find_image_action_delay);
    private final transient Pin similarityPin = new Pin(new PinInteger(80), R.string.find_image_action_similarity);
    private final transient Pin scalePin = new Pin(new PinSingleSelect(R.array.match_image_scale, 1), R.string.image_action_scale, false, false, true);
    private final transient Pin cannyPin = new Pin(new PinBoolean(false), R.string.image_action_canny);
    private final transient Pin areaPin = new Pin(new PinArea(), R.string.pin_area, true);
    private final transient Pin resultSimilarityPin = new Pin(new PinInteger(), R.string.find_image_action_result_similarity, true);
    private final transient Pin pointPin = new Pin(new PinPoint(), R.string.find_image_action_point, true);

    // 动态 ROI 记忆：仅存活于内存（transient），记住上次命中位置加速等待重试
    private final transient Rect lastMatchArea = new Rect();

    public FindImageAction() {
        super(ActionType.FIND_IMAGE);
        intervalPin.getValue(PinInteger.class).setValue(200);
        addPins(sourcePin, templatePin, delayPin, similarityPin, scalePin, cannyPin, areaPin, resultSimilarityPin, pointPin);
    }

    public FindImageAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(sourcePin, templatePin, delayPin, similarityPin, scalePin, cannyPin, areaPin, resultSimilarityPin, pointPin);
    }

    @Override
    public boolean find(TaskRunnable runnable) {
        // 每次识别前随机延时（最小到最大之间），等待界面稳定
        PinValueArea delay = getPinValue(runnable, delayPin);
        runnable.sleep(delay.getRandomValue());

        Bitmap bitmap;
        if (sourcePin.isLinked()) {
            PinImage source = getPinValue(runnable, sourcePin);
            bitmap = source.getImage();
        } else {
            MainAccessibilityService service = MainApplication.getInstance().getService();
            bitmap = service.tryGetScreenShot();
        }
        PinImage template = getPinValue(runnable, templatePin);
        PinNumber<?> similarity = getPinValue(runnable, similarityPin);
        PinSingleSelect scale = getPinValue(runnable, scalePin);
        PinBoolean canny = getPinValue(runnable, cannyPin);

        // 「越用越准」学习器：Q6 热度图 / Q1 负样本降权 / Q3 分数统计，全部本地数据，不进存档
        top.bogey.touch_tool.utils.RecognitionLearner learner = top.bogey.touch_tool.utils.RecognitionLearner.getInstance();
        String learnKey = learner.key(template.getImage());

        // Q6 热度优先：历史命中集中的区域先扫
        Rect hotRoiTried = null;
        if (learnKey != null && bitmap != null) {
            Rect hotRoi = learner.hotRoi(learnKey, bitmap.getWidth(), bitmap.getHeight());
            if (hotRoi != null) {
                hotRoiTried = hotRoi;
                MatchResult quick = DisplayUtil.matchTemplateResult(bitmap, template.getImage(), hotRoi, similarity.intValue(), scale.getIndex(), canny.getValue());
                if (quick != null) {
                    applyResult(quick, learnKey, learner, bitmap);
                    return true;
                }
            }
        }

        // 动态 ROI：上次命中附近。
        // 合并策略（图片动作性能建议 #2）：热度区与上次命中区高度重叠，
        // 热度区已尝试未命中时不再重复试上次命中区——避免"两次小 ROI 扑空 + 一次全图"
        // 比直接全图更慢的最坏情况。
        if (!lastMatchArea.isEmpty() && bitmap != null && hotRoiTried == null) {
            Rect roi = DisplayUtil.expandRoi(lastMatchArea, 2f, bitmap.getWidth(), bitmap.getHeight());
            MatchResult quick = DisplayUtil.matchTemplateResult(bitmap, template.getImage(), roi, similarity.intValue(), scale.getIndex(), canny.getValue());
            if (quick != null) {
                applyResult(quick, learnKey, learner, bitmap);
                return true;
            }
        }

        // 全图：带 Q1 负样本软降权
        MatchResult matchResult = learner.matchWithLearning(learnKey, bitmap, template.getImage(), null, similarity.intValue(), scale.getIndex(), canny.getValue());
        if (matchResult == null) {
            // Q1 自动学习：失败时把最接近命中的候选记为疑似干扰（软降权，不否决）
            if (learnKey != null && bitmap != null) {
                learner.recordFailure(learnKey, bitmap, template.getImage(), null, similarity.intValue(), scale.getIndex(), canny.getValue());
            }
            return false;
        }
        applyResult(matchResult, learnKey, learner, bitmap);
        return true;
    }

    private void applyResult(MatchResult matchResult, String learnKey, top.bogey.touch_tool.utils.RecognitionLearner learner, Bitmap frame) {
        lastMatchArea.set(matchResult.area);
        if (learnKey != null && frame != null) {
            learner.recordHit(learnKey, matchResult, frame.getWidth(), frame.getHeight());
            learner.recordScore(learnKey, matchResult.value * 100);
        }
        areaPin.getValue(PinArea.class).setValue(matchResult.area);
        resultSimilarityPin.getValue(PinInteger.class).setValue((int) (matchResult.value * 100));
        pointPin.getValue(PinPoint.class).setValue(new Point(matchResult.area.centerX(), matchResult.area.centerY()));
    }

    // 单卡试跑（E2）：截屏执行一次匹配，返回标注结果，不记录学习数据
    @Override
    public TestRunResult testRun() {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null) return null;
        PinImage template = templatePin.getValue(PinImage.class);
        if (template == null || template.getImage() == null) return null;

        Bitmap frame;
        if (sourcePin.isLinked()) {
            PinImage source = sourcePin.getValue(PinImage.class);
            frame = source != null ? source.getImage() : null;
        } else {
            frame = service.tryGetScreenShot();
        }
        if (frame == null) return null;

        int similarity = 80;
        if (similarityPin.getValue(PinInteger.class) != null) similarity = similarityPin.getValue(PinInteger.class).getValue();
        int speed = 0;
        if (scalePin.getValue(PinSingleSelect.class) != null) speed = scalePin.getValue(PinSingleSelect.class).getIndex();
        boolean cannyOn = cannyPin.getValue(PinBoolean.class) != null && cannyPin.getValue(PinBoolean.class).getValue();
        Rect areaRect = null;
        if (areaPin.getValue(PinArea.class) != null) areaRect = areaPin.getValue(PinArea.class).getValue();

        long start = System.currentTimeMillis();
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
        if (!sourcePin.isLinked()) {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
                List<Action> actions = task.getActions(SwitchCaptureAction.class);
                if (actions.isEmpty()) {
                    result.addResult(ActionCheckResult.ResultType.WARNING, R.string.check_need_capture_warning);
                }
            }
        }
    }
}
