package top.bogey.touch_tool.bean.other;

import android.graphics.Bitmap;

import java.util.List;

import top.bogey.touch_tool.service.MainAccessibilityService;

public class ScreenInfo {
    private Bitmap screenShot;
    private final List<NodeInfo> rootNodes;

    public ScreenInfo(MainAccessibilityService service) {
        this(service, false);
    }

    /**
     * @param forEdit true 表示编辑器取图（选模板/框区域/取色），
     *                目标屏无镜像帧时回退主屏截图；false 表示任务运行，保持严格策略
     */
    public ScreenInfo(MainAccessibilityService service, boolean forEdit) {
        screenShot = forEdit ? service.tryGetScreenShotForEdit() : service.tryGetScreenShot();
        rootNodes = NodeInfo.getWindows();
    }

    public Bitmap getScreenShot() {
        return screenShot;
    }

    public void setScreenShot(Bitmap screenShot) {
        this.screenShot = screenShot;
    }

    public List<NodeInfo> getRootNodes() {
        return rootNodes;
    }
}
