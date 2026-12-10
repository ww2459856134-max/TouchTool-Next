package top.bogey.touch_tool.bean.save.task;

import com.google.gson.JsonObject;

/**
 * 任务存档迁移器：把旧版本的任务 JSON 逐步升级到当前结构。
 * <p>
 * 什么时候需要在这里加一步：
 * 改字段类型（int → enum）、改字段语义、把字段拆开或合并。
 * <p>
 * 什么时候不需要：
 * 单纯改字段名、加字段、删字段——{@code @SerializedName} 和 Gson 的默认值机制已经覆盖。
 * <p>
 * 设计要点：
 * 1. 一步一步往上爬（v0→v1→v2），不要写 v0→v3 的直跳，否则用户跨版本升级时要为每条路径各写一个转换函数；
 * 2. 版本号高于当前的（用户装了新版又装回旧版）一律原样返回，不降级改写，否则再升回去数据就坏了；
 * 3. 迁移过程中抛异常时，调用方负责回滚到备份，绝不能让半个迁移结果落盘。
 */
public final class TaskMigrator {

    private TaskMigrator() {
    }

    /**
     * 迁移任务 JSON。
     *
     * @param json 原始 JSON（会被就地修改，调用方可传副本）
     * @return 迁移后的 JSON，保证 schemaVersion 等于当前版本（未来版本除外）
     */
    public static JsonObject migrate(JsonObject json) {
        if (json == null) return null;
        int from = readVersion(json);
        int current = currentVersion();

        // 已是最新，或来自更高的版本：原样返回。
        // 后者不能"顺手降级"——用户可能只是临时回退，改动会让数据在下次升级时错乱。
        if (from >= current) return json;

        if (from < 1) v0_to_v1(json);
        // 以后的版本在这里续写：if (from < 2) v1_to_v2(json);

        json.addProperty("schemaVersion", current);
        return json;
    }

    public static int readVersion(JsonObject json) {
        if (json == null) return 0;
        try {
            if (json.has("schemaVersion")) return json.get("schemaVersion").getAsInt();
        } catch (Exception ignored) {
            // 字段存在但不是数字：当成老数据
        }
        return 0;
    }

    public static int currentVersion() {
        return top.bogey.touch_tool.bean.task.Task.SCHEMA_VERSION;
    }

    // v0 → v1 的占位实现。
    // v0 是"引入 schemaVersion 之前"的全部历史数据，结构和 v1 一致，
    // 因此这里只需要把版本号写上去。后续版本把真正需要转换的逻辑加在这个方法下方。
    private static void v0_to_v1(JsonObject json) {
        // 目前无结构变更
    }
}
