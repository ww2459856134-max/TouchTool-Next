package top.bogey.touch_tool.bean.save.task;

import com.tencent.mmkv.MMKV;

import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.GsonUtil;

public class TaskSave {
    private final MMKV mmkv;
    private final String key;

    private Task task;
    private long time = System.currentTimeMillis();

    public TaskSave(MMKV mmkv, String key) {
        this.mmkv = mmkv;
        this.key = key;
    }

    public TaskSave(MMKV mmkv, Task task) {
        this.mmkv = mmkv;
        this.key = task.getId();
        setTask(task);
    }

    public Task getTask() {
        if (task == null) {
            try {
                task = GsonUtil.getAsObject(mmkv.decodeString(key), Task.class, null);
            } catch (Exception e) {
                AppLog.e(e);
            }
        }
        time = System.currentTimeMillis();
        return task;
    }

    public Task getOriginTask() {
        try {
            return GsonUtil.getAsObject(mmkv.decodeString(key), Task.class, null);
        } catch (Exception e) {
            AppLog.e(e);
        }
        return null;
    }

    public void setTask(Task task) {
        this.task = task;
        String json = serializeSafely(task);
        if (json != null) mmkv.encode(key, json);
    }

    /**
     * 序列化任务。保存发生在工作线程，而编辑画布会在主线程增删动作/针脚，
     * 直接 toJson 会撞上 ConcurrentModificationException。这里先重试几次，
     * 仍失败就回到主线程串行序列化（主线程不会同时改模型，结果一定一致）。
     */
    private String serializeSafely(Task task) {
        for (int i = 0; i < 3; i++) {
            try {
                return GsonUtil.toJson(task);
            } catch (java.util.ConcurrentModificationException e) {
                try {
                    Thread.sleep(30L);
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        final String[] result = new String[1];
        final java.util.concurrent.CountDownLatch latch = new java.util.concurrent.CountDownLatch(1);
        new android.os.Handler(android.os.Looper.getMainLooper()).post(() -> {
            try {
                result[0] = GsonUtil.toJson(task);
            } catch (Throwable throwable) {
                AppLog.e(throwable);
            } finally {
                latch.countDown();
            }
        });
        try {
            latch.await(3L, java.util.concurrent.TimeUnit.SECONDS);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
        return result[0];
    }

    // 大于10分钟没使用回收内存
    public void recycle() {
        long current = System.currentTimeMillis();
        if (current - time > 10 * 60 * 1000) {
            task = null;
        }
    }

    public void remove() {
        mmkv.remove(key);
    }
}
