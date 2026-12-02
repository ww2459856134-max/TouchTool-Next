package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CanvasInlineEditor$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ CanvasInlineEditor f$0;
    public final /* synthetic */ CanvasInlineEditor.InlineEditText f$1;
    public final /* synthetic */ Context f$2;

    public /* synthetic */ CanvasInlineEditor$$ExternalSyntheticLambda5(CanvasInlineEditor canvasInlineEditor, CanvasInlineEditor.InlineEditText inlineEditText, Context context) {
        this.f$0 = canvasInlineEditor;
        this.f$1 = inlineEditText;
        this.f$2 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CanvasInlineEditor.startEdit$lambda$2(this.f$0, this.f$1, this.f$2);
    }
}
