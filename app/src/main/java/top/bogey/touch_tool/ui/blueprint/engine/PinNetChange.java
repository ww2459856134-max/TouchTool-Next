package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintCommandStack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/PinNetChange;", "", "actionId", "", "pinId", "oldNetName", "newNetName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getPinId", "getOldNetName", "getNewNetName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final /* data */ class PinNetChange {
    final String actionId;
    final String newNetName;
    final String oldNetName;
    final String pinId;

    public static /* synthetic */ PinNetChange copy$default(PinNetChange pinNetChange, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pinNetChange.actionId;
        }
        if ((i & 2) != 0) {
            str2 = pinNetChange.pinId;
        }
        if ((i & 4) != 0) {
            str3 = pinNetChange.oldNetName;
        }
        if ((i & 8) != 0) {
            str4 = pinNetChange.newNetName;
        }
        return pinNetChange.copy(str, str2, str3, str4);
    }

    

    

    

    

    public final PinNetChange copy(String actionId, String pinId, String oldNetName, String newNetName) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(pinId, "pinId");
        Intrinsics.checkNotNullParameter(oldNetName, "oldNetName");
        Intrinsics.checkNotNullParameter(newNetName, "newNetName");
        return new PinNetChange(actionId, pinId, oldNetName, newNetName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinNetChange)) {
            return false;
        }
        PinNetChange pinNetChange = (PinNetChange) other;
        return Intrinsics.areEqual(this.actionId, pinNetChange.actionId) && Intrinsics.areEqual(this.pinId, pinNetChange.pinId) && Intrinsics.areEqual(this.oldNetName, pinNetChange.oldNetName) && Intrinsics.areEqual(this.newNetName, pinNetChange.newNetName);
    }

    public int hashCode() {
        return (((((this.actionId.hashCode() * 31) + this.pinId.hashCode()) * 31) + this.oldNetName.hashCode()) * 31) + this.newNetName.hashCode();
    }

    public String toString() {
        return "PinNetChange(actionId=" + this.actionId + ", pinId=" + this.pinId + ", oldNetName=" + this.oldNetName + ", newNetName=" + this.newNetName + ")";
    }

    public PinNetChange(String actionId, String pinId, String oldNetName, String newNetName) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(pinId, "pinId");
        Intrinsics.checkNotNullParameter(oldNetName, "oldNetName");
        Intrinsics.checkNotNullParameter(newNetName, "newNetName");
        this.actionId = actionId;
        this.pinId = pinId;
        this.oldNetName = oldNetName;
        this.newNetName = newNetName;
    }

    public final String getActionId() {
        return this.actionId;
    }

    public final String getPinId() {
        return this.pinId;
    }

    public final String getOldNetName() {
        return this.oldNetName;
    }

    public final String getNewNetName() {
        return this.newNetName;
    }
}
