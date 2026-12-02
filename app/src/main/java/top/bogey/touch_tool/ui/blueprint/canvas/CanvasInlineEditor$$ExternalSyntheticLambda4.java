package top.bogey.touch_tool.ui.blueprint.canvas;

import android.view.KeyEvent;
import android.widget.TextView;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CanvasInlineEditor$$ExternalSyntheticLambda4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ Ref.BooleanRef f$0;
    public final /* synthetic */ CanvasInlineEditor f$1;

    public /* synthetic */ CanvasInlineEditor$$ExternalSyntheticLambda4(Ref.BooleanRef booleanRef, CanvasInlineEditor canvasInlineEditor) {
        this.f$0 = booleanRef;
        this.f$1 = canvasInlineEditor;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        return CanvasInlineEditor.startEdit$lambda$1$lambda$0(this.f$0, this.f$1, textView, i, keyEvent);
    }
}
