package top.bogey.touch_tool.service.display;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;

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

    private Notification buildNotification(int count) {
        Intent open = new Intent(this, VirtualDisplayActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        PendingIntent contentIntent = PendingIntent.getActivity(this, 0, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification.Builder builder = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? new Notification.Builder(this, CHANNEL)
                : new Notification.Builder(this);
        return builder
                .setSmallIcon(android.R.drawable.ic_menu_compass)
                .setContentTitle("虚拟副屏 " + count + " 块运行中")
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
        super.onDestroy();
    }
}
