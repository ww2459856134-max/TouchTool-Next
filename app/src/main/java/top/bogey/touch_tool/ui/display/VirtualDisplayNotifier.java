package top.bogey.touch_tool.ui.display;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import java.util.List;

import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/** 副屏常驻通知：不打开 App 也能看到块数并一键收屏。 */
public final class VirtualDisplayNotifier {
    private static final String CHANNEL = "vd_sessions";
    private static final int NOTIFICATION_ID = 0x5D0C;

    private VirtualDisplayNotifier() {
    }

    public static void update(Context context, List<ShizukuVirtualDisplayManager.Session> sessions) {
        NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager == null) return;
        if (sessions == null || sessions.isEmpty()) {
            manager.cancel(NOTIFICATION_ID);
            return;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL, "虚拟副屏", NotificationManager.IMPORTANCE_LOW);
            channel.setShowBadge(false);
            manager.createNotificationChannel(channel);
        }

        StringBuilder text = new StringBuilder();
        for (ShizukuVirtualDisplayManager.Session session : sessions) {
            if (text.length() > 0) text.append("；");
            text.append('#').append(session.displayId);
            if (session.packageName != null && !session.packageName.isEmpty()) {
                text.append(' ').append(session.packageName);
            }
        }

        Intent open = new Intent(context, VirtualDisplayActivity.class);
        open.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        PendingIntent contentIntent = PendingIntent.getActivity(context, 0, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Intent close = new Intent(context, VirtualDisplayActionReceiver.class)
                .setAction(VirtualDisplayActionReceiver.ACTION_CLOSE_ALL);
        PendingIntent closeIntent = PendingIntent.getBroadcast(context, 1, close,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Notification.Builder builder = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? new Notification.Builder(context, CHANNEL)
                : new Notification.Builder(context);
        Notification notification = builder
                .setSmallIcon(android.R.drawable.ic_menu_compass)
                .setContentTitle("虚拟副屏 " + sessions.size() + " 块运行中")
                .setContentText(text.toString())
                .setContentIntent(contentIntent)
                .addAction(new Notification.Action.Builder(null, "关闭全部", closeIntent).build())
                .setOngoing(true)
                .setShowWhen(false)
                .build();
        manager.notify(NOTIFICATION_ID, notification);
    }

    public static void cancel(Context context) {
        NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager != null) manager.cancel(NOTIFICATION_ID);
    }
}
