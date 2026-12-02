package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintCommandStack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/LinkEndpointPair;", "", "outActionId", "", "outPinId", "inActionId", "inPinId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOutActionId", "()Ljava/lang/String;", "getOutPinId", "getInActionId", "getInPinId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final /* data */ class LinkEndpointPair {
    final String inActionId;
    final String inPinId;
    final String outActionId;
    final String outPinId;

    public static /* synthetic */ LinkEndpointPair copy$default(LinkEndpointPair linkEndpointPair, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkEndpointPair.outActionId;
        }
        if ((i & 2) != 0) {
            str2 = linkEndpointPair.outPinId;
        }
        if ((i & 4) != 0) {
            str3 = linkEndpointPair.inActionId;
        }
        if ((i & 8) != 0) {
            str4 = linkEndpointPair.inPinId;
        }
        return linkEndpointPair.copy(str, str2, str3, str4);
    }

    

    

    

    

    public final LinkEndpointPair copy(String outActionId, String outPinId, String inActionId, String inPinId) {
        Intrinsics.checkNotNullParameter(outActionId, "outActionId");
        Intrinsics.checkNotNullParameter(outPinId, "outPinId");
        Intrinsics.checkNotNullParameter(inActionId, "inActionId");
        Intrinsics.checkNotNullParameter(inPinId, "inPinId");
        return new LinkEndpointPair(outActionId, outPinId, inActionId, inPinId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkEndpointPair)) {
            return false;
        }
        LinkEndpointPair linkEndpointPair = (LinkEndpointPair) other;
        return Intrinsics.areEqual(this.outActionId, linkEndpointPair.outActionId) && Intrinsics.areEqual(this.outPinId, linkEndpointPair.outPinId) && Intrinsics.areEqual(this.inActionId, linkEndpointPair.inActionId) && Intrinsics.areEqual(this.inPinId, linkEndpointPair.inPinId);
    }

    public int hashCode() {
        return (((((this.outActionId.hashCode() * 31) + this.outPinId.hashCode()) * 31) + this.inActionId.hashCode()) * 31) + this.inPinId.hashCode();
    }

    public String toString() {
        return "LinkEndpointPair(outActionId=" + this.outActionId + ", outPinId=" + this.outPinId + ", inActionId=" + this.inActionId + ", inPinId=" + this.inPinId + ")";
    }

    public LinkEndpointPair(String outActionId, String outPinId, String inActionId, String inPinId) {
        Intrinsics.checkNotNullParameter(outActionId, "outActionId");
        Intrinsics.checkNotNullParameter(outPinId, "outPinId");
        Intrinsics.checkNotNullParameter(inActionId, "inActionId");
        Intrinsics.checkNotNullParameter(inPinId, "inPinId");
        this.outActionId = outActionId;
        this.outPinId = outPinId;
        this.inActionId = inActionId;
        this.inPinId = inPinId;
    }

    public final String getOutActionId() {
        return this.outActionId;
    }

    public final String getOutPinId() {
        return this.outPinId;
    }

    public final String getInActionId() {
        return this.inActionId;
    }

    public final String getInPinId() {
        return this.inPinId;
    }
}
