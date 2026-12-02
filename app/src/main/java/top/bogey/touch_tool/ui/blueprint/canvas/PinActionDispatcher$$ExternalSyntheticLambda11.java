package top.bogey.touch_tool.ui.blueprint.canvas;

import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinActionDispatcher$$ExternalSyntheticLambda11 implements MaterialPickerOnPositiveButtonClickListener {
    public final /* synthetic */ Function1 f$0;

    public /* synthetic */ PinActionDispatcher$$ExternalSyntheticLambda11(Function1 function1) {
        this.f$0 = function1;
    }

    @Override // com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener
    public final void onPositiveButtonClick(Object obj) {
        this.f$0.invoke(obj);
    }
}
