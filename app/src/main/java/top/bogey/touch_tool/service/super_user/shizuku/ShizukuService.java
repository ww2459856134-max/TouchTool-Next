package top.bogey.touch_tool.service.super_user.shizuku;

import android.content.Context;
import android.os.Binder;
import android.os.SystemClock;
import android.view.InputEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import android.view.Surface;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import androidx.annotation.Keep;

import top.bogey.touch_tool.service.super_user.CmdResult;
import top.bogey.touch_tool.service.super_user.shell.CommandShellSession;
import top.bogey.touch_tool.utils.AppLog;

public class ShizukuService extends IShizukuService.Stub {
    private static final String TAG = "VDShellService";
    private final Map<Integer, Object> displays = new java.util.concurrent.ConcurrentHashMap<>();
    /** 建屏唯一名计数器 */
    private int displaySeq = 1;
    /** displayId → 建屏回调（IVirtualDisplayCallback 代理）：setVirtualDisplaySurface 需要 token */
    private final Map<Integer, Object> displayTokens = new java.util.concurrent.ConcurrentHashMap<>();
    private Object displayManagerProxy;
    private String lastDisplayError = "";
    private CommandShellSession commandShellSession;

    public ShizukuService() {
        try {
            commandShellSession = new CommandShellSession("sh");
        } catch (Exception e) {
            AppLog.e(e);
        }
    }

    @Keep
    public ShizukuService(Context context) {
        this();
    }

    @Override
    public void destory() {
        if (commandShellSession != null) {
            commandShellSession.close();
            commandShellSession = null;
        }

        System.exit(0);
    }

    @Override
    public CmdResult runCommand(String cmd) {
        if (commandShellSession == null) return null;
        return commandShellSession.runCommand(cmd);
    }

    /**
     * 在 shell 权限下用隐藏 API 建一块虚拟屏，画面输出到传入的 Surface。
     * 反射方式与参考实现一致：IDisplayManager.asInterface + VirtualDisplayConfig。
     */
    @Override
    public int createVirtualDisplay(int width, int height, int dpi, int flags, Surface surface) {
        try {
            Object displayManager = getDisplayManagerProxy();
            Object config = buildConfig(width, height, dpi, flags, surface);
            Object callback = newVirtualDisplayCallback();
            Method method = findCreateMethod(displayManager.getClass());
            Object result = method.invoke(displayManager, config, callback, null, "com.android.shell");
            if (!(result instanceof Integer)) {
                Log.w(TAG, "createVirtualDisplay 返回异常：" + result);
                return -1;
            }
            int displayId = (Integer) result;
            if (displayId > 0) {
                displays.put(displayId, result);
                displayTokens.put(displayId, callback);
                lastDisplayError = "";
            } else {
                lastDisplayError = "返回非正数 " + displayId;
            }
            Log.i(TAG, "建屏成功 displayId=" + displayId + " " + width + "x" + height);
            shellLog("建屏 displayId=" + displayId + " " + width + "x" + height + " flags=" + flags);
            return displayId;
        } catch (Throwable throwable) {
            lastDisplayError = throwable.toString();
            Log.e(TAG, "建屏失败", throwable);
            shellLog("建屏失败 flags=" + flags, throwable);
            return -1;
        }
    }

    @Override
    public String getLastVirtualDisplayError() {
        return lastDisplayError == null ? "" : lastDisplayError;
    }

    @Override
    public void releaseAllVirtualDisplays() {
        shellLog("释放全部虚拟屏：" + displays.keySet());
        for (Integer id : new java.util.ArrayList<>(displays.keySet())) {
            releaseVirtualDisplay(id);
        }
        displays.clear();
        displayTokens.clear();
    }

    /**
     * 热替换虚拟屏的输出 Surface（DisplayManagerGlobal.setVirtualDisplaySurface）。
     * 预览页用 SurfaceTexture 直渲时把输出切到预览 Surface，退出时换回 ImageReader。
     * 返回空串表示成功，否则为错误描述。
     */
    @Override
    public String setVirtualDisplaySurface(int displayId, Surface surface) {
        try {
            Object callback = displayTokens.get(displayId);
            if (callback == null) return "display " + displayId + " 不存在或已释放";
            Object displayManager = getDisplayManagerProxy();
            // IDisplayManager.setVirtualDisplaySurface(IVirtualDisplayCallback, Surface)——
            // 第一参数是回调接口（非 IBinder），直接传建屏时保存的 callback 代理
            for (Method method : displayManager.getClass().getMethods()) {
                if (!"setVirtualDisplaySurface".equals(method.getName())) continue;
                Class<?>[] types = method.getParameterTypes();
                if (types.length != 2 || types[1] != Surface.class) continue;
                method.setAccessible(true);
                method.invoke(displayManager, callback, surface);
                Log.i(TAG, "display " + displayId + " Surface 已切换");
                shellLog("display " + displayId + " Surface 已切换");
                return "";
            }
            return "ROM 未提供 setVirtualDisplaySurface";
        } catch (Throwable throwable) {
            Log.w(TAG, "切换 Surface 失败", throwable);
            return String.valueOf(throwable);
        }
    }

    @Override
    public void releaseVirtualDisplay(int displayId) {
        displays.remove(displayId);
        displayTokens.remove(displayId);
        try {
            // 用输入命令关闭该屏上的窗口，display 本身随 Surface 释放回收
            if (commandShellSession != null) {
                commandShellSession.runCommand("input -d " + displayId + " keyevent 3");
            }
        } catch (Throwable ignored) {
        }
    }

    /**
     * 触摸注入：input -d 命令在部分机型会把事件丢掉，这里直接用 InputManager 注入，
     * 并通过隐藏方法 InputEvent.setDisplayId 指定目标屏（与参考实现一致）。
     */
    @Override
    public boolean injectTap(int displayId, float x, float y) {
        try {
            long now = SystemClock.uptimeMillis();
            MotionEvent down = MotionEvent.obtain(now, now, MotionEvent.ACTION_DOWN, x, y, 0);
            setDisplayId(down, displayId);
            boolean downOk = inject(down);
            shellLog("injectTap down display=" + displayId + " x=" + x + " y=" + y + " ok=" + downOk);
            down.recycle();
            Thread.sleep(40L);
            long upTime = SystemClock.uptimeMillis();
            MotionEvent up = MotionEvent.obtain(now, upTime, MotionEvent.ACTION_UP, x, y, 0);
            setDisplayId(up, displayId);
            boolean upOk = inject(up);
            up.recycle();
            shellLog("injectTap up ok=" + upOk);
            if (!downOk && !upOk) {
                return execInput("input -d " + displayId + " tap " + (int) x + " " + (int) y);
            }
            return downOk && upOk;
        } catch (Throwable throwable) {
            shellLog("injectTap 异常", throwable);
            return false;
        }
    }

    @Override
    public boolean injectSwipe(int displayId, float x1, float y1, float x2, float y2, int durationMs) {
        try {
            int steps = Math.max(4, Math.min(30, durationMs / 16));
            long downTime = SystemClock.uptimeMillis();
            MotionEvent down = MotionEvent.obtain(downTime, downTime, MotionEvent.ACTION_DOWN, x1, y1, 0);
            setDisplayId(down, displayId);
            boolean ok = inject(down);
            down.recycle();
            for (int i = 1; i <= steps; i++) {
                float ratio = i / (float) steps;
                float x = x1 + (x2 - x1) * ratio;
                float y = y1 + (y2 - y1) * ratio;
                long eventTime = SystemClock.uptimeMillis();
                MotionEvent move = MotionEvent.obtain(downTime, eventTime, MotionEvent.ACTION_MOVE, x, y, 0);
                setDisplayId(move, displayId);
                ok &= inject(move);
                move.recycle();
                Thread.sleep(Math.max(4L, durationMs / (long) steps));
            }
            long upTime = SystemClock.uptimeMillis();
            MotionEvent up = MotionEvent.obtain(downTime, upTime, MotionEvent.ACTION_UP, x2, y2, 0);
            setDisplayId(up, displayId);
            ok &= inject(up);
            up.recycle();
            return ok;
        } catch (Throwable throwable) {
            Log.e(TAG, "injectSwipe 失败", throwable);
            return false;
        }
    }

    @Override
    public boolean injectKey(int displayId, int keyCode) {
        try {
            long now = SystemClock.uptimeMillis();
            KeyEvent down = new KeyEvent(now, now, KeyEvent.ACTION_DOWN, keyCode, 0);
            setDisplayId(down, displayId);
            boolean ok = inject(down);
            KeyEvent up = new KeyEvent(now, SystemClock.uptimeMillis(), KeyEvent.ACTION_UP, keyCode, 0);
            setDisplayId(up, displayId);
            ok &= inject(up);
            return ok;
        } catch (Throwable throwable) {
            Log.e(TAG, "injectKey 失败", throwable);
            return false;
        }
    }

    /**
     * 分步注入走常驻 sh 里的 input motionevent：每个事件一次 shell 往返（约 20~40ms），
     * 比整段 swipe 跟手，也比每次新起进程快。
     */
    @Override
    public boolean injectMotion(int displayId, int action, float x, float y) {
        try {
            String name;
            switch (action) {
                case 0 -> name = "DOWN";
                case 1 -> name = "MOVE";
                case 2 -> name = "UP";
                default -> name = "CANCEL";
            }
            String command = "input -d " + displayId + " motionevent " + name + " " + (int) x + " " + (int) y;
            if (commandShellSession != null) {
                CmdResult result = commandShellSession.runCommand(command);
                boolean ok = result != null && result.getResult();
                if (!ok) shellLog("injectMotion 失败 " + command);
                return ok;
            }
            return execInput(command);
        } catch (Throwable throwable) {
            shellLog("injectMotion 异常", throwable);
            return false;
        }
    }

    @Override
    public boolean injectMoves(int displayId, float[] xs, float[] ys) {
        if (xs == null || ys == null || xs.length == 0 || xs.length != ys.length) return false;
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < xs.length; i++) {
                if (i > 0) sb.append("; ");
                sb.append("input -d ").append(displayId).append(" motionevent MOVE ")
                        .append((int) xs[i]).append(' ').append((int) ys[i]);
            }
            if (commandShellSession != null) {
                CmdResult result = commandShellSession.runCommand(sb.toString());
                return result != null && result.getResult();
            }
            return execInput(sb.toString());
        } catch (Throwable throwable) {
            shellLog("injectMoves 异常", throwable);
            return false;
        }
    }

    private long touchDownTime = 0L;

    /** 手势分步注入：DOWN/MOVE/UP 由客户端按序调用，滑动、拖拽、长按都靠这条链。 */
    @Override
    public boolean injectDown(int displayId, float x, float y) {
        try {
            touchDownTime = SystemClock.uptimeMillis();
            MotionEvent event = MotionEvent.obtain(touchDownTime, touchDownTime, MotionEvent.ACTION_DOWN, x, y, 0);
            setDisplayId(event, displayId);
            boolean ok = inject(event);
            event.recycle();
            if (!ok) shellLog("injectDown 失败 display=" + displayId + " x=" + x + " y=" + y);
            return ok;
        } catch (Throwable throwable) {
            shellLog("injectDown 异常", throwable);
            return false;
        }
    }

    @Override
    public boolean injectMove(int displayId, float x, float y) {
        try {
            long now = SystemClock.uptimeMillis();
            if (touchDownTime == 0L) touchDownTime = now;
            MotionEvent event = MotionEvent.obtain(touchDownTime, now, MotionEvent.ACTION_MOVE, x, y, 0);
            setDisplayId(event, displayId);
            boolean ok = inject(event);
            event.recycle();
            return ok;
        } catch (Throwable throwable) {
            shellLog("injectMove 异常", throwable);
            return false;
        }
    }

    @Override
    public boolean injectUp(int displayId, float x, float y) {
        try {
            long now = SystemClock.uptimeMillis();
            if (touchDownTime == 0L) touchDownTime = now;
            MotionEvent event = MotionEvent.obtain(touchDownTime, now, MotionEvent.ACTION_UP, x, y, 0);
            setDisplayId(event, displayId);
            boolean ok = inject(event);
            event.recycle();
            touchDownTime = 0L;
            return ok;
        } catch (Throwable throwable) {
            shellLog("injectUp 异常", throwable);
            return false;
        }
    }

    /** 在服务进程里直接跑 input 命令，作为注入失败时的兜底。 */
    private boolean execInput(String command) {
        try {
            Process process = Runtime.getRuntime().exec(new String[]{"sh", "-c", command});
            int code = process.waitFor();
            shellLog("execInput code=" + code + " cmd=" + command);
            return code == 0;
        } catch (Throwable throwable) {
            shellLog("execInput 异常 cmd=" + command, throwable);
            return false;
        }
    }

    /** 逐项诊断注入链路，返回可读结论（不依赖 logcat）。 */
    @Override
    public String diagnoseInjection() {
        StringBuilder sb = new StringBuilder();
        try {
            Class<?> managerClass = Class.forName("android.hardware.input.InputManager");
            sb.append("InputManager 类可加载\n");
            Object manager = managerClass.getMethod("getInstance").invoke(null);
            sb.append("getInstance=").append(manager == null ? "null" : manager.getClass().getName()).append('\n');
            Method found = null;
            for (Method method : managerClass.getMethods()) {
                if ("injectInputEvent".equals(method.getName()) && method.getParameterTypes().length == 2) {
                    found = method;
                    break;
                }
            }
            sb.append("injectInputEvent=").append(found == null ? "未找到" : Arrays.toString(found.getParameterTypes())).append('\n');
            try {
                Method setDisplayId = InputEvent.class.getDeclaredMethod("setDisplayId", int.class);
                setDisplayId.setAccessible(true);
                sb.append("InputEvent.setDisplayId 可用\n");
            } catch (Throwable throwable) {
                sb.append("InputEvent.setDisplayId 不可用: ").append(throwable).append('\n');
            }
            long now = SystemClock.uptimeMillis();
            MotionEvent down = MotionEvent.obtain(now, now, MotionEvent.ACTION_DOWN, 10f, 10f, 0);
            down.setSource(android.view.InputDevice.SOURCE_TOUCHSCREEN);
            Method setDisplayId = InputEvent.class.getDeclaredMethod("setDisplayId", int.class);
            setDisplayId.setAccessible(true);
            setDisplayId.invoke(down, 0);
            if (found != null) {
                Object ok = found.invoke(manager, down, 0);
                sb.append("注入主屏(display 0) 返回=").append(ok).append('\n');
                Object ok2 = found.invoke(manager, down, 1);
                sb.append("注入主屏(WAIT) 返回=").append(ok2).append('\n');
            }
            down.recycle();
            sb.append("进程 uid=").append(android.os.Process.myUid()).append('\n');
        } catch (Throwable throwable) {
            sb.append("诊断异常: ").append(throwable).append('\n');
        }
        shellLog("诊断结果:\n" + sb);
        return sb.toString();
    }

    private void setDisplayId(InputEvent event, int displayId) throws Exception {
        Method method = InputEvent.class.getDeclaredMethod("setDisplayId", int.class);
        method.setAccessible(true);
        method.invoke(event, displayId);
    }

    /** shell 进程里的日志：logcat 读不到，直接落盘方便排查。 */
    private static long lastShellLogMs = 0L;

    /** 限流：高频注入路径每秒最多写一条，避免每帧一次文件 IO。 */
    private static void shellLog(String message) {
        long now = System.currentTimeMillis();
        if (now - lastShellLogMs < 1000L) return;
        lastShellLogMs = now;
        try {
            java.io.File dir = new java.io.File("/data/local/tmp");
            if (!dir.exists()) dir.mkdirs();
            try (java.io.FileWriter writer = new java.io.FileWriter(new java.io.File(dir, "vd-shell.log"), true)) {
                writer.write(new java.text.SimpleDateFormat("MM-dd HH:mm:ss.SSS", java.util.Locale.US).format(new java.util.Date())
                        + " " + message + "\n");
            }
        } catch (Throwable ignored) {
        }
    }

    private static void shellLog(String message, Throwable throwable) {
        shellLog(message + " | " + android.util.Log.getStackTraceString(throwable));
    }

    private Object inputManager;
    private Method injectInputEvent;

    private boolean inject(InputEvent event) throws Exception {
        try {
            if (event instanceof MotionEvent motionEvent) {
                motionEvent.setSource(android.view.InputDevice.SOURCE_TOUCHSCREEN);
            } else if (event instanceof KeyEvent keyEvent) {
                keyEvent.setSource(android.view.InputDevice.SOURCE_KEYBOARD);
            }
        } catch (Throwable ignored) {
        }
        if (inputManager == null) {
            Class<?> managerClass = Class.forName("android.hardware.input.InputManager");
            inputManager = managerClass.getMethod("getInstance").invoke(null);
            for (Method method : managerClass.getMethods()) {
                if ("injectInputEvent".equals(method.getName()) && method.getParameterTypes().length == 2) {
                    method.setAccessible(true);
                    injectInputEvent = method;
                    break;
                }
            }
        }
        if (injectInputEvent == null || inputManager == null) throw new IllegalStateException("找不到 injectInputEvent");
        Object result = injectInputEvent.invoke(inputManager, event, 0);
        boolean ok = result instanceof Boolean && (Boolean) result;
        if (!ok) {
            // 换 WAIT_FOR_RESULT 再试一次
            try {
                result = injectInputEvent.invoke(inputManager, event, 1);
                ok = result instanceof Boolean && (Boolean) result;
            } catch (Throwable ignored) {
            }
        }
        if (!ok) {
            shellLog("injectInputEvent 拒绝：返回 " + result
                    + " 方法=" + injectInputEvent.getName()
                    + " 参数=" + java.util.Arrays.toString(injectInputEvent.getParameterTypes())
                    + " manager=" + inputManager.getClass().getName());
        }
        return ok;
    }

    private Object getDisplayManagerProxy() throws Exception {
        if (displayManagerProxy != null) return displayManagerProxy;
        Object binder = Class.forName("android.os.ServiceManager")
                .getMethod("getService", String.class).invoke(null, "display");
        if (!(binder instanceof IBinder)) throw new IllegalStateException("拿不到 display 服务");
        Method asInterface = Class.forName("android.hardware.display.IDisplayManager$Stub")
                .getDeclaredMethod("asInterface", IBinder.class);
        asInterface.setAccessible(true);
        displayManagerProxy = asInterface.invoke(null, binder);
        if (displayManagerProxy == null) throw new IllegalStateException("asInterface 返回空");
        return displayManagerProxy;
    }

    private float refreshRate() {
        // 取主屏支持的最高刷新率：此前跟随「当前刷新率」，LTPO 机型在静止页面时
        // 主屏会降到 60/30Hz，建屏瞬间抓到低值，副屏渲染就被永久锁在低帧率——
        // 表现为滑动卡顿、预览刷新率上不去
        float best = 0f;
        try {
            android.hardware.display.DisplayManager dm =
                    (android.hardware.display.DisplayManager) top.bogey.touch_tool.MainApplication.getInstance()
                            .getSystemService(android.content.Context.DISPLAY_SERVICE);
            if (dm != null) {
                android.view.Display display = dm.getDisplay(android.view.Display.DEFAULT_DISPLAY);
                if (display != null) {
                    for (android.view.Display.Mode mode : display.getSupportedModes()) {
                        if (mode.getRefreshRate() > best) best = mode.getRefreshRate();
                    }
                    if (display.getRefreshRate() > best) best = display.getRefreshRate();
                }
            }
        } catch (Throwable ignored) {
        }
        if (best < 60f) best = 60f;
        return best;
    }

    private Object buildConfig(int width, int height, int dpi, int flags, Surface surface) throws Exception {
        Class<?> builderClass = Class.forName("android.hardware.display.VirtualDisplayConfig$Builder");
        // 每块屏唯一名字：部分 ROM 对同名显示会顶掉旧屏（开第二个关第一个），
        // 唯一化后多副屏并存才可靠
        Object builder = builderClass.getConstructor(String.class, int.class, int.class, int.class)
                .newInstance("TouchToolVD-" + String.format("%04x", displaySeq++), width, height, dpi);
        try {
            builderClass.getMethod("setFlags", int.class).invoke(builder, flags);
        } catch (Throwable ignored) {
        }
        try {
            builderClass.getMethod("setRequestedRefreshRate", float.class).invoke(builder, refreshRate());
        } catch (Throwable ignored) {
            // 老系统没有这个字段，忽略
        }
        if (surface != null) {
            try {
                builderClass.getMethod("setSurface", Surface.class).invoke(builder, surface);
            } catch (Throwable throwable) {
                Log.w(TAG, "Builder 不支持 setSurface", throwable);
            }
        }
        return builderClass.getMethod("build").invoke(builder);
    }

    private Object newVirtualDisplayCallback() throws Exception {
        final Binder token = new Binder() {
            @Override
            public boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
                return true;
            }
        };
        ClassLoader loader = ShizukuService.class.getClassLoader();
        Class<?> callbackClass = Class.forName("android.hardware.display.IVirtualDisplayCallback", false, loader);
        return Proxy.newProxyInstance(loader, new Class[]{callbackClass}, new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                String name = method.getName();
                if ("asBinder".equals(name)) return token;
                Class<?> returnType = method.getReturnType();
                if (returnType == boolean.class) return false;
                if (returnType == int.class) return 0;
                if (returnType == long.class) return 0L;
                return null;
            }
        });
    }

    private Method findCreateMethod(Class<?> clazz) throws Exception {
        for (Method method : clazz.getMethods()) {
            if (!"createVirtualDisplay".equals(method.getName())) continue;
            Class<?>[] types = method.getParameterTypes();
            if (types.length == 4 && "android.hardware.display.VirtualDisplayConfig".equals(types[0].getName())) {
                method.setAccessible(true);
                return method;
            }
        }
        throw new NoSuchMethodException("找不到含 VirtualDisplayConfig 的 createVirtualDisplay");
    }
}