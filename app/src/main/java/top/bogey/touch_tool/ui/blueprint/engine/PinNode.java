package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.pin.Pin;

/* JADX INFO: compiled from: CardModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010(\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010*\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010+\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010,\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010-\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010.\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010/\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00100\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00101\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00102\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u00104\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "pinId", "", "isOut", "", "isVertical", "isDynamic", "isCustomPin", "slotShape", "Ltop/bogey/touch_tool/ui/blueprint/engine/SlotShape;", "widgetKind", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinWidgetKind;", "<init>", "(Ltop/bogey/touch_tool/bean/pin/Pin;Ljava/lang/String;ZZZZLtop/bogey/touch_tool/ui/blueprint/engine/SlotShape;Ltop/bogey/touch_tool/ui/blueprint/engine/PinWidgetKind;)V", "localRowRect", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "slotLocalX", "", "slotLocalY", "slotHitRect", "widgetLocalRect", "pickerLocalRect", "removeLocalRect", "copyLocalRect", "title", "summary", "ellipsizedTitle", "ellipsizedSummary", "titleLocalX", "titleLocalY", "pinColorKey", "", "secondaryColorKey", "isLinked", "hasRemoveButton", "hasCopyButton", "hasPickerIcon", "boolValue", "colorPreviewInt", "hasValueHighlight", "groupBreakAfter", "valueAreaMinText", "valueAreaMaxText", "valueAreaLocked", "netName", "netPeerCount", "netHasConflict", "netIsOrphan", "netFlagWorldRect", "netFlagEllipsized", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class PinNode {
    public boolean boolValue;
    public int colorPreviewInt;
    public BoxF insertLocalRect;

    public final BoxF copyLocalRect;
    public String ellipsizedSummary;
    public String ellipsizedTitle;
    public boolean groupBreakAfter;
    public boolean hasCopyButton;
    public boolean hasInsertButton;
    public boolean hasPickerIcon;
    public boolean hasRemoveButton;
    public boolean hasValueHighlight;
    public boolean isCustomPin;
    public boolean isDynamic;
    public boolean isLinked;
    public boolean isOut;
    public boolean isVertical;
    public final BoxF localRowRect;
    public String netFlagEllipsized;
    public final BoxF netFlagWorldRect;
    public boolean netHasConflict;
    public boolean netIsOrphan;
    public String netName;
    public int netPeerCount;
    public final BoxF pickerLocalRect;
    public final Pin pin;
    public int pinColorKey;
    public final String pinId;
    public final BoxF removeLocalRect;
    public int secondaryColorKey;
    public final BoxF slotHitRect;
    public float slotLocalX;
    public float slotLocalY;
    public SlotShape slotShape;
    public String summary;
    public String title;
    public float titleLocalX;
    public float titleLocalY;
    public boolean valueAreaLocked;
    public String valueAreaMaxText;
    public String valueAreaMinText;
    public PinWidgetKind widgetKind;
    public final BoxF widgetLocalRect;

    public PinNode(Pin pin, String pinId, boolean z, boolean z2, boolean z3, boolean z4, SlotShape slotShape, PinWidgetKind widgetKind) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(pinId, "pinId");
        Intrinsics.checkNotNullParameter(slotShape, "slotShape");
        Intrinsics.checkNotNullParameter(widgetKind, "widgetKind");
        this.pin = pin;
        this.pinId = pinId;
        this.isOut = z;
        this.isVertical = z2;
        this.isDynamic = z3;
        this.isCustomPin = z4;
        this.slotShape = slotShape;
        this.widgetKind = widgetKind;
        this.localRowRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.slotHitRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.widgetLocalRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.pickerLocalRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.removeLocalRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.copyLocalRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.insertLocalRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.title = "";
        this.summary = "";
        this.ellipsizedTitle = "";
        this.ellipsizedSummary = "";
        this.valueAreaMinText = "";
        this.valueAreaMaxText = "";
        this.netName = "";
        this.netFlagWorldRect = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.netFlagEllipsized = "";
    }
}
