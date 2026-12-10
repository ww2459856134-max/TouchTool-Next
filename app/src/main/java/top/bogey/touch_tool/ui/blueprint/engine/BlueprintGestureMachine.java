package top.bogey.touch_tool.ui.blueprint.engine;

import android.graphics.Point;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.normal.ShowTextAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.task.Task;

/* JADX INFO: compiled from: BlueprintGestureMachine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u0088\u00012\u00020\u0001:\n\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010^\u001a\u00020_2\b\u0010\\\u001a\u0004\u0018\u00010]J\u001e\u0010`\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00072\u0006\u0010b\u001a\u00020\u00072\u0006\u0010c\u001a\u00020dJ\u0016\u0010e\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00072\u0006\u0010b\u001a\u00020\u0007J\u0016\u0010f\u001a\u00020_2\u0006\u0010g\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u0007J\u001e\u0010i\u001a\u00020_2\u0006\u0010a\u001a\u00020\u00072\u0006\u0010b\u001a\u00020\u00072\u0006\u0010c\u001a\u00020dJ\u0006\u0010j\u001a\u00020_J\u0006\u0010k\u001a\u00020_J\u001e\u0010l\u001a\u00020_2\u0006\u0010m\u001a\u00020\u00072\u0006\u0010n\u001a\u00020\u00072\u0006\u0010o\u001a\u00020\u0014J\b\u0010p\u001a\u00020_H\u0002J\u0018\u0010q\u001a\u00020_2\u0006\u0010a\u001a\u00020\u00072\u0006\u0010b\u001a\u00020\u0007H\u0002J\u0018\u0010r\u001a\u00020_2\u0006\u0010s\u001a\u00020\u00072\u0006\u0010t\u001a\u00020\u0007H\u0002J\b\u0010u\u001a\u00020_H\u0002J\u0018\u0010v\u001a\u00020_2\u0006\u0010s\u001a\u00020\u00072\u0006\u0010t\u001a\u00020\u0007H\u0002J\u0010\u0010w\u001a\u00020_2\u0006\u0010x\u001a\u000209H\u0002J\u0018\u0010y\u001a\u00020_2\u0006\u0010s\u001a\u00020\u00072\u0006\u0010t\u001a\u00020\u0007H\u0002J(\u0010z\u001a\u00020_2\u0006\u0010a\u001a\u00020\u00072\u0006\u0010b\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00072\u0006\u0010t\u001a\u00020\u0007H\u0002J\u0012\u0010{\u001a\u0004\u0018\u00010Y2\u0006\u0010|\u001a\u00020}H\u0002J\u000e\u0010~\u001a\u00020\u00142\u0006\u0010\u007f\u001a\u00020YJ\u0014\u0010\u0080\u0001\u001a\u00020_2\t\u0010\u0081\u0001\u001a\u0004\u0018\u000105H\u0002J\u001c\u0010\u0082\u0001\u001a\u00020_2\u0006\u0010c\u001a\u00020d2\t\u0010\u0083\u0001\u001a\u0004\u0018\u000105H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001a\u0010!\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010$\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\u001a\u0010'\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR\u001a\u0010*\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR\u001a\u0010-\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dR\u001a\u00100\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001dR\u000e\u00103\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010>\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010?\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010@\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010A\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001e\u0010B\u001a\u0012\u0012\u0004\u0012\u00020D0Cj\b\u0012\u0004\u0012\u00020D`EX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u00020L8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010O\u001a\u0012\u0012\u0004\u0012\u0002050Cj\b\u0012\u0004\u0012\u000205`EX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010P\u001a\u0012\u0012\u0004\u0012\u00020\u00100Qj\b\u0012\u0004\u0012\u00020\u0010`RX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010S\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010T\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R,\u0010U\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100Vj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010`W8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010YX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020[X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\\\u001a\u0004\u0018\u00010]X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0089\u0001"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine;", "", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "camera", "Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;", "touchSlopPx", "", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;F)V", "value", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$State;", "state", "getState", "()Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$State;", "activeResizingMemoId", "", "getActiveResizingMemoId", "()Ljava/lang/String;", "editable", "", "getEditable", "()Z", "setEditable", "(Z)V", "viewWidth", "getViewWidth", "()F", "setViewWidth", "(F)V", "viewHeight", "getViewHeight", "setViewHeight", "startScreenX", "getStartScreenX", "setStartScreenX", "startScreenY", "getStartScreenY", "setStartScreenY", "lastScreenX", "getLastScreenX", "setLastScreenX", "lastScreenY", "getLastScreenY", "setLastScreenY", "currentWorldX", "getCurrentWorldX", "setCurrentWorldX", "currentWorldY", "getCurrentWorldY", "setCurrentWorldY", "movedPastSlop", "pressedCard", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "pressedButton", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "pressedPin", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "pendingTapKind", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$PendingTapKind;", "lastTappedPin", "pendingDeleteConfirmCard", "dragOriginWorldX", "dragOriginWorldY", "dragVisualDeltaWorldX", "dragVisualDeltaWorldY", "moveStartSnapshots", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardMoveEntry;", "Lkotlin/collections/ArrayList;", "resizeMemoStartGridW", "", "resizeMemoStartGridH", "resizeMemoStartWorldX", "resizeMemoStartWorldY", "marqueeWorldRect", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "marqueeStartWorldX", "marqueeStartWorldY", "marqueeCandidates", "marqueeHitSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "activeDragPin", "hoverTargetPin", "detachedLinks", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "detachedLinkSourcePin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "longPressRunnable", "Ljava/lang/Runnable;", "callbacks", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$Callbacks;", "setCallbacks", "", "onDown", "sx", "sy", "nowMs", "", "onMove", "onEdgeScrollTick", "panDxScreen", "panDyScreen", "onUp", "onCancel", "onScaleBegin", "onScaleEnd", "reanchorX", "reanchorY", "pointerStillDown", "handleLongPress", "beginDragCards", "updateDragCards", "wx", "wy", "finishDragCards", "updateMarqueeSelection", "handlePinTap", "pinNode", "updatePinHoverTarget", "handlePinDrop", "findFirstCompatiblePinOnAction", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "isPinCompatible", "targetPin", "resetDeleteConfirm", "card", "clearExpiredDeleteConfirm", "exceptCard", "State", "Callbacks", "PendingTapKind", "CachePinPickup", "Companion", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintGestureMachine {
    public static final long DELETE_CONFIRM_MS = 1500;
    public static final long LONG_TOUCH_MS = 300;
    public PinNode activeDragPin;
    Callbacks callbacks;
    final Camera2D camera;
    float currentWorldX;
    float currentWorldY;
    Pin detachedLinkSourcePin;
    public final HashMap<String, String> detachedLinks;
    public float dragOriginWorldX;
    public float dragOriginWorldY;
    public float dragVisualDeltaWorldX;
    public float dragVisualDeltaWorldY;
    boolean editable;
    public PinNode hoverTargetPin;
    float lastScreenX;
    float lastScreenY;
    PinNode lastTappedPin;
    final Runnable longPressRunnable;
    final ArrayList<CardNode> marqueeCandidates;
    final HashSet<String> marqueeHitSet;
    float marqueeStartWorldX;
    float marqueeStartWorldY;
    public final BoxF marqueeWorldRect;
    final ArrayList<CardMoveEntry> moveStartSnapshots;
    boolean movedPastSlop;
    CardNode pendingDeleteConfirmCard;
    PendingTapKind pendingTapKind;
    CardButtonHit pressedButton;
    // 按在运行结果角标上的卡片（onUp 未移动时弹运行详情）
    CardNode pressedRunBadgeCard;
    CardNode pressedCard;
    PinNode pressedPin;
    int resizeMemoStartGridH;
    int resizeMemoStartGridW;
    float resizeMemoStartWorldX;
    float resizeMemoStartWorldY;
    final BlueprintScene scene;
    float startScreenX;
    float startScreenY;
    State state;
    final float touchSlopPx;
    float viewHeight;
    float viewWidth;

    /* JADX INFO: compiled from: BlueprintGestureMachine.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\rH&J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"H&J<\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\r2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J<\u0010)\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\r2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J\u001a\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J\u0018\u0010,\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J\u0018\u0010-\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J\u0018\u0010.\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u00100\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00061À\u0006\u0001"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$Callbacks;", "", "onScheduleLongPress", "", "delayMs", "", "runnable", "Ljava/lang/Runnable;", "onCancelLongPress", "onSchedulePinTapTimeout", "onCancelPinTapTimeout", "onPerformHaptic", "isLongPress", "", "onCheckEdgeScroll", "screenX", "", "screenY", "active", "onCardButtonClick", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "button", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "onPinPickerClick", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "onPinWidgetClick", "onPinRemoveClick", "onPinCopyClick", "onPinNetFlagClick", "onPinNetAssignRequest", "onFocusLinkedCard", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "onShowActionSelector", "touchedPin", "isDragLink", "selectedLinks", "", "", "onDropPinToCacheBox", "hitCachePinAt", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$CachePinPickup;", "isPointInCacheBoxArea", "hitMinimapAt", "dragMinimapTo", "onCardVisualDirty", "onInvalidate", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public interface Callbacks {
        void dragMinimapTo(float screenX, float screenY);

        CachePinPickup hitCachePinAt(float screenX, float screenY);

        boolean hitMinimapAt(float screenX, float screenY);

        boolean isPointInCacheBoxArea(float screenX, float screenY);

        void onCancelLongPress();

        void onCancelPinTapTimeout();

        void onCardButtonClick(CardNode card, CardButtonHit button);

        // 点击运行结果角标：弹出该动作最近一次运行的详情（状态/耗时/输出值/失败截图）
        default void onRunBadgeClick(CardNode card) {
        }

        default void onCardVisualDirty(CardNode card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        void onCheckEdgeScroll(float screenX, float screenY, boolean active);

        boolean onDropPinToCacheBox(PinNode touchedPin, boolean isDragLink, Map<String, String> selectedLinks, float screenX, float screenY);

        void onFocusLinkedCard(Pin pin);

        void onInvalidate();

        void onPerformHaptic(boolean isLongPress);

        void onPinCopyClick(CardNode card, PinNode pinNode);

        void onPinInsertClick(CardNode card, PinNode pinNode);

        void onPinNetAssignRequest(CardNode card, PinNode pinNode);

        void onPinNetFlagClick(CardNode card, PinNode pinNode);

        void onPinPickerClick(CardNode card, PinNode pinNode);

        void onPinRemoveClick(CardNode card, PinNode pinNode);

        void onPinWidgetClick(CardNode card, PinNode pinNode);

        void onScheduleLongPress(long delayMs, Runnable runnable);

        void onSchedulePinTapTimeout(long delayMs, Runnable runnable);

        void onShowActionSelector(PinNode touchedPin, boolean isDragLink, Map<String, String> selectedLinks, float screenX, float screenY);
    }

    /* JADX INFO: compiled from: BlueprintGestureMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$PendingTapKind;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "CARD_BUTTON", "PIN_REMOVE", "PIN_COPY", "PIN_PICKER", "PIN_WIDGET", "PIN_NET_FLAG", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    enum PendingTapKind {
        NONE,
        CARD_BUTTON,
        PIN_REMOVE,
        PIN_COPY,
        PIN_PICKER,
        PIN_WIDGET,
        PIN_NET_FLAG,
        PIN_INSERT;

        static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PendingTapKind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BlueprintGestureMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$State;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "PAN", "PINCH_SCALE", "PRESS_CARD", "DRAG_CARD", "PRESS_PIN", "DRAG_PIN", "DRAG_LINK", "MARQUEE_SELECT", "RESIZE_MEMO", "PRESS_BUTTON", "MINIMAP_DRAG", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public enum State {
        NONE,
        PAN,
        PINCH_SCALE,
        PRESS_CARD,
        DRAG_CARD,
        PRESS_PIN,
        DRAG_PIN,
        DRAG_LINK,
        MARQUEE_SELECT,
        RESIZE_MEMO,
        PRESS_BUTTON,
        MINIMAP_DRAG;

        static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BlueprintGestureMachine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 0)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.PRESS_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.PRESS_PIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.PRESS_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.PAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[State.MARQUEE_SELECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[State.DRAG_CARD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[State.RESIZE_MEMO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[State.DRAG_PIN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[State.DRAG_LINK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PendingTapKind.values().length];
            try {
                iArr2[PendingTapKind.CARD_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PendingTapKind.PIN_REMOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[PendingTapKind.PIN_COPY.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[PendingTapKind.PIN_PICKER.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[PendingTapKind.PIN_WIDGET.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[PendingTapKind.PIN_NET_FLAG.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[PendingTapKind.NONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[PendingTapKind.PIN_INSERT.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public BlueprintGestureMachine(BlueprintScene scene, Camera2D camera, float f) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.scene = scene;
        this.camera = camera;
        this.touchSlopPx = f;
        this.state = State.NONE;
        this.editable = true;
        this.pendingTapKind = PendingTapKind.NONE;
        this.moveStartSnapshots = new ArrayList<>(8);
        this.resizeMemoStartGridW = 10;
        this.resizeMemoStartGridH = 10;
        this.marqueeWorldRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.marqueeCandidates = new ArrayList<>(32);
        this.marqueeHitSet = new HashSet<>(32);
        this.detachedLinks = new HashMap<>();
        this.longPressRunnable = new BlueprintGestureMachine$$ExternalSyntheticLambda1(this);
    }

    /* JADX INFO: compiled from: BlueprintGestureMachine.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$CachePinPickup;", "", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "isDragPin", "", "selectedLinks", "", "", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;ZLjava/util/Map;)V", "getPinNode", "()Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "()Z", "getSelectedLinks", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class CachePinPickup {
        final boolean isDragPin;
        final PinNode pinNode;
        final Map<String, String> selectedLinks;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CachePinPickup copy$default(CachePinPickup cachePinPickup, PinNode pinNode, boolean z, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                pinNode = cachePinPickup.pinNode;
            }
            if ((i & 2) != 0) {
                z = cachePinPickup.isDragPin;
            }
            if ((i & 4) != 0) {
                map = cachePinPickup.selectedLinks;
            }
            return cachePinPickup.copy(pinNode, z, map);
        }

        

        

        public final Map<String, String> component3() {
            return this.selectedLinks;
        }

        public final CachePinPickup copy(PinNode pinNode, boolean isDragPin, Map<String, String> selectedLinks) {
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            Intrinsics.checkNotNullParameter(selectedLinks, "selectedLinks");
            return new CachePinPickup(pinNode, isDragPin, selectedLinks);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachePinPickup)) {
                return false;
            }
            CachePinPickup cachePinPickup = (CachePinPickup) other;
            return Intrinsics.areEqual(this.pinNode, cachePinPickup.pinNode) && this.isDragPin == cachePinPickup.isDragPin && Intrinsics.areEqual(this.selectedLinks, cachePinPickup.selectedLinks);
        }

        public int hashCode() {
            return (((this.pinNode.hashCode() * 31) + Boolean.hashCode(this.isDragPin)) * 31) + this.selectedLinks.hashCode();
        }

        public String toString() {
            return "CachePinPickup(pinNode=" + this.pinNode + ", isDragPin=" + this.isDragPin + ", selectedLinks=" + this.selectedLinks + ")";
        }

        public CachePinPickup(PinNode pinNode, boolean z, Map<String, String> selectedLinks) {
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            Intrinsics.checkNotNullParameter(selectedLinks, "selectedLinks");
            this.pinNode = pinNode;
            this.isDragPin = z;
            this.selectedLinks = selectedLinks;
        }

        public final PinNode getPinNode() {
            return this.pinNode;
        }

        public final boolean isDragPin() {
            return this.isDragPin;
        }

        public final Map<String, String> getSelectedLinks() {
            return this.selectedLinks;
        }
    }

    public final State getState() {
        return this.state;
    }

    public final String getActiveResizingMemoId() {
        CardNode cardNode;
        if (this.state != State.RESIZE_MEMO || (cardNode = this.pressedCard) == null) {
            return null;
        }
        return cardNode.actionId;
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final void setEditable(boolean z) {
        this.editable = z;
    }

    public final float getViewWidth() {
        return this.viewWidth;
    }

    public final void setViewWidth(float f) {
        this.viewWidth = f;
    }

    public final float getViewHeight() {
        return this.viewHeight;
    }

    public final void setViewHeight(float f) {
        this.viewHeight = f;
    }

    public final float getStartScreenX() {
        return this.startScreenX;
    }

    public final void setStartScreenX(float f) {
        this.startScreenX = f;
    }

    public final float getStartScreenY() {
        return this.startScreenY;
    }

    public final void setStartScreenY(float f) {
        this.startScreenY = f;
    }

    public final float getLastScreenX() {
        return this.lastScreenX;
    }

    public final void setLastScreenX(float f) {
        this.lastScreenX = f;
    }

    public final float getLastScreenY() {
        return this.lastScreenY;
    }

    public final void setLastScreenY(float f) {
        this.lastScreenY = f;
    }

    public final float getCurrentWorldX() {
        return this.currentWorldX;
    }

    public final void setCurrentWorldX(float f) {
        this.currentWorldX = f;
    }

    public final float getCurrentWorldY() {
        return this.currentWorldY;
    }

    public final void setCurrentWorldY(float f) {
        this.currentWorldY = f;
    }

    public final void setCallbacks(Callbacks callbacks) {
        this.callbacks = callbacks;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0253  */
    public final boolean onDown(float sx, float sy, long nowMs) {
        Callbacks callbacks;
        this.startScreenX = sx;
        this.startScreenY = sy;
        this.lastScreenX = sx;
        this.lastScreenY = sy;
        this.movedPastSlop = false;
        this.pressedCard = null;
        this.pressedButton = null;
        this.pressedPin = null;
        this.pendingTapKind = PendingTapKind.NONE;
        this.activeDragPin = null;
        this.hoverTargetPin = null;
        this.detachedLinks.clear();
        this.detachedLinkSourcePin = null;
        this.dragVisualDeltaWorldX = 0.0f;
        this.dragVisualDeltaWorldY = 0.0f;
        Callbacks callbacks2 = this.callbacks;
        if (callbacks2 != null) {
            callbacks2.onCancelLongPress();
        }
        Callbacks callbacks3 = this.callbacks;
        if (callbacks3 != null && callbacks3.hitMinimapAt(sx, sy)) {
            this.state = State.MINIMAP_DRAG;
            Callbacks callbacks4 = this.callbacks;
            if (callbacks4 != null) {
                callbacks4.dragMinimapTo(sx, sy);
            }
            Callbacks callbacks5 = this.callbacks;
            if (callbacks5 != null) {
                callbacks5.onInvalidate();
            }
            return true;
        }
        if (this.editable) {
            Callbacks callbacks6 = this.callbacks;
            CachePinPickup cachePinPickupHitCachePinAt = callbacks6 != null ? callbacks6.hitCachePinAt(sx, sy) : null;
            if (cachePinPickupHitCachePinAt != null) {
                this.activeDragPin = cachePinPickupHitCachePinAt.getPinNode();
                if (cachePinPickupHitCachePinAt.isDragPin()) {
                    this.state = State.DRAG_PIN;
                } else {
                    this.state = State.DRAG_LINK;
                    this.detachedLinks.putAll(cachePinPickupHitCachePinAt.getSelectedLinks());
                    this.detachedLinkSourcePin = cachePinPickupHitCachePinAt.getPinNode().pin;
                }
                this.currentWorldX = this.camera.screenToWorldX(sx);
                this.currentWorldY = this.camera.screenToWorldY(sy);
                Callbacks callbacks7 = this.callbacks;
                if (callbacks7 != null) {
                    callbacks7.onInvalidate();
                }
                return true;
            }
        }
        float fScreenToWorldX = this.camera.screenToWorldX(sx);
        float fScreenToWorldY = this.camera.screenToWorldY(sy);
        this.currentWorldX = fScreenToWorldX;
        this.currentWorldY = fScreenToWorldY;
        BlueprintHitResult blueprintHitResultHitTest = this.scene.hitTest(fScreenToWorldX, fScreenToWorldY, this.editable, false);
        if (blueprintHitResultHitTest instanceof BlueprintHitResult.Background) {
            this.state = State.PAN;
            if (this.editable && (callbacks = this.callbacks) != null) {
                callbacks.onScheduleLongPress(300L, this.longPressRunnable);
            }
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.MemoResizeHandle) {
            BlueprintHitResult.MemoResizeHandle memoResizeHandle = (BlueprintHitResult.MemoResizeHandle) blueprintHitResultHitTest;
            Action action = memoResizeHandle.getCard().action;
            ShowTextAction showTextAction = action instanceof ShowTextAction ? (ShowTextAction) action : null;
            if (memoResizeHandle.getCard().action.isLocked() || showTextAction == null) {
                this.state = State.PAN;
            } else {
                this.state = State.RESIZE_MEMO;
                this.pressedCard = memoResizeHandle.getCard();
                this.resizeMemoStartWorldX = fScreenToWorldX;
                this.resizeMemoStartWorldY = fScreenToWorldY;
                this.resizeMemoStartGridW = Math.max(10, showTextAction.getSize().x);
                this.resizeMemoStartGridH = Math.max(10, showTextAction.getSize().y);
            }
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.RunBadge) {
            // 点在运行结果角标上：只弹详情，不走选中/拖动
            this.state = State.PRESS_BUTTON;
            this.pendingTapKind = PendingTapKind.NONE;
            this.pressedRunBadgeCard = ((BlueprintHitResult.RunBadge) blueprintHitResultHitTest).getCard();
            this.scene.bringToFront(this.pressedRunBadgeCard);
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.CardButton) {
            this.state = State.PRESS_BUTTON;
            this.pendingTapKind = PendingTapKind.CARD_BUTTON;
            BlueprintHitResult.CardButton cardButton = (BlueprintHitResult.CardButton) blueprintHitResultHitTest;
            this.pressedCard = cardButton.getCard();
            this.pressedButton = cardButton.getButton();
            this.scene.bringToFront(cardButton.getCard());
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.PinRemoveButton) {
            this.state = State.PRESS_BUTTON;
            this.pendingTapKind = PendingTapKind.PIN_REMOVE;
            BlueprintHitResult.PinRemoveButton pinRemoveButton = (BlueprintHitResult.PinRemoveButton) blueprintHitResultHitTest;
            this.pressedCard = pinRemoveButton.getCard();
            this.pressedPin = pinRemoveButton.getPinNode();
            this.scene.bringToFront(pinRemoveButton.getCard());
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.PinCopyButton) {
            this.state = State.PRESS_BUTTON;
            this.pendingTapKind = PendingTapKind.PIN_COPY;
            BlueprintHitResult.PinCopyButton pinCopyButton = (BlueprintHitResult.PinCopyButton) blueprintHitResultHitTest;
            this.pressedCard = pinCopyButton.getCard();
            this.pressedPin = pinCopyButton.getPinNode();
            this.scene.bringToFront(pinCopyButton.getCard());
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.PinInsertButton) {
            this.state = State.PRESS_BUTTON;
            this.pendingTapKind = PendingTapKind.PIN_INSERT;
            BlueprintHitResult.PinInsertButton pinInsertButton = (BlueprintHitResult.PinInsertButton) blueprintHitResultHitTest;
            this.pressedCard = pinInsertButton.getCard();
            this.pressedPin = pinInsertButton.getPinNode();
            this.scene.bringToFront(pinInsertButton.getCard());
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.PinPickerIcon) {
            this.state = State.PRESS_BUTTON;
            this.pendingTapKind = PendingTapKind.PIN_PICKER;
            BlueprintHitResult.PinPickerIcon pinPickerIcon = (BlueprintHitResult.PinPickerIcon) blueprintHitResultHitTest;
            this.pressedCard = pinPickerIcon.getCard();
            this.pressedPin = pinPickerIcon.getPinNode();
            this.scene.bringToFront(pinPickerIcon.getCard());
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.PinWidgetArea) {
            this.state = State.PRESS_BUTTON;
            this.pendingTapKind = PendingTapKind.PIN_WIDGET;
            BlueprintHitResult.PinWidgetArea pinWidgetArea = (BlueprintHitResult.PinWidgetArea) blueprintHitResultHitTest;
            this.pressedCard = pinWidgetArea.getCard();
            this.pressedPin = pinWidgetArea.getPinNode();
            this.scene.bringToFront(pinWidgetArea.getCard());
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.PinNetFlag) {
            this.state = State.PRESS_BUTTON;
            this.pendingTapKind = PendingTapKind.PIN_NET_FLAG;
            BlueprintHitResult.PinNetFlag pinNetFlag = (BlueprintHitResult.PinNetFlag) blueprintHitResultHitTest;
            this.pressedCard = pinNetFlag.getCard();
            this.pressedPin = pinNetFlag.getPinNode();
            this.scene.bringToFront(pinNetFlag.getCard());
        } else if (blueprintHitResultHitTest instanceof BlueprintHitResult.PinSlot) {
            this.state = State.PRESS_PIN;
            BlueprintHitResult.PinSlot pinSlot = (BlueprintHitResult.PinSlot) blueprintHitResultHitTest;
            this.pressedCard = pinSlot.getCard();
            this.pressedPin = pinSlot.getPinNode();
            this.activeDragPin = pinSlot.getPinNode();
            this.scene.bringToFront(pinSlot.getCard());
            Callbacks callbacks8 = this.callbacks;
            if (callbacks8 != null) {
                callbacks8.onScheduleLongPress(300L, this.longPressRunnable);
            }
        } else {
            if (!(blueprintHitResultHitTest instanceof BlueprintHitResult.CardBody)) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.editable) {
                BlueprintHitResult.CardBody cardBody = (BlueprintHitResult.CardBody) blueprintHitResultHitTest;
                if (cardBody.getCard().action.isLocked()) {
                    this.state = State.PAN;
                } else {
                    this.state = State.PRESS_CARD;
                    this.pressedCard = cardBody.getCard();
                    this.scene.bringToFront(cardBody.getCard());
                }
            } else {
                this.state = State.PAN;
            }
        }
        clearExpiredDeleteConfirm(nowMs, this.pressedCard);
        Callbacks callbacks9 = this.callbacks;
        if (callbacks9 != null) {
            callbacks9.onInvalidate();
        }
        return true;
    }

    public final boolean onMove(float sx, float sy) {
        if (this.state == State.PINCH_SCALE || this.state == State.NONE) {
            return false;
        }
        if (this.state == State.MINIMAP_DRAG) {
            Callbacks callbacks = this.callbacks;
            if (callbacks != null) {
                callbacks.dragMinimapTo(sx, sy);
            }
            Callbacks callbacks2 = this.callbacks;
            if (callbacks2 != null) {
                callbacks2.onInvalidate();
            }
            return true;
        }
        float f = sx - this.startScreenX;
        float f2 = sy - this.startScreenY;
        if (!this.movedPastSlop && (Math.abs(f) > this.touchSlopPx || Math.abs(f2) > this.touchSlopPx)) {
            this.movedPastSlop = true;
            Callbacks callbacks3 = this.callbacks;
            if (callbacks3 != null) {
                callbacks3.onCancelLongPress();
            }
            int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
            if (i == 1) {
                CardNode cardNode = this.pressedCard;
                if (cardNode != null && !cardNode.action.isLocked()) {
                    this.state = State.DRAG_CARD;
                    if (!this.scene.selectedIds.contains(cardNode.actionId)) {
                        this.scene.selectSingle(cardNode.actionId);
                    }
                    beginDragCards(sx, sy);
                } else {
                    this.state = State.PAN;
                }
            } else if (i == 2) {
                this.state = State.DRAG_PIN;
                this.activeDragPin = this.pressedPin;
                this.scene.clearSelection();
            } else if (i == 3) {
                this.pendingTapKind = PendingTapKind.NONE;
                this.pressedButton = null;
                this.pressedPin = null;
                this.state = State.PAN;
            }
        }
        boolean z = this.state == State.DRAG_CARD || this.state == State.DRAG_PIN || this.state == State.DRAG_LINK || this.state == State.MARQUEE_SELECT;
        Callbacks callbacks4 = this.callbacks;
        if (callbacks4 != null) {
            callbacks4.onCheckEdgeScroll(sx, sy, z);
        }
        this.currentWorldX = this.camera.screenToWorldX(sx);
        this.currentWorldY = this.camera.screenToWorldY(sy);
        switch (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()]) {
            case 4:
                this.camera.panBy(sx - this.lastScreenX, sy - this.lastScreenY);
                this.lastScreenX = sx;
                this.lastScreenY = sy;
                break;
            case 5:
                updateMarqueeSelection(this.currentWorldX, this.currentWorldY);
                break;
            case 6:
                updateDragCards(this.currentWorldX, this.currentWorldY);
                break;
            case 7:
                CardNode cardNode2 = this.pressedCard;
                if (cardNode2 == null) {
                    return true;
                }
                int iRoundToInt = MathKt.roundToInt((this.currentWorldX - this.resizeMemoStartWorldX) / this.scene.gridSize);
                int iRoundToInt2 = MathKt.roundToInt((this.currentWorldY - this.resizeMemoStartWorldY) / this.scene.gridSize);
                int iMax = Math.max(10, this.resizeMemoStartGridW + iRoundToInt);
                int iMax2 = Math.max(10, this.resizeMemoStartGridH + iRoundToInt2);
                Action action = cardNode2.action;
                ShowTextAction showTextAction = action instanceof ShowTextAction ? (ShowTextAction) action : null;
                if (showTextAction != null && (showTextAction.getSize().x != iMax || showTextAction.getSize().y != iMax2)) {
                    this.scene.applyMemoSize(cardNode2.actionId, iMax, iMax2);
                }
                break;
            case 8:
            case 9:
                this.lastScreenX = sx;
                this.lastScreenY = sy;
                updatePinHoverTarget(this.currentWorldX, this.currentWorldY);
                break;
            default:
                this.lastScreenX = sx;
                this.lastScreenY = sy;
                break;
        }
        Callbacks callbacks5 = this.callbacks;
        if (callbacks5 != null) {
            callbacks5.onInvalidate();
        }
        return true;
    }

    public final void onEdgeScrollTick(float panDxScreen, float panDyScreen) {
        if (panDxScreen == 0.0f && panDyScreen == 0.0f) {
            return;
        }
        this.camera.panBy(panDxScreen, panDyScreen);
        this.currentWorldX = this.camera.screenToWorldX(this.lastScreenX);
        this.currentWorldY = this.camera.screenToWorldY(this.lastScreenY);
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i == 5) {
            updateMarqueeSelection(this.currentWorldX, this.currentWorldY);
        } else if (i == 6) {
            updateDragCards(this.currentWorldX, this.currentWorldY);
        } else if (i == 8 || i == 9) {
            updatePinHoverTarget(this.currentWorldX, this.currentWorldY);
        }
        Callbacks callbacks = this.callbacks;
        if (callbacks != null) {
            callbacks.onInvalidate();
        }
    }

    public final void onUp(float sx, float sy, long nowMs) {
        Callbacks callbacks;
        Callbacks callbacks2;
        Callbacks callbacks3;
        Callbacks callbacks4;
        Callbacks callbacks5;
        Callbacks callbacks6 = this.callbacks;
        if (callbacks6 != null) {
            callbacks6.onCancelLongPress();
        }
        Callbacks callbacks7 = this.callbacks;
        if (callbacks7 != null) {
            callbacks7.onCheckEdgeScroll(sx, sy, false);
        }
        this.currentWorldX = this.camera.screenToWorldX(sx);
        this.currentWorldY = this.camera.screenToWorldY(sy);
        switch (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()]) {
            case 1:
                CardNode cardNode = this.pressedCard;
                if (cardNode != null && !this.movedPastSlop && !this.scene.removeSelected(cardNode.actionId)) {
                    if (this.scene.selectedIds.size() == 1) {
                        this.scene.clearSelection();
                    }
                    this.scene.addSelected(cardNode.actionId);
                }
                break;
            case 2:
                PinNode pinNode = this.pressedPin;
                if (pinNode != null) {
                    handlePinTap(pinNode);
                }
                break;
            case 3:
                CardNode cardNode2 = this.pressedCard;
                if (cardNode2 != null && !this.movedPastSlop) {
                    switch (WhenMappings.$EnumSwitchMapping$1[this.pendingTapKind.ordinal()]) {
                        case 1:
                            CardButtonHit cardButtonHit = this.pressedButton;
                            if (cardButtonHit != null) {
                                if (cardButtonHit.kind != CardButtonKind.REMOVE) {
                                    Callbacks callbacks8 = this.callbacks;
                                    if (callbacks8 != null) {
                                        callbacks8.onCardButtonClick(cardNode2, cardButtonHit);
                                    }
                                } else if (cardNode2.deleteConfirmUntilMs > nowMs) {
                                    cardNode2.deleteConfirmUntilMs = 0L;
                                    cardButtonHit.confirmDelete = false;
                                    if (this.pendingDeleteConfirmCard == cardNode2) {
                                        this.pendingDeleteConfirmCard = null;
                                    }
                                    this.scene.removeActions(CollectionsKt.listOf(cardNode2.actionId), true);
                                } else {
                                    CardNode cardNode3 = this.pendingDeleteConfirmCard;
                                    if (cardNode3 != cardNode2) {
                                        resetDeleteConfirm(cardNode3);
                                        this.pendingDeleteConfirmCard = cardNode2;
                                    }
                                    cardNode2.deleteConfirmUntilMs = nowMs + DELETE_CONFIRM_MS;
                                    cardButtonHit.confirmDelete = true;
                                    cardNode2.renderVersion++;
                                    Callbacks callbacks9 = this.callbacks;
                                    if (callbacks9 != null) {
                                        callbacks9.onCardVisualDirty(cardNode2);
                                    }
                                }
                            }
                            break;
                        case 2:
                            PinNode pinNode2 = this.pressedPin;
                            if (pinNode2 != null && (callbacks = this.callbacks) != null) {
                                callbacks.onPinRemoveClick(cardNode2, pinNode2);
                            }
                            break;
                        case 3:
                            PinNode pinNode3 = this.pressedPin;
                            if (pinNode3 != null && (callbacks2 = this.callbacks) != null) {
                                callbacks2.onPinCopyClick(cardNode2, pinNode3);
                            }
                            break;
                        case 8:
                            PinNode pinNodeIns = this.pressedPin;
                            if (pinNodeIns != null && this.callbacks != null) {
                                this.callbacks.onPinInsertClick(cardNode2, pinNodeIns);
                            }
                            break;
                        case 4:
                            PinNode pinNode4 = this.pressedPin;
                            if (pinNode4 != null && (callbacks3 = this.callbacks) != null) {
                                callbacks3.onPinPickerClick(cardNode2, pinNode4);
                            }
                            break;
                        case 5:
                            PinNode pinNode5 = this.pressedPin;
                            if (pinNode5 != null && (callbacks4 = this.callbacks) != null) {
                                callbacks4.onPinWidgetClick(cardNode2, pinNode5);
                            }
                            break;
                        case 6:
                            PinNode pinNode6 = this.pressedPin;
                            if (pinNode6 != null && (callbacks5 = this.callbacks) != null) {
                                callbacks5.onPinNetFlagClick(cardNode2, pinNode6);
                            }
                            break;
                        case 7:
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                // 角标点击：未移动时弹运行详情（pendingTapKind=NONE，角标卡单独记录）
                if (this.pressedRunBadgeCard != null && !this.movedPastSlop) {
                    Callbacks badgeCallbacks = this.callbacks;
                    if (badgeCallbacks != null) {
                        badgeCallbacks.onRunBadgeClick(this.pressedRunBadgeCard);
                    }
                }
                break;
            case 4:
                if (!this.movedPastSlop) {
                    this.scene.clearSelection();
                    this.scene.activeNetName = "";
                }
                break;
            case 6:
                finishDragCards();
                break;
            case 7:
                CardNode cardNode4 = this.pressedCard;
                Action action = cardNode4 != null ? cardNode4.action : null;
                ShowTextAction showTextAction = action instanceof ShowTextAction ? (ShowTextAction) action : null;
                if (cardNode4 != null && showTextAction != null && (showTextAction.getSize().x != this.resizeMemoStartGridW || showTextAction.getSize().y != this.resizeMemoStartGridH)) {
                    this.scene.getCommandStack().push(new ResizeMemoCommand(cardNode4.actionId, this.resizeMemoStartGridW, this.resizeMemoStartGridH, showTextAction.getSize().x, showTextAction.getSize().y));
                }
                break;
            case 8:
            case 9:
                handlePinDrop(sx, sy, this.currentWorldX, this.currentWorldY);
                break;
        }
        this.state = State.NONE;
        this.pendingTapKind = PendingTapKind.NONE;
        this.pressedCard = null;
        this.pressedButton = null;
        this.pressedRunBadgeCard = null;
        this.pressedPin = null;
        this.activeDragPin = null;
        this.hoverTargetPin = null;
        this.detachedLinks.clear();
        this.detachedLinkSourcePin = null;
        this.dragVisualDeltaWorldX = 0.0f;
        this.dragVisualDeltaWorldY = 0.0f;
        Callbacks callbacks10 = this.callbacks;
        if (callbacks10 != null) {
            callbacks10.onInvalidate();
        }
    }

    public final void onCancel() {
        Callbacks callbacks = this.callbacks;
        if (callbacks != null) {
            callbacks.onCancelLongPress();
        }
        Callbacks callbacks2 = this.callbacks;
        if (callbacks2 != null) {
            callbacks2.onCheckEdgeScroll(0.0f, 0.0f, false);
        }
        if (this.state == State.DRAG_CARD) {
            finishDragCards();
        } else if (this.state == State.DRAG_LINK && this.detachedLinkSourcePin != null && !this.detachedLinks.isEmpty()) {
            BlueprintScene blueprintScene = this.scene;
            Pin pin = this.detachedLinkSourcePin;
            Intrinsics.checkNotNull(pin);
            blueprintScene.restoreDetachedLinksSilent(pin, this.detachedLinks);
        }
        this.state = State.NONE;
        this.pendingTapKind = PendingTapKind.NONE;
        this.pressedCard = null;
        this.pressedButton = null;
        this.pressedRunBadgeCard = null;
        this.pressedPin = null;
        this.activeDragPin = null;
        this.hoverTargetPin = null;
        this.detachedLinks.clear();
        this.detachedLinkSourcePin = null;
        this.dragVisualDeltaWorldX = 0.0f;
        this.dragVisualDeltaWorldY = 0.0f;
        Callbacks callbacks3 = this.callbacks;
        if (callbacks3 != null) {
            callbacks3.onInvalidate();
        }
    }

    public final void onScaleBegin() {
        Callbacks callbacks = this.callbacks;
        if (callbacks != null) {
            callbacks.onCancelLongPress();
        }
        Callbacks callbacks2 = this.callbacks;
        if (callbacks2 != null) {
            callbacks2.onCheckEdgeScroll(0.0f, 0.0f, false);
        }
        if (this.state == State.DRAG_CARD) {
            finishDragCards();
        }
        this.pendingTapKind = PendingTapKind.NONE;
        this.pressedCard = null;
        this.pressedButton = null;
        this.pressedPin = null;
        this.state = State.PINCH_SCALE;
    }

    public final void onScaleEnd(float reanchorX, float reanchorY, boolean pointerStillDown) {
        this.lastScreenX = reanchorX;
        this.lastScreenY = reanchorY;
        this.startScreenX = reanchorX;
        this.startScreenY = reanchorY;
        this.state = pointerStillDown ? State.PAN : State.NONE;
        this.movedPastSlop = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLongPress() {
        Callbacks callbacks;
        String str;
        String str2;
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i != 2) {
            if (i == 4 && this.editable) {
                this.state = State.MARQUEE_SELECT;
                this.marqueeStartWorldX = this.camera.screenToWorldX(this.startScreenX);
                float fScreenToWorldY = this.camera.screenToWorldY(this.startScreenY);
                this.marqueeStartWorldY = fScreenToWorldY;
                BoxF boxF = this.marqueeWorldRect;
                float f = this.marqueeStartWorldX;
                boxF.set(f, fScreenToWorldY, f, fScreenToWorldY);
                this.scene.clearSelection();
                Callbacks callbacks2 = this.callbacks;
                if (callbacks2 != null) {
                    callbacks2.onPerformHaptic(true);
                }
                Callbacks callbacks3 = this.callbacks;
                if (callbacks3 != null) {
                    callbacks3.onInvalidate();
                    return;
                }
                return;
            }
            return;
        }
        PinNode pinNode = this.pressedPin;
        if (pinNode == null) {
            return;
        }
        Pin pin = pinNode.pin;
        if (pin.hasDirectLinks()) {
            this.state = State.DRAG_LINK;
            this.activeDragPin = pinNode;
            this.detachedLinks.clear();
            this.detachedLinks.putAll(pin.getLinks());
            this.detachedLinkSourcePin = pin;
            Task currentTask = this.scene.getCurrentTask();
            if (currentTask != null) {
                pin.clearLinks(currentTask);
            }
            BlueprintScene blueprintScene = this.scene;
            CardNode cardNode = this.pressedCard;
            String str3 = "";
            if (cardNode == null || (str = cardNode.actionId) == null) {
                str = "";
            }
            blueprintScene.refreshCard(str, true);
            EdgeGraphCache edgeCache = this.scene.getEdgeCache();
            BlueprintScene blueprintScene2 = this.scene;
            CardNode cardNode2 = this.pressedCard;
            if (cardNode2 != null && (str2 = cardNode2.actionId) != null) {
                str3 = str2;
            }
            edgeCache.syncCardTopology(blueprintScene2, str3);
            Callbacks callbacks4 = this.callbacks;
            if (callbacks4 != null) {
                callbacks4.onPerformHaptic(false);
            }
            Callbacks callbacks5 = this.callbacks;
            if (callbacks5 != null) {
                callbacks5.onInvalidate();
                return;
            }
            return;
        }
        if (pin.linkAble()) {
            CardNode cardNode3 = this.pressedCard;
            if (cardNode3 == null) {
                cardNode3 = this.scene.nodeMap.get(pin.getOwnerId());
            }
            this.state = State.NONE;
            Callbacks callbacks6 = this.callbacks;
            if (callbacks6 != null) {
                callbacks6.onPerformHaptic(false);
            }
            if (cardNode3 == null || (callbacks = this.callbacks) == null) {
                return;
            }
            callbacks.onPinNetAssignRequest(cardNode3, pinNode);
            return;
        }
        this.state = State.NONE;
    }

    final void beginDragCards(float sx, float sy) {
        this.dragOriginWorldX = this.camera.screenToWorldX(sx);
        this.dragOriginWorldY = this.camera.screenToWorldY(sy);
        this.dragVisualDeltaWorldX = 0.0f;
        this.dragVisualDeltaWorldY = 0.0f;
        this.moveStartSnapshots.clear();
        Iterator<String> it = this.scene.selectedIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            CardNode cardNode = this.scene.nodeMap.get(str);
            if (cardNode != null && !cardNode.action.isLocked()) {
                Point pos = cardNode.action.getPos();
                this.moveStartSnapshots.add(new CardMoveEntry(str, pos.x, pos.y, pos.x, pos.y));
                Callbacks callbacks = this.callbacks;
                if (callbacks != null) {
                    callbacks.onCardVisualDirty(cardNode);
                }
            }
        }
    }

    final void updateDragCards(float wx, float wy) {
        this.lastScreenX = this.camera.worldToScreenX(wx);
        this.lastScreenY = this.camera.worldToScreenY(wy);
        float f = wx - this.dragOriginWorldX;
        float f2 = wy - this.dragOriginWorldY;
        int i = (int) (f / this.scene.gridSize);
        int i2 = (int) (f2 / this.scene.gridSize);
        if (i != 0 || i2 != 0) {
            this.scene.offsetSelectedCardsGrid(i, i2);
            this.dragOriginWorldX += i * this.scene.gridSize;
            this.dragOriginWorldY += i2 * this.scene.gridSize;
        }
        this.dragVisualDeltaWorldX = wx - this.dragOriginWorldX;
        this.dragVisualDeltaWorldY = wy - this.dragOriginWorldY;
    }

    final void finishDragCards() {
        this.dragVisualDeltaWorldX = 0.0f;
        this.dragVisualDeltaWorldY = 0.0f;
        if (this.moveStartSnapshots.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.moveStartSnapshots.size());
        int size = this.moveStartSnapshots.size();
        for (int i = 0; i < size; i++) {
            CardMoveEntry cardMoveEntry = this.moveStartSnapshots.get(i);
            Intrinsics.checkNotNullExpressionValue(cardMoveEntry, "get(...)");
            CardMoveEntry cardMoveEntry2 = cardMoveEntry;
            CardNode cardNode = this.scene.nodeMap.get(cardMoveEntry2.getActionId());
            if (cardNode != null) {
                Point pos = cardNode.action.getPos();
                if (pos.x != cardMoveEntry2.getOldX() || pos.y != cardMoveEntry2.getOldY()) {
                    arrayList.add(new CardMoveEntry(cardMoveEntry2.getActionId(), cardMoveEntry2.getOldX(), cardMoveEntry2.getOldY(), pos.x, pos.y));
                }
                this.scene.getEdgeCache().markCardEdgesDirty(cardMoveEntry2.getActionId());
            }
        }
        this.moveStartSnapshots.clear();
        if (arrayList.isEmpty()) {
            return;
        }
        this.scene.getCommandStack().push(new MoveCardsCommand(arrayList));
    }

    final void updateMarqueeSelection(float wx, float wy) {
        this.marqueeWorldRect.set(this.marqueeStartWorldX, this.marqueeStartWorldY, wx, wy);
        this.marqueeWorldRect.sort();
        this.scene.getSpatialGrid().queryRect(this.marqueeWorldRect, this.marqueeCandidates);
        this.marqueeHitSet.clear();
        int size = this.marqueeCandidates.size();
        for (int i = 0; i < size; i++) {
            CardNode cardNode = this.marqueeCandidates.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            if (cardNode2.worldRect.intersects(this.marqueeWorldRect)) {
                this.marqueeHitSet.add(cardNode2.actionId);
            }
        }
        int size2 = this.scene.memoNodes.size();
        for (int i2 = 0; i2 < size2; i2++) {
            CardNode cardNode3 = this.scene.memoNodes.get(i2);
            Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
            CardNode cardNode4 = cardNode3;
            if (cardNode4.worldRect.intersects(this.marqueeWorldRect)) {
                this.marqueeHitSet.add(cardNode4.actionId);
            }
        }
        this.scene.setSelectionIncremental(this.marqueeHitSet);
    }

    final void handlePinTap(PinNode pinNode) {
        Callbacks callbacks;
        Callbacks callbacks2 = this.callbacks;
        if (callbacks2 != null) {
            callbacks2.onCancelPinTapTimeout();
        }
        Pin pin = pinNode.pin;
        if (!pin.isLinked()) {
            if (pin.linkAble()) {
                CardNode cardNode = this.pressedCard;
                if (cardNode == null) {
                    cardNode = this.scene.nodeMap.get(pin.getOwnerId());
                }
                if (cardNode != null && (callbacks = this.callbacks) != null) {
                    callbacks.onPinNetAssignRequest(cardNode, pinNode);
                }
            }
            this.lastTappedPin = null;
            return;
        }
        if (this.lastTappedPin == pinNode) {
            this.scene.clearPinLinksWithUndo(pin);
            this.lastTappedPin = null;
            return;
        }
        this.lastTappedPin = pinNode;
        Callbacks callbacks3 = this.callbacks;
        if (callbacks3 != null) {
            callbacks3.onSchedulePinTapTimeout(300L, new BlueprintGestureMachine$$ExternalSyntheticLambda0(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePinTap$lambda$7(BlueprintGestureMachine blueprintGestureMachine) {
        Callbacks callbacks;
        PinNode pinNode = blueprintGestureMachine.lastTappedPin;
        blueprintGestureMachine.lastTappedPin = null;
        if (pinNode != null) {
            if (!pinNode.pin.hasDirectLinks() && pinNode.pin.hasNetName()) {
                CardNode cardNode = blueprintGestureMachine.scene.nodeMap.get(pinNode.pin.getOwnerId());
                if (cardNode == null || (callbacks = blueprintGestureMachine.callbacks) == null) {
                    return;
                }
                callbacks.onPinNetFlagClick(cardNode, pinNode);
                return;
            }
            Callbacks callbacks2 = blueprintGestureMachine.callbacks;
            if (callbacks2 != null) {
                callbacks2.onFocusLinkedCard(pinNode.pin);
            }
        }
    }

    final void updatePinHoverTarget(float wx, float wy) {
        Callbacks callbacks;
        PinNode pinNodeFindLinkablePinAt;
        PinNode pinNode = this.hoverTargetPin;
        this.hoverTargetPin = null;
        CardNode cardNodeFindLinkableCardAt = this.scene.findLinkableCardAt(wx, wy, true);
        if (cardNodeFindLinkableCardAt != null && (pinNodeFindLinkablePinAt = this.scene.findLinkablePinAt(cardNodeFindLinkableCardAt, wx, wy)) != null && isPinCompatible(pinNodeFindLinkablePinAt.pin)) {
            this.hoverTargetPin = pinNodeFindLinkablePinAt;
        }
        PinNode pinNode2 = this.hoverTargetPin;
        if (pinNode2 == null || pinNode2 == pinNode || (callbacks = this.callbacks) == null) {
            return;
        }
        callbacks.onPerformHaptic(true);
    }

    final void handlePinDrop(float sx, float sy, float wx, float wy) {
        PinNode pinNode = this.activeDragPin;
        if (pinNode == null) {
            return;
        }
        boolean zConnectPinsWithUndo = false;
        boolean z = this.state == State.DRAG_PIN;
        Callbacks callbacks = this.callbacks;
        if (callbacks != null && callbacks.isPointInCacheBoxArea(sx, sy)) {
            Callbacks callbacks2 = this.callbacks;
            if (callbacks2 != null && callbacks2.onDropPinToCacheBox(pinNode, z ^ true, this.detachedLinks, sx, sy)) {
                return;
            }
        }
        CardNode cardNodeFindLinkableCardAt = this.scene.findLinkableCardAt(wx, wy, false);
        if (cardNodeFindLinkableCardAt != null) {
            PinNode pinNodeFindLinkablePinAt = this.scene.findLinkablePinAt(cardNodeFindLinkableCardAt, wx, wy);
            if (pinNodeFindLinkablePinAt != null && pinNodeFindLinkablePinAt.pin != pinNode.pin) {
                if (z) {
                    zConnectPinsWithUndo = this.scene.connectPinsWithUndo(pinNodeFindLinkablePinAt.pin, pinNode.pin);
                } else {
                    Pin pin = this.detachedLinkSourcePin;
                    if (pin != null) {
                        BlueprintScene blueprintScene = this.scene;
                        Intrinsics.checkNotNull(pin);
                        blueprintScene.moveLinksWithUndo(pin, this.detachedLinks, pinNodeFindLinkablePinAt.pin);
                        zConnectPinsWithUndo = true;
                    }
                }
            }
            if (zConnectPinsWithUndo) {
                return;
            }
            Pin pinFindFirstCompatiblePinOnAction = findFirstCompatiblePinOnAction(cardNodeFindLinkableCardAt.action);
            if (pinFindFirstCompatiblePinOnAction == null) {
                if (z || this.detachedLinkSourcePin == null || this.detachedLinks.isEmpty()) {
                    return;
                }
                BlueprintScene blueprintScene2 = this.scene;
                Pin pin2 = this.detachedLinkSourcePin;
                Intrinsics.checkNotNull(pin2);
                blueprintScene2.restoreDetachedLinksSilent(pin2, this.detachedLinks);
                return;
            }
            if (z) {
                this.scene.connectPinsWithUndo(pinFindFirstCompatiblePinOnAction, pinNode.pin);
                return;
            }
            Pin pin3 = this.detachedLinkSourcePin;
            if (pin3 != null) {
                BlueprintScene blueprintScene3 = this.scene;
                Intrinsics.checkNotNull(pin3);
                blueprintScene3.moveLinksWithUndo(pin3, this.detachedLinks, pinFindFirstCompatiblePinOnAction);
                return;
            }
            return;
        }
        Callbacks callbacks3 = this.callbacks;
        if (callbacks3 != null) {
            callbacks3.onShowActionSelector(pinNode, !z, new HashMap(this.detachedLinks), sx, sy);
        }
    }

    final Pin findFirstCompatiblePinOnAction(Action action) {
        List<Pin> pins = action.getPins();
        int size = pins.size();
        for (int i = 0; i < size; i++) {
            Pin pin = pins.get(i);
            if (pin != null && isPinCompatible(pin)) {
                return pin;
            }
        }
        return null;
    }

    public final boolean isPinCompatible(Pin targetPin) {
        Pin pinById;
        Pin pin;
        Intrinsics.checkNotNullParameter(targetPin, "targetPin");
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null || !targetPin.linkAble(currentTask)) {
            return false;
        }
        if (this.state == State.DRAG_PIN) {
            PinNode pinNode = this.activeDragPin;
            if (pinNode == null || (pin = pinNode.pin) == null) {
                return false;
            }
            return targetPin.linkAble(pin);
        }
        if (this.state != State.DRAG_LINK || this.detachedLinks.isEmpty()) {
            return false;
        }
        for (Map.Entry<String, String> entry : this.detachedLinks.entrySet()) {
            String key = entry.getKey();
            Action action = currentTask.getAction(entry.getValue());
            if (action != null && (pinById = action.getPinById(key)) != null && !pinById.linkAble(targetPin)) {
                return false;
            }
        }
        return true;
    }

    final void resetDeleteConfirm(CardNode card) {
        if (card == null) {
            return;
        }
        boolean z = card.deleteConfirmUntilMs != 0;
        card.deleteConfirmUntilMs = 0L;
        int size = card.buttons.size();
        for (int i = 0; i < size; i++) {
            if (card.buttons.get(i).kind == CardButtonKind.REMOVE && card.buttons.get(i).confirmDelete) {
                card.buttons.get(i).confirmDelete = false;
                z = true;
            }
        }
        if (z) {
            card.renderVersion++;
            Callbacks callbacks = this.callbacks;
            if (callbacks != null) {
                callbacks.onCardVisualDirty(card);
            }
        }
    }

    final void clearExpiredDeleteConfirm(long nowMs, CardNode exceptCard) {
        CardNode cardNode = this.pendingDeleteConfirmCard;
        if (cardNode == null) {
            return;
        }
        if (this.scene.nodeMap.get(cardNode.actionId) != cardNode) {
            this.pendingDeleteConfirmCard = null;
        } else {
            if (cardNode == exceptCard || cardNode.deleteConfirmUntilMs == 0 || nowMs < cardNode.deleteConfirmUntilMs) {
                return;
            }
            resetDeleteConfirm(cardNode);
            this.pendingDeleteConfirmCard = null;
        }
    }
}
