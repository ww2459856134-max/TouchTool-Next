package top.bogey.touch_tool.ui.blueprint;

import android.content.DialogInterface;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlueprintView$$ExternalSyntheticLambda11 implements DialogInterface.OnClickListener {
    public final /* synthetic */ BlueprintView f$0;
    public final /* synthetic */ Bitmap f$1;

    public /* synthetic */ BlueprintView$$ExternalSyntheticLambda11(BlueprintView blueprintView, Bitmap bitmap) {
        this.f$0 = blueprintView;
        this.f$1 = bitmap;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f$0.lambda$onCreateView$16(this.f$1, dialogInterface, i);
    }
}
