package top.bogey.touch_tool.ui.display;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/** 通知栏「关闭全部」的接收器。 */
public class VirtualDisplayActionReceiver extends BroadcastReceiver {
    public static final String ACTION_CLOSE_ALL = "top.bogey.touch_tool.VD_CLOSE_ALL";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !ACTION_CLOSE_ALL.equals(intent.getAction())) return;
        Context app = context.getApplicationContext();
        ShizukuVirtualDisplayManager.async(app, (value, error) -> {
            if (error == null) VirtualDisplayNotifier.cancel(app);
        }, () -> {
            ShizukuVirtualDisplayManager.closeAll();
            return null;
        });
    }
}
