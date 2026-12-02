package top.bogey.touch_tool.ui.blueprint.engine;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.action.Action;

/* JADX INFO: compiled from: CardModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R \u0010%\u001a\u0012\u0012\u0004\u0012\u00020\t0&j\b\u0012\u0004\u0012\u00020\t`'8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010(\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010)\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010*\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010+\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R \u0010,\u001a\u0012\u0012\u0004\u0012\u00020-0&j\b\u0012\u0004\u0012\u00020-`'8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u0010.\u001a\u0012\u0012\u0004\u0012\u00020/0&j\b\u0012\u0004\u0012\u00020/`'8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u00100\u001a\u0012\u0012\u0004\u0012\u00020/0&j\b\u0012\u0004\u0012\u00020/`'8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u00101\u001a\u0012\u0012\u0004\u0012\u00020/0&j\b\u0012\u0004\u0012\u00020/`'8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u00102\u001a\u0012\u0012\u0004\u0012\u00020/0&j\b\u0012\u0004\u0012\u00020/`'8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R,\u00103\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020/04j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020/`58\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u00106\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00107\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00108\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00109\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010:\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010;\u001a\u00020<8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "kind", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardKind;", "<init>", "(Ltop/bogey/touch_tool/bean/action/Action;Ltop/bogey/touch_tool/ui/blueprint/engine/CardKind;)V", "actionId", "", "isMemo", "", "worldRect", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "zOrder", "", "selected", "locked", "expandType", "Ltop/bogey/touch_tool/bean/action/Action$ExpandType;", "layoutDirty", "renderVersion", "title", "description", "posText", "errorText", "headerTop", "", "headerHeight", "descTop", "descHeight", "errorTop", "errorHeight", "ellipsizedTitle", "lod1EllipsizedTitle", "ellipsizedDescription", "ellipsizedError", "memoLines", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "hasVisibleNetFlags", "errorSeverity", "iconResId", "watermarkText", "buttons", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "topPins", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "bottomPins", "leftPins", "rightPins", "pinNodeMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "gridMinCx", "gridMaxCx", "gridMinCy", "gridMaxCy", "queryStamp", "deleteConfirmUntilMs", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CardNode {
    public final Action action;
    public final String actionId;
    public final ArrayList<PinNode> bottomPins;
    public final ArrayList<CardButtonHit> buttons;
    public long deleteConfirmUntilMs;
    public float descHeight;
    public float descTop;
    public String description;
    public String ellipsizedDescription;
    public String ellipsizedError;
    public String ellipsizedTitle;
    public float errorHeight;
    public int errorSeverity;
    public String errorText;
    public float errorTop;
    public Action.ExpandType expandType;
    public int gridMaxCx;
    public int gridMaxCy;
    public int gridMinCx;
    public int gridMinCy;
    public boolean hasVisibleNetFlags;
    public float headerHeight;
    public float headerTop;
    public int iconResId;
    public final boolean isMemo;
    public final CardKind kind;
    public boolean layoutDirty;
    public final ArrayList<PinNode> leftPins;
    public boolean locked;
    public String lod1EllipsizedTitle;
    public final ArrayList<String> memoLines;
    public final HashMap<String, PinNode> pinNodeMap;
    public String posText;
    public int queryStamp;
    public int renderVersion;
    public final ArrayList<PinNode> rightPins;
    public boolean selected;
    public String title;
    public final ArrayList<PinNode> topPins;
    public String watermarkText;
    public final BoxF worldRect;
    public int zOrder;

    public CardNode(Action action, CardKind kind) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.action = action;
        this.kind = kind;
        String id = action.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        this.actionId = id;
        this.isMemo = kind == CardKind.SHOW_TEXT;
        this.worldRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.locked = action.isLocked();
        Action.ExpandType expandType = action.getExpandType();
        this.expandType = expandType == null ? Action.ExpandType.FULL : expandType;
        this.layoutDirty = true;
        this.renderVersion = 1;
        this.title = "";
        this.description = "";
        this.posText = "";
        this.errorText = "";
        this.ellipsizedTitle = "";
        this.lod1EllipsizedTitle = "";
        this.ellipsizedDescription = "";
        this.ellipsizedError = "";
        this.memoLines = new ArrayList<>(4);
        this.watermarkText = "";
        this.buttons = new ArrayList<>(8);
        this.topPins = new ArrayList<>(2);
        this.bottomPins = new ArrayList<>(4);
        this.leftPins = new ArrayList<>(8);
        this.rightPins = new ArrayList<>(6);
        this.pinNodeMap = new HashMap<>(16);
        this.gridMinCx = Integer.MAX_VALUE;
        this.gridMaxCx = Integer.MIN_VALUE;
        this.gridMinCy = Integer.MAX_VALUE;
        this.gridMaxCy = Integer.MIN_VALUE;
    }
}
