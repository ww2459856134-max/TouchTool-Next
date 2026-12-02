package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.DialogInterface;
import android.widget.EditText;
import top.bogey.touch_tool.bean.action.normal.ShowTextAction;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda26 implements DialogInterface.OnClickListener {
    public final /* synthetic */ ShowTextAction f$0;
    public final /* synthetic */ EditText f$1;
    public final /* synthetic */ PinActionDispatcher f$2;
    public final /* synthetic */ CardNode f$3;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda26(ShowTextAction showTextAction, EditText editText, PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        this.f$0 = showTextAction;
        this.f$1 = editText;
        this.f$2 = pinActionDispatcher;
        this.f$3 = cardNode;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        PinActionDispatcher.dispatchMemoEdit$lambda$6(this.f$0, this.f$1, this.f$2, this.f$3, dialogInterface, i);
    }
}
