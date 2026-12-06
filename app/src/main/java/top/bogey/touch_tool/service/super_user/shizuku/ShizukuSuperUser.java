package top.bogey.touch_tool.service.super_user.shizuku;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;

import androidx.annotation.Keep;

import java.util.concurrent.atomic.AtomicReference;

import rikka.shizuku.Shizuku;
import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.service.super_user.CmdResult;
import top.bogey.touch_tool.service.super_user.ISuperUser;
import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.callback.BooleanResultCallback;

public class ShizukuSuperUser implements ISuperUser {
    private final static int SHIZUKU_CODE = 16777114;
    private final static String SHIZUKU_SUFFIX = "UserService";

    private IShizukuService shizukuService = null;
    private Shizuku.UserServiceArgs ARGS;

    private BooleanResultCallback callback;

    private final ServiceConnection USER_SERVICE_CONNECTION = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            shizukuService = IShizukuService.Stub.asInterface(service);
            if (callback != null) callback.onResult(true);
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            shizukuService = null;
        }
    };

    @Keep
    public ShizukuSuperUser() {
        Context context = MainApplication.getInstance();
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            ARGS = new Shizuku.UserServiceArgs(new ComponentName(context.getPackageName(), ShizukuService.class.getName()))
                    .processNameSuffix(SHIZUKU_SUFFIX)
                    .debuggable(!AppUtil.isRelease(context))
                    .version(packageInfo.versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            AppLog.e(e);
        }
    }

    @Override
    public void init(BooleanResultCallback callback) {
        if (isValid()) {
            callback.onResult(true);
        } else {
            if (existShizuku()) requestShizukuPermission(result -> {
                if (result) {
                    this.callback = callback;
                    bindShizukuService();
                } else {
                    callback.onResult(false);
                }
            });
        }
    }

    @Override
    public void exit() {
        if (existShizuku()) {
            try {
                Shizuku.unbindUserService(ARGS, USER_SERVICE_CONNECTION, true);
            } catch (Exception ignored) {
            }
        }
        shizukuService = null;
    }

    @Override
    public boolean isValid() {
        return shizukuService != null;
    }

    /** 在 shell 进程里建一块虚拟屏，画面输出到传入的 Surface。 */
    public int createVirtualDisplay(int width, int height, int dpi, int flags, android.view.Surface surface) {
        if (shizukuService == null) return -1;
        try {
            return shizukuService.createVirtualDisplay(width, height, dpi, flags, surface);
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
            return -1;
        }
    }

    public boolean injectTap(int displayId, float x, float y) {
        if (shizukuService == null) return false;
        try {
            return shizukuService.injectTap(displayId, x, y);
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
            return false;
        }
    }

    public boolean injectSwipe(int displayId, float x1, float y1, float x2, float y2, int durationMs) {
        if (shizukuService == null) return false;
        try {
            return shizukuService.injectSwipe(displayId, x1, y1, x2, y2, durationMs);
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
            return false;
        }
    }

    public boolean injectMotion(int displayId, int action, float x, float y) {
        if (shizukuService == null) return false;
        try {
            return shizukuService.injectMotion(displayId, action, x, y);
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
            return false;
        }
    }

    public boolean injectDown(int displayId, float x, float y) {
        if (shizukuService == null) return false;
        try {
            return shizukuService.injectDown(displayId, x, y);
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
            return false;
        }
    }

    public boolean injectMove(int displayId, float x, float y) {
        if (shizukuService == null) return false;
        try {
            return shizukuService.injectMove(displayId, x, y);
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
            return false;
        }
    }

    public boolean injectUp(int displayId, float x, float y) {
        if (shizukuService == null) return false;
        try {
            return shizukuService.injectUp(displayId, x, y);
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
            return false;
        }
    }

    public boolean injectKey(int displayId, int keyCode) {
        if (shizukuService == null) return false;
        try {
            return shizukuService.injectKey(displayId, keyCode);
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
            return false;
        }
    }

    /** 结束用户服务进程：它创建的虚拟屏会随进程一起被系统回收，用于清理历史残留。 */
    public void restartUserService() {
        if (shizukuService == null) return;
        try {
            shizukuService.destory();
        } catch (Throwable ignored) {
        }
        shizukuService = null;
    }

    public boolean injectMoves(int displayId, float[] xs, float[] ys) {
        if (shizukuService == null) return false;
        try {
            return shizukuService.injectMoves(displayId, xs, ys);
        } catch (Throwable throwable) {
            return false;
        }
    }

    public String getLastVirtualDisplayError() {
        if (shizukuService == null) return "";
        try {
            return shizukuService.getLastVirtualDisplayError();
        } catch (Throwable throwable) {
            return "";
        }
    }

    public String diagnoseInjection() {
        if (shizukuService == null) return "服务未连接";
        try {
            return shizukuService.diagnoseInjection();
        } catch (Throwable throwable) {
            return "诊断异常：" + throwable;
        }
    }

    public void releaseAllVirtualDisplays() {
        if (shizukuService == null) return;
        try {
            shizukuService.releaseAllVirtualDisplays();
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
        }
    }

    public void releaseVirtualDisplay(int displayId) {
        if (shizukuService == null) return;
        try {
            shizukuService.releaseVirtualDisplay(displayId);
        } catch (Throwable throwable) {
            top.bogey.touch_tool.utils.AppLog.e(throwable);
        }
    }

    /** 热替换虚拟屏输出 Surface（直渲预览用），返回空串表示成功。 */
    public String setVirtualDisplaySurface(int displayId, android.view.Surface surface) {
        if (shizukuService == null) return "Shizuku 未连接";
        try {
            return shizukuService.setVirtualDisplaySurface(displayId, surface);
        } catch (Throwable throwable) {
            return String.valueOf(throwable);
        }
    }

    @Override
    public CmdResult runCommand(String cmd) {
        if (shizukuService != null) {
            try {
                return shizukuService.runCommand(cmd);
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    private void bindShizukuService() {
        if (shizukuService == null) {
            if (Shizuku.getVersion() < 12) {
                Shizuku.bindUserService(ARGS, USER_SERVICE_CONNECTION);
            } else {
                int version = Shizuku.peekUserService(ARGS, USER_SERVICE_CONNECTION);
                if (version == -1) {
                    Shizuku.bindUserService(ARGS, USER_SERVICE_CONNECTION);
                }
            }
        }
    }

    private void requestShizukuPermission(BooleanResultCallback callback) {
        if (!isValid()) {
            AtomicReference<Shizuku.OnRequestPermissionResultListener> listener = new AtomicReference<>();
            listener.set((requestCode, grantResult) -> {
                Shizuku.removeRequestPermissionResultListener(listener.get());
                callback.onResult(grantResult == PackageManager.PERMISSION_GRANTED);
            });
            Shizuku.addRequestPermissionResultListener(listener.get());
            Shizuku.requestPermission(SHIZUKU_CODE);
        }
    }

    public static boolean existShizuku() {
        return Shizuku.pingBinder();
    }
}
