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

    public void markStart(Action action) {
        if (action == null) return;
        this.actionStarts.put(action.getId(), System.currentTimeMillis());
        this.recorded.put(action.getId(), Boolean.FALSE);
    }

    /** 本轮执行中是否已经记录过结果（动作可能在 execute 内部就走了失败分支）。 */
    public boolean wasRecorded(Action action) {
        if (action == null) return false;
        return Boolean.TRUE.equals(this.recorded.get(action.getId()));
    }

    /** 动作执行结束后记录结果，耗时从 markStart 算起。 */
    public void record(Action action, int status, String taskId) {
        if (action == null) return;
        Long start = this.actionStarts.remove(action.getId());
        long duration = start == null ? 0L : System.currentTimeMillis() - start;
        this.recorded.put(action.getId(), Boolean.TRUE);
        this.results.put(action.getId(), new ActionRunResult(action.getId(), status, duration, taskId, System.currentTimeMillis()));
        top.bogey.touch_tool.utils.DevDiag.log("run", "action=" + action.getId() + " status=" + status + " ms=" + duration);
        for (OnRunResultListener listener : this.listeners) {
            try {
                listener.onRunResultRecorded();
            } catch (Throwable ignored) {
            }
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
