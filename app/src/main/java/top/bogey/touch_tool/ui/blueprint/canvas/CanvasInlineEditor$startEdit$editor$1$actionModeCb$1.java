package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.ui.blueprint.selecter.select_edit_text.SelectEditTextDialog;

/* JADX INFO: compiled from: CanvasInlineEditor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/CanvasInlineEditor$startEdit$editor$1$actionModeCb$1", "Landroid/view/ActionMode$Callback;", "onCreateActionMode", "", "mode", "Landroid/view/ActionMode;", "menu", "Landroid/view/Menu;", "onPrepareActionMode", "onActionItemClicked", "item", "Landroid/view/MenuItem;", "onDestroyActionMode", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CanvasInlineEditor$startEdit$editor$1$actionModeCb$1 implements ActionMode.Callback {
    final /* synthetic */ Context $context;
    final /* synthetic */ CanvasInlineEditor.InlineEditText $this_apply;
    final /* synthetic */ CanvasInlineEditor this$0;

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(menu, "menu");
        return false;
    }

    CanvasInlineEditor$startEdit$editor$1$actionModeCb$1(Context context, CanvasInlineEditor.InlineEditText inlineEditText, CanvasInlineEditor canvasInlineEditor) {
        this.$context = context;
        this.$this_apply = inlineEditText;
        this.this$0 = canvasInlineEditor;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode mode, Menu menu) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(menu, "menu");
        mode.getMenuInflater().inflate(R.menu.menu_edit_text, menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R.id.insertVariable) {
            top.bogey.touch_tool.bean.task.Task task = this.this$0.sessionTask;
            if (task == null) return true;
            CanvasInlineEditor.InlineEditText edit = this.$this_apply;
            new top.bogey.touch_tool.ui.blueprint.selecter.SelectVariableDialog(this.$context, task, new top.bogey.touch_tool.utils.callback.ResultCallback<String>() {
                @Override
                public void onResult(String name) {
                    android.text.Editable text = edit.getText();
                    if (text == null) return;
                    int start = edit.getSelectionStart();
                    if (start < 0 || start > text.length()) start = text.length();
                    text.insert(start, "{" + name + "}");
                }
            }).show();
            return true;
        }
        if (item.getItemId() == R.id.insertNodeText) {
            return pickNodeInsert(new String[]{"text", "desc"});
        }
        if (item.getItemId() == R.id.insertNodeId) {
            return pickNodeInsert(new String[]{"id"});
        }
        if (item.getItemId() != R.id.fullScreen) {
            return false;
        }
        mode.finish();
        Context context = this.$context;
        CanvasInlineEditor.InlineEditText inlineEditText = this.$this_apply;
        new SelectEditTextDialog(context, inlineEditText, new CanvasInlineEditor$startEdit$editor$1$actionModeCb$1$$ExternalSyntheticLambda0(this.this$0, inlineEditText)).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActionItemClicked$lambda$0(CanvasInlineEditor canvasInlineEditor, CanvasInlineEditor.InlineEditText inlineEditText, String str) {
        if (canvasInlineEditor.editText == inlineEditText) {
            inlineEditText.setText(str);
        }
    }

    /** 控件一键导入：选节点后把指定字段（text/desc/id）插入光标处 */
    private boolean pickNodeInsert(String[] fields) {
        Context context = this.$context;
        CanvasInlineEditor.InlineEditText edit = this.$this_apply;
        new top.bogey.touch_tool.ui.blueprint.picker.NodePicker(context, result -> {
            if (result == null) return;
            String insert = null;
            for (String field : fields) {
                if ("text".equals(field) && result.text != null && !result.text.isEmpty()) insert = result.text;
                else if ("desc".equals(field) && insert == null && result.desc != null && !result.desc.isEmpty()) insert = result.desc;
                else if ("id".equals(field) && result.id != null && !result.id.isEmpty()) insert = result.id;
                if (insert != null) break;
            }
            if (insert == null) return;
            android.text.Editable text = edit.getText();
            if (text == null) return;
            int start = edit.getSelectionStart();
            if (start < 0 || start > text.length()) start = text.length();
            text.insert(start, insert);
        }, "").show();
        return true;
    }
}
