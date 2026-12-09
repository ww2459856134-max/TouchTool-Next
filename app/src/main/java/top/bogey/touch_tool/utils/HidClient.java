package top.bogey.touch_tool.utils;

import android.graphics.Point;
import android.os.SystemClock;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.List;

import top.bogey.touch_tool.MainApplication;

// AutoJS HID（ESP32）UDP 客户端，供 HID 中继、点击图片等动作共用
// 协议（抓官方 App 包实锤）：UDP 到设备 21115 端口，载荷 = 0x06 + JSON
// {"a":[x1,y1,x2,y2,...],"b":时长ms,"c":屏宽,"d":屏高}
// a 为扁平坐标数组（按下/抬起同一点即为单击），无结束符
//
// 本类额外扩展的指令（需固件支持对应指令字，旧固件收不到只会有超时提示，不影响原有点击）：
//   0x07 + JSON {"k":"BACK"|"HOME"|"MENU"|...}   按键
//   0x08 + 文本                                   键盘逐字输入（ASCII）
//   0x09 + "UP"                                   抬起/复位（清除可能残留的按下状态）
public class HidClient {

    // 单次探活缓存时长：在这段时间内不重复发包，避免每个点击动作都多等一次超时
    private static long lastOnlineAt = 0L;
    private static boolean lastOnline = false;
    private static final long ONLINE_CACHE_MS = 10000L;

    // BLE 连通性检查的短缓存：v91 的问题是缓存 10 秒太长（断线后 10 秒内点击全被静默跳过），
    // 但完全不缓存又会让一个动作里的多次调用各付一次 GATT 状态查询。
    // 1.5 秒足够覆盖单次动作内部，又不至于掩盖真实断线。
    private static final long BLE_ONLINE_CACHE_MS = 1500L;
    private static volatile long bleCheckAt = 0L;
    private static volatile boolean bleCheckOk = false;

    // BLE 熔断：连续失败 3 次后 60 秒内直接走 UDP，避免每次点击都付一次 BLE 写超时 + 一次 UDP 往返
    private static volatile int bleFailStreak = 0;
    private static volatile long bleBlockedUntil = 0L;
    private static final long BLE_RETRY_INTERVAL_MS = 60000L;

    // host → InetAddress 解析缓存（字面量 IP 时开销虽小，但热路径上没必要反复解析）
    private static volatile String cachedHost = null;
    private static volatile InetAddress cachedAddr = null;

    // ACK 等待时长：固件支持回执时在该时间内收到即算真成功
    private static final int ACK_TIMEOUT_MS = 350;

    // 回执能力自适应（性能优化 #1）：老固件没有回执机制，但每次发送都死等 350ms 超时，
    // "连点间隔 100ms" 实际变成 450ms/次。连续 3 次收不到回执即认定固件不支持，
    // 后续发送后立即返回（与超时分支同语义：不写在线缓存，避免"关机假成功"）。
    private static final int ACK_MISS_DISABLE_THRESHOLD = 3;
    private static volatile boolean ackWaitEnabled = true;
    private static final java.util.concurrent.atomic.AtomicInteger ackMissCount =
            new java.util.concurrent.atomic.AtomicInteger();

    /** 全局设备地址（设置里配置），返回 null 表示未配置 */
    public static String getConfigHost() {
        String host = top.bogey.touch_tool.bean.save.setting.SettingSaver.HID_DEVICE_IP.get();
        if (host == null || host.trim().isEmpty()) return null;
        return host.trim();
    }

    public static int getConfigPort() {
        int port = top.bogey.touch_tool.bean.save.setting.SettingSaver.HID_DEVICE_PORT.get();
        return Math.max(1, Math.min(65535, port));
    }

    /**
     * 通道是否"具备发送条件"——只看配置，不探活。
     * <p>
     * 这是各动作入口唯一该用的门禁：BLE 模式看 MAC，UDP 模式看 IP。
     * 此前动作里统一写成 {@code if (getConfigHost() == null) return false}，
     * 导致"只配对蓝牙、不填 IP"的用户在第一步就被判为未配置，
     * 永远走不到后面的 {@link #isOnlineStrict()} BLE 分支。
     */
    public static boolean isConfigured() {
        if (useBle() && BleHidClient.getConfigMac() != null) return true;
        // BLE 开着但没选设备时，只要配了 IP 仍可走 UDP
        return getConfigHost() != null;
    }

    /** 未配置时给用户看的提示文案，区分两条通道，避免"请配置 IP"误导纯蓝牙用户 */
    public static String configHint() {
        if (useBle()) return "请先在 设置 → ESP32 HID 设备 中选择蓝牙设备，或填写设备 IP";
        return "请先在 设置 → ESP32 HID 设备 中配置设备 IP";
    }

    /** 设备是否可用：BLE 模式看 MAC 是否已配置；UDP 模式看 IP。调用方在不可达时应直接走无障碍兜底 */
    public static boolean isReady() {
        return isConfigured();
    }

    /** 是否启用蓝牙直连模式（v1.2.3 固件起支持） */
    public static boolean useBle() {
        return top.bogey.touch_tool.bean.save.setting.SettingSaver.HID_USE_BLE.get();
    }

    /** 标记设备离线（发送异常时调用），让后续动作跳过 HID 直接回退 */
    public static void markOffline() {
        lastOnline = false;
        lastOnlineAt = SystemClock.elapsedRealtime();
    }

    public static void markOnline() {
        lastOnline = true;
        lastOnlineAt = SystemClock.elapsedRealtime();
    }

    /** 最近一次探活是否可达（带缓存），未配置返回 false */
    public static boolean isOnline() {
        if (useBle() && BleHidClient.getConfigMac() != null) {
            long now = SystemClock.elapsedRealtime();
            if (now - bleCheckAt < BLE_ONLINE_CACHE_MS) return bleCheckOk;
            boolean ok = BleHidClient.isConnected();
            bleCheckAt = now;
            bleCheckOk = ok;
            if (ok) markOnline(); else markOffline();
            return ok;
        }
        if (getConfigHost() == null) return false;
        long now = SystemClock.elapsedRealtime();
        if (now - lastOnlineAt < ONLINE_CACHE_MS) return lastOnline;
        // 探活：发一次抬起复位，能发出去且（若固件支持）能收到回执
        boolean ok = sendCommand(getConfigHost(), getConfigPort(), "{}", CMD_RESET, null);
        if (ok) markOnline(); else markOffline();
        return ok;
    }

    public static final byte CMD_TOUCH = 0x06;
    public static final byte CMD_KEY = 0x07;
    public static final byte CMD_TEXT = 0x08;
    public static final byte CMD_RESET = 0x09;
    public static final byte CMD_WHEEL = 0x0A;   // v1.5.0 固件起支持：鼠标滚轮

    /**
     * 发送一次 HID 手势
     *
     * @param host   设备 IP（纯蓝牙模式下可为 null，指令会走 BLE GATT）
     * @param port   端口（固件固定 21115）
     * @param path   手势路径点（至少 2 个点）
     * @param duration 手势时长 ms
     * @param hexLog 非 null 时写入发送的十六进制内容（调试用）
     * @return 是否发送成功
     */
    public static boolean sendGesture(String host, int port, List<Point> path, long duration, StringBuilder hexLog) {
        // 注意：这里不再校验 host。纯蓝牙模式下 host 为 null 是正常状态，
        // 若在此处提前 return，调用方调好入口判断也依然发不出去。
        // host 的可用性统一由 sendCommand 在 BLE 分支之后判断。
        if (path == null || path.size() < 2) return false;
        if (!isConfigured()) return false;
        long time = Math.max(0, Math.min(60000, duration));

        StringBuilder arr = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            Point p = path.get(i);
            if (p == null) return false;
            if (i > 0) arr.append(",");
            arr.append(p.x).append(",").append(p.y);
        }
        android.util.Size size = DisplayUtil.getScreenSize(MainApplication.getInstance());
        String json = "{\"a\":[" + arr + "],\"b\":" + time
                + ",\"c\":" + size.getWidth() + ",\"d\":" + size.getHeight() + "}";
        return sendCommand(host, port, json, CMD_TOUCH, hexLog);
    }

    /**
     * 发送按键指令（需固件支持 0x07 指令字）
     *
     * @param key 按键名，如 BACK / HOME / MENU / APP_SWITCH / POWER / VOLUME_UP / VOLUME_DOWN /
     *            MEDIA_PLAY_PAUSE / MEDIA_NEXT / MEDIA_PREV / ENTER / ESC
     */
    public static boolean sendKey(String host, int port, String key, StringBuilder hexLog) {
        String json = "{\"k\":\"" + key + "\"}";
        return sendCommand(host, port, json, CMD_KEY, hexLog);
    }

    /** 键盘逐字输入 ASCII 文本（需固件支持 0x08 指令字）；空文本直接返回 true */
    public static boolean sendText(String host, int port, String text, long keyIntervalMs, StringBuilder hexLog) {
        if (text == null || text.isEmpty()) return true;
        String json = "{\"t\":\"" + escapeJson(text) + "\",\"i\":" + Math.max(0, keyIntervalMs) + "}";
        return sendCommand(host, port, json, CMD_TEXT, hexLog);
    }

    /** 抬起复位：清除设备端可能残留的按下状态（丢包会导致一直按着，之后所有点击变拖拽） */
    public static boolean sendReset(String host, int port, StringBuilder hexLog) {
        return sendCommand(host, port, "{}", CMD_RESET, hexLog);
    }

    /**
     * 发送鼠标滚轮指令（需固件 v1.5.0+ 支持 0x0A 指令字）
     *
     * @param vertical   纵向格数：正=上滚，负=下滚（-127~127，1 格 ≈ 一行）
     * @param horizontal 横向格数：正=右滚，负=左滚
     * @param ticks      滚动次数（每格间隔由 intervalMs 决定）
     */
    public static boolean sendWheel(String host, int port, int vertical, int horizontal,
                                    int ticks, long intervalMs, StringBuilder hexLog) {
        return sendWheel(host, port, vertical, horizontal, ticks, intervalMs, -1, -1, -1, hexLog);
    }

    /**
     * 发送鼠标滚轮指令（完整参数版，需固件 v1.5.2+；旧固件会忽略 m/x/y 字段）
     *
     * @param mode -1=跟随设备网页设置；0=强制 HID 原生；1=强制触摸滑动(drag)
     * @param x    drag 滑动区域中心 X（像素，<0 = 屏幕中心）
     * @param y    drag 滑动区域中心 Y（像素，<0 = 屏幕中心）
     */
    public static boolean sendWheel(String host, int port, int vertical, int horizontal,
                                    int ticks, long intervalMs, int mode, int x, int y,
                                    StringBuilder hexLog) {
        return sendWheel(host, port, vertical, horizontal, ticks, intervalMs, mode, x, y, -1, hexLog);
    }

    /**
     * 发送鼠标滚轮指令（含每格滑动距离覆盖，需固件 v1.5.3+；旧固件/缺省忽略 s 字段走网页设置）
     *
     * @param stepPx 每格滑动像素（20~500）；范围外不发送 s 字段，跟随固件网页设置
     */
    public static boolean sendWheel(String host, int port, int vertical, int horizontal,
                                    int ticks, long intervalMs, int mode, int x, int y, int stepPx,
                                    StringBuilder hexLog) {
        if (vertical == 0 && horizontal == 0) return true;
        int v = Math.max(-127, Math.min(127, vertical));
        int h = Math.max(-127, Math.min(127, horizontal));
        int n = Math.max(1, Math.min(200, ticks));
        StringBuilder json = new StringBuilder("{\"d\":").append(v)
                .append(",\"h\":").append(h)
                .append(",\"n\":").append(n)
                .append(",\"i\":").append(Math.max(0, intervalMs));
        if (mode == 0 || mode == 1) json.append(",\"m\":").append(mode);
        if (x >= 0 && y >= 0) json.append(",\"x\":").append(x).append(",\"y\":").append(y);
        // v1.5.3 固件支持 s 字段覆盖每格距离；范围外（含 -1 缺省）不发送，走固件网页设置
        if (stepPx >= 20 && stepPx <= 500) json.append(",\"s\":").append(stepPx);
        json.append("}");
        return sendCommand(host, port, json.toString(), CMD_WHEEL, hexLog);
    }

    // ---------- 滚轮模式记忆（自动校准结果，按 App 本地存储） ----------
    // 单设备场景足够用；0=HID 原生可用 1=需 drag 兜底 -1=未校准

    public static int getRememberedWheelMode() {
        try {
            return MainApplication.getInstance()
                    .getSharedPreferences("hid_app", android.content.Context.MODE_PRIVATE)
                    .getInt("wheel_mode", -1);
        } catch (Exception e) {
            return -1;
        }
    }

    public static void saveRememberedWheelMode(int mode) {
        try {
            MainApplication.getInstance()
                    .getSharedPreferences("hid_app", android.content.Context.MODE_PRIVATE)
                    .edit().putInt("wheel_mode", mode).apply();
        } catch (Exception ignored) {
        }
    }

    // 统一发包：UDP 无连接，发出去只代表报文离开网卡。
    // 若固件支持回执，会回一个字节，收到才认定为真成功；收不到则按超时回落为"已发送"，
    // 但连续超时会标记设备离线，让后续动作直接走无障碍兜底而不是干等。
    private static boolean sendCommand(String host, int port, String payload, byte cmd, StringBuilder hexLog) {
        // P0-1 加固：设置了 UDP 口令时，把 "u":"<token>" 注入 JSON 载荷。
        // 固件（v1.5.17+）校验不匹配即丢包；旧固件的 ArduinoJson 会忽略未知字段，保持兼容。
        payload = injectToken(payload);
        byte[] body = payload.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        byte[] data = new byte[1 + body.length];
        data[0] = cmd;
        System.arraycopy(body, 0, data, 1, body.length);

        // 优先走蓝牙直连（不依赖 WiFi）。未连接时尝试触发连接，失败再降级 UDP。
        if (bleUsable()) {
            if (BleHidClient.sendFrame(data)) {
                noteBleResult(true);
                markOnline();
                if (hexLog != null) hexLog.append("[BLE] ").append(toHex(data));
                return true;
            }
            noteBleResult(false);
            if (hexLog != null) hexLog.append("[BLE失败] ");
        } else if (useBle() && BleHidClient.getConfigMac() != null && hexLog != null) {
            hexLog.append("[BLE冷却中，本包走UDP] ");
        }

        if (host == null || host.trim().isEmpty()) return false;

        for (int attempt = 0; attempt < 2; attempt++) {
            DatagramSocket socket = null;
            try {
                InetAddress address = resolve(host);
                socket = new DatagramSocket();
                socket.setSoTimeout(ACK_TIMEOUT_MS);
                socket.send(new DatagramPacket(data, data.length, address, port));
                if (hexLog != null) hexLog.append(toHex(data));

                // 固件确认不支持回执：发出即返回，不付 350ms 的等待（性能优化 #1）
                if (!ackWaitEnabled) {
                    return true;
                }

                // 等回执：收到任意字节都视为设备已处理
                byte[] ack = new byte[64];
                DatagramPacket ackPacket = new DatagramPacket(ack, ack.length);
                try {
                    socket.receive(ackPacket);
                    ackMissCount.set(0);
                    markOnline();
                    return true;
                } catch (java.net.SocketTimeoutException timeout) {
                    // 固件未实现回执：报文已发出，但没有"设备已处理"的证据。
                    // 这里刻意不 markOnline()——UDP 无连接，设备关机同样会走到这个分支，
                    // 一旦把超时当成功写进 10 秒缓存，就会重现"关机后 10 秒内点击全部假成功"。
                    // 连续多次无回执后关闭等待，老固件的每次点击不再白等 350ms。
                    if (ackMissCount.incrementAndGet() >= ACK_MISS_DISABLE_THRESHOLD) {
                        ackWaitEnabled = false;
                    }
                    if (hexLog != null) hexLog.append("[无回执] ");
                    return true;
                }
            } catch (Exception e) {
                if (hexLog != null) hexLog.append("发送失败: ").append(e).append("; ");
                markOffline();
            } finally {
                if (socket != null) socket.close();
            }
        }
        return false;
    }

    /**
     * 向 JSON 载荷注入通道口令字段 "u"。非 JSON 载荷或未配置口令时原样返回。
     */
    private static String injectToken(String payload) {
        String token = top.bogey.touch_tool.bean.save.setting.SettingSaver.HID_UDP_TOKEN.get();
        if (token == null || token.trim().isEmpty()) return payload;
        if (payload == null || !payload.startsWith("{") || !payload.endsWith("}")) return payload;
        String inner = payload.substring(1, payload.length() - 1);
        String sep = inner.trim().isEmpty() ? "" : ",";
        return "{" + inner + sep + "\"u\":\"" + escapeJson(token.trim()) + "\"}";
    }

    /** BLE 当前是否值得一试（已配置 + 未处于熔断冷却期） */
    private static boolean bleUsable() {
        if (!useBle()) return false;
        if (BleHidClient.getConfigMac() == null) return false;
        return SystemClock.elapsedRealtime() >= bleBlockedUntil;
    }

    /** 记录一次 BLE 发送结果，连续 3 次失败则进入 60 秒冷却，期间直接走 UDP */
    private static void noteBleResult(boolean ok) {
        if (ok) {
            bleFailStreak = 0;
            bleBlockedUntil = 0L;
            return;
        }
        int streak = bleFailStreak + 1;
        if (streak >= 3) {
            bleFailStreak = 0;
            bleBlockedUntil = SystemClock.elapsedRealtime() + BLE_RETRY_INTERVAL_MS;
            android.util.Log.w("HidClient", "BLE 连续发送失败 3 次，60 秒内改走 UDP");
        } else {
            bleFailStreak = streak;
        }
    }

    /**
     * host 解析缓存。并发下最坏情况是重复解析一次，无正确性问题，故不加锁。
     */
    private static InetAddress resolve(String host) throws java.net.UnknownHostException {
        String h = host.trim();
        InetAddress addr = cachedAddr;
        if (addr != null && h.equals(cachedHost)) return addr;
        addr = InetAddress.getByName(h);
        cachedHost = h;
        cachedAddr = addr;
        return addr;
    }

    private static String toHex(byte[] data) {
        StringBuilder hex = new StringBuilder();
        for (byte b : data) hex.append(String.format("%02X ", b));
        return hex.toString();
    }

    private static String escapeJson(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> {
                    if (c < 0x20) sb.append(String.format("\\u%04X", (int) c));
                    else sb.append(c);
                }
            }
        }
        return sb.toString();
    }

    /**
     * 两点间生成顺滑的滑动轨迹：二次贝塞尔插值（带轻微弧度，模拟人手），默认 16 个采样点
     */
    public static List<Point> smoothSwipe(Point start, Point end, int samples) {
        if (start == null || end == null) return null;
        int n = Math.max(4, Math.min(64, samples));
        // 控制点：中点垂直偏移 8% 距离（随机方向），让轨迹带一点自然弧度
        int dx = end.x - start.x, dy = end.y - start.y;
        double dist = Math.hypot(dx, dy);
        double bend = (Math.random() < 0.5 ? -1 : 1) * dist * 0.08;
        double cx = (start.x + end.x) / 2.0 - dy / (dist == 0 ? 1 : dist) * bend;
        double cy = (start.y + end.y) / 2.0 + dx / (dist == 0 ? 1 : dist) * bend;

        List<Point> path = new java.util.ArrayList<>();
        for (int i = 0; i <= n; i++) {
            double t = (double) i / n;
            double u = 1 - t;
            int x = (int) Math.round(u * u * start.x + 2 * u * t * cx + t * t * end.x);
            int y = (int) Math.round(u * u * start.y + 2 * u * t * cy + t * t * end.y);
            path.add(new Point(x, y));
        }
        return path;
    }

    /**
     * HTTP 探活（比 UDP 可靠）：GET /ping，成功返回固件版本串（如 "pong 1.1.0"），失败返回 null。
     * <p>
     * 为什么不用 UDP 判活：UDP 无连接，send() 成功后即使设备关机也返回成功，
     * 只有 ICMP 端口不可达才抛异常，而 Android 上这条错误经常被静默丢掉。
     * 走一次 TCP 三次握手才是真的"对方活着"。
     */
    public static String httpPing(String host, int port, int timeoutMs) {
        java.net.HttpURLConnection conn = null;
        try {
            conn = (java.net.HttpURLConnection)
                    new java.net.URL("http://" + host.trim() + ":" + port + "/ping").openConnection();
            conn.setConnectTimeout(timeoutMs);
            conn.setReadTimeout(timeoutMs);
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Connection", "close");
            int code = conn.getResponseCode();
            if (code != 200) return null;
            try (java.io.InputStream in = conn.getInputStream();
                 java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream()) {
                byte[] buf = new byte[256];
                int len;
                while ((len = in.read(buf)) > 0 && out.size() < 512) out.write(buf, 0, len);
                return out.toString("UTF-8").trim();
            }
        } catch (Exception e) {
            return null;
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    /**
     * 严格判活：走 HTTP /ping（新固件），失败再退回根页面（老固件）。
     * 结果缓存 {@link #ONLINE_CACHE_MS}，避免每个点击动作都多花一次网络往返。
     */
    public static boolean isOnlineStrict() {
        if (useBle() && BleHidClient.getConfigMac() != null) {
            // v91 修复过一次：不吃 10 秒在线缓存。但完全不缓存会让同一个动作内的
            // 多次调用各查一次 GATT 状态（点击控件要先取坐标再点击）。
            // 改为 1.5 秒短缓存：既覆盖单次动作，又能在真实断线后迅速暴露。
            long now = SystemClock.elapsedRealtime();
            if (now - bleCheckAt < BLE_ONLINE_CACHE_MS) return bleCheckOk;
            boolean ok = BleHidClient.ensureConnected();
            bleCheckAt = now;
            bleCheckOk = ok;
            // GATT 重新连上就解除熔断，不必干等 60 秒冷却结束
            if (ok) noteBleResult(true);
            return ok;
        }
        String host = getConfigHost();
        if (host == null) return false;
        long now = SystemClock.elapsedRealtime();
        if (now - lastOnlineAt < ONLINE_CACHE_MS) return lastOnline;
        boolean ok = httpPing(host, 80, 1200) != null || httpGet(host, 80, 1500) != null;
        if (ok) markOnline(); else markOffline();
        return ok;
    }

    /** HTTP GET 设备配置页，返回响应体前 200 字符；失败返回 null */
    public static String httpGet(String host, int port, int timeoutMs) {

        try {
            java.net.HttpURLConnection conn = (java.net.HttpURLConnection)
                    new java.net.URL("http://" + host.trim() + ":" + port + "/").openConnection();
            conn.setConnectTimeout(timeoutMs);
            conn.setReadTimeout(timeoutMs);
            conn.setRequestMethod("GET");
            int code = conn.getResponseCode();
            if (code != 200) return null;
            try (java.io.InputStream in = conn.getInputStream();
                 java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream()) {
                byte[] buf = new byte[4096];
                int len;
                while ((len = in.read(buf)) > 0 && out.size() < 8192) out.write(buf, 0, len);
                String body = out.toString("UTF-8");
                // 去掉标签取纯文本片段
                String text = body.replaceAll("<[^>]+>", " ").replaceAll("\\s+", " ").trim();
                return text.length() > 200 ? text.substring(0, 200) : text;
            }
        } catch (Exception e) {
            return null;
        }
    }

    /** 扫描局域网 /24 网段，返回响应中带 ESP32/AutoJS 特征的设备 IP 列表（耗时约 2~4 秒） */
    public static List<String> discoverDevices() {
        String localIp = getLocalIp();
        List<String> found = java.util.Collections.synchronizedList(new java.util.ArrayList<>());
        if (localIp == null) return found;
        String[] seg = localIp.split("\\.");
        if (seg.length != 4) return found;
        String prefix = seg[0] + "." + seg[1] + "." + seg[2] + ".";

        java.util.concurrent.ExecutorService pool = java.util.concurrent.Executors.newFixedThreadPool(64);
        for (int i = 1; i <= 254; i++) {
            final String ip = prefix + i;
            if (ip.equals(localIp)) continue;
            pool.execute(() -> {
                // 固件配置页多数跑在 80；AutoJS HID 固件热点模式常见 192.168.4.1 且端口为 80/8080
                for (int port : new int[]{80, 8080}) {
                    String body = httpGet(ip, port, 400);
                    if (body != null && (body.contains("ESP32") || body.contains("esp32")
                            || body.contains("AutoJS") || body.contains("AutoJs"))) {
                        found.add(ip);
                        return;
                    }
                }
            });
        }
        pool.shutdown();
        try {
            pool.awaitTermination(8, java.util.concurrent.TimeUnit.SECONDS);
        } catch (InterruptedException ignored) {
        }
        java.util.Collections.sort(found, (a, b) -> {
            String[] as = a.split("\\."), bs = b.split("\\.");
            return Integer.compare(Integer.parseInt(as[3]), Integer.parseInt(bs[3]));
        });
        return found;
    }

    /**
     * 取本机局域网 IP。
     * 原实现跳过 192.168.4.x 与 10.x，但 ESP32 固件的热点模式正是 192.168.4.x
     * （设备 192.168.4.1、手机 192.168.4.2），企业 WiFi 也常用 10.0.0.x，
     * 会导致自动发现永远扫不到。现在只排除回环与蜂窝/虚拟网卡。
     */
    public static String getLocalIp() {
        String fallback = null;
        try {
            for (java.util.Enumeration<java.net.NetworkInterface> en =
                 java.net.NetworkInterface.getNetworkInterfaces(); en.hasMoreElements(); ) {
                java.net.NetworkInterface nic = en.nextElement();
                if (!nic.isUp() || nic.isLoopback()) continue;
                String name = nic.getName() == null ? "" : nic.getName().toLowerCase();
                // 跳过蜂窝、虚拟隧道网卡
                if (name.startsWith("rmnet") || name.startsWith("ccmni") || name.startsWith("pdp")
                        || name.startsWith("tun") || name.startsWith("ppp") || name.startsWith("clat")) {
                    continue;
                }
                for (java.net.InterfaceAddress addr : nic.getInterfaceAddresses()) {
                    java.net.InetAddress ia = addr.getAddress();
                    if (!(ia instanceof java.net.Inet4Address) || ia.isLoopbackAddress()) continue;
                    String ip = ia.getHostAddress();
                    if (ip == null) continue;
                    // wlan 网卡优先返回
                    if (name.startsWith("wlan") || name.startsWith("ap") || name.startsWith("softap")) return ip;
                    if (fallback == null && !ip.startsWith("169.254.")) fallback = ip;
                }
            }
        } catch (Exception ignored) {
        }
        return fallback;
    }
}
