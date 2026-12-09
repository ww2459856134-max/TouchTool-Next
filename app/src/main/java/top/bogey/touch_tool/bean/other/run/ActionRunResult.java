package top.bogey.touch_tool.bean.other.run;

import java.util.ArrayList;
import java.util.List;

/** 单个动作最近一次运行的结果。 */
public class ActionRunResult {
    public static final int STATUS_SUCCESS = 0;
    public static final int STATUS_UNACHIEVED = 1;
    public static final int STATUS_ERROR = 2;
    // 运行中：动作开始执行先打这个标记，编辑页角标实时跟随进度（蓝色）
    public static final int STATUS_RUNNING = 3;

    public final String actionId;
    public final int status;
    public final long duration;
    public final String taskId;
    public final long timestamp;
    // 输出针脚快照：[针脚名, 针脚值文本]，点角标弹详情用
    public final List<String[]> outputs = new ArrayList<>();
    // 失败时自动保存的屏幕截图路径（可能为空）
    public String screenshotPath;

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
