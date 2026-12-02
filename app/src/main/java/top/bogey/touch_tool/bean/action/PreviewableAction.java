package top.bogey.touch_tool.bean.action;

import android.graphics.Bitmap;
import top.bogey.touch_tool.service.TaskRunnable;

/* JADX INFO: loaded from: classes4.dex */
public interface PreviewableAction {
    PreviewTarget preview(TaskRunnable taskRunnable, Bitmap bitmap);
}
