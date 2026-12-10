package top.bogey.touch_tool.bean.save.task;

import com.tencent.mmkv.MMKV;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * 任务存档备份。
 * <p>
 * 必须使用独立的 MMKV 命名空间：{@link TaskSaver#load()} 是拿 {@code mmkv.allKeys()} 遍历建任务列表的，
 * 如果把备份写成 {@code TASK_DB} 里的 {@code xxx.backup} 键，重启后它会被当成一个任务加载进列表，
 * 用户界面上会凭空多出一堆乱码名字的任务。
 * <p>
 * 保留策略：每个任务最多留 {@link #MAX_BACKUPS_PER_TASK} 份，按时间从新到旧保留。
 */
public final class TaskBackup {

    private static final int MAX_BACKUPS_PER_TASK = 2;
    private static final String SEP = "@";

    private static MMKV mmkv;

    private TaskBackup() {
    }

    private static synchronized MMKV store() {
        if (mmkv == null) {
            mmkv = MMKV.mmkvWithID("TASK_BACKUP", MMKV.SINGLE_PROCESS_MODE);
        }
        return mmkv;
    }

    /**
     * 备份一份原始 JSON。在迁移、覆盖写入之前调用。
     *
     * @param taskId 任务 id
     * @param json   迁移前/覆盖前的原始内容
     */
    public static void save(String taskId, String json) {
        if (taskId == null || json == null) return;
        try {
            MMKV kv = store();
            long now = System.currentTimeMillis();
            kv.encode(taskId + SEP + now, json);

            // 清理过期备份：只保留最新的若干份
            List<Long> stamps = stampsOf(taskId);
            for (int i = MAX_BACKUPS_PER_TASK; i < stamps.size(); i++) {
                kv.remove(taskId + SEP + stamps.get(i));
            }
        } catch (Exception ignored) {
            // 备份失败不能阻断主流程
        }
    }

    /**
     * 取该任务最近一次备份的原始 JSON。
     *
     * @return 备份内容，没有则返回 null
     */
    public static String latest(String taskId) {
        if (taskId == null) return null;
        try {
            List<Long> stamps = stampsOf(taskId);
            if (stamps.isEmpty()) return null;
            return store().decodeString(taskId + SEP + stamps.get(0));
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 在备份存在的情况下，用备份内容覆盖 {@code TASK_DB} 里对应任务的当前内容。
     * 迁移失败时调用，用于回滚。
     *
     * @return 是否回滚成功
     */
    public static boolean restore(String taskId, MMKV taskMmkv) {
        String json = latest(taskId);
        if (json == null || taskMmkv == null) return false;
        try {
            taskMmkv.encode(taskId, json);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 该任务已有的备份时间戳，按从新到旧排序。
     */
    private static List<Long> stampsOf(String taskId) {
        List<Long> stamps = new ArrayList<>();
        try {
            String[] keys = store().allKeys();
            if (keys == null) return stamps;
            String prefix = taskId + SEP;
            for (String key : keys) {
                if (!key.startsWith(prefix)) continue;
                try {
                    stamps.add(Long.parseLong(key.substring(prefix.length())));
                } catch (NumberFormatException ignored) {
                    // 不是本任务的备份键
                }
            }
            stamps.sort(Comparator.reverseOrder());
        } catch (Exception ignored) {
        }
        return stamps;
    }

    /**
     * 清空某个任务的全部备份（任务删除时调用，避免备份泄漏）。
     */
    public static void clear(String taskId) {
        if (taskId == null) return;
        try {
            MMKV kv = store();
            for (Long stamp : stampsOf(taskId)) {
                kv.remove(taskId + SEP + stamp);
            }
        } catch (Exception ignored) {
        }
    }
}
