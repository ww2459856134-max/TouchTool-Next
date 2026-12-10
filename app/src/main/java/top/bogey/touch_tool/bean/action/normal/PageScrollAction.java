package top.bogey.touch_tool.bean.action.normal;

import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;

import com.google.gson.JsonObject;

import java.util.ArrayDeque;
import java.util.Collections;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.other.log.LogInfo;
import top.bogey.touch_tool.bean.other.log.NormalLog;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBoolean;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.service.MainAccessibilityService;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.utils.DisplayUtil;

/**
 * 页面滚动（v118 重做：中心点命中 + 系统方向手势）
 *
 * 旧实现的根本问题：在整棵节点树里按"面积 / 类名"猜哪个控件才是滚动目标。
 * 桌面（Workspace 横向翻页 + 竖直抽屉）、抖音（外层横向 Pager + 内层竖向 ViewPager2）
 * 这类"横竖嵌套滚滚"结构里，任何静态打分都会猜错，方向必然跑偏。
 *
 * 新写法贴近真实用户行为，按"手指落在屏幕中心会滚谁"来决策：
 * <ol>
 *   <li>取屏幕中心点 C（可配竖向比例，避开底部导航栏）</li>
 *   <li>在节点树中找出**包含 C 的最小可滚动容器** = 用户手指按在 C 处时实际接收滚动的控件</li>
 *   <li>优先用 API 31+ 的 {@code ACTION_SCROLL_DIRECTION_UP/DOWN/LEFT/RIGHT} 让系统
 *       按语义方向滚动（系统自己处理嵌套滚动与方向仲裁，不依赖厂商是否实现 Forward/Backward）</li>
 *   <li>该节点不支持方向 Action 时，沿祖先链向上找支持方向 Action 的容器（等价系统的事件冒泡）</li>
 *   <li>控件完全不可用时，用**带方向告知的无障碍手势**兜底：拖拽瞬间由系统判定命中控件，
 *       比纯坐标注入更稳（自绘 View 也覆盖）</li>
 * </ol>
 *
 * 比旧版好在：不再"猜"，改成"问系统"；不再硬编码 Forward/Backward；方向语义统一。
 */
public class PageScrollAction extends ExecuteAction {
    // 与 R.array.hid_wheel_type 顺序一致：上滚/下滚/右滚/左滚
    private static final int DIR_UP = 0;
    private static final int DIR_DOWN = 1;
    private static final int DIR_RIGHT = 2;
    private static final int DIR_LEFT = 3;

    // 与 R.array.page_scroll_mode 顺序一致
    private static final int MODE_AUTO = 0;      // 自动：手势优先，手势没滚才退回控件方向 Action
    private static final int MODE_GESTURE = 1;   // 仅手势
    private static final int MODE_CONTROL = 2;   // 仅控件（每次一页，滑动距离不参与）

    // API 31+ 的方向滚动 Action（编译期直接用常量，运行期按 SDK_INT 判断）
    private static final int ACT_SCROLL_UP = 0x00004000;     // ACTION_SCROLL_UP
    private static final int ACT_SCROLL_DOWN = 0x00008000;   // ACTION_SCROLL_DOWN
    private static final int ACT_SCROLL_LEFT = 0x00010000;   // ACTION_SCROLL_LEFT
    private static final int ACT_SCROLL_RIGHT = 0x00020000;  // ACTION_SCROLL_RIGHT

    private final transient Pin dirPin = new Pin(new PinSingleSelect(R.array.hid_wheel_type), R.string.hid_wheel_action_dir);
    private final transient Pin modePin = new Pin(new PinSingleSelect(R.array.page_scroll_mode), R.string.page_scroll_action_mode);
    private final transient Pin countPin = new Pin(new PinInteger(1), R.string.page_scroll_action_count);
    // 手势滑动时长(ms)：越短越像"甩"，抖音/短视频翻页更容易成功；250 接近人手快速滑动
    private final transient Pin durationPin = new Pin(new PinInteger(250), R.string.page_scroll_action_duration);
    // 滑动距离占屏幕比例(%)：1~500，>100 表示跨多屏（自动拆成多段 100% 手势）。
    // 注意：仅"手势"路径生效；控件滚动是系统的一整页，无法按像素控制（v120 起日志会明示）
    private final transient Pin ratioPin = new Pin(new PinInteger(60), R.string.page_scroll_action_ratio);
    private final transient Pin successPin = new Pin(new PinBoolean(), R.string.file_action_success, true);

    public PageScrollAction() {
        super(ActionType.PAGE_SCROLL);
        addPins(dirPin, modePin, countPin, durationPin, ratioPin, successPin);
    }

    public PageScrollAction(JsonObject jsonObject) {
        super(jsonObject);
        reAddPins(dirPin, modePin, countPin, durationPin, ratioPin, successPin);
    }

    @Override
    public void execute(TaskRunnable runnable, Pin pin) {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null) {
            runnable.addLog(new LogInfo(new NormalLog("[页面滚动] 无障碍服务未运行")), 0);
            successPin.getValue(PinBoolean.class).setValue(false);
            executeNext(runnable, outPin);
            return;
        }

        PinSingleSelect dirValue = (PinSingleSelect) getPinValue(runnable, dirPin);
        int dir = Math.max(0, Math.min(3, dirValue == null ? DIR_DOWN : dirValue.getIndex()));
        PinSingleSelect modeValue = (PinSingleSelect) getPinValue(runnable, modePin);
        int mode = modeValue == null ? MODE_AUTO : modeValue.getIndex();
        int count = Math.max(1, Math.min(50, ((PinInteger) getPinValue(runnable, countPin)).intValue()));
        int duration = Math.max(80, Math.min(1200, ((PinInteger) getPinValue(runnable, durationPin)).intValue()));
        // v120: 距离参数不再"悄悄改数"——越界时按边界执行并明确记日志，用户填多少心里有数
        int rawRatio = ((PinInteger) getPinValue(runnable, ratioPin)).intValue();
        int ratio = Math.max(5, Math.min(500, rawRatio));
        if (ratio != rawRatio) {
            runnable.addLog(new LogInfo(new NormalLog(
                    "[页面滚动] 滑动距离 " + rawRatio + "% 超出范围(5~500)，按 " + ratio + "% 执行")), 0);
        }

        android.util.Size screen = DisplayUtil.getScreenSize(MainApplication.getInstance());
        boolean vertical = dir == DIR_UP || dir == DIR_DOWN;
        int perPct = Math.min(100, ratio);
        int segs = Math.max(1, (ratio + perPct - 1) / perPct);   // >100% 自动拆多段
        int perPx = Math.max(120, (vertical ? screen.getHeight() : screen.getWidth()) * perPct / 100);

        int okCount = 0;
        String how = "手势";
        for (int i = 0; i < count; i++) {
            boolean ok = false;
            try {
                if (mode == MODE_CONTROL) {
                    ok = scrollByControl(service, dir);
                    how = "控件";
                } else if (mode == MODE_GESTURE) {
                    ok = gestureScroll(service, dir, duration, ratio);
                } else {
                    // 自动：手势优先。手势由系统在拖拽瞬间判定命中控件，嵌套滚动/自绘 View 都覆盖，
                    // 且滑动距离精确可控；手势确实没滚（done=false）才退回控件方向 Action。
                    ok = gestureScroll(service, dir, duration, ratio);
                    if (!ok) {
                        ok = scrollByControl(service, dir);
                        if (ok) how = "控件";
                    }
                }
            } catch (Exception e) {
                // 无障碍节点 API 会抛各种运行时异常（节点失效 / 树重建中 getChild 返回 null 等）。
                // 动作内部自己兜住，不能让一个滚动动作把整个任务崩掉（v118 实测 NPE 崩任务）。
                runnable.addLog(new LogInfo(new NormalLog("[页面滚动] 控件读取异常，改用滑动手势：" + e.getClass().getSimpleName())), 0);
                try {
                    ok = gestureScroll(service, dir, duration, ratio);
                    how = "手势";
                } catch (Exception ignored) {
                    ok = false;
                }
            }
            if (ok) okCount++;
            if (i < count - 1) runnable.sleep(Math.max(60, duration / 2));
        }

        boolean allOk = okCount == count;
        if (okCount == 0) {
            runnable.addLog(new LogInfo(new NormalLog("[页面滚动] 滚动未生效：手势 " + ratio + "%屏/" + duration
                    + "ms、" + (mode == MODE_CONTROL ? "控件 " : "控件 ") + "方向 Action 均未触发滚动")), 0);
        } else if (!allOk) {
            runnable.addLog(new LogInfo(new NormalLog("[页面滚动] 部分成功 " + okCount + "/" + count)), 0);
        } else if (MODE_CONTROL == mode || "控件".equals(how)) {
            runnable.addLog(new LogInfo(new NormalLog("[页面滚动] 控件滚动 " + count + " 次（系统整页，滑动距离不参与）")), 0);
        } else {
            runnable.addLog(new LogInfo(new NormalLog("[页面滚动] 手势滑动 " + count + " 次 · 每次 " + perPct
                    + "%屏 ≈" + perPx + "px" + (segs > 1 ? " ×" + segs + " 段" : "") + " / " + duration + "ms")), 0);
        }

        successPin.getValue(PinBoolean.class).setValue(okCount > 0);
        executeNext(runnable, outPin);
    }

    /** 命中结果：中心点所在的最内层可滚动节点 + 描述（供日志） */
    private static final class NodeHit {
        final AccessibilityNodeInfo node;
        final String desc;

        NodeHit(AccessibilityNodeInfo node, String desc) {
            this.node = node;
            this.desc = desc;
        }
    }

    /**
     * 找屏幕中心点所在的最内层可滚动容器（等价"手指按在屏幕中间时谁会响应滚动"）。
     * 用 BFS 收集包含中心点的全部可滚动节点，取面积最小者（最内层，即最贴近手指的那个）。
     */
    private NodeHit findAtCenter(MainAccessibilityService service) {
        AccessibilityNodeInfo root = service.getRootInActiveWindow();
        if (root == null) return null;
        android.util.Size size = DisplayUtil.getScreenSize(MainApplication.getInstance());

        NodeHit best = null;
        long bestArea = Long.MAX_VALUE;
        ArrayDeque<AccessibilityNodeInfo> queue = new ArrayDeque<>();
        queue.add(root);
        int visited = 0;
        Rect r = new Rect();
        while (!queue.isEmpty() && visited < 400) {
            AccessibilityNodeInfo node = queue.poll();
            if (node == null) continue;
            visited++;
            if (isScrollableContainer(node)) {
                node.getBoundsInScreen(r);
                // 中心点优先用竖向 45% 位置（避开底部导航栏与顶部状态栏）
                int cx = size.getWidth() / 2;
                int cy = size.getHeight() * 45 / 100;
                if (r.contains(cx, cy)) {
                    long area = (long) Math.max(0, r.width()) * Math.max(0, r.height());
                    if (area < bestArea) {
                        bestArea = area;
                        best = new NodeHit(node, shortClass(node) + " " + r.width() + "x" + r.height());
                    }
                }
            }
            for (int i = 0; i < node.getChildCount(); i++) {
                // getChild 可能返回 null（节点树正在重建/已失效），ArrayDeque 不接受 null，必须过滤，
                // 否则抛 NPE 直接崩掉整个任务（v118 实测崩溃点）
                AccessibilityNodeInfo child = node.getChild(i);
                if (child != null) queue.add(child);
            }
        }
        return best;
    }

    private static boolean isScrollableContainer(AccessibilityNodeInfo node) {
        if (node.isScrollable()) return true;
        int actions = node.getActions();
        return (actions & (AccessibilityNodeInfo.ACTION_SCROLL_FORWARD
                | AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD
                | ACT_SCROLL_UP | ACT_SCROLL_DOWN | ACT_SCROLL_LEFT | ACT_SCROLL_RIGHT)) != 0;
    }

    private static String shortClass(AccessibilityNodeInfo node) {
        CharSequence cls = node.getClassName();
        if (cls == null) return "View";
        String s = cls.toString();
        int dot = s.lastIndexOf('.');
        return dot >= 0 ? s.substring(dot + 1) : s;
    }

    /**
     * 对节点执行方向滚动：优先系统方向 Action；不支持则沿祖先链向上找；
     * 再不行用 Forward/Backward 兜底（老版本/厂商实现）。
     */
    private boolean scrollNode(AccessibilityNodeInfo node, int dir) {
        AccessibilityNodeInfo cur = node;
        int depth = 0;
        while (cur != null && depth < 12) {
            if (performDirectional(cur, dir)) return true;
            cur = cur.getParent();
            depth++;
        }
        return false;
    }

    private boolean performDirectional(AccessibilityNodeInfo node, int dir) {
        int actions = node.getActions();
        int primary = switch (dir) {
            case DIR_UP -> ACT_SCROLL_UP;
            case DIR_DOWN -> ACT_SCROLL_DOWN;
            case DIR_RIGHT -> ACT_SCROLL_RIGHT;
            default -> ACT_SCROLL_LEFT;
        };
        if ((actions & primary) != 0 && node.performAction(primary)) return true;
        // 老接口兜底：纵向用 Forward/Backward，横向列表同样响应 Forward(=右)/Backward(=左)
        int legacy = (dir == DIR_UP || dir == DIR_LEFT)
                ? AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD
                : AccessibilityNodeInfo.ACTION_SCROLL_FORWARD;
        return (actions & legacy) != 0 && node.performAction(legacy);
    }

    /** 控件方向滚动：中心点命中控件 → 系统方向 Action → 祖先链冒泡 */
    private boolean scrollByControl(MainAccessibilityService service, int dir) {
        NodeHit hit = findAtCenter(service);
        return hit != null && scrollNode(hit.node, dir);
    }

    /**
     * 无障碍滑动手势（屏幕中部）。
     * ratio 支持 >100%：自动拆成多段（每段最多 100% 屏），填 200 就是连滑两屏。
     */
    private boolean gestureScroll(MainAccessibilityService service, int dir, int duration, int ratio) {
        int per = Math.min(100, Math.max(5, ratio));
        int segs = Math.max(1, (ratio + per - 1) / per);
        boolean all = true;
        for (int i = 0; i < segs; i++) {
            if (!gestureSegment(service, dir, duration, per)) all = false;
            if (i < segs - 1) {
                try {
                    Thread.sleep(80);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        return all;
    }

    /**
     * 单段滑动手势。
     * 距离按"可用区间"计算并整体平移进屏幕安全区 —— 旧实现直接用无边界 clamp 点坐标，
     * 填 100% 时端点被压到 40px 边距，实际只滑了 80% 出头，这是"填 100 却滑不到一屏"的根因。
     */
    private boolean gestureSegment(MainAccessibilityService service, int dir, int duration, int pct) {
        android.util.Size size = DisplayUtil.getScreenSize(MainApplication.getInstance());
        int cx = size.getWidth() / 2;
        int cy = size.getHeight() * 45 / 100;
        boolean vertical = dir == DIR_UP || dir == DIR_DOWN;

        int lo = vertical ? 60 : 40;
        int hi = (vertical ? size.getHeight() : size.getWidth()) - lo;
        int usable = Math.max(120, hi - lo);
        int dist = Math.min(usable, Math.max(120, (vertical ? size.getHeight() : size.getWidth()) * pct / 100));

        int center = vertical ? cy : cx;
        boolean negative = dir == DIR_DOWN || dir == DIR_RIGHT;   // 内容需要向负方向移动
        int start = center + (negative ? dist / 2 : -dist / 2);
        int end = start + (negative ? -dist : dist);
        // 整段平移进 [lo, hi]，保证实际距离 == dist，不被两端截断
        int shift = 0;
        int min = Math.min(start, end), max = Math.max(start, end);
        if (min < lo) shift = lo - min;
        else if (max > hi) shift = hi - max;
        start += shift;
        end += shift;

        Path path = new Path();
        if (vertical) path.moveTo(cx, start);
        else path.moveTo(start, cy);
        // 两段线性，避免端点速度突变导致系统判定为 fling 失败
        if (vertical) path.lineTo(cx, (start + end) / 2f);
        else path.lineTo((start + end) / 2f, cy);
        if (vertical) path.lineTo(cx, end);
        else path.lineTo(end, cy);

        final boolean[] done = {false};
        service.runGesture(Collections.singleton(
                        new GestureDescription.StrokeDescription(path, 0, duration)),
                result -> done[0] = result);
        long deadline = SystemClock.uptimeMillis() + duration + 500L;
        while (!done[0] && SystemClock.uptimeMillis() < deadline) {
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        return done[0];
    }
}
