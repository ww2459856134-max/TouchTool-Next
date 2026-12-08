package top.bogey.touch_tool.bean.action.virtual;

import com.google.gson.JsonObject;

import java.util.List;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinList;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/**
 * 获取当前所有运行中的虚拟屏，输出文本列表（每项形如「#2 1080x1920」）。
 */
public class ListVirtualDisplaysAction extends ExecuteAction {
    private final transient Pin listPin = new Pin(new PinList(new PinString()), R.string.vd_pin_list, true);
    private final transient Pin elsePin = new Pin(new PinExecute(), R.string.vd_pin_fail, true);

    public ListVirtualDisplaysAction() {
        super(ActionType.VD_GET_ALL);
        addPins(listPin, elsePin);
    }

    public ListVirtualDisplaysAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(listPin, elsePin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        List<ShizukuVirtualDisplayManager.Session> sessions = ShizukuVirtualDisplayManager.listSessions();
        if (sessions == null || sessions.isEmpty()) {
            executeNext(runnable, elsePin);
            return;
        }
        PinList list = listPin.getValue(PinList.class);
        list.clear();
        for (ShizukuVirtualDisplayManager.Session session : sessions) {
            PinString item = new PinString("#" + session.displayId + " " + session.summary());
            list.add(item);
        }
        executeNext(runnable, outPin);
    }
}
