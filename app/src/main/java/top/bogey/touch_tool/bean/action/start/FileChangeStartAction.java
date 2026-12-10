package top.bogey.touch_tool.bean.action.start;

import android.os.FileObserver;

import com.google.gson.JsonObject;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBoolean;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinTime;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleLineString;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.pin.special_pin.NotLinkAblePin;
import top.bogey.touch_tool.service.TaskInfoSummary;
import top.bogey.touch_tool.service.TaskRunnable;

public class FileChangeStartAction extends StartAction {
    // 重命名追踪：MOVED_FROM 记录原路径，MOVED_TO 时取出作为旧文件路径
    private static final Map<String, String> renameFromMap = new HashMap<>();

    // 重命名配对等待：MOVED_FROM 先挂起，配对成功→重命名；超时未配对→按删除触发
    private static final Map<String, Runnable> pendingRenameMap = new HashMap<>();
    private static final long RENAME_PAIR_TIMEOUT_MS = 400;
    private static final android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());

    private final transient Pin pathPin = new NotLinkAblePin(new PinSingleLineString(), R.string.file_change_start_action_path);
    private final transient Pin eventPin = new NotLinkAblePin(new PinSingleSelect(R.array.file_change_events), R.string.file_change_start_action_event);
    private final transient Pin changedPathPin = new Pin(new PinString(), R.string.file_change_start_action_changed_path, true);
    private final transient Pin eventTypePin = new Pin(new PinString(), R.string.file_change_start_action_event_type, true);
    private final transient Pin fileNamePin = new Pin(new PinString(), R.string.file_change_start_action_file_name, true);
    private final transient Pin parentPathPin = new Pin(new PinString(), R.string.file_change_start_action_parent_path, true);
    private final transient Pin isDirPin = new Pin(new PinBoolean(false), R.string.file_change_start_action_is_dir, true);
    private final transient Pin oldPathPin = new Pin(new PinString(), R.string.file_change_start_action_old_path, true);
    private final transient Pin triggerTimePin = new Pin(new PinTime(), R.string.file_change_start_action_trigger_time, true);

    public FileChangeStartAction() {
        super(ActionType.FILE_CHANGE_START);
        addPins(pathPin, eventPin, changedPathPin, eventTypePin, fileNamePin, parentPathPin, isDirPin, oldPathPin, triggerTimePin);
    }

    public FileChangeStartAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(pathPin, eventPin, changedPathPin, eventTypePin, fileNamePin, parentPathPin, isDirPin, oldPathPin, triggerTimePin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        super.execute(runnable, pin);
        TaskInfoSummary.FileChangeInfo info = TaskInfoSummary.getInstance().getFileChangeInfo();
        if (info == null) return;
        String path = info.path() == null ? "" : info.path();
        File file = new File(path);

        changedPathPin.getValue(PinString.class).setValue(path);
        int category = categoryOf(info.event());
        if (info.rename()) category = 4;
        eventTypePin.getValue(PinString.class).setValue(category == 1 ? "修改" : category == 2 ? "创建" : category == 3 ? "删除" : category == 4 ? "重命名" : "");
        fileNamePin.getValue(PinString.class).setValue(file.getName());
        String parent = file.getParent();
        parentPathPin.getValue(PinString.class).setValue(parent == null ? "" : parent);
        isDirPin.getValue(PinBoolean.class).setValue(file.isDirectory());
        oldPathPin.getValue(PinString.class).setValue(info.oldPath() == null ? "" : info.oldPath());
        triggerTimePin.getValue(PinTime.class).setValue(System.currentTimeMillis());
        executeNext(runnable, executePin);
    }

    @Override
    public boolean ready() {
        TaskInfoSummary.FileChangeInfo info = TaskInfoSummary.getInstance().getFileChangeInfo();
        if (info == null) return false;
        String watchPath = getPath();
        if (watchPath == null || watchPath.isEmpty()) return false;
        String changedPath = info.path();
        if (changedPath == null || changedPath.isEmpty()) return false;
        // 监听对象是具体文件或目录（目录一层，递归时含子目录）都允许命中
        if (!changedPath.equals(watchPath) && !changedPath.startsWith(watchPath + "/") && !watchPath.startsWith(changedPath + "/")) return false;

        int category = categoryOf(info.event());
        if (info.rename()) category = 4;
        if (category == 0) return false;
        int index = eventPin.getValue(PinSingleSelect.class).getIndex();
        if (index <= 0) return true; // 任何变更
        return index == category;
    }

    public String getPath() {
        return pathPin.getValue(PinString.class).getValue();
    }

    /** 原生事件归类：1=修改 2=创建 3=删除，0=忽略 */
    public static int categoryOf(int event) {
        int e = event & FileObserver.ALL_EVENTS;
        if ((e & (FileObserver.MODIFY | FileObserver.CLOSE_WRITE | FileObserver.ATTRIB)) != 0) return 1;
        if ((e & (FileObserver.CREATE | FileObserver.MOVED_TO)) != 0) return 2;
        if ((e & (FileObserver.DELETE | FileObserver.MOVED_FROM | FileObserver.DELETE_SELF)) != 0) return 3;
        return 0;
    }

    /** 记录一次 MOVED_FROM 的原路径（按父目录存最近一条），供随后 MOVED_TO 取出 */
    public static void putRenameFrom(String oldPath) {
        synchronized (renameFromMap) {
            String parent = new File(oldPath).getParent();
            if (parent != null) renameFromMap.put(parent, oldPath);
        }
    }

    /**
     * MOVED_FROM 入口：挂起等待配对，超时未等到 MOVED_TO 则按「删除」触发
     */
    public static void handleMovedFrom(String oldPath) {
        String parent = new File(oldPath).getParent();
        Runnable pending = new Runnable() {
            @Override
            public void run() {
                synchronized (pendingRenameMap) {
                    if (pendingRenameMap.remove(parent) != this) return; // 已被 MOVED_TO 消费，跳过
                }
                synchronized (renameFromMap) {
                    renameFromMap.remove(parent);
                }
                TaskInfoSummary.getInstance().setFileChangeInfo(oldPath, FileObserver.DELETE, oldPath, false);
            }
        };
        synchronized (pendingRenameMap) {
            Runnable old = pendingRenameMap.put(parent, pending);
            if (old != null) mainHandler.removeCallbacks(old);
        }
        mainHandler.postDelayed(pending, RENAME_PAIR_TIMEOUT_MS);
    }

    /**
     * MOVED_TO 入口：取出同目录最近一次改名前的原路径，配对成功返回旧路径（重命名）
     */
    public static String handleMovedTo(String newPath) {
        String parent = new File(newPath).getParent();
        synchronized (pendingRenameMap) {
            Runnable pending = parent == null ? null : pendingRenameMap.remove(parent);
            if (pending != null) mainHandler.removeCallbacks(pending);
        }
        String old = null;
        synchronized (renameFromMap) {
            if (parent != null) old = renameFromMap.remove(parent);
        }
        return old;
    }

    /** 删除事件时清理该目录的追踪记录，防串扰 */
    public static void clearRenameFrom(String path) {
        synchronized (renameFromMap) {
            String parent = new File(path).getParent();
            if (parent != null) renameFromMap.remove(parent);
        }
    }
}
