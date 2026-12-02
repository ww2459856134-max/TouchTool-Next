package top.bogey.touch_tool.ui.blueprint.preview;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.concurrent.Future;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.parent.ExecuteAction;
import top.bogey.touch_tool.bean.action.start.InnerStartAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.service.MainAccessibilityService;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.ThreadUtil;

/**
 * 动作试运行（移植版：在主屏执行，不依赖虚拟副屏）。
 */
public final class ActionTrialRunner {
    static final String TAG = "动作试运行";
    static final long WATCHDOG_MS = 5000;

    ActionTrialRunner() {
    }

    public static boolean isSupport(Action action) {
        return action instanceof ExecuteAction;
    }

    public static void run(final Context context, final Task task, final Action action) {
        if (!(action instanceof ExecuteAction)) {
            Toast.makeText(context, R.string.action_preview_unsupported, Toast.LENGTH_SHORT).show();
            return;
        }
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null || !service.isEnabled()) {
            Toast.makeText(context, R.string.action_preview_need_service, Toast.LENGTH_SHORT).show();
            return;
        }
        new MaterialAlertDialogBuilder(context)
                .setTitle(R.string.action_trial_title)
                .setMessage(R.string.action_trial_message)
                .setPositiveButton(R.string.enter, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        doRun(context, task, action);
                    }
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    static void doRun(Context context, Task task, Action action) {
        Task taskCopy = task.copy();
        Action actionCopy = taskCopy.getAction(action.getId());
        if (!(actionCopy instanceof ExecuteAction)) {
            Toast.makeText(context, R.string.action_preview_failed, Toast.LENGTH_SHORT).show();
            return;
        }
        for (Pin pin : actionCopy.getPins()) {
            if (pin.isOut()) {
                pin.getLinks().clear();
            }
        }
        submitTrialExecution(context, taskCopy, actionCopy);
    }

    static void submitTrialExecution(final Context context, final Task task, final Action action) {
        final TaskRunnable taskRunnable = new TaskRunnable(task, new InnerStartAction(null));
        taskRunnable.setDebug(false);
        try {
            AppLog.d(TAG, "start action=" + action.getType() + " id=" + action.getId());
            Future<?> future = ThreadUtil.submitTask(new Runnable() {
                @Override
                public void run() {
                    try {
                        taskRunnable.pushStack(task, action);
                        action.execute(taskRunnable, null);
                    } catch (Exception e) {
                        AppLog.e(TAG, "trial run failed", e);
                        toast(context, context.getString(R.string.action_trial_failed, String.valueOf(e)));
                    } finally {
                        taskRunnable.popStack();
                        AppLog.d(TAG, "finish action=" + action.getType());
                    }
                }
            });
            testWatchdog(context, taskRunnable, future);
        } catch (Exception e) {
            AppLog.e(TAG, "trial submit failed", e);
            Toast.makeText(context, R.string.action_preview_failed, Toast.LENGTH_SHORT).show();
        }
    }

    static void testWatchdog(final Context context, final TaskRunnable taskRunnable, final Future<?> future) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                if (future.isDone()) {
                    return;
                }
                try {
                    taskRunnable.stop();
                } catch (Exception e) {
                    AppLog.e(TAG, "watchdog stop failed", e);
                }
                future.cancel(true);
                toast(context, context.getString(R.string.action_trial_timeout));
            }
        }, WATCHDOG_MS);
    }

    static void toast(Context context, final String text) {
        final Context applicationContext = context.getApplicationContext();
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(applicationContext, text, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
