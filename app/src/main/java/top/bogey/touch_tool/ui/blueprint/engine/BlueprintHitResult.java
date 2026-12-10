package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\u0082\u0001\n\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "", "Background", "MemoResizeHandle", "CardButton", "PinSlot", "PinRemoveButton", "PinCopyButton", "PinPickerIcon", "PinWidgetArea", "CardBody", "PinNetFlag", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$Background;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$CardBody;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$CardButton;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$MemoResizeHandle;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinCopyButton;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinNetFlag;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinPickerIcon;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinRemoveButton;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinSlot;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinWidgetArea;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public interface BlueprintHitResult {

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$Background;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class Background implements BlueprintHitResult {
        public static final Background INSTANCE = new Background();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Background)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 425567563;
        }

        public String toString() {
            return "Background";
        }

        Background() {
        }
    }

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$MemoResizeHandle;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class MemoResizeHandle implements BlueprintHitResult {
        final CardNode card;

        public static /* synthetic */ MemoResizeHandle copy$default(MemoResizeHandle memoResizeHandle, CardNode cardNode, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = memoResizeHandle.card;
            }
            return memoResizeHandle.copy(cardNode);
        }

        

        public final MemoResizeHandle copy(CardNode card) {
            Intrinsics.checkNotNullParameter(card, "card");
            return new MemoResizeHandle(card);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MemoResizeHandle) && Intrinsics.areEqual(this.card, ((MemoResizeHandle) other).card);
        }

        public int hashCode() {
            return this.card.hashCode();
        }

        public String toString() {
            return "MemoResizeHandle(card=" + this.card + ")";
        }

        public MemoResizeHandle(CardNode card) {
            Intrinsics.checkNotNullParameter(card, "card");
            this.card = card;
        }

        public final CardNode getCard() {
            return this.card;
        }
    }

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$CardButton;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "button", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "getButton", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    /* 运行结果角标：点击弹出运行详情（状态/耗时/输出值/失败截图） */
    public static final class RunBadge implements BlueprintHitResult {
        final CardNode card;

        public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof RunBadge)) return false;
            return Intrinsics.areEqual(this.card, ((RunBadge) other).card);
        }

        public int hashCode() {
            return this.card.hashCode() * 31 + 77;
        }

        public String toString() {
            return "RunBadge(card=" + this.card + ")";
        }

        public RunBadge(CardNode card) {
            Intrinsics.checkNotNullParameter(card, "card");
            this.card = card;
        }

        public final CardNode getCard() {
            return this.card;
        }
    }

    public static final /* data */ class CardButton implements BlueprintHitResult {
        final CardButtonHit button;
        final CardNode card;

        public static /* synthetic */ CardButton copy$default(CardButton cardButton, CardNode cardNode, CardButtonHit cardButtonHit, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = cardButton.card;
            }
            if ((i & 2) != 0) {
                cardButtonHit = cardButton.button;
            }
            return cardButton.copy(cardNode, cardButtonHit);
        }

        

        

        public final CardButton copy(CardNode card, CardButtonHit button) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(button, "button");
            return new CardButton(card, button);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardButton)) {
                return false;
            }
            CardButton cardButton = (CardButton) other;
            return Intrinsics.areEqual(this.card, cardButton.card) && Intrinsics.areEqual(this.button, cardButton.button);
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + this.button.hashCode();
        }

        public String toString() {
            return "CardButton(card=" + this.card + ", button=" + this.button + ")";
        }

        public CardButton(CardNode card, CardButtonHit button) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(button, "button");
            this.card = card;
            this.button = button;
        }

        public final CardButtonHit getButton() {
            return this.button;
        }

        public final CardNode getCard() {
            return this.card;
        }
    }

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinSlot;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "getPinNode", "()Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class PinSlot implements BlueprintHitResult {
        final CardNode card;
        final PinNode pinNode;

        public static /* synthetic */ PinSlot copy$default(PinSlot pinSlot, CardNode cardNode, PinNode pinNode, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = pinSlot.card;
            }
            if ((i & 2) != 0) {
                pinNode = pinSlot.pinNode;
            }
            return pinSlot.copy(cardNode, pinNode);
        }

        

        

        public final PinSlot copy(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            return new PinSlot(card, pinNode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PinSlot)) {
                return false;
            }
            PinSlot pinSlot = (PinSlot) other;
            return Intrinsics.areEqual(this.card, pinSlot.card) && Intrinsics.areEqual(this.pinNode, pinSlot.pinNode);
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + this.pinNode.hashCode();
        }

        public String toString() {
            return "PinSlot(card=" + this.card + ", pinNode=" + this.pinNode + ")";
        }

        public PinSlot(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            this.card = card;
            this.pinNode = pinNode;
        }

        public final CardNode getCard() {
            return this.card;
        }

        public final PinNode getPinNode() {
            return this.pinNode;
        }
    }

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinRemoveButton;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "getPinNode", "()Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class PinRemoveButton implements BlueprintHitResult {
        final CardNode card;
        final PinNode pinNode;

        public static /* synthetic */ PinRemoveButton copy$default(PinRemoveButton pinRemoveButton, CardNode cardNode, PinNode pinNode, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = pinRemoveButton.card;
            }
            if ((i & 2) != 0) {
                pinNode = pinRemoveButton.pinNode;
            }
            return pinRemoveButton.copy(cardNode, pinNode);
        }

        

        

        public final PinRemoveButton copy(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            return new PinRemoveButton(card, pinNode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PinRemoveButton)) {
                return false;
            }
            PinRemoveButton pinRemoveButton = (PinRemoveButton) other;
            return Intrinsics.areEqual(this.card, pinRemoveButton.card) && Intrinsics.areEqual(this.pinNode, pinRemoveButton.pinNode);
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + this.pinNode.hashCode();
        }

        public String toString() {
            return "PinRemoveButton(card=" + this.card + ", pinNode=" + this.pinNode + ")";
        }

        public PinRemoveButton(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            this.card = card;
            this.pinNode = pinNode;
        }

        public final CardNode getCard() {
            return this.card;
        }

        public final PinNode getPinNode() {
            return this.pinNode;
        }
    }

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinCopyButton;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "getPinNode", "()Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class PinInsertButton implements BlueprintHitResult {
        final CardNode card;
        final PinNode pinNode;

        public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof PinInsertButton)) return false;
            PinInsertButton o = (PinInsertButton) other;
            return Intrinsics.areEqual(this.card, o.card) && Intrinsics.areEqual(this.pinNode, o.pinNode);
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + this.pinNode.hashCode();
        }

        public String toString() {
            return "PinInsertButton(card=" + this.card + ", pinNode=" + this.pinNode + ")";
        }

        public PinInsertButton(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            this.card = card;
            this.pinNode = pinNode;
        }

        public final CardNode getCard() {
            return this.card;
        }

        public final PinNode getPinNode() {
            return this.pinNode;
        }
    }

    public static final /* data */ class PinCopyButton implements BlueprintHitResult {
        final CardNode card;
        final PinNode pinNode;

        public static /* synthetic */ PinCopyButton copy$default(PinCopyButton pinCopyButton, CardNode cardNode, PinNode pinNode, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = pinCopyButton.card;
            }
            if ((i & 2) != 0) {
                pinNode = pinCopyButton.pinNode;
            }
            return pinCopyButton.copy(cardNode, pinNode);
        }

        

        

        public final PinCopyButton copy(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            return new PinCopyButton(card, pinNode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PinCopyButton)) {
                return false;
            }
            PinCopyButton pinCopyButton = (PinCopyButton) other;
            return Intrinsics.areEqual(this.card, pinCopyButton.card) && Intrinsics.areEqual(this.pinNode, pinCopyButton.pinNode);
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + this.pinNode.hashCode();
        }

        public String toString() {
            return "PinCopyButton(card=" + this.card + ", pinNode=" + this.pinNode + ")";
        }

        public PinCopyButton(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            this.card = card;
            this.pinNode = pinNode;
        }

        public final CardNode getCard() {
            return this.card;
        }

        public final PinNode getPinNode() {
            return this.pinNode;
        }
    }

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinPickerIcon;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "getPinNode", "()Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class PinPickerIcon implements BlueprintHitResult {
        final CardNode card;
        final PinNode pinNode;

        public static /* synthetic */ PinPickerIcon copy$default(PinPickerIcon pinPickerIcon, CardNode cardNode, PinNode pinNode, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = pinPickerIcon.card;
            }
            if ((i & 2) != 0) {
                pinNode = pinPickerIcon.pinNode;
            }
            return pinPickerIcon.copy(cardNode, pinNode);
        }

        

        

        public final PinPickerIcon copy(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            return new PinPickerIcon(card, pinNode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PinPickerIcon)) {
                return false;
            }
            PinPickerIcon pinPickerIcon = (PinPickerIcon) other;
            return Intrinsics.areEqual(this.card, pinPickerIcon.card) && Intrinsics.areEqual(this.pinNode, pinPickerIcon.pinNode);
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + this.pinNode.hashCode();
        }

        public String toString() {
            return "PinPickerIcon(card=" + this.card + ", pinNode=" + this.pinNode + ")";
        }

        public PinPickerIcon(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            this.card = card;
            this.pinNode = pinNode;
        }

        public final CardNode getCard() {
            return this.card;
        }

        public final PinNode getPinNode() {
            return this.pinNode;
        }
    }

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinWidgetArea;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "getPinNode", "()Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class PinWidgetArea implements BlueprintHitResult {
        final CardNode card;
        final PinNode pinNode;

        public static /* synthetic */ PinWidgetArea copy$default(PinWidgetArea pinWidgetArea, CardNode cardNode, PinNode pinNode, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = pinWidgetArea.card;
            }
            if ((i & 2) != 0) {
                pinNode = pinWidgetArea.pinNode;
            }
            return pinWidgetArea.copy(cardNode, pinNode);
        }

        

        

        public final PinWidgetArea copy(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            return new PinWidgetArea(card, pinNode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PinWidgetArea)) {
                return false;
            }
            PinWidgetArea pinWidgetArea = (PinWidgetArea) other;
            return Intrinsics.areEqual(this.card, pinWidgetArea.card) && Intrinsics.areEqual(this.pinNode, pinWidgetArea.pinNode);
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + this.pinNode.hashCode();
        }

        public String toString() {
            return "PinWidgetArea(card=" + this.card + ", pinNode=" + this.pinNode + ")";
        }

        public PinWidgetArea(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            this.card = card;
            this.pinNode = pinNode;
        }

        public final CardNode getCard() {
            return this.card;
        }

        public final PinNode getPinNode() {
            return this.pinNode;
        }
    }

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$CardBody;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class CardBody implements BlueprintHitResult {
        final CardNode card;

        public static /* synthetic */ CardBody copy$default(CardBody cardBody, CardNode cardNode, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = cardBody.card;
            }
            return cardBody.copy(cardNode);
        }

        

        public final CardBody copy(CardNode card) {
            Intrinsics.checkNotNullParameter(card, "card");
            return new CardBody(card);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CardBody) && Intrinsics.areEqual(this.card, ((CardBody) other).card);
        }

        public int hashCode() {
            return this.card.hashCode();
        }

        public String toString() {
            return "CardBody(card=" + this.card + ")";
        }

        public CardBody(CardNode card) {
            Intrinsics.checkNotNullParameter(card, "card");
            this.card = card;
        }

        public final CardNode getCard() {
            return this.card;
        }
    }

    /* JADX INFO: compiled from: CardModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult$PinNetFlag;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "getPinNode", "()Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class PinNetFlag implements BlueprintHitResult {
        final CardNode card;
        final PinNode pinNode;

        public static /* synthetic */ PinNetFlag copy$default(PinNetFlag pinNetFlag, CardNode cardNode, PinNode pinNode, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = pinNetFlag.card;
            }
            if ((i & 2) != 0) {
                pinNode = pinNetFlag.pinNode;
            }
            return pinNetFlag.copy(cardNode, pinNode);
        }

        

        

        public final PinNetFlag copy(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            return new PinNetFlag(card, pinNode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PinNetFlag)) {
                return false;
            }
            PinNetFlag pinNetFlag = (PinNetFlag) other;
            return Intrinsics.areEqual(this.card, pinNetFlag.card) && Intrinsics.areEqual(this.pinNode, pinNetFlag.pinNode);
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + this.pinNode.hashCode();
        }

        public String toString() {
            return "PinNetFlag(card=" + this.card + ", pinNode=" + this.pinNode + ")";
        }

        public PinNetFlag(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            this.card = card;
            this.pinNode = pinNode;
        }

        public final CardNode getCard() {
            return this.card;
        }

        public final PinNode getPinNode() {
            return this.pinNode;
        }
    }
}
