package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "", "kind", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonKind;", "localRect", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "label", "", "active", "", "confirmDelete", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonKind;Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;Ljava/lang/String;ZZ)V", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CardButtonHit {
    public boolean active;
    public boolean confirmDelete;
    public final CardButtonKind kind;
    public String label;
    public final BoxF localRect;

    public CardButtonHit(CardButtonKind kind, BoxF localRect, String label, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(localRect, "localRect");
        Intrinsics.checkNotNullParameter(label, "label");
        this.kind = kind;
        this.localRect = localRect;
        this.label = label;
        this.active = z;
        this.confirmDelete = z2;
    }

    public /* synthetic */ CardButtonHit(CardButtonKind cardButtonKind, BoxF boxF, String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cardButtonKind, (i & 2) != 0 ? new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null) : boxF, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? false : z, (i & 16) == 0 ? z2 : false);
    }
}
