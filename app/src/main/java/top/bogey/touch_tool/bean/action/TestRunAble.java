package top.bogey.touch_tool.bean.action;

import top.bogey.touch_tool.bean.task.Task;

/**
 * 单卡试跑（E2）：支持试跑的识别类动作实现此接口。
 * 卡片按钮组会自动出现「试跑识别」按钮：立即截屏执行一次匹配，
 * 在截图上画出命中框 + 相似度 + 耗时，不执行点击。
 */
public interface TestRunAble {
    /**
     * 执行一次试跑。无障碍服务未就绪 / 截屏失败 / 无模板时返回 null。
     * 应在后台线程调用（内部有 native 匹配，耗时几十到几百毫秒）。
     */
    TestRunResult testRun();

    /**
     * 一键采纳阈值建议（LE2）：把建议值写入本动作的相似度针脚并通知刷新。
     * 返回是否写入成功。
     */
    boolean adoptThreshold(Task task, int value);
}
