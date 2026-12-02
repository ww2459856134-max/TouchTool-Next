package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/EdgeRecord;", "", "id", "", "fromActionId", "fromPinId", "toActionId", "toPinId", "isVertical", "", "sameClass", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "coords", "", "pointCount", "", "geomVersion", "worldBounds", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "dirty", "startColorKey", "endColorKey", "startWorldX", "", "startWorldY", "endWorldX", "endWorldY", "renderCacheTag", "listIndex", "gridMinCx", "gridMaxCx", "gridMinCy", "gridMaxCy", "queryStamp", "collectStamp", "isLargeEdge", "inDirtyQueue", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class EdgeRecord {
    public int collectStamp;
    public final float[] coords;
    public boolean dirty;
    public int endColorKey;
    public float endWorldX;
    public float endWorldY;
    public final String fromActionId;
    public final String fromPinId;
    public int geomVersion;
    public int gridMaxCx;
    public int gridMaxCy;
    public int gridMinCx;
    public int gridMinCy;
    public final String id;
    public boolean inDirtyQueue;
    public boolean isLargeEdge;
    public final boolean isVertical;
    public int listIndex;
    public int pointCount;
    public int queryStamp;
    public Object renderCacheTag;
    public final boolean sameClass;
    public int startColorKey;
    public float startWorldX;
    public float startWorldY;
    public final String toActionId;
    public final String toPinId;
    public final BoxF worldBounds;

    public EdgeRecord(String id, String fromActionId, String fromPinId, String toActionId, String toPinId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(fromActionId, "fromActionId");
        Intrinsics.checkNotNullParameter(fromPinId, "fromPinId");
        Intrinsics.checkNotNullParameter(toActionId, "toActionId");
        Intrinsics.checkNotNullParameter(toPinId, "toPinId");
        this.id = id;
        this.fromActionId = fromActionId;
        this.fromPinId = fromPinId;
        this.toActionId = toActionId;
        this.toPinId = toPinId;
        this.isVertical = z;
        this.sameClass = z2;
        this.coords = new float[32];
        this.worldBounds = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.dirty = true;
        this.listIndex = -1;
        this.gridMinCx = Integer.MAX_VALUE;
        this.gridMaxCx = Integer.MIN_VALUE;
        this.gridMinCy = Integer.MAX_VALUE;
        this.gridMaxCy = Integer.MIN_VALUE;
    }
}
