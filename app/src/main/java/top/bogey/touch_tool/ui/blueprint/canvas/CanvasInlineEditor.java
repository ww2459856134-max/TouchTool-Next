package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.InputDeviceCompat;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.number.MathExpressionAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinSubType;
import top.bogey.touch_tool.bean.pin.pin_objects.PinValueArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinStringExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinDouble;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinFloat;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinInteger;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinLong;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinNumber;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinPoint;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.service.display.DisplayContextScope;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;
import top.bogey.touch_tool.ui.blueprint.engine.Camera2D;
import top.bogey.touch_tool.ui.blueprint.engine.CardLayoutEngine;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinWidgetKind;
import top.bogey.touch_tool.utils.AppUtil;

/* JADX INFO: compiled from: CanvasInlineEditor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 F2\u00020\u0001:\u0002FGBº\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012K\u0010\n\u001aG\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000b\u0012!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00130\u0015\u0012!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u00106\u001a\u00020+2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010;\u001a\u00020\u0013J\u000e\u0010<\u001a\u00020\u00132\u0006\u0010=\u001a\u00020+J\u0006\u0010>\u001a\u00020\u0013J\u0010\u0010?\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\fH\u0002J*\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u00020%2\b\u0010C\u001a\u0004\u0018\u00010'2\u0006\u0010D\u001a\u00020)2\u0006\u0010E\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000RS\u0010\n\u001aG\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00130\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00130\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0018\u00010\u001cR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00104\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u0006H"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/CanvasInlineEditor;", "", "hostView", "Landroid/view/View;", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "camera", "Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;", "palette", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintThemePalette;", "onStateChanged", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "actionId", "pinId", "", "subField", "", "onEnsureRectVisible", "Lkotlin/Function1;", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "worldBox", "onCardMutated", "<init>", "(Landroid/view/View;Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintThemePalette;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "editText", "Ltop/bogey/touch_tool/ui/blueprint/canvas/CanvasInlineEditor$InlineEditText;", "parentContainer", "Landroid/widget/FrameLayout;", "activeActionId", "activePinId", "activeSubField", "activeWidgetKind", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinWidgetKind;", "sessionTask", "Ltop/bogey/touch_tool/bean/task/Task;", "sessionAction", "Ltop/bogey/touch_tool/bean/action/Action;", "sessionPin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "vaLocked", "", "vaPendingMin", "vaPendingMax", "suppressWatcher", "isCommitting", "lastAppliedTextSizePx", "", "tempLocalBox", "tempWorldBox", "isEditing", "()Z", "startEdit", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "syncOverlayBounds", "commitAndClose", "hideKeyboard", "hideSoftKeyboard", "handleLiveTextChanged", "rawText", "applyFinalCommit", AppUtil.TASK_DIR_NAME, "action", "pin", "finalText", "Companion", "InlineEditText", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CanvasInlineEditor {
    String activeActionId;
    String activePinId;
    int activeSubField;
    PinWidgetKind activeWidgetKind;
    final Camera2D camera;
    InlineEditText editText;
    final View hostView;
    boolean isCommitting;
    float lastAppliedTextSizePx;
    final Function1<String, Unit> onCardMutated;
    final Function1<BoxF, Unit> onEnsureRectVisible;
    final Function3<String, String, Integer, Unit> onStateChanged;
    final BlueprintThemePalette palette;
    FrameLayout parentContainer;
    final BlueprintScene scene;
    Action sessionAction;
    Pin sessionPin;
    Task sessionTask;
    boolean suppressWatcher;
    final BoxF tempLocalBox;
    final BoxF tempWorldBox;
    boolean vaLocked;
    int vaPendingMax;
    int vaPendingMin;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    static final Regex COORD_SPLIT_REGEX = new Regex("[,，\\s]+");

    /* JADX INFO: compiled from: CanvasInlineEditor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 0)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PinWidgetKind.values().length];
            try {
                iArr[PinWidgetKind.VALUE_AREA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PinWidgetKind.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PinWidgetKind.POINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PinWidgetKind.AREA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PinWidgetKind.EXECUTE_STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PinWidgetKind.EXECUTE_ICON.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PinWidgetKind.STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CanvasInlineEditor(View hostView, BlueprintScene scene, Camera2D camera, BlueprintThemePalette palette, Function3<String, String, Integer, Unit> onStateChanged, Function1<BoxF, Unit> onEnsureRectVisible, Function1<String, Unit> onCardMutated) {
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(onStateChanged, "onStateChanged");
        Intrinsics.checkNotNullParameter(onEnsureRectVisible, "onEnsureRectVisible");
        Intrinsics.checkNotNullParameter(onCardMutated, "onCardMutated");
        this.hostView = hostView;
        this.scene = scene;
        this.camera = camera;
        this.palette = palette;
        this.onStateChanged = onStateChanged;
        this.onEnsureRectVisible = onEnsureRectVisible;
        this.onCardMutated = onCardMutated;
        this.activeActionId = "";
        this.activePinId = "";
        this.activeSubField = -1;
        this.activeWidgetKind = PinWidgetKind.NONE;
        this.lastAppliedTextSizePx = -1.0f;
        this.tempLocalBox = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.tempWorldBox = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    /* JADX INFO: compiled from: CanvasInlineEditor.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nJ:\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/CanvasInlineEditor$Companion;", "", "<init>", "()V", "COORD_SPLIT_REGEX", "Lkotlin/text/Regex;", "parsePointText", "Lkotlin/Pair;", "", "raw", "", "parseAreaText", "", "computeValueAreaLiveUpdate", "isMin", "", "locked", "currentMin", "currentMax", "rawText", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        Companion() {
        }

        public final Pair<Integer, Integer> parsePointText(String raw) {
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(raw, "raw");
            List<String> listSplit = CanvasInlineEditor.COORD_SPLIT_REGEX.split(StringsKt.trim((CharSequence) raw).toString(), 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() == 2 && (intOrNull = StringsKt.toIntOrNull((String) arrayList2.get(0))) != null) {
                int iIntValue = intOrNull.intValue();
                Integer intOrNull2 = StringsKt.toIntOrNull((String) arrayList2.get(1));
                if (intOrNull2 != null) {
                    return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(intOrNull2.intValue()));
                }
            }
            return null;
        }

        public final int[] parseAreaText(String raw) {
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(raw, "raw");
            List<String> listSplit = CanvasInlineEditor.COORD_SPLIT_REGEX.split(StringsKt.trim((CharSequence) raw).toString(), 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() == 4 && (intOrNull = StringsKt.toIntOrNull((String) arrayList2.get(0))) != null) {
                int iIntValue = intOrNull.intValue();
                Integer intOrNull2 = StringsKt.toIntOrNull((String) arrayList2.get(1));
                if (intOrNull2 != null) {
                    int iIntValue2 = intOrNull2.intValue();
                    Integer intOrNull3 = StringsKt.toIntOrNull((String) arrayList2.get(2));
                    if (intOrNull3 != null) {
                        int iIntValue3 = intOrNull3.intValue();
                        Integer intOrNull4 = StringsKt.toIntOrNull((String) arrayList2.get(3));
                        if (intOrNull4 != null) {
                            return new int[]{iIntValue, iIntValue2, iIntValue3, intOrNull4.intValue()};
                        }
                    }
                }
            }
            return null;
        }

        public final Pair<Integer, Integer> computeValueAreaLiveUpdate(boolean isMin, boolean locked, int currentMin, int currentMax, String rawText) {
            Intrinsics.checkNotNullParameter(rawText, "rawText");
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) rawText).toString());
            int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
            if (locked) {
                return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue));
            }
            if (isMin) {
                return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(currentMax));
            }
            return TuplesKt.to(Integer.valueOf(currentMin), Integer.valueOf(iIntValue));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CanvasInlineEditor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/CanvasInlineEditor$InlineEditText;", "Lcom/google/android/material/textfield/TextInputEditText;", "context", "Landroid/content/Context;", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/canvas/CanvasInlineEditor;Landroid/content/Context;)V", "onKeyPreIme", "", "keyCode", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    final class InlineEditText extends TextInputEditText {
        final /* synthetic */ CanvasInlineEditor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InlineEditText(CanvasInlineEditor canvasInlineEditor, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = canvasInlineEditor;
        }

        @Override // android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int keyCode, KeyEvent event) {
            if (keyCode == 4 && event != null && event.getAction() == 1) {
                this.this$0.commitAndClose(true);
                return true;
            }
            return super.onKeyPreIme(keyCode, event);
        }
    }

    public final boolean isEditing() {
        return this.editText != null && this.activeActionId.length() > 0 && this.activePinId.length() > 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:104:0x026e  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c0  */
    public final boolean startEdit(CardNode card, PinNode pinNode, int subField) {
        String strValueOf;
        int i;
        boolean z;
        int i2;
        Context context;
        InlineEditText inlineEditText;
        boolean z2;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
            return false;
        }
        ViewParent parent = this.hostView.getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout == null || !CardLayoutEngine.INSTANCE.computeInlineEditLocalRect(pinNode, subField, this.scene.gridSize, this.tempLocalBox)) {
            return false;
        }
        if (isEditing()) {
            commitAndClose(false);
        }
        Pin pin = pinNode.pin;
        PinBase value = pin.getValue();
        if (value == null) {
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        String string = "";
        switch (WhenMappings.$EnumSwitchMapping$0[pinNode.widgetKind.ordinal()]) {
            case 1:
                PinValueArea pinValueArea = value instanceof PinValueArea ? (PinValueArea) value : null;
                if (pinValueArea == null) {
                    return false;
                }
                this.vaLocked = this.scene.isValueAreaLocked(pin);
                this.vaPendingMin = pinValueArea.getMin();
                int max = pinValueArea.getMax();
                this.vaPendingMax = max;
                if (subField == 2) {
                    strValueOf = String.valueOf(max);
                } else {
                    strValueOf = String.valueOf(this.vaPendingMin);
                }
                string = strValueOf;
                i = 17;
                z = false;
                i2 = InputDeviceCompat.SOURCE_TOUCHSCREEN;
                context = this.hostView.getContext();
                Intrinsics.checkNotNull(context);
                inlineEditText = new InlineEditText(this, context);
                inlineEditText.setBackground(null);
                inlineEditText.setPadding(0, 0, 0, 0);
                inlineEditText.setMinWidth(0);
                inlineEditText.setMinimumWidth(0);
                inlineEditText.setMinHeight(0);
                inlineEditText.setMinimumHeight(0);
                inlineEditText.setIncludeFontPadding(false);
                inlineEditText.setTypeface(Typeface.DEFAULT);
                inlineEditText.setTextColor(this.palette.colorOnSurface);
                inlineEditText.setHintTextColor(this.palette.colorOnSurfaceVariant);
                inlineEditText.setGravity(i);
                inlineEditText.setInputType(i2);
                inlineEditText.setImeOptions(268435462);
                if (booleanRef.element) {
                    inlineEditText.setSingleLine(false);
                    inlineEditText.setMaxLines(10);
                    z2 = true;
                    inlineEditText.setHorizontallyScrolling(true);
                } else {
                    z2 = true;
                    inlineEditText.setSingleLine(true);
                    inlineEditText.setMaxLines(1);
                }
                inlineEditText.setFocusable(z2);
                inlineEditText.setFocusableInTouchMode(z2);
                if (z) {
                    CanvasInlineEditor$startEdit$editor$1$actionModeCb$1 canvasInlineEditor$startEdit$editor$1$actionModeCb$1 = new CanvasInlineEditor$startEdit$editor$1$actionModeCb$1(context, inlineEditText, this);
                    inlineEditText.setCustomSelectionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$1);
                    inlineEditText.setCustomInsertionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$1);
                }
                inlineEditText.setOnEditorActionListener(new CanvasInlineEditor$$ExternalSyntheticLambda4(booleanRef, this));
                inlineEditText.addTextChangedListener(new CanvasInlineEditor$startEdit$editor$1$2(this));
                this.activeActionId = card.actionId;
                this.activePinId = pinNode.pinId;
                this.activeSubField = subField;
                this.activeWidgetKind = pinNode.widgetKind;
                this.sessionTask = currentTask;
                this.sessionAction = card.action;
                this.sessionPin = pin;
                this.lastAppliedTextSizePx = -1.0f;
                this.parentContainer = frameLayout;
                this.editText = inlineEditText;
                this.suppressWatcher = true;
                inlineEditText.setText(string);
                this.suppressWatcher = false;
                frameLayout.addView(inlineEditText, new FrameLayout.LayoutParams(1, 1));
                this.onStateChanged.invoke(this.activeActionId, this.activePinId, Integer.valueOf(this.activeSubField));
                syncOverlayBounds();
                this.tempWorldBox.set(card.worldRect.left + this.tempLocalBox.left, card.worldRect.top + this.tempLocalBox.top, card.worldRect.left + this.tempLocalBox.right, card.worldRect.top + this.tempLocalBox.bottom);
                this.onEnsureRectVisible.invoke(this.tempWorldBox);
                inlineEditText.requestFocus();
                Editable text = inlineEditText.getText();
                inlineEditText.setSelection(text != null ? text.length() : 0);
                inlineEditText.post(new CanvasInlineEditor$$ExternalSyntheticLambda5(this, inlineEditText, context));
                return true;
            case 2:
                PinNumber pinNumber = value instanceof PinNumber ? (PinNumber) value : null;
                if (pinNumber == null) {
                    return false;
                }
                string = pinNumber.toString();
                i2 = ((pinNumber instanceof PinFloat) || (pinNumber instanceof PinDouble)) ? 12290 : InputDeviceCompat.SOURCE_TOUCHSCREEN;
                z = false;
                i = NavigationBarView.ITEM_GRAVITY_START_CENTER;
                context = this.hostView.getContext();
                Intrinsics.checkNotNull(context);
                inlineEditText = new InlineEditText(this, context);
                inlineEditText.setBackground(null);
                inlineEditText.setPadding(0, 0, 0, 0);
                inlineEditText.setMinWidth(0);
                inlineEditText.setMinimumWidth(0);
                inlineEditText.setMinHeight(0);
                inlineEditText.setMinimumHeight(0);
                inlineEditText.setIncludeFontPadding(false);
                inlineEditText.setTypeface(Typeface.DEFAULT);
                inlineEditText.setTextColor(this.palette.colorOnSurface);
                inlineEditText.setHintTextColor(this.palette.colorOnSurfaceVariant);
                inlineEditText.setGravity(i);
                inlineEditText.setInputType(i2);
                inlineEditText.setImeOptions(268435462);
                if (booleanRef.element) {
                    inlineEditText.setSingleLine(false);
                    inlineEditText.setMaxLines(10);
                    z2 = true;
                    inlineEditText.setHorizontallyScrolling(true);
                } else {
                    z2 = true;
                    inlineEditText.setSingleLine(true);
                    inlineEditText.setMaxLines(1);
                }
                inlineEditText.setFocusable(z2);
                inlineEditText.setFocusableInTouchMode(z2);
                if (z) {
                    CanvasInlineEditor$startEdit$editor$1$actionModeCb$1 canvasInlineEditor$startEdit$editor$1$actionModeCb$2 = new CanvasInlineEditor$startEdit$editor$1$actionModeCb$1(context, inlineEditText, this);
                    inlineEditText.setCustomSelectionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$2);
                    inlineEditText.setCustomInsertionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$2);
                }
                inlineEditText.setOnEditorActionListener(new CanvasInlineEditor$$ExternalSyntheticLambda4(booleanRef, this));
                inlineEditText.addTextChangedListener(new CanvasInlineEditor$startEdit$editor$1$2(this));
                this.activeActionId = card.actionId;
                this.activePinId = pinNode.pinId;
                this.activeSubField = subField;
                this.activeWidgetKind = pinNode.widgetKind;
                this.sessionTask = currentTask;
                this.sessionAction = card.action;
                this.sessionPin = pin;
                this.lastAppliedTextSizePx = -1.0f;
                this.parentContainer = frameLayout;
                this.editText = inlineEditText;
                this.suppressWatcher = true;
                inlineEditText.setText(string);
                this.suppressWatcher = false;
                frameLayout.addView(inlineEditText, new FrameLayout.LayoutParams(1, 1));
                this.onStateChanged.invoke(this.activeActionId, this.activePinId, Integer.valueOf(this.activeSubField));
                syncOverlayBounds();
                this.tempWorldBox.set(card.worldRect.left + this.tempLocalBox.left, card.worldRect.top + this.tempLocalBox.top, card.worldRect.left + this.tempLocalBox.right, card.worldRect.top + this.tempLocalBox.bottom);
                this.onEnsureRectVisible.invoke(this.tempWorldBox);
                inlineEditText.requestFocus();
                Editable text2 = inlineEditText.getText();
                inlineEditText.setSelection(text2 != null ? text2.length() : 0);
                inlineEditText.post(new CanvasInlineEditor$$ExternalSyntheticLambda5(this, inlineEditText, context));
                return true;
            case 3:
                PinPoint pinPoint = value instanceof PinPoint ? (PinPoint) value : null;
                if (pinPoint == null) {
                    return false;
                }
                Point value2 = pinPoint.getValue();
                string = value2.x + "," + value2.y;
                z = false;
                i2 = 1;
                i = NavigationBarView.ITEM_GRAVITY_START_CENTER;
                context = this.hostView.getContext();
                Intrinsics.checkNotNull(context);
                inlineEditText = new InlineEditText(this, context);
                inlineEditText.setBackground(null);
                inlineEditText.setPadding(0, 0, 0, 0);
                inlineEditText.setMinWidth(0);
                inlineEditText.setMinimumWidth(0);
                inlineEditText.setMinHeight(0);
                inlineEditText.setMinimumHeight(0);
                inlineEditText.setIncludeFontPadding(false);
                inlineEditText.setTypeface(Typeface.DEFAULT);
                inlineEditText.setTextColor(this.palette.colorOnSurface);
                inlineEditText.setHintTextColor(this.palette.colorOnSurfaceVariant);
                inlineEditText.setGravity(i);
                inlineEditText.setInputType(i2);
                inlineEditText.setImeOptions(268435462);
                if (booleanRef.element) {
                    inlineEditText.setSingleLine(false);
                    inlineEditText.setMaxLines(10);
                    z2 = true;
                    inlineEditText.setHorizontallyScrolling(true);
                } else {
                    z2 = true;
                    inlineEditText.setSingleLine(true);
                    inlineEditText.setMaxLines(1);
                }
                inlineEditText.setFocusable(z2);
                inlineEditText.setFocusableInTouchMode(z2);
                if (z) {
                    CanvasInlineEditor$startEdit$editor$1$actionModeCb$1 canvasInlineEditor$startEdit$editor$1$actionModeCb$3 = new CanvasInlineEditor$startEdit$editor$1$actionModeCb$1(context, inlineEditText, this);
                    inlineEditText.setCustomSelectionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$3);
                    inlineEditText.setCustomInsertionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$3);
                }
                inlineEditText.setOnEditorActionListener(new CanvasInlineEditor$$ExternalSyntheticLambda4(booleanRef, this));
                inlineEditText.addTextChangedListener(new CanvasInlineEditor$startEdit$editor$1$2(this));
                this.activeActionId = card.actionId;
                this.activePinId = pinNode.pinId;
                this.activeSubField = subField;
                this.activeWidgetKind = pinNode.widgetKind;
                this.sessionTask = currentTask;
                this.sessionAction = card.action;
                this.sessionPin = pin;
                this.lastAppliedTextSizePx = -1.0f;
                this.parentContainer = frameLayout;
                this.editText = inlineEditText;
                this.suppressWatcher = true;
                inlineEditText.setText(string);
                this.suppressWatcher = false;
                frameLayout.addView(inlineEditText, new FrameLayout.LayoutParams(1, 1));
                this.onStateChanged.invoke(this.activeActionId, this.activePinId, Integer.valueOf(this.activeSubField));
                syncOverlayBounds();
                this.tempWorldBox.set(card.worldRect.left + this.tempLocalBox.left, card.worldRect.top + this.tempLocalBox.top, card.worldRect.left + this.tempLocalBox.right, card.worldRect.top + this.tempLocalBox.bottom);
                this.onEnsureRectVisible.invoke(this.tempWorldBox);
                inlineEditText.requestFocus();
                Editable text3 = inlineEditText.getText();
                inlineEditText.setSelection(text3 != null ? text3.length() : 0);
                inlineEditText.post(new CanvasInlineEditor$$ExternalSyntheticLambda5(this, inlineEditText, context));
                return true;
            case 4:
                PinArea pinArea = value instanceof PinArea ? (PinArea) value : null;
                if (pinArea == null) {
                    return false;
                }
                Rect value3 = pinArea.getValue();
                string = value3.left + "," + value3.top + "," + value3.right + "," + value3.bottom;
                z = false;
                i2 = 1;
                i = NavigationBarView.ITEM_GRAVITY_START_CENTER;
                context = this.hostView.getContext();
                Intrinsics.checkNotNull(context);
                inlineEditText = new InlineEditText(this, context);
                inlineEditText.setBackground(null);
                inlineEditText.setPadding(0, 0, 0, 0);
                inlineEditText.setMinWidth(0);
                inlineEditText.setMinimumWidth(0);
                inlineEditText.setMinHeight(0);
                inlineEditText.setMinimumHeight(0);
                inlineEditText.setIncludeFontPadding(false);
                inlineEditText.setTypeface(Typeface.DEFAULT);
                inlineEditText.setTextColor(this.palette.colorOnSurface);
                inlineEditText.setHintTextColor(this.palette.colorOnSurfaceVariant);
                inlineEditText.setGravity(i);
                inlineEditText.setInputType(i2);
                inlineEditText.setImeOptions(268435462);
                if (booleanRef.element) {
                    inlineEditText.setSingleLine(false);
                    inlineEditText.setMaxLines(10);
                    z2 = true;
                    inlineEditText.setHorizontallyScrolling(true);
                } else {
                    z2 = true;
                    inlineEditText.setSingleLine(true);
                    inlineEditText.setMaxLines(1);
                }
                inlineEditText.setFocusable(z2);
                inlineEditText.setFocusableInTouchMode(z2);
                if (z) {
                    CanvasInlineEditor$startEdit$editor$1$actionModeCb$1 canvasInlineEditor$startEdit$editor$1$actionModeCb$4 = new CanvasInlineEditor$startEdit$editor$1$actionModeCb$1(context, inlineEditText, this);
                    inlineEditText.setCustomSelectionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$4);
                    inlineEditText.setCustomInsertionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$4);
                }
                inlineEditText.setOnEditorActionListener(new CanvasInlineEditor$$ExternalSyntheticLambda4(booleanRef, this));
                inlineEditText.addTextChangedListener(new CanvasInlineEditor$startEdit$editor$1$2(this));
                this.activeActionId = card.actionId;
                this.activePinId = pinNode.pinId;
                this.activeSubField = subField;
                this.activeWidgetKind = pinNode.widgetKind;
                this.sessionTask = currentTask;
                this.sessionAction = card.action;
                this.sessionPin = pin;
                this.lastAppliedTextSizePx = -1.0f;
                this.parentContainer = frameLayout;
                this.editText = inlineEditText;
                this.suppressWatcher = true;
                inlineEditText.setText(string);
                this.suppressWatcher = false;
                frameLayout.addView(inlineEditText, new FrameLayout.LayoutParams(1, 1));
                this.onStateChanged.invoke(this.activeActionId, this.activePinId, Integer.valueOf(this.activeSubField));
                syncOverlayBounds();
                this.tempWorldBox.set(card.worldRect.left + this.tempLocalBox.left, card.worldRect.top + this.tempLocalBox.top, card.worldRect.left + this.tempLocalBox.right, card.worldRect.top + this.tempLocalBox.bottom);
                this.onEnsureRectVisible.invoke(this.tempWorldBox);
                inlineEditText.requestFocus();
                Editable text4 = inlineEditText.getText();
                inlineEditText.setSelection(text4 != null ? text4.length() : 0);
                inlineEditText.post(new CanvasInlineEditor$$ExternalSyntheticLambda5(this, inlineEditText, context));
                return true;
            case 5:
            case 6:
                PinStringExecute pinStringExecute = value instanceof PinStringExecute ? (PinStringExecute) value : null;
                if (pinStringExecute == null) {
                    return false;
                }
                String value4 = pinStringExecute.getValue();
                if (value4 != null) {
                    string = value4;
                }
                z = false;
                i2 = 1;
                i = NavigationBarView.ITEM_GRAVITY_START_CENTER;
                context = this.hostView.getContext();
                Intrinsics.checkNotNull(context);
                inlineEditText = new InlineEditText(this, context);
                inlineEditText.setBackground(null);
                inlineEditText.setPadding(0, 0, 0, 0);
                inlineEditText.setMinWidth(0);
                inlineEditText.setMinimumWidth(0);
                inlineEditText.setMinHeight(0);
                inlineEditText.setMinimumHeight(0);
                inlineEditText.setIncludeFontPadding(false);
                inlineEditText.setTypeface(Typeface.DEFAULT);
                inlineEditText.setTextColor(this.palette.colorOnSurface);
                inlineEditText.setHintTextColor(this.palette.colorOnSurfaceVariant);
                inlineEditText.setGravity(i);
                inlineEditText.setInputType(i2);
                inlineEditText.setImeOptions(268435462);
                if (booleanRef.element) {
                    inlineEditText.setSingleLine(false);
                    inlineEditText.setMaxLines(10);
                    z2 = true;
                    inlineEditText.setHorizontallyScrolling(true);
                } else {
                    z2 = true;
                    inlineEditText.setSingleLine(true);
                    inlineEditText.setMaxLines(1);
                }
                inlineEditText.setFocusable(z2);
                inlineEditText.setFocusableInTouchMode(z2);
                if (z) {
                    CanvasInlineEditor$startEdit$editor$1$actionModeCb$1 canvasInlineEditor$startEdit$editor$1$actionModeCb$5 = new CanvasInlineEditor$startEdit$editor$1$actionModeCb$1(context, inlineEditText, this);
                    inlineEditText.setCustomSelectionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$5);
                    inlineEditText.setCustomInsertionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$5);
                }
                inlineEditText.setOnEditorActionListener(new CanvasInlineEditor$$ExternalSyntheticLambda4(booleanRef, this));
                inlineEditText.addTextChangedListener(new CanvasInlineEditor$startEdit$editor$1$2(this));
                this.activeActionId = card.actionId;
                this.activePinId = pinNode.pinId;
                this.activeSubField = subField;
                this.activeWidgetKind = pinNode.widgetKind;
                this.sessionTask = currentTask;
                this.sessionAction = card.action;
                this.sessionPin = pin;
                this.lastAppliedTextSizePx = -1.0f;
                this.parentContainer = frameLayout;
                this.editText = inlineEditText;
                this.suppressWatcher = true;
                inlineEditText.setText(string);
                this.suppressWatcher = false;
                frameLayout.addView(inlineEditText, new FrameLayout.LayoutParams(1, 1));
                this.onStateChanged.invoke(this.activeActionId, this.activePinId, Integer.valueOf(this.activeSubField));
                syncOverlayBounds();
                this.tempWorldBox.set(card.worldRect.left + this.tempLocalBox.left, card.worldRect.top + this.tempLocalBox.top, card.worldRect.left + this.tempLocalBox.right, card.worldRect.top + this.tempLocalBox.bottom);
                this.onEnsureRectVisible.invoke(this.tempWorldBox);
                inlineEditText.requestFocus();
                Editable text5 = inlineEditText.getText();
                inlineEditText.setSelection(text5 != null ? text5.length() : 0);
                inlineEditText.post(new CanvasInlineEditor$$ExternalSyntheticLambda5(this, inlineEditText, context));
                return true;
            case 7:
                PinString pinString = value instanceof PinString ? (PinString) value : null;
                if (pinString == null) {
                    return false;
                }
                String value5 = pinString.getValue();
                string = value5 != null ? value5 : "";
                booleanRef.element = (pinString.getSubType() == PinSubType.SINGLE_LINE || pinString.getSubType() == PinSubType.AUTO_PIN) ? false : true;
                i2 = booleanRef.element ? 131073 : 1;
                z = true;
                i = NavigationBarView.ITEM_GRAVITY_START_CENTER;
                context = this.hostView.getContext();
                Intrinsics.checkNotNull(context);
                inlineEditText = new InlineEditText(this, context);
                inlineEditText.setBackground(null);
                inlineEditText.setPadding(0, 0, 0, 0);
                inlineEditText.setMinWidth(0);
                inlineEditText.setMinimumWidth(0);
                inlineEditText.setMinHeight(0);
                inlineEditText.setMinimumHeight(0);
                inlineEditText.setIncludeFontPadding(false);
                inlineEditText.setTypeface(Typeface.DEFAULT);
                inlineEditText.setTextColor(this.palette.colorOnSurface);
                inlineEditText.setHintTextColor(this.palette.colorOnSurfaceVariant);
                inlineEditText.setGravity(i);
                inlineEditText.setInputType(i2);
                inlineEditText.setImeOptions(268435462);
                if (booleanRef.element) {
                    inlineEditText.setSingleLine(false);
                    inlineEditText.setMaxLines(10);
                    z2 = true;
                    inlineEditText.setHorizontallyScrolling(true);
                } else {
                    z2 = true;
                    inlineEditText.setSingleLine(true);
                    inlineEditText.setMaxLines(1);
                }
                inlineEditText.setFocusable(z2);
                inlineEditText.setFocusableInTouchMode(z2);
                if (z) {
                    CanvasInlineEditor$startEdit$editor$1$actionModeCb$1 canvasInlineEditor$startEdit$editor$1$actionModeCb$6 = new CanvasInlineEditor$startEdit$editor$1$actionModeCb$1(context, inlineEditText, this);
                    inlineEditText.setCustomSelectionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$6);
                    inlineEditText.setCustomInsertionActionModeCallback(canvasInlineEditor$startEdit$editor$1$actionModeCb$6);
                }
                inlineEditText.setOnEditorActionListener(new CanvasInlineEditor$$ExternalSyntheticLambda4(booleanRef, this));
                inlineEditText.addTextChangedListener(new CanvasInlineEditor$startEdit$editor$1$2(this));
                this.activeActionId = card.actionId;
                this.activePinId = pinNode.pinId;
                this.activeSubField = subField;
                this.activeWidgetKind = pinNode.widgetKind;
                this.sessionTask = currentTask;
                this.sessionAction = card.action;
                this.sessionPin = pin;
                this.lastAppliedTextSizePx = -1.0f;
                this.parentContainer = frameLayout;
                this.editText = inlineEditText;
                this.suppressWatcher = true;
                inlineEditText.setText(string);
                this.suppressWatcher = false;
                frameLayout.addView(inlineEditText, new FrameLayout.LayoutParams(1, 1));
                this.onStateChanged.invoke(this.activeActionId, this.activePinId, Integer.valueOf(this.activeSubField));
                syncOverlayBounds();
                this.tempWorldBox.set(card.worldRect.left + this.tempLocalBox.left, card.worldRect.top + this.tempLocalBox.top, card.worldRect.left + this.tempLocalBox.right, card.worldRect.top + this.tempLocalBox.bottom);
                this.onEnsureRectVisible.invoke(this.tempWorldBox);
                inlineEditText.requestFocus();
                Editable text6 = inlineEditText.getText();
                inlineEditText.setSelection(text6 != null ? text6.length() : 0);
                inlineEditText.post(new CanvasInlineEditor$$ExternalSyntheticLambda5(this, inlineEditText, context));
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startEdit$lambda$1$lambda$0(Ref.BooleanRef booleanRef, CanvasInlineEditor canvasInlineEditor, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6 && (keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 0 || booleanRef.element)) {
            return false;
        }
        canvasInlineEditor.commitAndClose(true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startEdit$lambda$2(CanvasInlineEditor canvasInlineEditor, InlineEditText inlineEditText, Context context) {
        if (canvasInlineEditor.editText == inlineEditText && inlineEditText.isAttachedToWindow()) {
            inlineEditText.requestFocus();
            Object systemService = context.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(inlineEditText, 1);
            }
        }
    }

    public final void syncOverlayBounds() {
        CardNode cardNode;
        PinNode pinNode;
        InlineEditText inlineEditText = this.editText;
        if (inlineEditText == null || (cardNode = this.scene.nodeMap.get(this.activeActionId)) == null || (pinNode = cardNode.pinNodeMap.get(this.activePinId)) == null || !CardLayoutEngine.INSTANCE.computeInlineEditLocalRect(pinNode, this.activeSubField, this.scene.gridSize, this.tempLocalBox)) {
            return;
        }
        float f = cardNode.worldRect.left + this.tempLocalBox.left;
        float f2 = cardNode.worldRect.top + this.tempLocalBox.top;
        float f3 = cardNode.worldRect.left + this.tempLocalBox.right;
        float f4 = cardNode.worldRect.top + this.tempLocalBox.bottom;
        float fWorldToScreenX = this.camera.worldToScreenX(f);
        float fWorldToScreenY = this.camera.worldToScreenY(f2);
        float fWorldToScreenX2 = this.camera.worldToScreenX(f3);
        float fWorldToScreenY2 = this.camera.worldToScreenY(f4);
        float fCoerceAtLeast = RangesKt.coerceAtLeast(this.scene.gridSize * (pinNode.widgetKind == PinWidgetKind.EXECUTE_ICON ? 0.95f : 1.0f) * this.camera.scale, 8.0f);
        if (Math.abs(this.lastAppliedTextSizePx - fCoerceAtLeast) > 0.25f) {
            this.lastAppliedTextSizePx = fCoerceAtLeast;
            inlineEditText.setTextSize(0, fCoerceAtLeast);
        }
        inlineEditText.setTextColor(this.palette.colorOnSurface);
        int iMax = Math.max(16, MathKt.roundToInt(fWorldToScreenX2 - fWorldToScreenX));
        int iRoundToInt = MathKt.roundToInt(Math.max(Math.max(16.0f, fWorldToScreenY2 - fWorldToScreenY), fCoerceAtLeast * 1.45f));
        float y = (this.hostView.getY() + ((fWorldToScreenY + fWorldToScreenY2) * 0.5f)) - (iRoundToInt * 0.5f);
        float x = this.hostView.getX() + fWorldToScreenX;
        ViewGroup.LayoutParams layoutParams = inlineEditText.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null || layoutParams2.width != iMax || layoutParams2.height != iRoundToInt) {
            inlineEditText.setLayoutParams(new FrameLayout.LayoutParams(iMax, iRoundToInt));
        }
        inlineEditText.setTranslationX(x);
        inlineEditText.setTranslationY(y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void commitAndClose(boolean hideKeyboard) {
        String string;
        InlineEditText inlineEditText = this.editText;
        if (inlineEditText == null || this.isCommitting) {
            return;
        }
        this.isCommitting = true;
        String str = this.activeActionId;
        Task task = this.sessionTask;
        Action action = this.sessionAction;
        Pin pin = this.sessionPin;
        Editable text = inlineEditText.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        if (task != null && pin != null) {
            try {
                applyFinalCommit(task, action, pin, string);
            } finally {
                if (hideKeyboard) {
                    Object systemService = this.hostView.getContext().getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(inlineEditText.getWindowToken(), 0);
                    }
                }
                FrameLayout frameLayout = this.parentContainer;
                if (frameLayout != null) {
                    frameLayout.removeView(inlineEditText);
                }
                this.editText = null;
                this.parentContainer = null;
                this.activeActionId = "";
                this.activePinId = "";
                this.activeSubField = -1;
                this.activeWidgetKind = PinWidgetKind.NONE;
                this.sessionTask = null;
                this.sessionAction = null;
                this.sessionPin = null;
                this.lastAppliedTextSizePx = -1.0f;
                this.isCommitting = false;
                this.onStateChanged.invoke("", "", -1);
                if (str.length() > 0) {
                    this.onCardMutated.invoke(str);
                }
            }
        }
    }

    public final void hideSoftKeyboard() {
        Object systemService = this.hostView.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.hostView.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLiveTextChanged(String rawText) {
        PinBase value;
        HashMap<String, PinNode> map;
        Double doubleOrNull;
        Task task = this.sessionTask;
        if (task == null) {
        }
        Action action = this.sessionAction;
        Pin pin = this.sessionPin;
        if (pin == null || (value = pin.getValue()) == null) {
            return;
        }
        PinNode pinNode = null;
        pinNode = null;
        switch (WhenMappings.$EnumSwitchMapping$0[this.activeWidgetKind.ordinal()]) {
            case 1:
                PinValueArea pinValueArea = value instanceof PinValueArea ? (PinValueArea) value : null;
                if (pinValueArea != null) {
                    boolean z = this.activeSubField != 2;
                    Pair<Integer, Integer> pairComputeValueAreaLiveUpdate = INSTANCE.computeValueAreaLiveUpdate(z, this.vaLocked, this.vaPendingMin, this.vaPendingMax, rawText);
                    int iIntValue = pairComputeValueAreaLiveUpdate.component1().intValue();
                    int iIntValue2 = pairComputeValueAreaLiveUpdate.component2().intValue();
                    this.vaPendingMin = iIntValue;
                    this.vaPendingMax = iIntValue2;
                    pinValueArea.setMin(iIntValue);
                    pinValueArea.setMax(this.vaPendingMax);
                    if (this.vaLocked) {
                        this.scene.refreshCard(this.activeActionId, false);
                    } else {
                        CardNode cardNode = this.scene.nodeMap.get(this.activeActionId);
                        if (cardNode != null && (map = cardNode.pinNodeMap) != null) {
                            pinNode = map.get(this.activePinId);
                        }
                        if (pinNode != null) {
                            if (z) {
                                pinNode.valueAreaMinText = String.valueOf(this.vaPendingMin);
                            } else {
                                pinNode.valueAreaMaxText = String.valueOf(this.vaPendingMax);
                            }
                        }
                        this.hostView.invalidate();
                    }
                    break;
                }
                break;
            case 2:
                String string = StringsKt.trim((CharSequence) rawText).toString();
                if (string.length() != 0 && !Intrinsics.areEqual(string, "-") && !Intrinsics.areEqual(string, ".") && !Intrinsics.areEqual(string, "-.")) {
                    if (value instanceof PinInteger) {
                        Integer intOrNull = StringsKt.toIntOrNull(string);
                        if (intOrNull != null) {
                            ((PinInteger) value).setValue(Integer.valueOf(intOrNull.intValue()));
                        }
                    } else if (value instanceof PinLong) {
                        Long longOrNull = StringsKt.toLongOrNull(string);
                        if (longOrNull != null) {
                            ((PinLong) value).setValue(Long.valueOf(longOrNull.longValue()));
                        }
                    } else if (value instanceof PinFloat) {
                        Float floatOrNull = StringsKt.toFloatOrNull(string);
                        if (floatOrNull != null) {
                            Float f = Math.abs(floatOrNull.floatValue()) <= Float.MAX_VALUE ? floatOrNull : null;
                            if (f != null) {
                                ((PinFloat) value).setValue(Float.valueOf(f.floatValue()));
                            }
                        }
                    } else if ((value instanceof PinDouble) && (doubleOrNull = StringsKt.toDoubleOrNull(string)) != null) {
                        Double d = Math.abs(doubleOrNull.doubleValue()) <= Double.MAX_VALUE ? doubleOrNull : null;
                        if (d != null) {
                            ((PinDouble) value).setValue(Double.valueOf(d.doubleValue()));
                        }
                    }
                    this.scene.refreshCard(this.activeActionId, false);
                }
                break;
            case 3:
                Pair<Integer, Integer> pointText = INSTANCE.parsePointText(rawText);
                if (pointText != null) {
                    PinPoint pinPoint = value instanceof PinPoint ? (PinPoint) value : null;
                    if (pinPoint != null) {
                        DisplayContextScope.withContextRunnable(DisplayContextScope.currentEditingContext(), new CanvasInlineEditor$$ExternalSyntheticLambda0(pinPoint, new Point(pointText.getFirst().intValue(), pointText.getSecond().intValue())));
                        this.scene.refreshCard(this.activeActionId, false);
                        break;
                    }
                }
                break;
            case 4:
                int[] areaText = INSTANCE.parseAreaText(rawText);
                if (areaText != null) {
                    PinArea pinArea = value instanceof PinArea ? (PinArea) value : null;
                    if (pinArea != null) {
                        DisplayContextScope.withContextRunnable(DisplayContextScope.currentEditingContext(), new CanvasInlineEditor$$ExternalSyntheticLambda1(pinArea, new Rect(areaText[0], areaText[1], areaText[2], areaText[3])));
                        this.scene.refreshCard(this.activeActionId, false);
                        break;
                    }
                }
                break;
            case 5:
            case 6:
                PinStringExecute pinStringExecute = value instanceof PinStringExecute ? (PinStringExecute) value : null;
                if (pinStringExecute != null) {
                    pinStringExecute.setValue(rawText);
                    this.scene.refreshCard(this.activeActionId, false);
                    break;
                }
                break;
            case 7:
                PinString pinString = value instanceof PinString ? (PinString) value : null;
                if (pinString != null) {
                    if (pinString.getSubType() == PinSubType.AUTO_PIN) {
                        if (!Objects.equals(rawText, pinString.getValue())) {
                            pinString.setValue(rawText);
                            pin.notifyValueUpdated(task);
                            MathExpressionAction mathExpressionAction = action instanceof MathExpressionAction ? (MathExpressionAction) action : null;
                            if (mathExpressionAction != null) {
                                mathExpressionAction.resetDynamicPins(task);
                            }
                        }
                    } else {
                        pinString.setValue(rawText);
                        this.scene.refreshCard(this.activeActionId, false);
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0172  */
    final void applyFinalCommit(Task task, Action action, Pin pin, String finalText) {
        Double doubleOrNull;
        PinBase value = pin.getValue();
        if (value == null) {
        }
        switch (WhenMappings.$EnumSwitchMapping$0[this.activeWidgetKind.ordinal()]) {
            case 1:
                PinValueArea pinValueArea = value instanceof PinValueArea ? (PinValueArea) value : null;
                if (pinValueArea != null) {
                    Pair<Integer, Integer> pairComputeValueAreaLiveUpdate = INSTANCE.computeValueAreaLiveUpdate(this.activeSubField != 2, this.vaLocked, this.vaPendingMin, this.vaPendingMax, finalText);
                    int iIntValue = pairComputeValueAreaLiveUpdate.component1().intValue();
                    int iIntValue2 = pairComputeValueAreaLiveUpdate.component2().intValue();
                    pinValueArea.setMin(iIntValue);
                    pinValueArea.setMax(iIntValue2);
                    if (this.vaLocked) {
                        BlueprintScene blueprintScene = this.scene;
                        String id = pin.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        blueprintScene.setValueAreaUnlocked(id, false);
                    }
                    pin.notifyValueUpdated(task);
                    break;
                }
                break;
            case 2:
                String string = StringsKt.trim((CharSequence) finalText).toString();
                if (value instanceof PinInteger) {
                    Integer intOrNull = StringsKt.toIntOrNull(string);
                    if (intOrNull != null) {
                        ((PinInteger) value).setValue(Integer.valueOf(intOrNull.intValue()));
                    } else {
                        value.reset();
                    }
                } else if (value instanceof PinLong) {
                    Long longOrNull = StringsKt.toLongOrNull(string);
                    if (longOrNull != null) {
                        ((PinLong) value).setValue(Long.valueOf(longOrNull.longValue()));
                    } else {
                        value.reset();
                    }
                } else if (value instanceof PinFloat) {
                    Float floatOrNull = StringsKt.toFloatOrNull(string);
                    if (floatOrNull == null) {
                        value.reset();
                    } else {
                        Float f = Math.abs(floatOrNull.floatValue()) <= Float.MAX_VALUE ? floatOrNull : null;
                        if (f != null) {
                            ((PinFloat) value).setValue(Float.valueOf(f.floatValue()));
                        } else {
                            value.reset();
                        }
                    }
                } else if (!(value instanceof PinDouble) || (doubleOrNull = StringsKt.toDoubleOrNull(string)) == null) {
                    value.reset();
                } else {
                    Double d = Math.abs(doubleOrNull.doubleValue()) <= Double.MAX_VALUE ? doubleOrNull : null;
                    if (d != null) {
                        ((PinDouble) value).setValue(Double.valueOf(d.doubleValue()));
                    } else {
                        value.reset();
                    }
                }
                pin.notifyValueUpdated(task);
                break;
            case 3:
                Pair<Integer, Integer> pointText = INSTANCE.parsePointText(finalText);
                PinPoint pinPoint = value instanceof PinPoint ? (PinPoint) value : null;
                if (pinPoint != null && pointText != null) {
                    DisplayContextScope.withContextRunnable(DisplayContextScope.currentEditingContext(), new CanvasInlineEditor$$ExternalSyntheticLambda2(pinPoint, new Point(pointText.getFirst().intValue(), pointText.getSecond().intValue())));
                    pin.notifyValueUpdated(task);
                }
                break;
            case 4:
                int[] areaText = INSTANCE.parseAreaText(finalText);
                PinArea pinArea = value instanceof PinArea ? (PinArea) value : null;
                if (pinArea != null && areaText != null) {
                    DisplayContextScope.withContextRunnable(DisplayContextScope.currentEditingContext(), new CanvasInlineEditor$$ExternalSyntheticLambda3(pinArea, new Rect(areaText[0], areaText[1], areaText[2], areaText[3])));
                    pin.notifyValueUpdated(task);
                }
                break;
            case 5:
            case 6:
                PinStringExecute pinStringExecute = value instanceof PinStringExecute ? (PinStringExecute) value : null;
                if (pinStringExecute != null) {
                    pinStringExecute.setValue(finalText);
                    pin.notifyValueUpdated(task);
                    break;
                }
                break;
            case 7:
                PinString pinString = value instanceof PinString ? (PinString) value : null;
                if (pinString != null) {
                    boolean zEquals = Objects.equals(finalText, pinString.getValue());
                    pinString.setValue(finalText);
                    pin.notifyValueUpdated(task);
                    if (!zEquals && pinString.getSubType() == PinSubType.AUTO_PIN) {
                        MathExpressionAction mathExpressionAction = action instanceof MathExpressionAction ? (MathExpressionAction) action : null;
                        if (mathExpressionAction != null) {
                            mathExpressionAction.resetDynamicPins(task);
                        }
                        break;
                    }
                }
                break;
        }
    }
}
