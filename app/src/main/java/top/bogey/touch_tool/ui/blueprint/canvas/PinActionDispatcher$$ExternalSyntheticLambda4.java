package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.utils.callback.BitmapResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda4 implements BitmapResultCallback {
    public final /* synthetic */ Context f$0;
    public final /* synthetic */ Action f$1;
    public final /* synthetic */ Task f$2;
    public final /* synthetic */ ShortcutManager f$3;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda4(Context context, Action action, Task task, ShortcutManager shortcutManager) {
        this.f$0 = context;
        this.f$1 = action;
        this.f$2 = task;
        this.f$3 = shortcutManager;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(Bitmap bitmap) {
        PinActionDispatcher.launchPinShortcut$lambda$49(this.f$0, this.f$1, this.f$2, this.f$3, bitmap);
    }
}
