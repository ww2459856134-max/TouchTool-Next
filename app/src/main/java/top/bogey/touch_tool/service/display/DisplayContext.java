package top.bogey.touch_tool.service.display;

/**
 * 轻量显示上下文。原 APK 中用于虚拟副屏，这里保留最小实现以兼容蓝图模块。
 */
public final class DisplayContext {

    public static final DisplayContext MAIN = new DisplayContext(0, 0, 0, 0, 0, "");

    private final int displayId;
    private final int slotId;
    private final int width;
    private final int height;
    private final int dpi;
    private final String packageName;

    public DisplayContext(int displayId, int slotId, int width, int height, int dpi, String packageName) {
        this.displayId = displayId;
        this.slotId = slotId;
        this.width = width;
        this.height = height;
        this.dpi = dpi;
        this.packageName = packageName == null ? "" : packageName;
    }

    public int getDisplayId() {
        return displayId;
    }

    public int getSlotId() {
        return slotId;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getDpi() {
        return dpi;
    }

    public String getPackageName() {
        return packageName;
    }

    public boolean isVirtual() {
        return displayId != 0;
    }
}
