package top.bogey.touch_tool.bean.other.run;

/** 单个动作最近一次运行的结果。 */
public class ActionRunResult {
    public static final int STATUS_SUCCESS = 0;
    public static final int STATUS_UNACHIEVED = 1;
    public static final int STATUS_ERROR = 2;

    public final String actionId;
    public final int status;
    public final long duration;
    public final String taskId;
    public final long timestamp;

    public ActionRunResult(String actionId, int status, long duration, String taskId, long timestamp) {
        this.actionId = actionId;
        this.status = status;
        this.duration = duration;
        this.taskId = taskId;
        this.timestamp = timestamp;
    }

    /** 耗时显示：小于 1 秒保留毫秒，否则用秒。 */
    public static String formatDuration(long ms) {
        if (ms < 1000L) return ms + "ms";
        return String.format(java.util.Locale.US, "%.1fs", ms / 1000.0d);
    }
}
