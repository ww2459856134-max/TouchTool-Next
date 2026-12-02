package top.bogey.touch_tool.ui.blueprint.preview;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.core.internal.view.SupportMenu;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;

import java.util.Iterator;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.PreviewTarget;
import top.bogey.touch_tool.bean.action.PreviewableAction;
import top.bogey.touch_tool.bean.action.start.InnerStartAction;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.service.MainAccessibilityService;
import top.bogey.touch_tool.service.TaskRunnable;
import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.DisplayUtil;
import top.bogey.touch_tool.utils.ThreadUtil;

/**
 * 动作预览（移植版：使用主屏截图，不依赖虚拟副屏）。
 */
public final class ActionPreviewer {
    static final String TAG = "动作预览";

    ActionPreviewer() {
    }

    public static boolean isSupport(Action action) {
        return action instanceof PreviewableAction;
    }

    public static void preview(final Context context, final Task task, final Action action) {
        if (!(action instanceof PreviewableAction)) {
            Toast.makeText(context, R.string.action_preview_unsupported, Toast.LENGTH_SHORT).show();
            return;
        }
        final MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null || !service.isEnabled()) {
            Toast.makeText(context, R.string.action_preview_need_service, Toast.LENGTH_SHORT).show();
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        try {
            ThreadUtil.submitTask(new Runnable() {
                @Override
                public void run() {
                    doPreview(applicationContext, service, task, action, context);
                }
            });
        } catch (Exception e) {
            AppLog.e(TAG, "submit preview failed", e);
            Toast.makeText(context, R.string.action_preview_failed, Toast.LENGTH_SHORT).show();
        }
    }

    static void doPreview(Context context, MainAccessibilityService service, Task task, Action action, Context uiContext) {
        try {
            Bitmap screenshot = service.getScreenShotByCapture();
            if (screenshot == null) {
                toast(context, context.getString(R.string.action_preview_no_screenshot));
                return;
            }
            Task taskCopy = task.copy();
            Action actionCopy = taskCopy.getAction(action.getId());
            if (actionCopy == null) {
                toast(context, context.getString(R.string.action_preview_failed));
                return;
            }
            TaskRunnable taskRunnable = new TaskRunnable(taskCopy, new InnerStartAction(null));
            taskRunnable.setDebug(false);
            taskRunnable.pushStack(taskCopy, actionCopy);
            try {
                final PreviewTarget target = ((PreviewableAction) actionCopy).preview(taskRunnable, screenshot);
                final Bitmap annotated = annotate(context, screenshot, target);
                AppLog.d(TAG, "action=" + action.getType() + " hits=" + target.getAreas().size()
                        + " screenshot=" + screenshot.getWidth() + "x" + screenshot.getHeight());
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        showDialog(uiContext, action, target, annotated, false);
                    }
                });
            } finally {
                taskRunnable.popStack();
            }
        } catch (Exception e) {
            AppLog.e(TAG, "preview failed", e);
            toast(context, context.getString(R.string.action_preview_failed));
        }
    }

    static Bitmap annotate(Context context, Bitmap bitmap, PreviewTarget previewTarget) {
        Rect rect;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int pad = (int) DisplayUtil.dp2px(context, 24.0f);
        int half = (int) DisplayUtil.dp2px(context, 120.0f);
        if (!previewTarget.getAreas().isEmpty()) {
            rect = new Rect(previewTarget.getAreas().get(0));
            Iterator<Rect> it = previewTarget.getAreas().iterator();
            while (it.hasNext()) {
                rect.union(it.next());
            }
            rect.inset(-pad, -pad);
        } else if (previewTarget.getClickPoint() != null) {
            Point clickPoint = previewTarget.getClickPoint();
            rect = new Rect(clickPoint.x - half, clickPoint.y - half, clickPoint.x + half, clickPoint.y + half);
        } else {
            rect = null;
        }
        if (rect == null) {
            rect = new Rect(0, 0, width, height);
        }
        rect.left = Math.max(0, rect.left);
        rect.top = Math.max(0, rect.top);
        rect.right = Math.min(width, rect.right);
        rect.bottom = Math.min(height, rect.bottom);
        if (rect.isEmpty()) {
            return null;
        }
        Bitmap cropped = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(cropped);
        canvas.drawBitmap(bitmap, -rect.left, -rect.top, null);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(DisplayUtil.dp2px(context, 2.0f));
        for (Rect area : previewTarget.getAreas()) {
            canvas.drawRect(area.left - rect.left, area.top - rect.top, area.right - rect.left, area.bottom - rect.top, paint);
        }
        Point clickPoint = previewTarget.getClickPoint();
        if (clickPoint != null) {
            Paint cross = new Paint(Paint.ANTI_ALIAS_FLAG);
            cross.setColor(-256);
            cross.setStyle(Paint.Style.STROKE);
            cross.setStrokeWidth(DisplayUtil.dp2px(context, 2.0f));
            float cx = clickPoint.x - rect.left;
            float cy = clickPoint.y - rect.top;
            float r = DisplayUtil.dp2px(context, 12.0f);
            canvas.drawCircle(cx, cy, r, cross);
            float arm = r * 1.6f;
            canvas.drawLine(cx - arm, cy, cx + arm, cy, cross);
            canvas.drawLine(cx, cy - arm, cx, cy + arm, cross);
        }
        float scale = Math.min(1.0f, Math.min(((int) DisplayUtil.dp2px(context, 320.0f)) / cropped.getWidth(),
                ((int) DisplayUtil.dp2px(context, 360.0f)) / cropped.getHeight()));
        if (scale >= 1.0f) {
            return cropped;
        }
        Bitmap scaled = Bitmap.createScaledBitmap(cropped,
                Math.max(1, (int) (cropped.getWidth() * scale)),
                Math.max(1, (int) (cropped.getHeight() * scale)), true);
        if (scaled != cropped) {
            cropped.recycle();
        }
        return scaled;
    }

    static void showDialog(Context context, Action action, PreviewTarget previewTarget, final Bitmap bitmap, boolean virtual) {
        try {
            View view = LayoutInflater.from(context).inflate(R.layout.dialog_action_preview, (ViewGroup) null, false);
            ShapeableImageView imageView = view.findViewById(R.id.previewImage);
            MaterialTextView detailView = view.findViewById(R.id.previewDetail);
            if (bitmap == null) {
                imageView.setVisibility(View.GONE);
            } else {
                imageView.setImageBitmap(bitmap);
            }
            StringBuilder sb = new StringBuilder();
            if (previewTarget.getMessage() != null && !previewTarget.getMessage().isEmpty()) {
                sb.append(previewTarget.getMessage());
            }
            Point clickPoint = previewTarget.getClickPoint();
            if (clickPoint != null) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(context.getString(R.string.action_preview_click_point, clickPoint.x, clickPoint.y));
            }
            if (sb.length() == 0) {
                sb.append(context.getString(R.string.action_preview_empty));
            }
            if (!virtual) {
                sb.append('\n').append(context.getString(R.string.action_preview_main_screen_warning));
            }
            detailView.setText(sb);
            MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(context)
                    .setTitle(context.getString(R.string.action_preview_title, action.getTitle()))
                    .setView(view)
                    .setPositiveButton(R.string.enter, (DialogInterface.OnClickListener) null);
            if (bitmap != null) {
                builder.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public void onDismiss(DialogInterface dialog) {
                        bitmap.recycle();
                    }
                });
            }
            builder.show();
        } catch (Exception e) {
            AppLog.e(TAG, "show preview dialog failed", e);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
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
