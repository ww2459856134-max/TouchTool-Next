package top.bogey.touch_tool.service.display;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.bean.save.setting.SettingSave;
import top.bogey.touch_tool.bean.save.setting.SettingSaver;
import top.bogey.touch_tool.service.super_user.CmdResult;
import top.bogey.touch_tool.service.super_user.ISuperUser;
import top.bogey.touch_tool.service.super_user.SuperUser;
import top.bogey.touch_tool.utils.AppLog;

/**
 * 虚拟副屏管理（统一版）：全部走 shell 进程里的隐藏 API 建屏。
 *
 * 之前那套 settings overlay_display_devices 已废弃——它是主屏镜像，会套娃、关不掉、
 * 跨重启残留，而且拿不到画面。这里只在启动时清理它留下的残留设置。
 */
public class ShizukuVirtualDisplayManager {
    public static final String KEY = "overlay_display_devices";
    public static final String PRESET_PORTRAIT_1080 = "1080x1920/320";
    public static final String PRESET_PORTRAIT_720 = "720x1280/320";
    public static final String PRESET_LANDSCAPE_900 = "1600x900/300";

    /**
     * 本机尺寸预设："宽x高/dpi"，取主屏的真实分辨率（含状态栏/导航栏区域）和屏幕密度。
     * 副屏与真机等大等密度，模板、坐标、区域限制可直接照搬主屏上的取图结果。
     */
    public static String nativePreset(android.content.Context context) {
        android.util.DisplayMetrics metrics = new android.util.DisplayMetrics();
        android.view.WindowManager wm = (android.view.WindowManager) context.getSystemService(android.content.Context.WINDOW_SERVICE);
        if (wm == null) throw new IllegalStateException("无法获取 WindowManager");
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            android.graphics.Rect bounds = wm.getMaximumWindowMetrics().getBounds();
            metrics.widthPixels = bounds.width();
            metrics.heightPixels = bounds.height();
            metrics.densityDpi = context.getResources().getConfiguration().densityDpi;
        } else {
            wm.getDefaultDisplay().getRealMetrics(metrics);
        }
        return metrics.widthPixels + "x" + metrics.heightPixels + "/" + metrics.densityDpi;
    }

    private static final SettingSave<String> PRESET_SPECS = new SettingSave<>("VD_PRESET_SPECS", "");
    /** 自定义分辨率存档：逗号分隔的 WxH/DPI 列表，创建过一次自动记档，最多 8 条。 */
    private static final SettingSave<String> CUSTOM_SPECS = new SettingSave<>("VD_CUSTOM_SPECS", "");

    /** 记住一条自定义分辨率（去重、上限 8 条，新的在前）。 */
    public static void rememberCustom(String preset) {
        if (preset == null || !preset.matches("\\d+x\\d+/\\d+")) return;
        java.util.LinkedHashSet<String> set = new java.util.LinkedHashSet<>(java.util.Arrays.asList(CUSTOM_SPECS.get().split(",")));
        set.remove(preset);
        java.util.List<String> list = new ArrayList<>();
        list.add(preset);
        list.addAll(set);
        while (list.size() > 8) list.remove(list.size() - 1);
        CUSTOM_SPECS.set(String.join(",", list));
    }

    /** 已存档的自定义分辨率列表。 */
    public static java.util.List<String> customSpecs() {
        java.util.List<String> list = new ArrayList<>();
        for (String s : CUSTOM_SPECS.get().split(",")) {
            if (s.matches("\\d+x\\d+/\\d+")) list.add(s);
        }
        return list;
    }

    public static void clearCustomSpecs() {
        CUSTOM_SPECS.set("");
    }

    /** 删除单条自定义分辨率存档。 */
    public static void removeCustom(String preset) {
        if (preset == null) return;
        java.util.LinkedHashSet<String> set = new java.util.LinkedHashSet<>(java.util.Arrays.asList(CUSTOM_SPECS.get().split(",")));
        set.remove(preset);
        CUSTOM_SPECS.set(String.join(",", set));
    }
    private static final SettingSave<String> PRESET_PACKAGES = new SettingSave<>("VD_PRESET_PACKAGES", "");

    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    /** 正在运行的真实虚拟屏，键是 displayId。 */
    private static final Map<Integer, Session> SESSIONS = new LinkedHashMap<>();
    private static final Map<String, String> COMPONENT_CACHE = new LinkedHashMap<>();
    /** 会话增删时通知（前台服务据此更新通知/决定是否停服务）。 */
    private static final java.util.List<Runnable> SESSION_LISTENERS = new java.util.concurrent.CopyOnWriteArrayList<>();

    public static void addSessionListener(Runnable listener) {
        if (listener != null) SESSION_LISTENERS.add(listener);
    }

    public static void removeSessionListener(Runnable listener) {
        if (listener != null) SESSION_LISTENERS.remove(listener);
    }

    private static void notifySessionsChanged() {
        for (Runnable listener : SESSION_LISTENERS) {
            try {
                listener.run();
            } catch (Throwable ignored) {
            }
        }
    }

    public interface Callback<T> {
        void onResult(T value, String error);
    }

    public interface Task<T> {
        T run() throws Exception;
    }

    public static final class Session {
        public final int displayId;
        // M1：热调分辨率会改变尺寸，不再 final——volatile 保证悬浮窗/预览页跨线程读到新值
        public volatile int width;
        public volatile int height;
        public final int dpi;
        public final MirrorDisplaySession mirror;
        public String packageName;
        public String component;

        Session(int displayId, MirrorDisplaySession mirror) {
            this.displayId = displayId;
            this.mirror = mirror;
            this.width = mirror.getWidth();
            this.height = mirror.getHeight();
            this.dpi = mirror.getDpi();
        }

        /** 热调分辨率成功后同步元数据，触摸映射/画面比例随之更新。 */
        public void updateSize(int w, int h) {
            this.width = w;
            this.height = h;
        }

        public String summary() {
            String base = "副屏 #" + displayId + "　" + width + "×" + height;
            return packageName == null || packageName.isEmpty() ? base : base + "　运行 " + packageName;
        }
    }

    public static <T> void async(Context context, Callback<T> callback, Task<T> task) {
        new Thread(() -> {
            T value = null;
            String error = null;
            try {
                if (!ensureShizuku(context)) {
                    error = "Shizuku 未授权或未连接";
                } else {
                    value = task.run();
                }
            } catch (Throwable throwable) {
                AppLog.e(throwable);
                error = throwable.getMessage();
            }
            final T finalValue = value;
            final String finalError = error;
            MAIN.post(() -> callback.onResult(finalValue, finalError));
        }, "vd-manager").start();
    }

    public static boolean ensureShizuku(Context context) {
        if (SettingSaver.PERMISSION_SUPER_USER.get() != 1) return false;
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser == null) return false;
        if (superUser.isValid()) return true;
        final CountDownLatch latch = new CountDownLatch(1);
        try {
            superUser.init(result -> latch.countDown());
        } catch (Throwable throwable) {
            return false;
        }
        try {
            latch.await(30, TimeUnit.SECONDS);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
        for (int i = 0; i < 10; i++) {
            if (superUser.isValid()) return true;
            try {
                Thread.sleep(500L);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        return superUser.isValid();
    }

    public static String run(String command) {
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser == null) return null;
        CmdResult result = superUser.runCommand(command);
        String output = result == null ? null : result.getOutput();
        log("cmd=" + command + " ok=" + (result != null && result.getResult()) + " out=" + output);
        return output;
    }

    public static String runScript(String... commands) {
        StringBuilder script = new StringBuilder();
        for (String command : commands) {
            if (command == null || command.isEmpty()) continue;
            script.append('\'').append(command.replace("'", "'\\''")).append("'; ");
        }
        return run("sh -c \"" + script.toString().replace("\"", "\\\"") + "\"");
    }

    private static long lastLogMs = 0L;
    private static int droppedLogs = 0;

    /** 限流写日志：高频路径（触摸）每秒最多一条，避免每帧一次文件 IO。 */
    private static void log(String line) {
        long now = System.currentTimeMillis();
        if (now - lastLogMs < 1000L) {
            droppedLogs++;
            return;
        }
        lastLogMs = now;
        if (droppedLogs > 0) {
            line = line + "（前 1s 省略 " + droppedLogs + " 条）";
            droppedLogs = 0;
        }
        try {
            java.io.File dir = new java.io.File("/sdcard/Download/DSH-Go");
            if (!dir.exists()) dir.mkdirs();
            java.io.File file = new java.io.File(dir, "vd-manager.log");
            if (file.exists() && file.length() > 512 * 1024) {
                java.io.File backup = new java.io.File(dir, "vd-manager.log.1");
                backup.delete();
                file.renameTo(backup);
            }
            try (java.io.FileWriter writer = new java.io.FileWriter(file, true)) {
                writer.write(new java.text.SimpleDateFormat("MM-dd HH:mm:ss.SSS", java.util.Locale.US).format(new java.util.Date())
                        + " " + line + "\n");
            }
        } catch (Throwable ignored) {
        }
    }

    public static List<Session> listSessions() {
        synchronized (SESSIONS) {
            return new ArrayList<>(SESSIONS.values());
        }
    }

    /** 该副屏是否是当前任务目标屏 */
    /** 各副屏累计帧数快照：卡片/通知/息屏挂机验证都用它。 */
    public static java.util.Map<Integer, Long> frameCounts() {
        java.util.Map<Integer, Long> map = new java.util.LinkedHashMap<>();
        synchronized (SESSIONS) {
            for (Session s : SESSIONS.values()) {
                map.put(s.displayId, s.mirror == null ? 0L : s.mirror.getFrameCount());
            }
        }
        return map;
    }

    public static boolean isTaskTarget(int displayId) {
        return displayId > 0 && top.bogey.touch_tool.bean.save.setting.SettingSaver.TARGET_DISPLAY_ID.get() == displayId;
    }

    /** 取某块副屏镜像的最近一帧（虚拟屏截图路由用） */
    public static android.graphics.Bitmap getLatestFrame(int displayId) {
        Session session;
        synchronized (SESSIONS) {
            session = SESSIONS.get(displayId);
        }
        if (session == null || session.mirror == null) return null;
        return session.mirror.getLastFrame();
    }

    public static Session getSession(int displayId) {
        synchronized (SESSIONS) {
            return SESSIONS.get(displayId);
        }
    }

    /** 建一块真实虚拟屏，返回 displayId。耗时较长，需在后台线程调用。 */
    public static int createDisplay(String preset) throws Exception {
        if (listSessions().size() >= 3) throw new Exception("最多同时开 3 块副屏");
        int[] size = parsePreset(preset);
        MirrorDisplaySession mirror = new MirrorDisplaySession();
        mirror.start(size[0], size[1], size[2], null);
        int displayId = mirror.getDisplayId();
        if (displayId <= 0) {
            mirror.stop();
            String reason = "";
            ISuperUser superUser = SuperUser.getInstance();
            if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
                reason = shizuku.getLastVirtualDisplayError();
            }
            throw new Exception("建屏失败 displayId=" + displayId + (reason == null || reason.isEmpty() ? "" : "：" + reason));
        }
        Session session = new Session(displayId, mirror);
        synchronized (SESSIONS) {
            SESSIONS.put(displayId, session);
        }
        notifySessionsChanged();
        return displayId;
    }

    /** 最近一次重启副屏的决策说明（供管理页 Toast 展示）。 */
    public static volatile String lastRestartDecision = "";

    /** 重启前先杀目标应用再重建的判定（借鉴 Mika ColdStart）。 */
    public enum ColdStart {
        /** 应用正在主屏被用户使用：热启动，绝不杀进程 */
        IN_USE,
        /** 应用在别的副屏上有任务：热启动，不杀进程 */
        WARM,
        /** 应用只在本副屏：冷启动，force-stop 拿干净状态 */
        RESTART
    }

    /**
     * 按 dumpsys 的各屏前台焦点判断目标应用当前落在哪：
     * 主屏（displayId 0）前台 == 目标包 → IN_USE；其他副屏前台 == 目标包 → WARM；否则 RESTART。
     */
    private static ColdStart decideColdStart(int displayId, String pkg) {
        if (pkg == null || pkg.isEmpty()) return ColdStart.RESTART;
        try {
            String dump = run("dumpsys window displays | grep -E \"Display: mDisplayId=|mCurrentFocus=\"");
            if (dump == null) return ColdStart.RESTART;
            int current = -1;
            boolean visibleOnMain = false;
            java.util.Set<Integer> onOtherDisplays = new java.util.HashSet<>();
            for (String line : dump.split("\n")) {
                String text = line.trim();
                if (text.startsWith("Display: mDisplayId=")) {
                    try {
                        String rest = text.substring("Display: mDisplayId=".length());
                        int end = rest.indexOf(' ');
                        current = Integer.parseInt(end > 0 ? rest.substring(0, end) : rest);
                    } catch (NumberFormatException ignored) {
                        current = -1;
                    }
                } else if (text.startsWith("mCurrentFocus=") && text.contains("/")) {
                    int slash = text.indexOf('/');
                    int space = text.lastIndexOf(' ', slash);
                    String focus = text.substring(space + 1, slash);
                    if (focus.equals(pkg)) {
                        if (current <= 0) visibleOnMain = true;
                        else if (current != displayId) onOtherDisplays.add(current);
                    }
                }
            }
            if (visibleOnMain) return ColdStart.IN_USE;
            if (!onOtherDisplays.isEmpty()) return ColdStart.WARM;
            return ColdStart.RESTART;
        } catch (Throwable throwable) {
            log("判断应用状态失败，按冷启动处理：" + throwable);
            return ColdStart.RESTART;
        }
    }

    /** "1080x1920/320" → {1080, 1920, 320} */
    private static int[] parsePreset(String preset) throws Exception {
        try {
            String[] parts = preset.split("/");
            String[] wh = parts[0].split("x");
            return new int[]{Integer.parseInt(wh[0]), Integer.parseInt(wh[1]), Integer.parseInt(parts[1])};
        } catch (Throwable throwable) {
            throw new Exception("分辨率配置不合法：" + preset);
        }
    }

    /** 重启某块副屏：按原尺寸重建并拉回原应用，返回新 displayId；任务目标屏跟随迁移。
     *  抄 Mika 三态决策（ColdStart）：
     *  IN_USE——应用此刻正显示在主屏上（用户亲手在用）：只重建副屏、热启动拉回，绝不杀进程；
     *  WARM——应用在别的副屏上还有任务运行：不杀进程，热启动；
     *  RESTART——应用只在本副屏上：force-stop 拿干净状态再冷启动。
     *  dumpsys 判断失败时保守按 RESTART（保持原行为）。 */
    public static int restartDisplay(int displayId) throws Exception {
        Session old;
        synchronized (SESSIONS) {
            old = SESSIONS.get(displayId);
        }
        if (old == null) throw new Exception("副屏 #" + displayId + " 不存在");
        String pkg = old.packageName;
        int w = old.width;
        int h = old.height;
        int dpi = old.dpi;
        ColdStart decision = decideColdStart(displayId, pkg);
        if (decision == ColdStart.RESTART && pkg != null && !pkg.isEmpty()) {
            try {
                run("am force-stop " + pkg);
            } catch (Throwable throwable) {
                AppLog.e(throwable);
            }
        }
        log("重启副屏 #" + displayId + " 决策：" + decision.name()
                + (decision == ColdStart.RESTART ? "（冷启动）" : "（热启动，不杀进程）"));
        lastRestartDecision = switch (decision) {
            case IN_USE -> "应用正被主屏使用，热启动未杀进程";
            case WARM -> "应用在其他副屏运行中，热启动未杀进程";
            case RESTART -> "冷启动（已先关闭原应用）";
        };
        closeDisplay(displayId);
        int newId = createDisplay(w + "x" + h + "/" + dpi);
        if (pkg != null && !pkg.isEmpty()) {
            try {
                launchApp(MainApplication.getInstance(), newId, pkg);
            } catch (Throwable throwable) {
                AppLog.e(throwable);
            }
        }
        // 目标屏指向旧屏时迁移到新屏，避免任务识别悄悄回落主屏
        if (top.bogey.touch_tool.bean.save.setting.SettingSaver.TARGET_DISPLAY_ID.get() == displayId) {
            top.bogey.touch_tool.bean.save.setting.SettingSaver.TARGET_DISPLAY_ID.set(newId);
        }
        return newId;
    }

    public static void closeDisplay(int displayId) {
        Session session;
        synchronized (SESSIONS) {
            session = SESSIONS.remove(displayId);
        }
        if (session == null) return;
        try {
            session.mirror.setFrameListener(null);
            session.mirror.stop();
        } catch (Throwable throwable) {
            AppLog.e(throwable);
        }
        notifySessionsChanged();
    }

    public static void closeAll() {
        for (Session session : listSessions()) {
            closeDisplay(session.displayId);
        }
    }

    /** 把应用拉到指定副屏：优先用 ActivityOptions 在应用进程内启动，其次回退 am start。 */
    public static String launchApp(Context context, int displayId, String packageName) {
        if (displayId <= 0) return "副屏无效，不能启动应用";
        Session session = getSession(displayId);
        if (session == null) return "副屏不存在";
        String component = resolveComponent(packageName);
        if (!isSafeComponent(component)) return "包名或组件不合法：" + packageName;
        boolean launched = false;
        if (context != null) {
            try {
                android.content.Intent intent = context.getPackageManager().getLaunchIntentForPackage(packageName);
                if (intent != null) {
                    intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
                    android.app.ActivityOptions options = android.app.ActivityOptions.makeBasic();
                    options.setLaunchDisplayId(displayId);
                    context.startActivity(intent, options.toBundle());
                    launched = true;
                }
            } catch (Throwable throwable) {
                log("ActivityOptions 启动失败：" + throwable);
            }
        }
        if (!launched) {
            run("am start --display " + displayId + " -n " + component);
        }
        session.packageName = packageName;
        session.component = component;
        return null;
    }

    /**
     * 可靠启动：shell 的 am start --display 优先（不经过 ActivityOptions，
     * ROM 忽略 launchDisplayId 把应用开到主屏的老问题不会发生）。
     * 启动前先给副屏发 HOME 回到桌面，避免应用被堆进主屏已有的任务栈。
     */
    public static String launchAppReliable(int displayId, String packageName) {
        if (displayId <= 0) return "副屏无效，不能启动应用";
        Session session = getSession(displayId);
        if (session == null) return "副屏不存在";
        String component = resolveComponent(packageName);
        if (!isSafeComponent(component)) return "包名或组件不合法：" + packageName;
        pressKey(displayId, 3); // KEYCODE_HOME：先回副屏桌面再拉应用
        run("am start --display " + displayId + " -n " + component);
        session.packageName = packageName;
        session.component = component;
        return null;
    }

    public static String launchOnAll(String packageName) {
        List<Session> sessions = listSessions();
        if (sessions.isEmpty()) return "没有可用的副屏";
        String component = resolveComponent(packageName);
        if (!isSafeComponent(component)) return "包名或组件不合法：" + packageName;
        List<String> commands = new ArrayList<>();
        for (Session session : sessions) {
            commands.add("am start --display " + session.displayId + " -n " + component);
            session.packageName = packageName;
            session.component = component;
        }
        runScript(commands.toArray(new String[0]));
        return null;
    }

    /**
     * 已停用：把 launcher 启动到副屏会让它在主屏重建工作区，
     * 表现为“主屏图标排序被打乱”。副屏需要“回到某个界面”时请直接启动目标应用。
     */
    @Deprecated
    public static String launchHome(android.content.Context context, int displayId) {
        return "副屏不支持打开桌面（会影响主屏桌面布局）";
    }

    @Deprecated
    public static String launchHome(int displayId) {
        return "副屏不支持打开桌面（会影响主屏桌面布局）";
    }

    public static void tap(int displayId, int x, int y) {
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
            if (shizuku.injectTap(displayId, x, y)) {
                log("injectTap ok display=" + displayId + " x=" + x + " y=" + y);
                return;
            }
            log("injectTap 失败，回退 input -d");
        }
        run("input -d " + displayId + " tap " + x + " " + y);
    }

    public static void swipe(int displayId, int x1, int y1, int x2, int y2, int duration) {
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
            if (shizuku.injectSwipe(displayId, x1, y1, x2, y2, duration)) {
                log("injectSwipe ok display=" + displayId);
                return;
            }
            log("injectSwipe 失败，回退 input -d");
        }
        run("input -d " + displayId + " swipe " + x1 + " " + y1 + " " + x2 + " " + y2 + " " + duration);
    }

    /** 键盘按键值：粘贴 279，回车 66 */
    private static final int KEYCODE_PASTE = 279;
    private static final int KEYCODE_ENTER = 66;

    /**
     * 重启系统输入法服务：虚拟屏上输入法收起一次后就再也弹不起（IME 目标状态卡死）时，
     * force-stop 输入法进程让系统重建 IME 连接，下次点击输入框即可重新走完整弹出流程。
     * 成功返回输入法包名（供调用方轮询进程重启完成），失败返回 null。
     */
    public static String restartImeService() {
        try {
            String pkg = run("settings get secure default_input_method");
            if (pkg == null || pkg.trim().isEmpty() || "null".equals(pkg.trim())) return null;
            String trimmed = pkg.trim().split(":")[0];
            run("am force-stop " + trimmed);
            return trimmed;
        } catch (Throwable throwable) {
            return null;
        }
    }

    /** 本应用无障碍服务在系统设置里的组件名（跟随当前包名，共存版带 .coop 后缀）。 */
    private static String accessibilityComponent() {
        String pkg = top.bogey.touch_tool.MainApplication.getInstance().getPackageName();
        return pkg + "/com.google.android.accessibility.selecttospeak.SelectToSpeakService";
    }

    /** 无障碍服务是否已登记在系统设置里（读 enabled_accessibility_services）。 */
    public static boolean isAccessibilityRegistered() {
        String cur = run("settings get secure enabled_accessibility_services");
        if (cur == null) return false;
        cur = cur.trim();
        return !cur.isEmpty() && !"null".equals(cur) && cur.contains("SelectToSpeakService");
    }

    /**
     * 确保本应用的无障碍服务在系统设置里启用；掉了就写回，写回同值也会触发系统重连服务。
     * 值统一加单引号——之前写回没加引号，含特殊字符时被 shell 拆坏导致服务恢复失败。
     * 返回 null 表示成功，否则为错误描述。
     */
    public static String ensureAccessibilityService() {
        try {
            String comp = accessibilityComponent();
            String cur = run("settings get secure enabled_accessibility_services");
            String merged;
            if (cur == null || cur.trim().isEmpty() || "null".equals(cur.trim())) {
                merged = comp;
            } else if (cur.contains("SelectToSpeakService")) {
                merged = cur.trim();
            } else {
                merged = cur.trim() + ":" + comp;
            }
            // 服务已注册但没连上时，写回同值不会触发系统重连（值没变）：
            // 必须先置空再写回，制造一次变化强制 rebind
            boolean registered = merged.contains("SelectToSpeakService") && cur != null
                    && cur.contains("SelectToSpeakService");
            if (registered) {
                run("settings put secure enabled_accessibility_services ''");
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException ignored) {
                }
            }
            run("settings put secure enabled_accessibility_services '" + merged + "'");
            try {
                Thread.sleep(400L);
            } catch (InterruptedException ignored) {
            }
            String check = run("settings get secure enabled_accessibility_services");
            if (check == null || !check.contains("SelectToSpeakService")) return "写入未生效";
            return null;
        } catch (Throwable t) {
            return t.getMessage();
        }
    }

    /**
     * 重启无障碍服务：部分 ROM 上，无障碍服务的窗口缓存是服务连接时建立的，
     * 服务开启之后才创建的虚拟屏窗口永远进不了缓存（getWindowsOnAllDisplays 不含副屏），
     * 必须把服务关掉再开才会重建。借助 Shizuku 重写 enabled_accessibility_services 实现。
     * 返回 null 表示成功，否则为错误描述。
     */
    public static String restartAccessibilityService() {
        try {
            String cur = run("settings get secure enabled_accessibility_services");
            if (cur == null || cur.trim().isEmpty() || "null".equals(cur.trim())) return "无障碍服务未启用";
            cur = cur.trim();
            run("settings put secure enabled_accessibility_services ''");
            try {
                Thread.sleep(600L);
            } catch (InterruptedException ignored) {
            }
            run("settings put secure enabled_accessibility_services '" + cur + "'");
            try {
                Thread.sleep(600L);
            } catch (InterruptedException ignored) {
            }
            String check = run("settings get secure enabled_accessibility_services");
            if (check == null || !check.trim().equals(cur)) {
                // 写回被 shell 拆坏时兜底重写一次
                run("settings put secure enabled_accessibility_services '" + cur + "'");
            }
            return null;
        } catch (Throwable t) {
            return t.getMessage();
        }
    }

    /** 轮询等待某进程重启完成（pidof 有输出即视为就绪），超时返回 false。 */
    public static boolean waitForProcess(String pkg, long timeoutMs) {
        if (pkg == null || pkg.isEmpty()) return false;
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < deadline) {
            String out = run("pidof " + pkg);
            if (out != null && !out.trim().isEmpty() && !"null".equals(out.trim())) return true;
            try {
                Thread.sleep(200L);
            } catch (InterruptedException ignored) {
            }
        }
        return false;
    }

    /**
     * 输入法是否正在显示，最权威的信号：直接问系统输入法管理服务。
     * 注意：dumpsys 整段输出有几十 KB，轮询时全量走 binder 会把 Shizuku 通道堵死，
     * 必须截断——取前 8KB（IMMS 状态字段都在开头），App 端自行解析。
     */
    public static boolean isImeShown() {
        String out = runScript("dumpsys input_method | head -c 8000");
        if (out == null || out.isEmpty()) return false;
        return out.contains("mInputShown=true")
                || out.contains("mImeShown=true")
                || out.contains("mImeWindowVis=2");
    }

    /**
     * 绕过输入法向副屏输入文字（虚拟屏的输入法弹起受系统单 IME 路由限制，时灵时不灵）：
     * 先把文字放进系统剪贴板，再对副屏注入"粘贴"按键，由副屏输入框自己完成粘贴；
     * sendAfter 为 true 时粘贴完再注入一次回车，用于聊天场景直接发送。
     * 使用前提：先用点击注入让副屏的目标输入框获得焦点。
     */
    /** 向副屏注入回车键（发送消息用）。 */
    public static String pressEnter(int displayId) {
        try {
            ISuperUser superUser = SuperUser.getInstance();
            if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
                if (shizuku.injectKey(displayId, KEYCODE_ENTER)) return null;
            }
            run("input -d " + displayId + " keyevent " + KEYCODE_ENTER);
            return null;
        } catch (Throwable t) {
            return t.getMessage();
        }
    }

    public static String pasteText(int displayId, String text, boolean sendAfter) {
        if (displayId <= 0) return "副屏未就绪";
        if (text == null || text.isEmpty()) return "没有可输入的文字";
        try {
            android.content.ClipboardManager clipboard = (android.content.ClipboardManager)
                    MainApplication.getInstance().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
            if (clipboard == null) return "剪贴板不可用";
            clipboard.setPrimaryClip(android.content.ClipData.newPlainText("virtual-display", text));
            Thread.sleep(150L); // 留时间让剪贴板在系统侧落库
        } catch (Throwable throwable) {
            return "写入剪贴板失败：" + throwable.getMessage();
        }
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku
                && shizuku.injectKey(displayId, KEYCODE_PASTE)) {
            log("paste ok display=" + displayId + " len=" + text.length());
            if (sendAfter) {
                try { Thread.sleep(150L); } catch (InterruptedException ignored) {}
                shizuku.injectKey(displayId, KEYCODE_ENTER);
            }
            return null;
        }
        // 注入失败回退 input 命令
        run("input -d " + displayId + " keyevent " + KEYCODE_PASTE);
        if (sendAfter) {
            try { Thread.sleep(150L); } catch (InterruptedException ignored) {}
            run("input -d " + displayId + " keyevent " + KEYCODE_ENTER);
        }
        return null;
    }

    /** 是否优先走 InputManager 注入；一旦失败就固定走 shell，避免每条事件都试错。 */
    private static volatile boolean preferInputManager = true;

    /** 本轮手势是否注入成功，失败时在 UP 时回退成单点点击。 */
    private static boolean gestureOk = true;
    private static boolean gestureMoved = false;
    private static int gestureStartX = 0;
    private static int gestureStartY = 0;
    private static long gestureStartTs = 0L;

    /**
     * 横屏副屏坐标补偿：MIUI 会把横屏副屏的显示内容旋转（rotation 90/270），
     * 但注入的触摸坐标仍是未旋转的物理坐标——表现为画面里按键点不准。
     * 这里按副屏实际 rotation 把逻辑坐标（应用看到的位置）换算成物理注入坐标。
     * 竖屏副屏 rotation=0 不受影响；查询不到 display 时原样返回。
     */
    public static int[] mapRotation(int displayId, int x, int y, int lw, int lh) {
        try {
            android.hardware.display.DisplayManager dm = (android.hardware.display.DisplayManager)
                    top.bogey.touch_tool.MainApplication.getInstance().getSystemService(Context.DISPLAY_SERVICE);
            android.view.Display d = dm == null ? null : dm.getDisplay(displayId);
            int rot = d == null ? android.view.Surface.ROTATION_0 : d.getRotation();
            switch (rot) {
                case android.view.Surface.ROTATION_90: // 逆时针 90°：物理 = (ly, lw - lx)
                    return new int[]{y, lw - x};
                case android.view.Surface.ROTATION_180:
                    return new int[]{lw - x, lh - y};
                case android.view.Surface.ROTATION_270: // 顺时针 90°：物理 = (lh - ly, lx)
                    return new int[]{lh - y, x};
                default:
                    return new int[]{x, y};
            }
        } catch (Throwable t) {
            return new int[]{x, y};
        }
    }

    public static void touchDown(int displayId, int x, int y) {
        gestureMoved = false;
        gestureOk = false;
        gestureStartX = x;
        gestureStartY = y;
        gestureStartTs = System.currentTimeMillis();
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
            // InputManager 生效时只有 1~2ms；不生效才退回 shell 的 motionevent
            if (preferInputManager) {
                gestureOk = shizuku.injectDown(displayId, x, y);
                if (!gestureOk) {
                    preferInputManager = false;
                    log("InputManager 注入不可用，改用 shell motionevent");
                }
            }
            if (!gestureOk) gestureOk = shizuku.injectMotion(displayId, 0, x, y);
            log("touchDown ok=" + gestureOk + " display=" + displayId + " x=" + x + " y=" + y);
            startSender(displayId);
        }
    }

    // 只保留最新位置，由发送线程按帧率取走，避免 MOVE 堆积造成越来越滞后
    private static volatile int pendingX;
    private static volatile int pendingY;
    private static volatile boolean pendingDirty;
    private static volatile boolean senderRunning;
    private static Thread senderThread;
    /** 最近一次 MOVE 注入往返耗时，界面上可显示。 */
    private static volatile long inputLatencyMs = 0L;

    public static long getInputLatencyMs() {
        return inputLatencyMs;
    }

    public static void touchMove(int displayId, int x, int y) {
        gestureMoved = true;
        if (preferInputManager) {
            // 直注只要 1~2ms，直接下发，不必等合并
            ISuperUser superUser = SuperUser.getInstance();
            if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
                gestureOk &= shizuku.injectMove(displayId, x, y);
            }
            return;
        }
        pendingX = x;
        pendingY = y;
        pendingDirty = true;
    }

    private static void startSender(int displayId) {
        stopSender();
        senderRunning = true;
        senderThread = new Thread(() -> {
            while (senderRunning) {
                try {
                    Thread.sleep(16L);
                } catch (InterruptedException ignored) {
                    break;
                }
                if (!pendingDirty) continue;
                pendingDirty = false;
                int x = pendingX;
                int y = pendingY;
                ISuperUser superUser = SuperUser.getInstance();
                if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
                    long start = System.currentTimeMillis();
                    boolean ok = false;
                    if (preferInputManager) {
                        ok = shizuku.injectMove(displayId, x, y);
                    }
                    if (!ok) ok = shizuku.injectMotion(displayId, 1, x, y);
                    inputLatencyMs = System.currentTimeMillis() - start;
                    gestureOk &= ok;
                }
            }
        }, "vd-touch-sender");
        senderThread.start();
    }

    private static void stopSender() {
        senderRunning = false;
        Thread thread = senderThread;
        senderThread = null;
        if (thread != null) {
            try {
                thread.join(200L);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }
        pendingDirty = false;
    }

    /** 最近一次触摸抬起注入是否成功（诊断显示用）。 */
    public static volatile Boolean lastUpOk = null;

    public static void touchUp(int displayId, int x, int y) {
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
            stopSender();
            boolean upOk = false;
            if (preferInputManager) upOk = shizuku.injectUp(displayId, x, y);
            if (!upOk) upOk = shizuku.injectMotion(displayId, 2, x, y);
            log("touchUp ok=" + upOk + " gestureOk=" + gestureOk + " moved=" + gestureMoved);
            lastUpOk = upOk;
            if (!gestureOk || !upOk) {
                // 分步手势没被受理：位移大的按滑动补发，否则按点击补发
                int dx = Math.abs(x - gestureStartX);
                int dy = Math.abs(y - gestureStartY);
                long held = System.currentTimeMillis() - gestureStartTs;
                if (gestureMoved && (dx > 12 || dy > 12)) {
                    int duration = (int) Math.max(120L, Math.min(1200L, held));
                    run("input -d " + displayId + " swipe " + gestureStartX + " " + gestureStartY + " " + x + " " + y + " " + duration);
                } else if (held > 600L) {
                    // 长按：原地 swipe 撑满按住时长
                    run("input -d " + displayId + " swipe " + x + " " + y + " " + x + " " + y + " " + Math.min(3000L, held));
                } else if (!shizuku.injectTap(displayId, x, y)) {
                    run("input -d " + displayId + " tap " + x + " " + y);
                }
            }
        }
    }

    /** ASCII 直接 input text；含中文等字符时写剪贴板再发粘贴键（shell 的 input text 不支持非 ASCII）。 */
    public static void inputText(android.content.Context context, int displayId, String text) {
        if (text == null || text.isEmpty()) return;
        boolean ascii = true;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) > 0x7F) {
                ascii = false;
                break;
            }
        }
        if (ascii) {
            String escaped = text.replace("'", "'\\''").replace(" ", "%s");
            run("input -d " + displayId + " text '" + escaped + "'");
            return;
        }
        if (context != null) {
            try {
                android.content.ClipboardManager clipboard =
                        (android.content.ClipboardManager) context.getSystemService(android.content.Context.CLIPBOARD_SERVICE);
                if (clipboard != null) {
                    clipboard.setPrimaryClip(android.content.ClipData.newPlainText("vd", text));
                }
            } catch (Throwable throwable) {
                log("写剪贴板失败：" + throwable);
            }
        }
        pressKey(displayId, 279);
    }

    public static void pressKey(int displayId, int keyCode) {
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
            if (shizuku.injectKey(displayId, keyCode)) return;
        }
        run("input -d " + displayId + " keyevent " + keyCode);
    }

    /** 保存当前布局（分辨率 + 每块屏的应用），供一键恢复。 */
    public static void savePreset() {
        List<Session> sessions = listSessions();
        StringBuilder specs = new StringBuilder();
        StringBuilder packages = new StringBuilder();
        for (Session session : sessions) {
            specs.append(session.width).append('x').append(session.height).append('/').append(session.dpi).append(',');
            packages.append(session.packageName == null ? "" : session.packageName).append(',');
        }
        PRESET_SPECS.set(specs.toString());
        PRESET_PACKAGES.set(packages.toString());
    }

    public static boolean hasPreset() {
        String specs = PRESET_SPECS.get();
        return specs != null && !specs.isEmpty();
    }

    public static String applyPreset() throws Exception {
        String specs = PRESET_SPECS.get();
        if (specs == null || specs.isEmpty()) return "还没有保存过预设";
        closeAll();
        String packages = PRESET_PACKAGES.get();
        String[] names = packages == null ? new String[0] : packages.split(",", -1);
        int index = 0;
        for (String spec : specs.split(",")) {
            String item = spec.trim();
            if (item.isEmpty()) continue;
            int displayId = createDisplay(item);
            if (index < names.length && !names[index].trim().isEmpty()) {
                // 预设恢复时没有 Activity 上下文，退回 am start
                run("am start --display " + displayId + " -n " + resolveComponent(names[index].trim()));
            }
            index++;
        }
        return null;
    }

    /**
     * 清理旧版残留：overlay_display_devices 是主屏镜像，跨重启保留。
     * 值正好是我们用过的预设时才删，避免误删用户自己的设置。
     */
    /** 清掉 shell 服务里所有遗留的虚拟屏（App 重启后会话表丢了，但 display 还在）。 */
    /**
     * 销毁副屏前先把它上面的应用停掉。
     * 否则 display 被移除时，系统会把这些任务迁回主屏——
     * 表现就是“一打开 App 就跳到设置页”，或者桌面被重建导致图标乱序。
     */
    public static void cleanTasksOnVirtualDisplays() {
        try {
            String dump = run("dumpsys window displays | grep -E \"Display: mDisplayId=|mCurrentFocus=\"");
            if (dump == null) return;
            int current = -1;
            java.util.Set<String> packages = new java.util.HashSet<>();
            for (String line : dump.split("\n")) {
                String text = line.trim();
                if (text.startsWith("Display: mDisplayId=")) {
                    try {
                        String rest = text.substring("Display: mDisplayId=".length());
                        int end = rest.indexOf(' ');
                        current = Integer.parseInt(end > 0 ? rest.substring(0, end) : rest);
                    } catch (NumberFormatException ignored) {
                        current = -1;
                    }
                } else if (current > 0 && text.startsWith("mCurrentFocus=") && text.contains("/")) {
                    int slash = text.indexOf('/');
                    int space = text.lastIndexOf(' ', slash);
                    String pkg = text.substring(space + 1, slash);
                    // M3：绝不 force-stop 自己——副屏桌面是自家应用，杀了它等于
                    // 杀死整个进程（无障碍服务、悬浮窗、全部虚拟屏会话跟着陪葬）
                    if (isSafePackage(pkg) && !top.bogey.touch_tool.MainApplication.getInstance().getPackageName().equals(pkg)) {
                        packages.add(pkg);
                    }
                }
            }
            for (String pkg : packages) {
                run("am force-stop " + pkg);
                log("销毁副屏前停止应用：" + pkg);
            }
        } catch (Throwable throwable) {
            log("清理副屏任务失败：" + throwable);
        }
    }

    public static void releaseOrphanDisplays() {
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
            // 先把副屏上的应用停掉，避免销毁时任务被迁回主屏
            cleanTasksOnVirtualDisplays();
            // 用户服务进程里创建过的虚拟屏会随进程退出被系统回收，
            // 单纯调 releaseAll 只能清当前进程记录，历史残留清不掉。
            shizuku.restartUserService();
            log("已重启用户服务以释放遗留虚拟屏");
        }
    }

    public static String diagnoseInjection() {
        ISuperUser superUser = SuperUser.getInstance();
        if (superUser instanceof top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser shizuku) {
            String result = shizuku.diagnoseInjection();
            log("注入诊断:\n" + result);
            return result;
        }
        return "当前不是 Shizuku 通道";
    }

    public static boolean cleanupStale() {
        String raw = run("settings get global " + KEY);
        if (raw == null) return false;
        String value = raw.trim();
        if (value.isEmpty() || value.contains("null") || value.contains("Invalid")) return false;
        boolean ours = false;
        for (String spec : value.split(",")) {
            String item = spec.trim();
            if (item.equals(PRESET_PORTRAIT_1080) || item.equals(PRESET_PORTRAIT_720) || item.equals(PRESET_LANDSCAPE_900)) {
                ours = true;
            } else if (!item.isEmpty()) {
                ours = false;
                break;
            }
        }
        if (!ours) return false;
        run("settings delete global " + KEY);
        return true;
    }

    // ---- 内部工具 ----

    private static final java.util.regex.Pattern SAFE_PACKAGE = java.util.regex.Pattern.compile("^[A-Za-z0-9._]+$");
    private static final java.util.regex.Pattern SAFE_COMPONENT = java.util.regex.Pattern.compile("^[A-Za-z0-9._]+/[A-Za-z0-9._$]+$");

    private static boolean isSafePackage(String packageName) {
        return packageName != null && SAFE_PACKAGE.matcher(packageName).matches();
    }

    private static boolean isSafeComponent(String component) {
        return component != null && SAFE_COMPONENT.matcher(component).matches();
    }

    private static String resolveComponent(String packageName) {
        if (!isSafePackage(packageName)) return null;
        String cached = COMPONENT_CACHE.get(packageName);
        if (cached != null) return cached;
        String output = run("cmd package resolve-activity --brief " + packageName);
        String component = lastComponent(output);
        if (component != null) COMPONENT_CACHE.put(packageName, component);
        return component;
    }

    private static String lastComponent(String output) {
        if (output == null) return null;
        String[] lines = output.trim().split("\n");
        for (int i = lines.length - 1; i >= 0; i--) {
            String line = lines[i].trim();
            if (line.contains("/")) return line;
        }
        return null;
    }
}
