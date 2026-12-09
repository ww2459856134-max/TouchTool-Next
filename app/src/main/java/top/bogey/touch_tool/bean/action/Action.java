package top.bogey.touch_tool.bean.action;

import android.graphics.Point;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.base.Identity;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.PinListener;
import top.bogey.touch_tool.bean.pin.pin_objects.PinAdd;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinMap;
import top.bogey.touch_tool.bean.pin.pin_objects.PinObject;
import top.bogey.touch_tool.bean.other.log.LogInfo;
import top.bogey.touch_tool.bean.other.log.NormalLog;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinList;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.save.setting.SettingSaver;
import top.bogey.touch_tool.bean.save.variable.VariableSaver;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.bean.task.Variable;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.GsonUtil;

public abstract class Action extends Identity implements PinListener {
    // 任务中只能存在一个
    public final static int SINGLE_IN_TASK = 1;
    // 任务中这个动作互相同步数据
    public final static int SYNC_IN_TASK = 2;


    private final ActionType type;
    private final List<Pin> pins = new ArrayList<>();

    private ExpandType expandType;
    private boolean locked = false;
    private Point pos = new Point();

    protected transient List<Pin> tmpPins = new ArrayList<>();
    protected final transient Set<ActionListener> listeners = new HashSet<>();

    private transient int flag = 0;

    protected Action(ActionType type) {
        this.type = type;
        expandType = ExpandType.values()[SettingSaver.BLUEPRINT_CARD_EXPAND_STATE.get()];
    }

    protected Action(JsonObject jsonObject) {
        super(jsonObject);
        type = GsonUtil.getAsObject(jsonObject, "type", ActionType.class, null);
        assert type != null;
        expandType = GsonUtil.getAsObject(jsonObject, "expandType", ExpandType.class, ExpandType.HALF);
        locked = GsonUtil.getAsBoolean(jsonObject, "locked", false);
        pos = GsonUtil.getAsObject(jsonObject, "pos", Point.class, new Point());
        tmpPins = GsonUtil.getAsObject(jsonObject, "pins", TypeToken.getParameterized(ArrayList.class, Pin.class).getType(), new ArrayList<>());
    }

    public void addPin(Pin pin) {
        addPin(pins.size(), pin);
    }

    public void addPin(Pin flag, Pin pin) {
        int index = pins.indexOf(flag);
        if (index == -1) return;
        addPin(index, pin);
    }

    public void addPin(int index, Pin pin) {
        if (pin == null) return;
        if (getPinById(pin.getId()) != null) return;
        pins.add(index, pin);
        pin.setOwnerId(getId());
        pin.addListener(this);
        listeners.stream().filter(Objects::nonNull).forEach(listener -> listener.onPinAdded(pin, index));
    }

    public void addPins(Pin... pins) {
        for (Pin pin : pins) addPin(pin);
    }

    // 从临时列表中获取一个类似的针脚加入到正式列表中
    public void reAddPin(Pin def) {
        reAddPin(def, false);
    }

    public void reAddPin(Pin def, boolean backSync) {
        if (!tmpPins.isEmpty()) {
            Pin tmpPin = tmpPins.get(0);
            if (def.isSameClass(tmpPin)) {
                tmpPins.remove(0);
                def.sync(tmpPin);
            } else {
                if (backSync) {
                    tmpPins.remove(0);
                    def.setValue(tmpPin.getValue());
                    def.sync(tmpPin);
                }
            }
        }
        addPin(def);
    }

    public void reAddPins(Pin... pins) {
        List<Pin> list = new ArrayList<>(Arrays.asList(pins));
        for (Pin e : list) reAddPin(e);
    }

    // 从临时列表获取一系列类似针脚加入到正式列表中，直到出现添加针脚为止
    public void reAddPins(Pin def) {
        if (tmpPins.isEmpty()) {
            return;
        }

        Pin tmpPin = tmpPins.get(0);
        while (!tmpPin.isSameClass(PinAdd.class)) {
            if (def.isSameClass(tmpPin)) {
                Pin copy = def.newCopy();
                if (copy.getTitleId() == 0) {
                    copy.setTitle(tmpPin.getTitle());
                }
                reAddPin(copy);
            } else {
                tmpPins.remove(0);
            }
            if (tmpPins.isEmpty()) break;
            tmpPin = tmpPins.get(0);
        }
    }

    // 从临时列表获取一系列针脚加入到正式列表中，直到出现添加针脚或到结束
    public void reAddPins(Pin def, boolean toEnd) {
        if (tmpPins.isEmpty()) {
            return;
        }

        Pin tmpPin = tmpPins.get(0);
        while (toEnd || !tmpPin.isSameClass(PinAdd.class)) {
            if (def != null) tmpPin.setTitleId(def.getTitleId());
            addPin(tmpPin);
            tmpPins.remove(0);

            if (tmpPins.isEmpty()) break;
            tmpPin = tmpPins.get(0);
        }
    }

    public void removePin(Pin pin) {
        if (pin == null) return;
        if (pins.remove(pin)) {
            pin.removeListener(this);
            listeners.stream().filter(Objects::nonNull).forEach(listener -> listener.onPinRemoved(pin));
        }
    }

    public void removePin(Task context, Pin pin) {
        if (pin == null) return;
        pin.clearLinks(context);
        removePin(pin);
    }

    public Pin getPinById(String id) {
        return pins.stream().filter(pin -> pin.getId().equals(id)).findFirst().orElse(null);
    }

    public Pin getPinByUid(String uid) {
        return pins.stream().filter(pin -> pin.getUid().equals(uid)).findFirst().orElse(null);
    }

    public Pin getPinByTitle(String title) {
        return pins.stream().filter(p -> p.isOut() && p.getTitle().equals(title)).findFirst().orElse(null);
    }

    public Pin findConnectToAblePin(Pin pin) {
        return pins.stream().filter(p -> p.linkAble() && p.linkAble(pin)).findFirst().orElse(null);
    }

    public void addListener(ActionListener listener) {
        listeners.add(listener);
    }

    public void removeListener(ActionListener listener) {
        listeners.remove(listener);
    }

    @Override
    public Action copy() {
        return GsonUtil.copy(this, Action.class);
    }

    @Override
    public Action newCopy() {
        Action copy = copy();
        copy.setId(UUID.randomUUID().toString());
        copy.setLocked(false);
        copy.getPins().forEach(pin -> {
            pin.setId(UUID.randomUUID().toString());
            pin.setOwnerId(copy.getId());
            pin.getLinks().clear();
        });

        copy.pos.offset(1, 1);
        return copy;
    }

    @Override
    public String getTitle() {
        ActionInfo info = ActionInfo.getActionInfo(getType());
        if (info == null) return "";
        return info.getTitle();
    }

    public abstract void execute(TaskRunnable runnable, Pin pin);

    public void executeNext(TaskRunnable runnable, Pin pin) {
        // 本动作到此结束：走「未达成」针脚记为未达成，其余记为成功
        String finishTaskId = runnable.getStartTask() == null ? null : runnable.getStartTask().getId();
        top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().record(
                this,
                isUnachievedPin(pin)
                        ? top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_UNACHIEVED
                        : top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_SUCCESS,
                finishTaskId);

        beforeExecuteNext(runnable, pin);

        if (runnable.isCurrentInterrupt()) return;
        if (pin == null) return;
        if (!pin.isOut()) return;

        Pin linkedPin = pin.getLinkedPin(runnable.getTask());
        if (linkedPin == null) return;
        Action action = runnable.getTask().getAction(linkedPin.getOwnerId());
        if (action == null) return;

        runnable.addExecuteProgress(action);
        runnable.addDebugLog(action, 1);
        action.resetReturnValue(runnable, linkedPin);
        // 记录运行结果，蓝图卡片据此显示运行角标
        String runTaskId = runnable.getStartTask() == null ? null : runnable.getStartTask().getId();
        top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().markStart(action, runTaskId);
        try {
            action.execute(runnable, linkedPin);
            // 执行过程中已经记过结果（比如走了未达成分支）就不要覆盖成成功
            if (!top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().wasRecorded(action)) {
                top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance()
                        .record(action, top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_SUCCESS, runTaskId);
            }
        } catch (RuntimeException e) {
            top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance()
                    .record(action, top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_ERROR, runTaskId);
            throw e;
        }
    }

    /** 这个针脚是不是「未达成」的失败分支（各动作的 elsePin）。 */
    public boolean isUnachievedPin(Pin pin) {
        if (pin == null) return false;
        if (!(pin.getValue() instanceof top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute)) return false;
        return pin.getTitleId() == top.bogey.touch_tool.R.string.if_action_else;
    }

    public void beforeExecuteNext(TaskRunnable runnable, Pin pin) {
        runnable.addDebugLog(this, -1);
    }

    public abstract void calculate(TaskRunnable runnable, Pin pin);

    // 未达成标记（HID 通道失败回退、条件不满足等场景），transient 不入存档
    private transient boolean unachieved = false;

    public void markUnachieved() {
        unachieved = true;
    }

    public boolean isUnachieved() {
        return unachieved;
    }

    public void resetUnachieved() {
        unachieved = false;
    }

    public void resetReturnValue(TaskRunnable runnable, Pin pin) {

    }

    public <T extends PinObject> T getPinValue(TaskRunnable runnable, Pin pin) {
        if (pin.isOut()) {
            resetReturnValue(runnable, pin);
            calculate(runnable, pin);
            runnable.addDebugLog(this, 0);
            runnable.addCalculateProgress(this);
            return returnValue(pin.getValue());
        }

        if (pin.isLinked()) {
            Pin linkedPin = pin.getLinkedPin(runnable.getTask());
            if (linkedPin != null) {
                Action action = runnable.getTask().getAction(linkedPin.getOwnerId());
                if (action != null) {
                    T pinValue = action.getPinValue(runnable, linkedPin);
                    pin.setValue(pinValue);
                    return pinValue;
                }
            }
        }
        // 变量插值：未连线文本针脚中的 {变量名} 在运行时替换为变量值；写进拷贝，不污染针脚原配置。
        // 未匹配到变量的占位符原样保留（方便发现拼写错误），任何异常都不影响任务继续执行
        T value = returnValue(pin.getValue());
        PinObject live = pin.getValue();
        if (live instanceof PinString src
                && src.getValue() != null && src.getValue().contains("{")) {
            try {
                String original = src.getValue();
                String replaced = top.bogey.touch_tool.utils.VariableInterpolation.interpolate(
                        runnable.getTask(), original);
                if (value instanceof PinString copyString) {
                    copyString.setValue(replaced);
                } else if (!replaced.equals(original)) {
                    @SuppressWarnings("unchecked")
                    T newValue = (T) new PinString(replaced);
                    value = newValue;
                }
                // 诊断：占位符没被替换时，把任务内与全局变量的实际名字和值写进日志，方便定位找不到变量的原因
                if (replaced.equals(original)) {
                    StringBuilder diag = new StringBuilder("[插值] 未替换 ").append(original).append("；任务变量:");
                    List<Variable> vars = runnable.getTask().getVariables();
                    if (vars.isEmpty()) diag.append(" 无");
                    for (Variable v : vars) {
                        PinObject sv = v.getSaveValue();
                        diag.append(" ").append(v.getTitle()).append("=")
                                .append(sv == null ? "空" : sv.getClass().getSimpleName() + ":" + sv);
                    }
                    diag.append("；全局变量:");
                    List<Variable> globals = VariableSaver.getInstance().getVars();
                    if (globals.isEmpty()) diag.append(" 无");
                    for (Variable v : globals) {
                        PinObject sv = v.getSaveValue();
                        diag.append(" ").append(v.getTitle()).append("=")
                                .append(sv == null ? "空" : sv.getClass().getSimpleName() + ":" + sv);
                    }
                    runnable.addLog(new LogInfo(new NormalLog(diag.toString())), 0);
                }
            } catch (Throwable t) {
                // 插值异常时把根因和出错位置写进日志，不影响任务继续执行
                Throwable cause = t.getCause() != null ? t.getCause() : t;
                StackTraceElement[] stack = cause.getStackTrace();
                String where = stack.length > 0
                        ? " @" + stack[0].getClassName().replace("top.bogey.touch_tool.", "") + "." + stack[0].getMethodName() + ":" + stack[0].getLineNumber()
                        : "";
                runnable.addLog(new LogInfo(new NormalLog("[插值] 异常:" + cause + where)), 0);
            }
        }
        return value;
    }

    // 控件、列表和集合类型返回引用，其他类型返回拷贝
    protected <T extends PinObject> T returnValue(T value) {
        if (value instanceof PinList || value instanceof PinMap) return value;
        return (T) value.copy();
    }

    public void check(ActionCheckResult result, Task task) {
        // 检查所有输入针脚是否真的能连上
        getPins().forEach(pin -> {
            if (!pin.isOut() && !pin.isVertical()) {
                Pin linkedPin = pin.getLinkedPin(task);
                if (linkedPin != null && !pin.linkAble(linkedPin)) {
                    result.addResult(ActionCheckResult.ResultType.ERROR, R.string.check_pin_linkable_error);
                }
            }
        });
    }

    @Override
    public void onLinkedTo(Task task, Pin origin, Pin to) {
        listeners.stream().filter(Objects::nonNull).forEach(listener -> listener.onPinChanged(origin));
    }

    @Override
    public void onUnLinkedFrom(Task task, Pin origin, Pin from) {
        listeners.stream().filter(Objects::nonNull).forEach(listener -> listener.onPinChanged(origin));
    }

    @Override
    public void onValueReplaced(Task task, Pin origin, PinBase value) {
        listeners.stream().filter(Objects::nonNull).forEach(listener -> listener.onPinChanged(origin));
    }

    @Override
    public void onValueUpdated(Task task, Pin origin, PinBase value) {
        listeners.stream().filter(Objects::nonNull).forEach(listener -> listener.onPinChanged(origin));
    }

    @Override
    public void onTitleChanged(Pin origin, String title) {
        listeners.stream().filter(Objects::nonNull).forEach(listener -> listener.onPinChanged(origin));
    }

    public ActionType getType() {
        return type;
    }

    public List<Pin> getPins() {
        return pins;
    }

    public ExpandType getExpandType() {
        return expandType;
    }

    public void setExpandType(ExpandType expandType) {
        this.expandType = expandType;
    }

    public boolean canExpand() {
        for (Pin pin : getPins()) {
            if (pin.isHide()) return true;
        }
        return false;
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public Point getPos() {
        return pos;
    }

    public void setPos(Point pos) {
        this.pos = pos;
    }

    public void setPos(int x, int y) {
        pos.set(x, y);
    }


    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public void addFlag(int flag) {
        this.flag |= flag;
    }

    public void toggleFlag(int flag) {
        this.flag ^= flag;
    }

    public boolean hasFlag(int flag) {
        return (this.flag & flag) != 0;
    }

    public enum ExpandType {
        NONE, HALF, FULL
    }

    public static class ActionDeserializer implements JsonDeserializer<Action> {
        @Override
        public Action deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            JsonObject jsonObject = json.getAsJsonObject();
            ActionType type = GsonUtil.getAsObject(jsonObject, "type", ActionType.class, null);
            if (type == null) return null;
            ActionInfo info = ActionInfo.getActionInfo(type);
            if (info == null) return null;
            try {
                Constructor<? extends Action> constructor = info.getClazz().getConstructor(JsonObject.class);
                return constructor.newInstance(jsonObject);
            } catch (Exception e) {
                AppLog.d("动作", "deserialize action: " + info);
                AppLog.d("动作", "deserialize action json: " + json);
                AppLog.e(e);
                return null;
            }
        }
    }
}
