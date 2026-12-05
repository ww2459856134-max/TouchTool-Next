package top.bogey.touch_tool.service.display;

import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.service.MainAccessibilityService;

/**
 * 控件可见性探测：把无障碍服务当前能看到的窗口（含它所在的 displayId）落盘，
 * 用来确认副屏上的窗口和控件是否在无障碍的可见范围内。
 */
public final class NodeVisibilityProbe {
    private static final String OUT = "/sdcard/Download/DSH-Go/vd-windows.txt";

    private NodeVisibilityProbe() {
    }

    public static String run() {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null) return "无障碍服务未运行";
        StringBuilder sb = new StringBuilder();
        try {
            android.util.SparseArray<List<AccessibilityWindowInfo>> all = service.getWindowsOnAllDisplays();
            sb.append("跨屏窗口：").append(all == null ? 0 : all.size()).append(" 个 display\n");
            List<AccessibilityWindowInfo> windows = new ArrayList<>();
            if (all != null) {
                for (int i = 0; i < all.size(); i++) {
                    List<AccessibilityWindowInfo> list = all.valueAt(i);
                    sb.append("  displayId=").append(all.keyAt(i)).append(" 窗口数=").append(list == null ? 0 : list.size()).append('\n');
                    if (list != null) windows.addAll(list);
                }
            }
            sb.append("窗口数量=").append(windows.size()).append('\n');
            int index = 0;
            for (AccessibilityWindowInfo window : windows) {
                AccessibilityNodeInfo root = window.getRoot();
                sb.append("--- 窗口 ").append(index++)
                        .append(" displayId=").append(window.getDisplayId())
                        .append(" type=").append(window.getType())
                        .append(" active=").append(window.isActive())
                        .append(" focused=").append(window.isFocused())
                        .append('\n');
                if (root == null) {
                    sb.append("    root=null（该窗口不可读取节点）\n");
                } else {
                    sb.append("    package=").append(root.getPackageName())
                            .append(" class=").append(root.getClassName())
                            .append(" children=").append(root.getChildCount())
                            .append('\n');
                    sb.append("    节点总数=").append(countNodes(root, 0)).append('\n');
                }
            }
            sb.append("\n可点击节点抽样：\n");
            for (AccessibilityWindowInfo window : windows) {
                AccessibilityNodeInfo root = window.getRoot();
                if (root == null) continue;
                appendClickables(sb, root, window.getDisplayId(), 0);
            }
        } catch (Throwable throwable) {
            sb.append("异常: ").append(throwable).append('\n');
        }
        write(sb.toString());
        return "已写入 " + OUT;
    }

    private static int countNodes(AccessibilityNodeInfo node, int depth) {
        if (node == null || depth > 40) return 0;
        int count = 1;
        for (int i = 0; i < node.getChildCount(); i++) {
            count += countNodes(node.getChild(i), depth + 1);
        }
        return count;
    }

    private static void appendClickables(StringBuilder sb, AccessibilityNodeInfo node, int displayId, int depth) {
        if (node == null || depth > 40 || sb.length() > 20000) return;
        if (node.isClickable()) {
            android.graphics.Rect rect = new android.graphics.Rect();
            node.getBoundsInScreen(rect);
            sb.append("  display=").append(displayId)
                    .append(" class=").append(node.getClassName())
                    .append(" text=").append(node.getText())
                    .append(" bounds=").append(rect)
                    .append('\n');
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            appendClickables(sb, node.getChild(i), displayId, depth + 1);
        }
    }

    private static void write(String text) {
        try {
            File dir = new File("/sdcard/Download/DSH-Go");
            if (!dir.exists()) dir.mkdirs();
            try (FileWriter writer = new FileWriter(new File(dir, "vd-windows.txt"), false)) {
                writer.write(text);
            }
        } catch (Throwable ignored) {
        }
    }
}
