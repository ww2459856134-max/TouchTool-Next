package top.bogey.touch_tool.ui.blueprint.canvas;

import top.bogey.touch_tool.utils.callback.StringResultCallback;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CanvasInlineEditor$startEdit$editor$1$actionModeCb$1$$ExternalSyntheticLambda0 implements StringResultCallback {
    public final /* synthetic */ CanvasInlineEditor f$0;
    public final /* synthetic */ CanvasInlineEditor.InlineEditText f$1;

    public /* synthetic */ CanvasInlineEditor$startEdit$editor$1$actionModeCb$1$$ExternalSyntheticLambda0(CanvasInlineEditor canvasInlineEditor, CanvasInlineEditor.InlineEditText inlineEditText) {
        this.f$0 = canvasInlineEditor;
        this.f$1 = inlineEditText;
    }

    @Override // top.bogey.touch_tool.utils.callback.ResultCallback
    public final void onResult(String str) {
        CanvasInlineEditor$startEdit$editor$1$actionModeCb$1.onActionItemClicked$lambda$0(this.f$0, this.f$1, str);
    }
}
