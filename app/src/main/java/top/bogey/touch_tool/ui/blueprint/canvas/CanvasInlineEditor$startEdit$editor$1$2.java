package top.bogey.touch_tool.ui.blueprint.canvas;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.Metadata;

/* JADX INFO: compiled from: CanvasInlineEditor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J*\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/CanvasInlineEditor$startEdit$editor$1$2", "Landroid/text/TextWatcher;", "beforeTextChanged", "", "s", "", "start", "", "count", "after", "onTextChanged", "before", "afterTextChanged", "Landroid/text/Editable;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CanvasInlineEditor$startEdit$editor$1$2 implements TextWatcher {
    final /* synthetic */ CanvasInlineEditor this$0;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    CanvasInlineEditor$startEdit$editor$1$2(CanvasInlineEditor canvasInlineEditor) {
        this.this$0 = canvasInlineEditor;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        String string;
        if (this.this$0.suppressWatcher || this.this$0.isCommitting) {
            return;
        }
        CanvasInlineEditor canvasInlineEditor = this.this$0;
        if (s == null || (string = s.toString()) == null) {
            string = "";
        }
        canvasInlineEditor.handleLiveTextChanged(string);
    }
}
