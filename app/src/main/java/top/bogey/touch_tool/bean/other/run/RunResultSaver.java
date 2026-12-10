package top.bogey.touch_tool.bean.other.run;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import top.bogey.touch_tool.bean.action.Action;

/**
 * 动作运行结果存储：按动作 id 覆盖，只在内存里，应用退出即清空。
 * 蓝图用它给卡片画「运行角标」，显示最近一次执行的状态与耗时。
 */
public class RunResultSaver {
    private static volatile RunResultSaver instance;

    // 任务维度的运行统计（本会话累计）
    public static class TaskStats {
        public int runCount;
        public int executed;
        public int success;
        public int unachieved;
        public int error;
        public final Map<String, long[]> actionAgg = new ConcurrentHashMap<>(); // actionId -> [count, totalTime, maxTime]
        public final Map<String, String> actionTitles = new ConcurrentHashMap<>();
        public String lastRunTime;
    }

    private final Map<String, TaskStats> statsMap = new ConcurrentHashMap<>();

    public static String formatDurationText(long ms) {
        if (ms >= 1000) return String.format(java.util.Locale.ROOT, "%.1fs", ms / 1000.0);
        return ms + "ms";
    }

    public TaskStats getStats(String taskId) {
        return statsMap.computeIfAbsent(taskId, k -> new TaskStats());
    }

    private final Map<String, ActionRunResult> results = new ConcurrentHashMap<>();
    // 每个任务本轮运行的开始时间：早于它的结果视为上一轮残留
    private final Map<String, Long> runMarks = new ConcurrentHashMap<>();
    private final Set<OnRunResultListener> listeners = ConcurrentHashMap.newKeySet();
    // 动作开始执行的时间，用于算耗时
    private final Map<String, Long> actionStarts = new ConcurrentHashMap<>();
    private final Map<String, Boolean> recorded = new ConcurrentHashMap<>();

    public interface OnRunResultListener {
        void onRunResultRecorded();
    }

    public static RunResultSaver getInstance() {
        if (instance == null) {
            synchronized (RunResultSaver.class) {
                if (instance == null) instance = new RunResultSaver();
            }
        }
        return instance;
    }

    /** 任务每次开始运行时调用，记录本轮起点。 */
    public void beginRun(String taskId) {
        if (taskId == null) return;
        this.runMarks.put(taskId, System.currentTimeMillis());
    }

    public long getRunBeginTime(String taskId) {
        Long value = taskId == null ? null : this.runMarks.get(taskId);
        return value == null ? 0L : value;
    }

    public void markStart(Action action, String taskId) {
        if (action == null) return;
        this.actionStarts.put(action.getId(), System.currentTimeMillis());
        this.recorded.put(action.getId(), Boolean.FALSE);
        // 打「运行中」标记：编辑页角标实时跟随进度（蓝色点）
        try {
            this.results.put(action.getId(), new ActionRunResult(action.getId(),
                    ActionRunResult.STATUS_RUNNING, 0, taskId, System.currentTimeMillis()));
            notifyListeners();
        } catch (Throwable ignored) {
        }
    }

    /** 兼容旧调用（无任务 id），角标 RUNNING 收尾时无法按任务过滤，仅测试用。 */
    public void markStart(Action action) {
        markStart(action, null);
    }

    /** 本轮运行结束（含异常/手动停止）：把该任务所有还挂在「运行中」的动作收尾为失败，避免角标永久显示蓝点。 */
    public void finishRun(String taskId) {
        boolean changed = false;
        for (Map.Entry<String, ActionRunResult> entry : this.results.entrySet()) {
            ActionRunResult result = entry.getValue();
            if (result.status == ActionRunResult.STATUS_RUNNING
                    && (taskId == null || result.taskId == null || taskId.equals(result.taskId))) {
                entry.setValue(new ActionRunResult(result.actionId, ActionRunResult.STATUS_ERROR,
                        result.duration, result.taskId, result.timestamp));
                this.actionStarts.remove(result.actionId);
                changed = true;
            }
        }
        if (changed) notifyListeners();
    }

    /** 本轮执行中是否已经记录过结果（动作可能在 execute 内部就走了失败分支）。 */
    public boolean wasRecorded(Action action) {
        if (action == null) return false;
        return Boolean.TRUE.equals(this.recorded.get(action.getId()));
    }

    /** 动作执行结束后记录结果，耗时从 markStart 算起；同时快照输出针脚值、失败时按开关存截图。 */
    public void record(Action action, int status, String taskId) {
        if (action == null) return;
        Long start = this.actionStarts.remove(action.getId());
        long duration = start == null ? 0L : System.currentTimeMillis() - start;
        this.recorded.put(action.getId(), Boolean.TRUE);
        ActionRunResult result = new ActionRunResult(action.getId(), status, duration, taskId, System.currentTimeMillis());
        try {
            // 输出针脚快照：二进制与列表数据太大不进快照；纯执行线无展示意义
            for (top.bogey.touch_tool.bean.pin.Pin pin : action.getPins()) {
                if (!pin.isOut() || pin.isHide()) continue;
                top.bogey.touch_tool.bean.pin.pin_objects.PinBase value = pin.getValue();
                if (value instanceof top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage
                        || value instanceof top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinList
                        || value instanceof top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute) continue;
                String text = value == null ? null : value.toString();
                if (text == null || text.isEmpty() || "null".equals(text)) continue;
                if (text.length() > 120) text = text.substring(0, 120) + "…";
                result.outputs.add(new String[]{pin.getTitle(), text});
            }
        } catch (Throwable ignored) {
            // 快照失败不影响任务运行
        }
        // 失败截图：开关打开才存（设置页「失败时截图」），每任务目录只留最近 20 张
        if (status != ActionRunResult.STATUS_SUCCESS
                && Boolean.TRUE.equals(top.bogey.touch_tool.bean.save.setting.SettingSaver.TASK_LOG_FAIL_SCREENSHOT.get())) {
            result.screenshotPath = saveFailureScreenshot(taskId);
        }
        this.results.put(action.getId(), result);
        top.bogey.touch_tool.utils.DevDiag.log("run", "action=" + action.getId() + " status=" + status + " ms=" + duration);
        notifyListeners();
    }

    private void notifyListeners() {
        for (OnRunResultListener listener : this.listeners) {
            try {
                listener.onRunResultRecorded();
            } catch (Throwable ignored) {
            }
        }
    }

    // 每个任务最多保留的失败截图数，防止长期运行吃满磁盘
    private static final int MAX_FAILURE_SCREENSHOTS = 20;

    /** 失败瞬间保存屏幕快照，返回文件路径（失败或服务不可用返回 null）。 */
    private String saveFailureScreenshot(String taskId) {
        try {
            top.bogey.touch_tool.service.MainAccessibilityService service =
                    top.bogey.touch_tool.MainApplication.getInstance().getService();
            if (service == null) return null;
            android.graphics.Bitmap bitmap = service.tryGetScreenShot();
            if (bitmap == null) return null;
            java.io.File dir = new java.io.File(top.bogey.touch_tool.MainApplication.getInstance().getFilesDir(),
                    "run_screenshots" + java.io.File.separator + (taskId == null ? "unknown" : taskId));
            if (!dir.exists() && !dir.mkdirs()) return null;
            java.io.File file = new java.io.File(dir, System.currentTimeMillis() + ".jpg");
            try (java.io.FileOutputStream out = new java.io.FileOutputStream(file)) {
                bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 60, out);
            }
            cleanupOldScreenshots(dir);
            return file.getAbsolutePath();
        } catch (Exception e) {
            return null;
        }
    }

    /** 清理旧失败截图：按修改时间降序只保留最新 MAX_FAILURE_SCREENSHOTS 张。 */
    private void cleanupOldScreenshots(java.io.File dir) {
        try {
            java.io.File[] files = dir.listFiles((d, name) -> name.endsWith(".jpg"));
            if (files == null || files.length <= MAX_FAILURE_SCREENSHOTS) return;
            java.util.Arrays.sort(files, (a, b) -> Long.compare(b.lastModified(), a.lastModified()));
            for (int i = MAX_FAILURE_SCREENSHOTS; i < files.length; i++) {
                //noinspection ResultOfMethodCallIgnored
                files[i].delete();
            }
        } catch (Exception ignored) {
        }
    }

    public java.util.Set<String> actionIds() {
        return new java.util.HashSet<>(this.results.keySet());
    }

    public int size() {
        return this.results.size();
    }

    public ActionRunResult get(String actionId) {
        return actionId == null ? null : this.results.get(actionId);
    }

    public void clear() {
        this.results.clear();
        this.runMarks.clear();
    }

    public void addListener(OnRunResultListener listener) {
        if (listener != null) this.listeners.add(listener);
    }

    public void removeListener(OnRunResultListener listener) {
        if (listener != null) this.listeners.remove(listener);
    }
}
