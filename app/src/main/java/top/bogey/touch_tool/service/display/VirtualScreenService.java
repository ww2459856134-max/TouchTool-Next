package top.bogey.touch_tool.service.display;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;

import androidx.annotation.Nullable;

import java.util.List;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.ui.display.VirtualDisplayActivity;

/**
 * 副屏保活服务：前台服务把进程钉住，避免系统回收导致会话丢失。
 * 通知上显示当前副屏数量，点进去是管理页，可以直接收屏。
 */
public class VirtualScreenService extends Service {
    private static final String CHANNEL = "vd_service";
    private static final int NOTIFICATION_ID = 0x5D0D;

    private final Runnable sessionListener = this::updateNotification;

    /** 息屏挂机：熄屏时持有唤醒锁保 CPU，副屏合成与任务不中断 */
    private PowerManager.WakeLock wakeLock;
    /** 熄屏瞬间的各屏帧数基线，亮屏时对比得出"熄屏期间收到多少帧"——F1 有效性验证 */
    private final java.util.Map<Integer, Long> screenOffFrames = new java.util.LinkedHashMap<>();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    /** 常驻通知每 30 秒刷新一次，把每屏累计帧数亮出来（亮屏时肉眼可查挂机状态） */
    private final Runnable frameTicker = new Runnable() {
        @Override
        public void run() {
            updateNotification();
            mainHandler.postDelayed(this, 30000L);
        }
    };

    private final BroadcastReceiver screenReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent == null ? null : intent.getAction();
            if (Intent.ACTION_SCREEN_OFF.equals(action)) {
                screenOffBase();
            } else if (Intent.ACTION_SCREEN_ON.equals(action)) {
                screenOnVerify();
            }
        }
    };

    private void screenOffBase() {
        PowerManager pm = (PowerManager) getSystemService(POWER_SERVICE);
        if (pm != null && wakeLock == null) {
            wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "TouchTool:vdKeepAwake");
            wakeLock.setReferenceCounted(false);
        }
        if (!top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_KEEP_AWAKE.get()
                || ShizukuVirtualDisplayManager.listSessions().isEmpty()) return;
        if (wakeLock != null) wakeLock.acquire(4 * 3600_000L); // 上限 4 小时防漏电
        screenOffFrames.clear();
        screenOffFrames.putAll(ShizukuVirtualDisplayManager.frameCounts());
    }

    private void screenOnVerify() {
        if (wakeLock != null && wakeLock.isHeld()) wakeLock.release();
        if (screenOffFrames.isEmpty()) return;
        StringBuilder diff = new StringBuilder();
        boolean anyFrame = false;
        for (java.util.Map.Entry<Integer, Long> entry : ShizukuVirtualDisplayManager.frameCounts().entrySet()) {
            Long base = screenOffFrames.get(entry.getKey());
            long delta = entry.getValue() - (base == null ? 0L : base);
            if (delta > 0) anyFrame = true;
            diff.append(diff.length() == 0 ? "" : "、").append("#").append(entry.getKey()).append(" +").append(delta);
        }
        screenOffFrames.clear();
        android.widget.Toast.makeText(this,
                "熄屏期间副屏" + (anyFrame ? "持续出帧 ✓ " : "未出帧 ✗（挂机可能不可用，请反馈机型）") + diff,
                android.widget.Toast.LENGTH_LONG).show();
    }

    public static void ensureRunning(Context context) {
        try {
            Intent intent = new Intent(context, VirtualScreenService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        } catch (Throwable ignored) {
        }
    }

    public static void stop(Context context) {
        try {
            context.stopService(new Intent(context, VirtualScreenService.class));
        } catch (Throwable ignored) {
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        createChannel();
        startForeground(NOTIFICATION_ID, buildNotification(0));
        ShizukuVirtualDisplayManager.addSessionListener(sessionListener);
        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_SCREEN_OFF);
        filter.addAction(Intent.ACTION_SCREEN_ON);
        registerReceiver(screenReceiver, filter);
        mainHandler.post(frameTicker);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        updateNotification();
        return START_STICKY;
    }

    private void updateNotification() {
        List<ShizukuVirtualDisplayManager.Session> sessions = ShizukuVirtualDisplayManager.listSessions();
        if (sessions.isEmpty()) {
            stopSelf();
            return;
        }
        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (manager != null) manager.notify(NOTIFICATION_ID, buildNotification(sessions.size()));
    }

    private String frameSummary() {
        StringBuilder text = new StringBuilder();
        for (java.util.Map.Entry<Integer, Long> entry : ShizukuVirtualDisplayManager.frameCounts().entrySet()) {
            if (text.length() > 0) text.append("　");
            text.append("#").append(entry.getKey()).append(" 帧").append(entry.getValue());
        }
        return text.length() == 0 ? "" : "　" + text;
    }

    private Notification buildNotification(int count) {
        Intent open = new Intent(this, VirtualDisplayActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        PendingIntent contentIntent = PendingIntent.getActivity(this, 0, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification.Builder builder = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? new Notification.Builder(this, CHANNEL)
                : new Notification.Builder(this);
        return builder
                .setSmallIcon(android.R.drawable.ic_menu_compass)
                .setContentTitle("虚拟副屏 " + count + " 块运行中" + frameSummary())
                .setContentText("点开管理副屏，或从通知里收屏")
                .setContentIntent(contentIntent)
                .setOngoing(true)
                .setShowWhen(false)
                .build();
    }

    private void createChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL, "副屏保活", NotificationManager.IMPORTANCE_LOW);
            channel.setShowBadge(false);
            NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            if (manager != null) manager.createNotificationChannel(channel);
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onDestroy() {
        ShizukuVirtualDisplayManager.removeSessionListener(sessionListener);
        unregisterReceiver(screenReceiver);
        mainHandler.removeCallbacks(frameTicker);
        if (wakeLock != null && wakeLock.isHeld()) wakeLock.release();
        super.onDestroy();
    }
}
