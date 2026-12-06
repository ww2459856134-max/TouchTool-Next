// IShizukuService.aidl
package top.bogey.touch_tool.service.super_user.shizuku;

import top.bogey.touch_tool.service.super_user.CmdResult;
import android.view.Surface;

interface IShizukuService {
    void destory() = 16777114;
    CmdResult runCommand(String cmd) = 1;
    int createVirtualDisplay(int width, int height, int dpi, int flags, in Surface surface) = 2;
    void releaseVirtualDisplay(int displayId) = 3;
    boolean injectTap(int displayId, float x, float y) = 4;
    boolean injectSwipe(int displayId, float x1, float y1, float x2, float y2, int durationMs) = 5;
    boolean injectKey(int displayId, int keyCode) = 6;
    boolean injectDown(int displayId, float x, float y) = 7;
    boolean injectMove(int displayId, float x, float y) = 8;
    boolean injectUp(int displayId, float x, float y) = 9;
    boolean injectMotion(int displayId, int action, float x, float y) = 10;
    void releaseAllVirtualDisplays() = 11;
    String diagnoseInjection() = 12;
    String getLastVirtualDisplayError() = 13;
    boolean injectMoves(int displayId, in float[] xs, in float[] ys) = 14;
    String setVirtualDisplaySurface(int displayId, in Surface surface) = 15;
}
