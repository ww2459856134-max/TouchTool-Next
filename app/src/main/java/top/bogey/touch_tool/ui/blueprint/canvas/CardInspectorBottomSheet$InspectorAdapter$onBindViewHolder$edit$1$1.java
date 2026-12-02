package top.bogey.touch_tool.ui.blueprint.canvas;

import android.text.Editable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.utils.listener.TextChangedListener;

/* JADX INFO: compiled from: CardInspectorBottomSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/CardInspectorBottomSheet$InspectorAdapter$onBindViewHolder$edit$1$1", "Ltop/bogey/touch_tool/utils/listener/TextChangedListener;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CardInspectorBottomSheet$InspectorAdapter$onBindViewHolder$edit$1$1 extends TextChangedListener {
    final /* synthetic */ Pin $primaryPin;
    final /* synthetic */ CardInspectorBottomSheet.InspectorAdapter this$0;

    CardInspectorBottomSheet$InspectorAdapter$onBindViewHolder$edit$1$1(Pin pin, CardInspectorBottomSheet.InspectorAdapter inspectorAdapter) {
        this.$primaryPin = pin;
        this.this$0 = inspectorAdapter;
    }

    @Override // top.bogey.touch_tool.utils.listener.TextChangedListener, android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        String string;
        if (s == null || (string = s.toString()) == null) {
            string = "";
        }
        if (Intrinsics.areEqual(string, this.$primaryPin.getTitle())) {
            return;
        }
        this.$primaryPin.setTitle(string);
        this.this$0.onMutated.invoke();
    }
}
