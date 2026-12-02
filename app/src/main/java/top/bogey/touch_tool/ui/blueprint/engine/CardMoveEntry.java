package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintCommandStack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/CardMoveEntry;", "", "actionId", "", "oldX", "", "oldY", "newX", "newY", "<init>", "(Ljava/lang/String;IIII)V", "getActionId", "()Ljava/lang/String;", "getOldX", "()I", "getOldY", "getNewX", "getNewY", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final /* data */ class CardMoveEntry {
    final String actionId;
    final int newX;
    final int newY;
    final int oldX;
    final int oldY;

    public static /* synthetic */ CardMoveEntry copy$default(CardMoveEntry cardMoveEntry, String str, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = cardMoveEntry.actionId;
        }
        if ((i5 & 2) != 0) {
            i = cardMoveEntry.oldX;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = cardMoveEntry.oldY;
        }
        int i7 = i2;
        if ((i5 & 8) != 0) {
            i3 = cardMoveEntry.newX;
        }
        int i8 = i3;
        if ((i5 & 16) != 0) {
            i4 = cardMoveEntry.newY;
        }
        return cardMoveEntry.copy(str, i6, i7, i8, i4);
    }

    

    

    

    

    

    public final CardMoveEntry copy(String actionId, int oldX, int oldY, int newX, int newY) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        return new CardMoveEntry(actionId, oldX, oldY, newX, newY);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardMoveEntry)) {
            return false;
        }
        CardMoveEntry cardMoveEntry = (CardMoveEntry) other;
        return Intrinsics.areEqual(this.actionId, cardMoveEntry.actionId) && this.oldX == cardMoveEntry.oldX && this.oldY == cardMoveEntry.oldY && this.newX == cardMoveEntry.newX && this.newY == cardMoveEntry.newY;
    }

    public int hashCode() {
        return (((((((this.actionId.hashCode() * 31) + Integer.hashCode(this.oldX)) * 31) + Integer.hashCode(this.oldY)) * 31) + Integer.hashCode(this.newX)) * 31) + Integer.hashCode(this.newY);
    }

    public String toString() {
        return "CardMoveEntry(actionId=" + this.actionId + ", oldX=" + this.oldX + ", oldY=" + this.oldY + ", newX=" + this.newX + ", newY=" + this.newY + ")";
    }

    public CardMoveEntry(String actionId, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        this.actionId = actionId;
        this.oldX = i;
        this.oldY = i2;
        this.newX = i3;
        this.newY = i4;
    }

    public final String getActionId() {
        return this.actionId;
    }

    public final int getOldX() {
        return this.oldX;
    }

    public final int getOldY() {
        return this.oldY;
    }

    public final int getNewX() {
        return this.newX;
    }

    public final int getNewY() {
        return this.newY;
    }
}
