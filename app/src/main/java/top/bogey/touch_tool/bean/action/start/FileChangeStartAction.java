package top.bogey.touch_tool.bean.action.start;

import android.os.FileObserver;

import com.google.gson.JsonObject;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleLineString;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.pin.special_pin.NotLinkAblePin;
import top.bogey.touch_tool.service.TaskInfoSummary;
import top.bogey.touch_tool.service.TaskRunnable;

public class FileChangeStartAction extends StartAction {
    private final transient Pin pathPin = new NotLinkAblePin(new PinSingleLineString(), R.string.file_change_start_action_path);
    private final transient Pin eventPin = new NotLinkAblePin(new PinSingleSelect(R.array.file_change_events), R.string.file_change_start_action_event);
    private final transient Pin changedPathPin = new Pin(new PinString(), R.string.file_change_start_action_changed_path, true);

    public FileChangeStartAction() {
        super(ActionType.FILE_CHANGE_START);
        addPins(pathPin, eventPin, changedPathPin);
    }

    public FileChangeStartAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(pathPin, eventPin, changedPathPin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        super.execute(runnable, pin);
        TaskInfoSummary.FileChangeInfo info = TaskInfoSummary.getInstance().getFileChangeInfo();
        if (info == null) return;
        changedPathPin.getValue(PinString.class).setValue(info.path());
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
        // 监听对象是具体文件或目录（目录仅一层，非递归）都允许命中
        if (!changedPath.equals(watchPath) && !changedPath.startsWith(watchPath + "/") && !watchPath.startsWith(changedPath + "/")) return false;

        int category = categoryOf(info.event());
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
}
