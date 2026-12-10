package top.bogey.touch_tool.ui.blueprint.engine;

import android.graphics.Point;
import android.graphics.Rect;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.list.MakeListAction;
import top.bogey.touch_tool.bean.action.map.MakeMapAction;
import top.bogey.touch_tool.bean.action.normal.ShowTextAction;
import top.bogey.touch_tool.bean.action.task.CustomStartAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinAdd;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBoolean;
import top.bogey.touch_tool.bean.pin.pin_objects.PinMap;
import top.bogey.touch_tool.bean.pin.pin_objects.PinObject;
import top.bogey.touch_tool.bean.pin.pin_objects.PinSubType;
import top.bogey.touch_tool.bean.pin.pin_objects.PinValueArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_application.PinApplication;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinIconExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinStringExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinApplications;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinList;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinMultiSelect;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinDate;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinNumber;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinPeriodic;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinTime;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinColor;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinPoint;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinScaleAble;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinTouchPath;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinNodePathString;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.pin.special_pin.AlwaysShowPin;
import top.bogey.touch_tool.bean.pin.special_pin.NotShowPin;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.utils.AppUtil;

/* JADX INFO: compiled from: CardLayoutEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 [2\u00020\u0001:\u0002Z[B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\tJ\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J \u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J \u0010\u001e\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0002J(\u0010!\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\"\u0010$\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\tH\u0002J2\u0010)\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J0\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u000200H\u0002JH\u00101\u001a\u00020\u00162\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\"0+j\b\u0012\u0004\u0012\u00020\"`-2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016H\u0002J8\u00107\u001a\u00020\u00162\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\"0+j\b\u0012\u0004\u0012\u00020\"`-2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016H\u0002Jp\u00109\u001a\u00020\u00102\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\"0+j\b\u0012\u0004\u0012\u00020\"`-2\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u00162\u0006\u0010<\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016H\u0002J(\u0010>\u001a\u00020\u00162\u0006\u0010?\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016H\u0002J8\u0010@\u001a\u00020\u00162\u0006\u0010?\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u0016H\u0002J \u0010A\u001a\u00020\u00162\u0006\u0010?\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016H\u0002JP\u0010C\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\"2\u0006\u0010D\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\u00162\u0006\u0010F\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u0016H\u0002JP\u0010G\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\"2\u0006\u0010D\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u0016H\u0002J(\u0010H\u001a\u00020\b2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\tH\u0002J8\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\b2\u0006\u0010J\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u00162\u0016\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`-H\u0002J\u0018\u0010P\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\b2\u0006\u0010R\u001a\u00020\u001bH\u0002J\u001e\u0010S\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J8\u0010T\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\"0+j\b\u0012\u0004\u0012\u00020\"`-2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J#\u0010U\u001a\u0004\u0018\u0001HV\"\u0004\b\u0000\u0010V2\f\u0010W\u001a\b\u0012\u0004\u0012\u0002HV0XH\u0002¢\u0006\u0002\u0010YR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00060\rj\u0002`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/CardLayoutEngine;", "", "measurer", "Ltop/bogey/touch_tool/ui/blueprint/engine/TextMeasurer;", "resolver", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintStringResolver;", "isValueAreaUnlocked", "Lkotlin/Function1;", "", "", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/TextMeasurer;Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintStringResolver;Lkotlin/jvm/functions/Function1;)V", "checkMsgBuilder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "layoutCard", "", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "node", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "gridSize", "", "runCheck", "layoutMemoCard", "layoutActionCard", "resolveDynamicGroupSize", "", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "isPinVisible", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "createPinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "cardNode", "resolveWidgetKind", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinWidgetKind;", "base", "Ltop/bogey/touch_tool/bean/pin/pin_objects/PinBase;", "isCustomPin", "fillSummaryAndWidgetFlags", "buildToolbarButtons", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "Lkotlin/collections/ArrayList;", "isRightAlignedButton", "kind", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonKind;", "computeVerticalStripWidth", "pins", "smallSize", "labelSize", "pad", "btnSize", "computeVerticalStripHeight", "slotSize", "layoutVerticalPinStrip", "isTop", "yStart", "stripH", "cardW", "measureNaturalWidgetWidth", "p", "measureHorizontalPinWidth", "computeHorizontalRowHeight", "rowMinH", "layoutLeftPinRow", "y", "rh", "colMaxRight", "layoutRightPinRow", "ellipsizeText", "text", "maxWidth", "textSize", "bold", "wrapMemoLines", "raw", "outLines", "truncate", "s", "maxChars", "updateNetFlags", "updateNetFlagsForVisibleList", "readScaleAbleValue", "T", "pinBase", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_scale_able/PinScaleAble;", "(Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_scale_able/PinScaleAble;)Ljava/lang/Object;", "ValueAreaSubRegion", "Companion", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CardLayoutEngine {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int EDIT_SUBFIELD_MAX = 2;
    public static final int EDIT_SUBFIELD_MIN = 1;
    public static final int EDIT_SUBFIELD_NONE = -1;
    public static final int EDIT_SUBFIELD_WHOLE = 0;
    public static final int MEMO_MIN_GRID_SIZE = 10;
    static final int MIN_CARD_GRID_WIDTH = 14;
    public static final float VALUE_AREA_FIELD_BOTTOM_PAD_GRID = 0.14f;
    public static final float VALUE_AREA_FIELD_TOP_GRID = 0.48f;
    public static final float VALUE_AREA_GAP_GRID = 0.67f;
    public static final float VALUE_AREA_HINT_TEXT_GRID = 0.8f;
    public static final float VALUE_AREA_INNER_PAD_GRID = 1.25f;
    public static final float VALUE_AREA_LOCK_DIAMETER_GRID = 2.2f;
    public static final float VALUE_AREA_MIN_FIELD_GRID = 4.4f;
    public static final float VALUE_AREA_OUTER_PAD_GRID = 0.85f;
    final StringBuilder checkMsgBuilder;
    final Function1<String, Boolean> isValueAreaUnlocked;
    final TextMeasurer measurer;
    final BlueprintStringResolver resolver;

    /* JADX INFO: compiled from: CardLayoutEngine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/CardLayoutEngine$ValueAreaSubRegion;", "", "<init>", "(Ljava/lang/String;I)V", "MIN_FIELD", "LOCK_BUTTON", "MAX_FIELD", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public enum ValueAreaSubRegion {
        MIN_FIELD,
        LOCK_BUTTON,
        MAX_FIELD;

        static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ValueAreaSubRegion> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CardLayoutEngine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 0)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[Action.ExpandType.values().length];
            try {
                iArr[Action.ExpandType.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Action.ExpandType.HALF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Action.ExpandType.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PinSubType.values().length];
            try {
                iArr2[PinSubType.URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PinSubType.SHORTCUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PinSubType.TASK_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PinSubType.ALL_TASK_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[CardKind.values().length];
            try {
                iArr3[CardKind.CUSTOM_IO.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[CardKind.DYNAMIC_PARAMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[CardKind.INPUT_CONFIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[CardKind.EXECUTE_CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[CardKind.CREATE_LIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[CardKind.DYNAMIC_PINS.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[PinWidgetKind.values().length];
            try {
                iArr4[PinWidgetKind.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[PinWidgetKind.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[PinWidgetKind.SELECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[PinWidgetKind.MULTI_SELECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[PinWidgetKind.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[PinWidgetKind.TOUCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[PinWidgetKind.APP.ordinal()] = 7;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[PinWidgetKind.APPS.ordinal()] = 8;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[PinWidgetKind.COLOR.ordinal()] = 9;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[PinWidgetKind.VALUE_AREA.ordinal()] = 10;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CardLayoutEngine(TextMeasurer measurer, BlueprintStringResolver resolver, Function1<String, Boolean> isValueAreaUnlocked) {
        Intrinsics.checkNotNullParameter(measurer, "measurer");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(isValueAreaUnlocked, "isValueAreaUnlocked");
        this.measurer = measurer;
        this.resolver = resolver;
        this.isValueAreaUnlocked = isValueAreaUnlocked;
        this.checkMsgBuilder = new StringBuilder(64);
    }

    public /* synthetic */ CardLayoutEngine(TextMeasurer textMeasurer, BlueprintStringResolver blueprintStringResolver, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textMeasurer, blueprintStringResolver, (i & 4) != 0 ? new CardLayoutEngine$$ExternalSyntheticLambda0() : function1);
    }

    /* JADX INFO: compiled from: CardLayoutEngine.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bJ\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bJ&\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/CardLayoutEngine$Companion;", "", "<init>", "()V", "MEMO_MIN_GRID_SIZE", "", "MIN_CARD_GRID_WIDTH", "VALUE_AREA_GAP_GRID", "", "VALUE_AREA_LOCK_DIAMETER_GRID", "VALUE_AREA_OUTER_PAD_GRID", "VALUE_AREA_INNER_PAD_GRID", "VALUE_AREA_MIN_FIELD_GRID", "VALUE_AREA_FIELD_TOP_GRID", "VALUE_AREA_FIELD_BOTTOM_PAD_GRID", "VALUE_AREA_HINT_TEXT_GRID", "EDIT_SUBFIELD_NONE", "EDIT_SUBFIELD_WHOLE", "EDIT_SUBFIELD_MIN", "EDIT_SUBFIELD_MAX", "computeValueAreaFieldWidth", "boxWidth", "gridSize", "hitTestValueAreaSubRegion", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardLayoutEngine$ValueAreaSubRegion;", "widgetLocalRect", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "localX", "computeInlineEditLocalRect", "", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "subField", "out", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class Companion {

        /* JADX INFO: compiled from: CardLayoutEngine.kt */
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
                    iArr[PinWidgetKind.EXECUTE_ICON.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PinWidgetKind.NUMBER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PinWidgetKind.STRING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[PinWidgetKind.POINT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[PinWidgetKind.AREA.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[PinWidgetKind.EXECUTE_STRING.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        Companion() {
        }

        public final float computeValueAreaFieldWidth(float boxWidth, float gridSize) {
            return Math.max(gridSize * 2.0f, (boxWidth - (0.67f * gridSize)) * 0.5f);
        }

        public final ValueAreaSubRegion hitTestValueAreaSubRegion(BoxF widgetLocalRect, float localX, float gridSize) {
            Intrinsics.checkNotNullParameter(widgetLocalRect, "widgetLocalRect");
            float fComputeValueAreaFieldWidth = widgetLocalRect.left + computeValueAreaFieldWidth(widgetLocalRect.getWidth(), gridSize) + (0.67f * gridSize * 0.5f);
            if (Math.abs(localX - fComputeValueAreaFieldWidth) <= gridSize * 1.1800001f) {
                return ValueAreaSubRegion.LOCK_BUTTON;
            }
            if (localX < fComputeValueAreaFieldWidth) {
                return ValueAreaSubRegion.MIN_FIELD;
            }
            return ValueAreaSubRegion.MAX_FIELD;
        }

        public final boolean computeInlineEditLocalRect(PinNode pinNode, int subField, float gridSize, BoxF out) {
            float f;
            float f2;
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            Intrinsics.checkNotNullParameter(out, "out");
            BoxF boxF = pinNode.widgetLocalRect;
            if (boxF.isEmpty()) {
                return false;
            }
            switch (WhenMappings.$EnumSwitchMapping$0[pinNode.widgetKind.ordinal()]) {
                case 1:
                    float f3 = 0.67f * gridSize;
                    float fComputeValueAreaFieldWidth = computeValueAreaFieldWidth(boxF.getWidth(), gridSize);
                    float f4 = boxF.top + (0.48f * gridSize);
                    float f5 = boxF.bottom - (0.14f * gridSize);
                    float f6 = 0.85f * gridSize;
                    float f7 = 1.25f * gridSize;
                    float f8 = f4 + (0.8f * gridSize * 0.42f);
                    float f9 = 0.15f * gridSize;
                    if (subField == 2) {
                        float f10 = boxF.left + fComputeValueAreaFieldWidth + f3;
                        f2 = (f7 + f10) - f9;
                        f = ((f10 + fComputeValueAreaFieldWidth) - f6) + f9;
                    } else {
                        float f11 = (boxF.left + f6) - f9;
                        f = ((boxF.left + fComputeValueAreaFieldWidth) - f7) + f9;
                        f2 = f11;
                    }
                    out.set(f2, f8, Math.max(f2 + gridSize, f), Math.max(gridSize + f8, f5));
                    break;
                case 2:
                    float f12 = boxF.left + (1.95f * gridSize);
                    out.set(f12, boxF.top, Math.max(f12 + gridSize, boxF.right - (gridSize * 0.35f)), boxF.bottom);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    float f13 = 0.45f * gridSize;
                    float f14 = boxF.left + f13;
                    out.set(f14, boxF.top, Math.max(gridSize + f14, boxF.right - f13), boxF.bottom);
                    break;
                default:
                    return false;
            }
            return true;
        }
    }

    public static /* synthetic */ void layoutCard$default(CardLayoutEngine cardLayoutEngine, Task task, CardNode cardNode, float f, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        cardLayoutEngine.layoutCard(task, cardNode, f, z);
    }

    public final void layoutCard(Task task, CardNode node, float gridSize, boolean runCheck) {
        String upperCase;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(node, "node");
        Action action = node.action;
        node.locked = action.isLocked();
        Action.ExpandType expandType = action.getExpandType();
        if (expandType == null) {
            expandType = Action.ExpandType.FULL;
        }
        node.expandType = expandType;
        node.title = this.resolver.getActionTitle(action);
        String description = action.getDescription();
        String string = "";
        if (description == null) {
            description = "";
        }
        node.description = description;
        node.iconResId = this.resolver.getActionIcon(action);
        node.posText = action.getPos().x + "," + action.getPos().y;
        if (node.kind == CardKind.EXECUTE_CUSTOM) {
            upperCase = node.title.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = "";
        }
        node.watermarkText = upperCase;
        node.ellipsizedTitle = "";
        node.ellipsizedDescription = "";
        node.ellipsizedError = "";
        node.memoLines.clear();
        node.buttons.clear();
        node.topPins.clear();
        node.bottomPins.clear();
        node.leftPins.clear();
        node.rightPins.clear();
        node.pinNodeMap.clear();
        if (runCheck) {
            this.checkMsgBuilder.setLength(0);
            node.errorSeverity = this.resolver.checkAction(task, action, this.checkMsgBuilder);
            if (node.errorSeverity > 0) {
                string = this.checkMsgBuilder.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            node.errorText = string;
        }
        if (node.kind == CardKind.SHOW_TEXT) {
            layoutMemoCard(node, gridSize);
        } else {
            layoutActionCard(task, node, gridSize);
        }
        node.layoutDirty = false;
        node.renderVersion++;
    }

    final void layoutMemoCard(CardNode node, float gridSize) {
        float fMax;
        float fMax2;
        float f = 0.67f * gridSize;
        float f2 = 3.0f * gridSize;
        Action action = node.action;
        ShowTextAction showTextAction = action instanceof ShowTextAction ? (ShowTextAction) action : null;
        Point size = showTextAction != null ? showTextAction.getSize() : null;
        float f3 = 1.33f * gridSize;
        float f4 = 10 * gridSize;
        float fMax3 = Math.max(f4, 13.0f * gridSize);
        if (size != null && size.x > 0) {
            fMax = Math.max(10, size.x) * gridSize;
        } else {
            fMax = Math.max(fMax3, Math.min(28.0f * gridSize, (node.description.length() == 0 ? 0.0f : this.measurer.measureWidth(node.description, f3, false)) + (f * 2.0f)));
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(((float) Math.ceil(fMax / gridSize)) * gridSize, f4);
        wrapMemoLines(node.description, Math.max(4.0f * gridSize, fCoerceAtLeast - (2.0f * f)), f3, node.memoLines);
        float fMax4 = Math.max(f2, (Math.max(1, node.memoLines.size()) * gridSize * 1.75f) + (1.2f * f));
        float f5 = f2 + fMax4 + f2;
        if (size != null && size.y > 0) {
            fMax2 = Math.max(f4, size.y * gridSize);
        } else {
            fMax2 = Math.max(f4, f5);
        }
        node.descTop = f2;
        float f6 = fMax2 - f2;
        node.descHeight = Math.min(fMax4, Math.max(2.5f * gridSize, f6 - f));
        float f7 = fCoerceAtLeast - f2;
        CardButtonHit cardButtonHit = new CardButtonHit(CardButtonKind.REMOVE, null, null, false, false, 30, null);
        float f8 = f2 + 0.0f;
        cardButtonHit.localRect.set(f7, 0.0f, f7 + f2, f8);
        cardButtonHit.confirmDelete = node.deleteConfirmUntilMs > 0;
        node.buttons.add(cardButtonHit);
        float f9 = f7 - f2;
        CardButtonHit cardButtonHit2 = new CardButtonHit(CardButtonKind.COPY, null, null, false, false, 30, null);
        cardButtonHit2.localRect.set(f9, 0.0f, f9 + f2, f8);
        node.buttons.add(cardButtonHit2);
        float f10 = f9 - f2;
        CardButtonHit cardButtonHit3 = new CardButtonHit(CardButtonKind.LOCK, null, null, node.locked, false, 22, null);
        cardButtonHit3.localRect.set(f10, 0.0f, f2 + f10, f8);
        node.buttons.add(cardButtonHit3);
        CardButtonHit cardButtonHit4 = new CardButtonHit(CardButtonKind.RESIZE_MEMO, null, null, false, false, 30, null);
        cardButtonHit4.localRect.set(f7, f6, fCoerceAtLeast, fMax2);
        node.buttons.add(cardButtonHit4);
        float f11 = node.action.getPos().x * gridSize;
        float f12 = node.action.getPos().y * gridSize;
        node.worldRect.set(f11, f12, fCoerceAtLeast + f11, fMax2 + f12);
    }

    final void layoutActionCard(Task task, CardNode node, float gridSize) {
        String str;
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float fMax;
        float f6;
        float fMax2;
        List<Pin> list;
        int i;
        float f7;
        CardLayoutEngine cardLayoutEngine = this;
        Action action = node.action;
        float f8 = gridSize * 0.67f;
        float f9 = gridSize * 3.0f;
        float f10 = gridSize * 1.5f;
        float f11 = gridSize * 2.0f;
        float f12 = gridSize * 1.33f;
        float f13 = gridSize * 1.15f;
        float f14 = gridSize * 1.0f;
        float f15 = gridSize * 0.92f;
        int iResolveDynamicGroupSize = cardLayoutEngine.resolveDynamicGroupSize(action);
        List<Pin> pins = action.getPins();
        int size = pins.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            Pin pin = pins.get(i2);
            if (pin == null) {
                list = pins;
                i = size;
                f7 = f13;
            } else {
                boolean zIsPinVisible = cardLayoutEngine.isPinVisible(task, action, pin);
                list = pins;
                PinNode pinNodeCreatePinNode = cardLayoutEngine.createPinNode(task, node, pin, cardLayoutEngine.resolver);
                i = size;
                f7 = f13;
                node.pinNodeMap.put(pin.getId(), pinNodeCreatePinNode);
                if (zIsPinVisible) {
                    if (pin.isVertical()) {
                        if (pin.isOut()) {
                            node.bottomPins.add(pinNodeCreatePinNode);
                        } else {
                            node.topPins.add(pinNodeCreatePinNode);
                        }
                    } else if (pin.isOut()) {
                        node.rightPins.add(pinNodeCreatePinNode);
                    } else {
                        if (node.kind == CardKind.DYNAMIC_PINS && iResolveDynamicGroupSize > 1 && pin.isDynamic()) {
                            i3++;
                            if (i3 % iResolveDynamicGroupSize == 0) {
                                pinNodeCreatePinNode.groupBreakAfter = true;
                            }
                        }
                        node.leftPins.add(pinNodeCreatePinNode);
                    }
                }
            }
            i2++;
            pins = list;
            size = i;
            f13 = f7;
        }
        float f16 = f13;
        float fMeasureWidth = f8 + cardLayoutEngine.measurer.measureWidth(node.title, f12, false) + f9 + (gridSize * 0.5f);
        float f17 = f14;
        float fComputeVerticalStripWidth = computeVerticalStripWidth(node.topPins, gridSize, f14, f15, f8, f9);
        float fComputeVerticalStripWidth2 = computeVerticalStripWidth(node.bottomPins, gridSize, f17, f15, f8, f9);
        ArrayList<CardButtonHit> arrayListBuildToolbarButtons = cardLayoutEngine.buildToolbarButtons(task, node, action);
        int size2 = arrayListBuildToolbarButtons.size();
        int i4 = 0;
        float f18 = 0.0f;
        while (true) {
            str = "get(...)";
            if (i4 >= size2) {
                break;
            }
            CardButtonHit cardButtonHit = arrayListBuildToolbarButtons.get(i4);
            Intrinsics.checkNotNullExpressionValue(cardButtonHit, "get(...)");
            CardButtonHit cardButtonHit2 = cardButtonHit;
            if (cardButtonHit2.kind == CardButtonKind.KEY_TYPE || cardButtonHit2.kind == CardButtonKind.VALUE_TYPE) {
                f6 = f17;
                fMax2 = Math.max(f9, cardLayoutEngine.measurer.measureWidth(cardButtonHit2.label, f6, false) + (gridSize * 1.2f));
            } else {
                f6 = f17;
                fMax2 = f9;
            }
            f18 += fMax2;
            i4++;
            size2 = size2;
            f17 = f6;
        }
        float f19 = f17;
        int size3 = node.leftPins.size();
        int i5 = 0;
        float f20 = 0.0f;
        while (i5 < size3) {
            PinNode pinNode = node.leftPins.get(i5);
            Intrinsics.checkNotNullExpressionValue(pinNode, str);
            String str2 = str;
            Action action2 = action;
            float f21 = f18;
            int i6 = i5;
            int i7 = size3;
            ArrayList<CardButtonHit> arrayList = arrayListBuildToolbarButtons;
            float f22 = fComputeVerticalStripWidth2;
            float fMeasureHorizontalPinWidth = measureHorizontalPinWidth(pinNode, gridSize, f19, f10, f9, f8);
            if (fMeasureHorizontalPinWidth > f20) {
                f20 = fMeasureHorizontalPinWidth;
            }
            i5 = i6 + 1;
            str = str2;
            size3 = i7;
            action = action2;
            f18 = f21;
            arrayListBuildToolbarButtons = arrayList;
            fComputeVerticalStripWidth2 = f22;
        }
        String str3 = str;
        float f23 = f18;
        ArrayList<CardButtonHit> arrayList2 = arrayListBuildToolbarButtons;
        float f24 = fComputeVerticalStripWidth2;
        Action action3 = action;
        int size4 = node.rightPins.size();
        float f25 = 0.0f;
        int i8 = 0;
        while (i8 < size4) {
            PinNode pinNode2 = node.rightPins.get(i8);
            Intrinsics.checkNotNullExpressionValue(pinNode2, str3);
            int i9 = i8;
            int i10 = size4;
            float fMeasureHorizontalPinWidth2 = measureHorizontalPinWidth(pinNode2, gridSize, f19, f10, f9, f8);
            if (fMeasureHorizontalPinWidth2 > f25) {
                f25 = fMeasureHorizontalPinWidth2;
            }
            i8 = i9 + 1;
            size4 = i10;
        }
        float f26 = (f20 <= 0.0f || f25 <= 0.0f) ? 0.0f : f8;
        float fCeil = ((float) Math.ceil(Math.max(14 * gridSize, Math.max(Math.max(fMeasureWidth, f23), Math.max(Math.max(fComputeVerticalStripWidth, f24), Math.max((f20 + f26) + f25, Math.max(node.description.length() == 0 ? 0.0f : cardLayoutEngine.measurer.measureWidth(node.description, f16, false) + (f8 * 2.5f), (node.errorSeverity <= 0 || node.errorText.length() == 0) ? 0.0f : cardLayoutEngine.measurer.measureWidth(node.errorText, f16, false) + (2.5f * f8)))))) / gridSize)) * gridSize;
        node.ellipsizedTitle = cardLayoutEngine.ellipsizeText(node.title, Math.max(f9, ((fCeil - f8) - f9) - (0.25f * gridSize)), f12, false);
        node.lod1EllipsizedTitle = cardLayoutEngine.ellipsizeText(node.title, Math.max(10.0f, fCeil - f10), 1.95f * gridSize, false);
        String strEllipsizeText = "";
        node.ellipsizedDescription = node.description.length() == 0 ? "" : cardLayoutEngine.ellipsizeText(node.description, Math.max(gridSize * 4.0f, fCeil - (f8 * 2.0f)), f16, false);
        if (node.errorSeverity <= 0 || node.errorText.length() == 0) {
            z = false;
        } else {
            z = false;
            strEllipsizeText = cardLayoutEngine.ellipsizeText(node.errorText, Math.max(gridSize * 4.0f, fCeil - (2.0f * f8)), f16, false);
        }
        node.ellipsizedError = strEllipsizeText;
        float f27 = 0.0f;
        if (node.topPins.isEmpty()) {
            f = f19;
            f2 = f10;
            f3 = f9;
        } else {
            float fComputeVerticalStripHeight = cardLayoutEngine.computeVerticalStripHeight(node.topPins, gridSize, f10, f9);
            f = f19;
            f2 = f10;
            f3 = f9;
            layoutVerticalPinStrip(node.topPins, true, 0.0f, fComputeVerticalStripHeight, fCeil, gridSize, f8, f, f15, f2, f3);
            f27 = fComputeVerticalStripHeight + 0.0f;
        }
        float f28 = f27;
        float fMax3 = Math.max(f3, f3);
        node.headerTop = f28;
        node.headerHeight = fMax3;
        CardButtonHit cardButtonHit3 = new CardButtonHit(CardButtonKind.EDIT_DESC, null, null, false, false, 30, null);
        float f29 = fCeil;
        cardButtonHit3.localRect.set(f29 - f3, ((fMax3 - f3) * 0.5f) + f28, f29, ((fMax3 + f3) * 0.5f) + f28);
        node.buttons.add(cardButtonHit3);
        float f30 = f28 + fMax3;
        if (node.description.length() > 0) {
            node.descTop = f30;
            f4 = f11;
            node.descHeight = f4;
            f30 += f4;
        } else {
            f4 = 0.0f;
            node.descTop = f30;
            node.descHeight = 0.0f;
        }
        int size5 = arrayList2.size() - 1;
        float f31 = f29;
        while (-1 < size5) {
            ArrayList<CardButtonHit> arrayList3 = arrayList2;
            CardButtonHit cardButtonHit4 = arrayList3.get(size5);
            Intrinsics.checkNotNullExpressionValue(cardButtonHit4, str3);
            CardButtonHit cardButtonHit5 = cardButtonHit4;
            if (cardLayoutEngine.isRightAlignedButton(cardButtonHit5.kind)) {
                f31 -= f3;
                cardButtonHit5.localRect.set(f31, f30, f31 + f3, f30 + f3);
                node.buttons.add(cardButtonHit5);
            }
            size5--;
            arrayList2 = arrayList3;
        }
        ArrayList<CardButtonHit> arrayList4 = arrayList2;
        float f32 = 0.0f;
        int i11 = 0;
        for (int size6 = arrayList4.size(); i11 < size6; size6 = size6) {
            CardButtonHit cardButtonHit6 = arrayList4.get(i11);
            Intrinsics.checkNotNullExpressionValue(cardButtonHit6, str3);
            CardButtonHit cardButtonHit7 = cardButtonHit6;
            if (cardLayoutEngine.isRightAlignedButton(cardButtonHit7.kind)) {
                f5 = f;
            } else {
                if (cardButtonHit7.kind == CardButtonKind.KEY_TYPE || cardButtonHit7.kind == CardButtonKind.VALUE_TYPE) {
                    f5 = f;
                    fMax = Math.max(f3, cardLayoutEngine.measurer.measureWidth(cardButtonHit7.label, f5, false) + (gridSize * 1.2f));
                } else {
                    fMax = f3;
                    f5 = f;
                }
                float f33 = fMax + f32;
                cardButtonHit7.localRect.set(f32, f30, f33, f30 + f3);
                node.buttons.add(cardButtonHit7);
                f32 = f33;
            }
            i11++;
            f = f5;
        }
        float f34 = gridSize;
        float f35 = f;
        float f36 = f30 + f3;
        int size7 = node.leftPins.size();
        float f37 = f36;
        int i12 = 0;
        while (i12 < size7) {
            PinNode pinNode3 = node.leftPins.get(i12);
            Intrinsics.checkNotNullExpressionValue(pinNode3, str3);
            PinNode pinNode4 = pinNode3;
            float fComputeHorizontalRowHeight = cardLayoutEngine.computeHorizontalRowHeight(pinNode4, f34, f3);
            float f38 = f36;
            float f39 = f4;
            int i13 = i12;
            int i14 = size7;
            String str4 = str3;
            float f40 = f34;
            float f41 = f35;
            float f42 = f29;
            layoutLeftPinRow(pinNode4, f37, fComputeHorizontalRowHeight, f29 - (f26 * 0.5f), gridSize, f2, f3, f35, f8);
            f37 += fComputeHorizontalRowHeight;
            if (pinNode4.groupBreakAfter && i13 < node.leftPins.size() - 1) {
                f37 += 0.35f * f40;
            }
            i12 = i13 + 1;
            cardLayoutEngine = this;
            f34 = f40;
            size7 = i14;
            f36 = f38;
            str3 = str4;
            f35 = f41;
            f29 = f42;
            f4 = f39;
        }
        float f43 = f35;
        float f44 = f29;
        float f45 = f4;
        String str5 = str3;
        float f46 = f37;
        float f47 = f34;
        int size8 = node.rightPins.size();
        float f48 = f36;
        int i15 = 0;
        while (i15 < size8) {
            PinNode pinNode5 = node.rightPins.get(i15);
            String str6 = str5;
            Intrinsics.checkNotNullExpressionValue(pinNode5, str6);
            PinNode pinNode6 = pinNode5;
            float fComputeHorizontalRowHeight2 = computeHorizontalRowHeight(pinNode6, f47, f3);
            layoutRightPinRow(pinNode6, f48, fComputeHorizontalRowHeight2, f44, gridSize, f2, f3, f43, f8);
            f48 += fComputeHorizontalRowHeight2;
            i15++;
            size8 = size8;
            str5 = str6;
            f3 = f3;
        }
        float f49 = f3;
        float fMax4 = Math.max(f46, f48);
        if (node.errorSeverity > 0 && node.errorText.length() > 0) {
            node.errorTop = fMax4;
            node.errorHeight = f45;
            fMax4 += f45;
        } else {
            node.errorTop = 0.0f;
            node.errorHeight = 0.0f;
        }
        float f50 = fMax4;
        if (!node.bottomPins.isEmpty()) {
            float f51 = f2;
            float fComputeVerticalStripHeight2 = computeVerticalStripHeight(node.bottomPins, f47, f51, f49);
            layoutVerticalPinStrip(node.bottomPins, false, f50, fComputeVerticalStripHeight2, f44, gridSize, f8, f43, f15, f51, f49);
            f50 += fComputeVerticalStripHeight2;
        } else if (node.errorHeight <= 0.0f) {
            f50 += f8 * 0.5f;
        }
        float f52 = action3.getPos().x * f47;
        float f53 = action3.getPos().y * f47;
        node.worldRect.set(f52, f53, f52 + f44, Math.max(f50 + f53, (6.0f * f47) + f53));
        updateNetFlags(task, node, gridSize);
    }

    final int resolveDynamicGroupSize(Action action) {
        List<Pin> pins = action.getPins();
        int size = pins.size();
        for (int i = 0; i < size; i++) {
            PinBase value = pins.get(i).getValue();
            if (value instanceof PinAdd) {
                return Math.max(1, ((PinAdd) value).getPins().size());
            }
        }
        return 1;
    }

    final boolean isPinVisible(Task task, Action action, Pin pin) {
        if (pin instanceof AlwaysShowPin) {
            return true;
        }
        if ((pin instanceof NotShowPin) || !pin.showAble(task)) {
            return false;
        }
        Action.ExpandType expandType = action.getExpandType();
        int i = expandType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[expandType.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return true;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return pin.isLinked();
            }
            if (pin.isLinked() || !pin.isHide()) {
                return true;
            }
        } else if (pin.isLinked() || !pin.isHide()) {
            return true;
        }
        return false;
    }

    final PinNode createPinNode(Task task, CardNode cardNode, Pin pin, BlueprintStringResolver resolver) {
        SlotShape slotShape;
        PinBase value = pin.getValue();
        boolean z = false;
        boolean z2 = (cardNode.kind == CardKind.CUSTOM_IO || cardNode.kind == CardKind.DYNAMIC_PARAMS || cardNode.kind == CardKind.INPUT_CONFIG) && pin.isDynamic();
        if (pin.isVertical() || (value instanceof PinExecute)) {
            slotShape = SlotShape.EXECUTE_SHIELD;
        } else if (value instanceof PinMap) {
            slotShape = SlotShape.MAP_SPLIT;
        } else if ((value instanceof PinList) || (value instanceof PinApplications)) {
            slotShape = SlotShape.LIST_BOX;
        } else {
            slotShape = SlotShape.NORMAL_CIRCLE;
        }
        PinWidgetKind pinWidgetKindResolveWidgetKind = resolveWidgetKind(pin, value, z2);
        String id = pin.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        PinNode pinNode = new PinNode(pin, id, pin.isOut(), pin.isVertical(), pin.isDynamic(), z2, slotShape, pinWidgetKindResolveWidgetKind);
        String pinTitle = resolver.getPinTitle(pin);
        if (pinTitle.length() == 0 && pin.isVertical()) {
            pinTitle = resolver.getExecuteDefaultTitle();
        }
        pinNode.title = pinTitle;
        pinNode.isLinked = pin.isLinked();
        pinNode.pinColorKey = PinColorKeyUtil.INSTANCE.resolvePrimaryColorKey(pin);
        pinNode.secondaryColorKey = PinColorKeyUtil.INSTANCE.resolveSecondaryColorKey(pin);
        pinNode.hasRemoveButton = pin.isDynamic();
        if (!pin.isOut() && !pin.isVertical() && (value instanceof PinObject) && !pin.isLinked() && !z2) {
            z = true;
        }
        pinNode.hasCopyButton = z;
        pinNode.hasInsertButton = z && (value instanceof top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString) && !(value instanceof top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect);
        fillSummaryAndWidgetFlags(task, cardNode, pinNode, value, resolver);
        return pinNode;
    }

    final PinWidgetKind resolveWidgetKind(Pin pin, PinBase base, boolean isCustomPin) {
        if (isCustomPin) {
            return PinWidgetKind.CUSTOM_PIN;
        }
        if (!pin.isOut() && pin.isLinked()) {
            return PinWidgetKind.NONE;
        }
        if (pin.isOut() && !(pin instanceof AlwaysShowPin)) {
            return PinWidgetKind.NONE;
        }
        if (base == null) {
            return PinWidgetKind.NONE;
        }
        if (base instanceof PinAdd) {
            return PinWidgetKind.ADD;
        }
        if (base instanceof PinBoolean) {
            return PinWidgetKind.BOOLEAN;
        }
        if (base instanceof PinSingleSelect) {
            return PinWidgetKind.SELECT;
        }
        if (base instanceof PinMultiSelect) {
            return PinWidgetKind.MULTI_SELECT;
        }
        if (base instanceof PinValueArea) {
            return PinWidgetKind.VALUE_AREA;
        }
        if (base instanceof PinPoint) {
            return PinWidgetKind.POINT;
        }
        if (base instanceof PinArea) {
            return PinWidgetKind.AREA;
        }
        if (base instanceof PinColor) {
            return PinWidgetKind.COLOR;
        }
        if (base instanceof PinImage) {
            return PinWidgetKind.IMAGE;
        }
        if (base instanceof PinTouchPath) {
            return PinWidgetKind.TOUCH;
        }
        if (base instanceof PinApplication) {
            return PinWidgetKind.APP;
        }
        if (base instanceof PinApplications) {
            return PinWidgetKind.APPS;
        }
        if (base instanceof PinIconExecute) {
            return PinWidgetKind.EXECUTE_ICON;
        }
        if (base instanceof PinStringExecute) {
            return PinWidgetKind.EXECUTE_STRING;
        }
        if (base instanceof PinNumber) {
            return PinWidgetKind.NUMBER;
        }
        return base instanceof PinString ? PinWidgetKind.STRING : PinWidgetKind.NONE;
    }

    final void fillSummaryAndWidgetFlags(Task task, CardNode cardNode, PinNode node, PinBase base, BlueprintStringResolver resolver) {
        String strTruncate;
        String string;
        String colorString;
        String str;
        if (node.isCustomPin) {
            node.summary = resolver.getPinTypeDisplayName(base);
            node.hasValueHighlight = true;
            return;
        }
        if (node.widgetKind == PinWidgetKind.NONE) {
            node.summary = "";
            return;
        }
        if (base instanceof PinAdd) {
            node.summary = "+";
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinBoolean) {
            PinBoolean pinBoolean = (PinBoolean) base;
            node.boolValue = pinBoolean.getValue();
            node.summary = resolver.getBoolText(pinBoolean.getValue());
            return;
        }
        if (base instanceof PinSingleSelect) {
            String value = ((PinSingleSelect) base).getValue();
            node.summary = truncate(value != null ? value : "", 16);
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinMultiSelect) {
            String string2 = ((PinMultiSelect) base).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            String strReplace$default = string2.replace('\n', (char) 12289);
            node.summary = strReplace$default.length() != 0 ? truncate(strReplace$default, 18) : "...";
            node.hasValueHighlight = true;
            return;
        }
        boolean z = false;
        if (base instanceof PinValueArea) {
            PinValueArea pinValueArea = (PinValueArea) base;
            node.summary = pinValueArea.getMin() + "~" + pinValueArea.getMax();
            node.valueAreaMinText = String.valueOf(pinValueArea.getMin());
            node.valueAreaMaxText = String.valueOf(pinValueArea.getMax());
            if (pinValueArea.getMin() == pinValueArea.getMax() && !this.isValueAreaUnlocked.invoke(node.pinId).booleanValue()) {
                z = true;
            }
            node.valueAreaLocked = z;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinPoint) {
            Point point = (Point) readScaleAbleValue((PinScaleAble) base);
            node.summary = point != null ? point.x + "," + point.y : "0,0";
            node.hasPickerIcon = true;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinArea) {
            Rect rect = (Rect) readScaleAbleValue((PinScaleAble) base);
            if (rect != null) {
                str = rect.left + "," + rect.top + "," + rect.right + "," + rect.bottom;
            } else {
                str = "0,0,0,0";
            }
            node.summary = str;
            node.hasPickerIcon = true;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinColor) {
            PinColor.ColorInfo colorInfo = (PinColor.ColorInfo) readScaleAbleValue((PinScaleAble) base);
            node.colorPreviewInt = colorInfo != null ? colorInfo.getColor() : 0;
            if (colorInfo == null || (colorString = colorInfo.getColorString()) == null) {
                colorString = "(0,0,0)";
            }
            node.summary = colorString;
            node.hasPickerIcon = true;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinImage) {
            node.summary = ((PinImage) base).hasImageData() ? "" : resolver.getPickImageText();
            node.hasPickerIcon = true;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinTouchPath) {
            List<PinTouchPath.PathPart> pathParts = ((PinTouchPath) base).getPathParts();
            node.summary = resolver.getTouchText(!(pathParts == null || pathParts.isEmpty()));
            node.hasPickerIcon = true;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinApplication) {
            String packageName = ((PinApplication) base).getPackageName();
            String str2 = packageName;
            if (str2 == null || str2.length() == 0) {
                packageName = resolver.getAppEmptyText();
            }
            node.summary = packageName;
            node.hasPickerIcon = true;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinApplications) {
            PinApplications pinApplications = (PinApplications) base;
            node.summary = pinApplications.isEmpty() ? resolver.getAppEmptyText() : String.valueOf(pinApplications.size());
            node.hasPickerIcon = true;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinIconExecute) {
            String value2 = ((PinIconExecute) base).getValue();
            node.summary = truncate(value2 != null ? value2 : "", 12);
            node.hasPickerIcon = true;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinStringExecute) {
            String value3 = ((PinStringExecute) base).getValue();
            node.summary = truncate(value3 != null ? value3 : "", 14);
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinDate) {
            Long value4 = ((PinDate) base).getValue();
            node.summary = resolver.formatDate(value4 != null ? value4.longValue() : 0L);
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinTime) {
            Long value5 = ((PinTime) base).getValue();
            node.summary = resolver.formatTime(value5 != null ? value5.longValue() : 0L);
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinPeriodic) {
            Long value6 = ((PinPeriodic) base).getValue();
            node.summary = resolver.formatDuration(value6 != null ? value6.longValue() : 0L);
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinNumber) {
            Number value7 = ((PinNumber) base).getValue();
            if (value7 == null || (string = value7.toString()) == null) {
                string = "0";
            }
            node.summary = truncate(string, 14);
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinNodePathString) {
            PinNodePathString pinNodePathString = (PinNodePathString) base;
            String simpleValue = pinNodePathString.getSimpleValue();
            Intrinsics.checkNotNullExpressionValue(simpleValue, "getSimpleValue(...)");
            node.summary = truncate(simpleValue, 16);
            node.hasPickerIcon = pinNodePathString.getSubType() == PinSubType.NODE_PATH || pinNodePathString.getSubType() == PinSubType.NODE_PATH_TEXT;
            node.hasValueHighlight = true;
            return;
        }
        if (base instanceof PinString) {
            PinString pinString = (PinString) base;
            PinSubType subType = pinString.getSubType();
            int i = subType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[subType.ordinal()];
            if (i == 1) {
                strTruncate = "tt://...";
            } else if (i == 2) {
                strTruncate = "Shortcut";
            } else if (i == 3 || i == 4) {
                String executeTaskTitle = resolver.getExecuteTaskTitle(task, pinString.getValue());
                strTruncate = truncate(executeTaskTitle.length() != 0 ? executeTaskTitle : "...", 16);
            } else {
                String value8 = pinString.getValue();
                strTruncate = truncate(value8 != null ? value8 : "", 18);
            }
            node.summary = strTruncate;
            node.hasPickerIcon = pinString.getSubType() == PinSubType.URL || pinString.getSubType() == PinSubType.SHORTCUT || pinString.getSubType() == PinSubType.RINGTONE || pinString.getSubType() == PinSubType.TASK_ID || pinString.getSubType() == PinSubType.ALL_TASK_ID || pinString.getSubType() == PinSubType.FILE_CONTENT;
            node.hasValueHighlight = true;
        }
    }

    final ArrayList<CardButtonHit> buildToolbarButtons(Task task, CardNode node, Action action) {
        ArrayList<CardButtonHit> arrayList = new ArrayList<>(8);
        switch (WhenMappings.$EnumSwitchMapping$2[node.kind.ordinal()]) {
            case 1:
                arrayList.add(new CardButtonHit(CardButtonKind.ADD_PARAM, null, null, false, false, 30, null));
                arrayList.add(new CardButtonHit(CardButtonKind.ADD_EXEC, null, null, false, false, 30, null));
                arrayList.add(new CardButtonHit(CardButtonKind.INSPECTOR, null, null, false, false, 30, null));
                break;
            case 2:
                arrayList.add(new CardButtonHit(CardButtonKind.EXPAND, null, null, false, false, 30, null));
                arrayList.add(new CardButtonHit(CardButtonKind.ADD_PARAM, null, null, false, false, 30, null));
                arrayList.add(new CardButtonHit(CardButtonKind.INSPECTOR, null, null, false, false, 30, null));
                break;
            case 3:
                arrayList.add(new CardButtonHit(CardButtonKind.EXPAND, null, null, false, false, 30, null));
                arrayList.add(new CardButtonHit(CardButtonKind.ADD_PARAM, null, null, false, false, 30, null));
                arrayList.add(new CardButtonHit(CardButtonKind.INSPECTOR, null, null, false, false, 30, null));
                break;
            case 4:
                arrayList.add(new CardButtonHit(CardButtonKind.EXPAND, null, null, false, false, 30, null));
                arrayList.add(new CardButtonHit(CardButtonKind.OPEN_SUBTASK, null, null, false, false, 30, null));
                break;
            case 5:
                arrayList.add(new CardButtonHit(CardButtonKind.EXPAND, null, null, false, false, 30, null));
                if (action instanceof MakeListAction) {
                    PinList pinList = (PinList) ((MakeListAction) action).getListPin().getValue();
                    arrayList.add(new CardButtonHit(CardButtonKind.KEY_TYPE, null, this.resolver.getPinTypeDisplayName(pinList != null ? pinList.getValueType() : null), false, false, 26, null));
                } else if (action instanceof MakeMapAction) {
                    PinMap pinMap = (PinMap) ((MakeMapAction) action).getMapPin().getValue();
                    arrayList.add(new CardButtonHit(CardButtonKind.KEY_TYPE, null, this.resolver.getPinTypeDisplayName(pinMap != null ? pinMap.getKeyType() : null), false, false, 26, null));
                    arrayList.add(new CardButtonHit(CardButtonKind.VALUE_TYPE, null, this.resolver.getPinTypeDisplayName(pinMap != null ? pinMap.getValueType() : null), false, false, 26, null));
                }
                arrayList.add(new CardButtonHit(CardButtonKind.INSPECTOR, null, null, false, false, 30, null));
                break;
            case 6:
                arrayList.add(new CardButtonHit(CardButtonKind.EXPAND, null, null, false, false, 30, null));
                if (this.resolver.isPreviewSupported(action)) {
                    arrayList.add(new CardButtonHit(CardButtonKind.PREVIEW, null, null, false, false, 30, null));
                }
                if (this.resolver.isTrialSupported(action)) {
                    arrayList.add(new CardButtonHit(CardButtonKind.TRIAL, null, null, false, false, 30, null));
                }
                arrayList.add(new CardButtonHit(CardButtonKind.INSPECTOR, null, null, false, false, 30, null));
                break;
            default:
                arrayList.add(new CardButtonHit(CardButtonKind.EXPAND, null, null, false, false, 30, null));
                if (this.resolver.isPreviewSupported(action)) {
                    arrayList.add(new CardButtonHit(CardButtonKind.PREVIEW, null, null, false, false, 30, null));
                }
                if (this.resolver.isTrialSupported(action)) {
                    arrayList.add(new CardButtonHit(CardButtonKind.TRIAL, null, null, false, false, 30, null));
                }
                break;
        }
        arrayList.add(new CardButtonHit(CardButtonKind.LOCK, null, null, node.locked, false, 22, null));
        if (!(action instanceof CustomStartAction)) {
            arrayList.add(new CardButtonHit(CardButtonKind.COPY, null, null, false, false, 30, null));
        }
        CardButtonHit cardButtonHit = new CardButtonHit(CardButtonKind.REMOVE, null, null, false, false, 30, null);
        cardButtonHit.confirmDelete = node.deleteConfirmUntilMs > 0;
        arrayList.add(cardButtonHit);
        return arrayList;
    }

    final boolean isRightAlignedButton(CardButtonKind kind) {
        return kind == CardButtonKind.LOCK || kind == CardButtonKind.COPY || kind == CardButtonKind.REMOVE;
    }

    final float computeVerticalStripWidth(ArrayList<PinNode> pins, float gridSize, float smallSize, float labelSize, float pad, float btnSize) {
        if (pins.isEmpty()) {
            return 0.0f;
        }
        float fMax = pad * 2.0f;
        int size = pins.size();
        for (int i = 0; i < size; i++) {
            PinNode pinNode = pins.get(i);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            fMax += Math.max(4.0f * gridSize, Math.max(pinNode2.title.length() == 0 ? 0.0f : this.measurer.measureWidth(pinNode2.title, labelSize, false) + (0.4f * gridSize), Math.max((pinNode2.widgetKind != PinWidgetKind.NONE || pinNode2.isCustomPin) ? Math.max(4.5f * gridSize, this.measurer.measureWidth(pinNode2.summary, smallSize, false) + (gridSize * 2.0f)) : 0.0f, pinNode2.hasRemoveButton ? btnSize : 0.0f))) + (0.35f * gridSize);
        }
        return fMax;
    }

    final float computeVerticalStripHeight(ArrayList<PinNode> pins, float gridSize, float slotSize, float btnSize) {
        int size = pins.size();
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            PinNode pinNode = pins.get(i);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            if (pinNode2.widgetKind != PinWidgetKind.NONE || pinNode2.isCustomPin) {
                z = true;
            }
            if (pinNode2.hasRemoveButton) {
                z2 = true;
            }
        }
        return slotSize + slotSize + (z ? gridSize * 2.6f : 0.0f) + (z2 ? gridSize * 2.6f : 0.0f);
    }

    final void layoutVerticalPinStrip(ArrayList<PinNode> pins, boolean isTop, float yStart, float stripH, float cardW, float gridSize, float pad, float smallSize, float labelSize, float slotSize, float btnSize) {
        int i;
        String strEllipsizeText;
        float f = 2.6f * gridSize;
        int size = pins.size();
        boolean z = false;
        float f2 = pad;
        int i2 = 0;
        while (i2 < size) {
            PinNode pinNode = pins.get(i2);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            float fMax = Math.max(3.0f * gridSize, Math.min(cardW - pad, Math.max(4.0f * gridSize, Math.max(pinNode2.title.length() == 0 ? 0.0f : this.measurer.measureWidth(pinNode2.title, labelSize, z) + (0.4f * gridSize), Math.max((pinNode2.widgetKind != PinWidgetKind.NONE || pinNode2.isCustomPin) ? Math.max(4.5f * gridSize, this.measurer.measureWidth(pinNode2.summary, smallSize, z) + (gridSize * 2.0f)) : 0.0f, pinNode2.hasRemoveButton ? btnSize : 0.0f))) + f2) - f2);
            float f3 = f2 + fMax;
            float f4 = yStart + stripH;
            pinNode2.localRowRect.set(f2, yStart, f3, f4);
            pinNode2.slotLocalX = f2 + (fMax * 0.5f);
            if (isTop) {
                float f5 = slotSize * 0.5f;
                pinNode2.slotLocalY = yStart + f5;
                pinNode2.titleLocalX = pinNode2.slotLocalX;
                float f6 = yStart + slotSize;
                pinNode2.titleLocalY = f6 + f5;
                i = size;
                float f7 = f6 + slotSize;
                pinNode2.slotHitRect.set(pinNode2.localRowRect.left, yStart, pinNode2.localRowRect.right, Math.min(f4, f7));
                if (pinNode2.widgetKind != PinWidgetKind.NONE || pinNode2.isCustomPin) {
                    float f8 = gridSize * 0.2f;
                    float f9 = 0.15f * gridSize;
                    f7 += f;
                    pinNode2.widgetLocalRect.set(f2 + f8, f7 + f9, f3 - f8, f7 - f9);
                } else {
                    pinNode2.widgetLocalRect.setEmpty();
                }
                if (pinNode2.hasRemoveButton) {
                    float fMin = Math.min(btnSize, f);
                    float f10 = 0.5f * fMin;
                    pinNode2.removeLocalRect.set(pinNode2.slotLocalX - f10, f7, pinNode2.slotLocalX + f10, fMin + f7);
                } else {
                    pinNode2.removeLocalRect.setEmpty();
                }
            } else {
                i = size;
                i2 = i2;
                float f11 = slotSize * 0.5f;
                pinNode2.slotLocalY = f4 - f11;
                pinNode2.titleLocalX = pinNode2.slotLocalX;
                float f12 = f4 - slotSize;
                pinNode2.titleLocalY = f12 - f11;
                float f13 = f12 - slotSize;
                pinNode2.slotHitRect.set(pinNode2.localRowRect.left, Math.max(yStart, f13), pinNode2.localRowRect.right, f4);
                if (pinNode2.widgetKind != PinWidgetKind.NONE || pinNode2.isCustomPin) {
                    float f14 = gridSize * 0.2f;
                    float f15 = f13 - f;
                    float f16 = 0.15f * gridSize;
                    pinNode2.widgetLocalRect.set(f2 + f14, f15 + f16, f3 - f14, f13 - f16);
                    f13 = f15;
                } else {
                    pinNode2.widgetLocalRect.setEmpty();
                }
                if (pinNode2.hasRemoveButton) {
                    float fMin2 = Math.min(btnSize, f);
                    float f17 = fMin2 * 0.5f;
                    pinNode2.removeLocalRect.set(pinNode2.slotLocalX - f17, f13 - fMin2, pinNode2.slotLocalX + f17, f13);
                } else {
                    pinNode2.removeLocalRect.setEmpty();
                }
            }
            pinNode2.ellipsizedTitle = ellipsizeText(pinNode2.title, fMax - (0.25f * gridSize), labelSize, false);
            if (pinNode2.widgetLocalRect.isEmpty()) {
                strEllipsizeText = "";
                z = false;
            } else {
                z = false;
                strEllipsizeText = ellipsizeText(pinNode2.summary, Math.max(gridSize * 2.0f, pinNode2.widgetLocalRect.getWidth() - (0.8f * gridSize)), smallSize, false);
            }
            pinNode2.ellipsizedSummary = strEllipsizeText;
            pinNode2.pickerLocalRect.setEmpty();
            pinNode2.copyLocalRect.setEmpty();
            pinNode2.insertLocalRect.setEmpty();
            f2 += fMax + (0.35f * gridSize);
            i2++;
            size = i;
        }
    }

    final float measureNaturalWidgetWidth(PinNode p, float gridSize, float smallSize, float btnSize) {
        if (p.widgetKind == PinWidgetKind.NONE) {
            return 0.0f;
        }
        switch (WhenMappings.$EnumSwitchMapping$3[p.widgetKind.ordinal()]) {
            case 1:
                return btnSize;
            case 2:
                return gridSize * 4.2f;
            case 3:
            case 4:
                return Math.min(15.0f * gridSize, Math.max(4.8f * gridSize, this.measurer.measureWidth(p.summary, smallSize, false) + (gridSize * 3.4f)));
            case 5:
            case 7:
            case 8:
                return gridSize * 5.2f;
            case 6:
                return gridSize * 5.6f;
            case 9:
                return Math.min(15.0f * gridSize, Math.max(6.0f * gridSize, this.measurer.measureWidth(p.summary, smallSize, false) + (gridSize * 3.6f)));
            case 10:
                return (Math.max(4.4f * gridSize, Math.max(Math.max(this.measurer.measureWidth(p.valueAreaMinText, smallSize, false), this.measurer.measureWidth(p.valueAreaMaxText, smallSize, false)), this.measurer.measureWidth("最小", 0.8f * gridSize, false)) + (2.1f * gridSize)) * 2.0f) + (gridSize * 0.67f);
            default:
                return Math.min(16.0f * gridSize, Math.max(4.2f * gridSize, this.measurer.measureWidth(p.summary, smallSize, false) + (gridSize * 2.2f)));
        }
    }

    final float measureHorizontalPinWidth(PinNode p, float gridSize, float smallSize, float slotSize, float btnSize, float pad) {
        float fMeasureWidth = slotSize + pad;
        if (p.title.length() > 0) {
            fMeasureWidth += this.measurer.measureWidth(p.title, smallSize, false) + pad;
        }
        float fMeasureNaturalWidgetWidth = measureNaturalWidgetWidth(p, gridSize, smallSize, btnSize);
        if (fMeasureNaturalWidgetWidth > 0.0f) {
            fMeasureWidth += fMeasureNaturalWidgetWidth + (gridSize * 0.25f);
        }
        if (p.hasPickerIcon) {
            fMeasureWidth += btnSize;
        }
        if (p.hasCopyButton) {
            fMeasureWidth += btnSize;
        }
        if (p.hasInsertButton) {
            fMeasureWidth += btnSize;
        }
        return p.hasRemoveButton ? fMeasureWidth + btnSize : fMeasureWidth;
    }

    final float computeHorizontalRowHeight(PinNode p, float gridSize, float rowMinH) {
        int i = WhenMappings.$EnumSwitchMapping$3[p.widgetKind.ordinal()];
        return (i == 5 || i == 6) ? Math.max(rowMinH, gridSize * 3.5f) : rowMinH;
    }

    final void layoutLeftPinRow(PinNode p, float y, float rh, float colMaxRight, float gridSize, float slotSize, float btnSize, float smallSize, float pad) {
        float f;
        p.slotLocalX = slotSize * 0.5f;
        float f2 = (rh * 0.5f) + y;
        p.slotLocalY = f2;
        float f3 = y + rh;
        p.slotHitRect.set(0.0f, y, (1.4f * pad) + slotSize, f3);
        float fMeasureWidth = slotSize + pad;
        p.titleLocalX = fMeasureWidth;
        p.titleLocalY = f2;
        p.ellipsizedTitle = p.title;
        if (p.title.length() > 0) {
            fMeasureWidth += this.measurer.measureWidth(p.title, smallSize, false) + pad;
        }
        float fMin = Math.min(btnSize, rh);
        float f4 = ((rh - fMin) * 0.5f) + y;
        int i = (p.hasPickerIcon ? 1 : 0) + (p.hasCopyButton ? 1 : 0) + (p.hasInsertButton ? 1 : 0) + (p.hasRemoveButton ? 1 : 0);
        float f5 = i * fMin;
        float fMeasureNaturalWidgetWidth = measureNaturalWidgetWidth(p, gridSize, smallSize, btnSize);
        if (fMeasureNaturalWidgetWidth > 0.0f) {
            float fMin2 = Math.min(Math.max((2.5f * gridSize) + fMeasureWidth, colMaxRight - f5), fMeasureNaturalWidgetWidth + fMeasureWidth);
            float f6 = (p.widgetKind == PinWidgetKind.ADD || p.widgetKind == PinWidgetKind.BOOLEAN || p.widgetKind == PinWidgetKind.VALUE_AREA) ? 0.0f : 0.25f * gridSize;
            p.widgetLocalRect.set(fMeasureWidth, y + f6, fMin2, f3 - f6);
            fMeasureWidth = (i > 0 ? 0.2f * gridSize : 0.0f) + fMin2;
        } else {
            p.widgetLocalRect.setEmpty();
        }
        if (p.hasPickerIcon) {
            float f7 = fMeasureWidth + fMin;
            p.pickerLocalRect.set(fMeasureWidth, f4, f7, f4 + fMin);
            fMeasureWidth = f7;
        } else {
            p.pickerLocalRect.setEmpty();
        }
        if (p.hasCopyButton) {
            float f8 = fMeasureWidth + fMin;
            p.copyLocalRect.set(fMeasureWidth, f4, f8, f4 + fMin);
            fMeasureWidth = f8;
        } else {
            p.copyLocalRect.setEmpty();
        }
        if (p.hasInsertButton) {
            float f10 = fMeasureWidth + fMin;
            p.insertLocalRect.set(fMeasureWidth, f4, f10, f4 + fMin);
            fMeasureWidth = f10;
        } else {
            p.insertLocalRect.setEmpty();
        }
        if (p.hasRemoveButton) {
            float f9 = fMeasureWidth + fMin;
            p.removeLocalRect.set(fMeasureWidth, f4, f9, fMin + f4);
            fMeasureWidth = f9;
        } else {
            p.removeLocalRect.setEmpty();
        }
        int i2 = WhenMappings.$EnumSwitchMapping$3[p.widgetKind.ordinal()];
        if (i2 == 3 || i2 == 4) {
            f = 2.3f;
        } else {
            f = i2 != 9 ? 0.9f : 2.6f;
        }
        p.ellipsizedSummary = p.widgetLocalRect.isEmpty() ? "" : ellipsizeText(p.summary, Math.max(gridSize * 1.5f, p.widgetLocalRect.getWidth() - (f * gridSize)), smallSize, false);
        p.localRowRect.set(0.0f, y, Math.max(fMeasureWidth, p.slotHitRect.right), f3);
    }

    final void layoutRightPinRow(PinNode p, float y, float rh, float cardW, float gridSize, float slotSize, float btnSize, float smallSize, float pad) {
        float f;
        p.slotLocalX = cardW - (slotSize * 0.5f);
        float f2 = (rh * 0.5f) + y;
        p.slotLocalY = f2;
        float f3 = cardW - slotSize;
        float f4 = y + rh;
        p.slotHitRect.set(f3 - (1.4f * pad), y, cardW, f4);
        float fMeasureWidth = f3 - pad;
        p.titleLocalX = fMeasureWidth;
        p.titleLocalY = f2;
        p.ellipsizedTitle = p.title;
        if (p.title.length() > 0) {
            fMeasureWidth -= this.measurer.measureWidth(p.title, smallSize, false) + pad;
        }
        float fMin = Math.min(btnSize, rh);
        float f5 = ((rh - fMin) * 0.5f) + y;
        float fMeasureNaturalWidgetWidth = measureNaturalWidgetWidth(p, gridSize, smallSize, btnSize);
        float f6 = 0.0f;
        if (fMeasureNaturalWidgetWidth > 0.0f) {
            float fMax = Math.max(pad, fMeasureWidth - fMeasureNaturalWidgetWidth);
            if (p.widgetKind != PinWidgetKind.ADD && p.widgetKind != PinWidgetKind.BOOLEAN && p.widgetKind != PinWidgetKind.VALUE_AREA) {
                f6 = 0.25f * gridSize;
            }
            p.widgetLocalRect.set(fMax, y + f6, fMeasureWidth, f4 - f6);
            fMeasureWidth = fMax - (0.2f * gridSize);
        } else {
            p.widgetLocalRect.setEmpty();
        }
        if (p.hasRemoveButton) {
            p.removeLocalRect.set(Math.max(pad, fMeasureWidth - fMin), f5, fMeasureWidth, fMin + f5);
            fMeasureWidth = p.removeLocalRect.left;
        } else {
            p.removeLocalRect.setEmpty();
        }
        int i = WhenMappings.$EnumSwitchMapping$3[p.widgetKind.ordinal()];
        if (i == 3 || i == 4) {
            f = 2.3f;
        } else {
            f = i != 9 ? 0.9f : 2.6f;
        }
        p.ellipsizedSummary = p.widgetLocalRect.isEmpty() ? "" : ellipsizeText(p.summary, Math.max(gridSize * 1.5f, p.widgetLocalRect.getWidth() - (f * gridSize)), smallSize, false);
        p.localRowRect.set(Math.min(fMeasureWidth, p.slotHitRect.left), y, cardW, f4);
        p.pickerLocalRect.setEmpty();
        p.copyLocalRect.setEmpty();
        p.insertLocalRect.setEmpty();
    }

    final String ellipsizeText(String text, float maxWidth, float textSize, boolean bold) {
        if (text.length() == 0 || maxWidth <= 0.0f) {
            return "";
        }
        String strReplace$default = text.replace('\n', ' ');
        if (this.measurer.measureWidth(strReplace$default, textSize, bold) <= maxWidth) {
            return strReplace$default;
        }
        float fMeasureWidth = maxWidth - this.measurer.measureWidth("…", textSize, bold);
        if (fMeasureWidth <= 0.0f) {
            return "…";
        }
        int length = strReplace$default.length();
        int i = 0;
        while (i < length) {
            int i2 = ((i + length) + 1) >>> 1;
            TextMeasurer textMeasurer = this.measurer;
            String strSubstring = strReplace$default.substring(0, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (textMeasurer.measureWidth(strSubstring, textSize, bold) <= fMeasureWidth) {
                i = i2;
            } else {
                length = i2 - 1;
            }
        }
        if (i <= 0) {
            return "…";
        }
        String strSubstring2 = strReplace$default.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2 + "…";
    }

    final void wrapMemoLines(String raw, float maxWidth, float textSize, ArrayList<String> outLines) {
        int i;
        outLines.clear();
        String str = raw;
        if (str.length() == 0) {
            return;
        }
        for (String str2 : str.split("\n")) {
            if (str2.length() == 0) {
                outLines.add("");
            } else {
                for (int i2 = 0; i2 < str2.length() && outLines.size() < 6; i2 = i) {
                    int i3 = i2 + 1;
                    int length = str2.length();
                    i = i3;
                    while (i3 <= length) {
                        int i4 = (i3 + length) >>> 1;
                        TextMeasurer textMeasurer = this.measurer;
                        String strSubstring = str2.substring(i2, i4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (textMeasurer.measureWidth(strSubstring, textSize, false) <= maxWidth) {
                            i3 = i4 + 1;
                            i = i4;
                        } else {
                            length = i4 - 1;
                        }
                    }
                    String strSubstring2 = str2.substring(i2, i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    outLines.add(strSubstring2);
                }
            }
        }
    }

    final String truncate(String s, int maxChars) {
        String string = s.replace('\n', ' ').trim();
        if (string.length() <= maxChars) {
            return string;
        }
        String strSubstring = string.substring(0, maxChars - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + "…";
    }

    public final void updateNetFlags(Task task, CardNode node, float gridSize) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(node, "node");
        node.hasVisibleNetFlags = false;
        for (PinNode pinNode : node.pinNodeMap.values()) {
            Intrinsics.checkNotNullExpressionValue(pinNode, "next(...)");
            PinNode pinNode2 = pinNode;
            pinNode2.netName = "";
            pinNode2.netPeerCount = 0;
            pinNode2.netHasConflict = false;
            pinNode2.netIsOrphan = false;
            pinNode2.netFlagWorldRect.setEmpty();
            pinNode2.netFlagEllipsized = "";
        }
        updateNetFlagsForVisibleList(task, node, node.topPins, gridSize);
        updateNetFlagsForVisibleList(task, node, node.bottomPins, gridSize);
        updateNetFlagsForVisibleList(task, node, node.leftPins, gridSize);
        updateNetFlagsForVisibleList(task, node, node.rightPins, gridSize);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0108  */
    final void updateNetFlagsForVisibleList(Task task, CardNode node, ArrayList<PinNode> pins, float gridSize) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        if (pins.isEmpty()) {
            return;
        }
        float f = 0.85f * gridSize;
        float f2 = 1.75f * gridSize;
        float f3 = 0.92f * gridSize;
        int size = pins.size();
        int i5 = 0;
        while (i5 < size) {
            PinNode pinNode = pins.get(i5);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            Pin pin = pinNode2.pin;
            String netName = pin.getNetName();
            Intrinsics.checkNotNull(netName);
            if (netName.length() == 0) {
                i = size;
                i2 = i5;
            } else {
                node.hasVisibleNetFlags = true;
                pinNode2.netName = netName;
                List<Pin> pinsByNetName = task.getPinsByNetName(netName);
                int size2 = pinsByNetName.size();
                i = size;
                Pin pin2 = null;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (i8 >= size2) {
                        i2 = i5;
                        z = false;
                        break;
                    }
                    Pin pin3 = pinsByNetName.get(i8);
                    if (pin3 == null) {
                        i2 = i5;
                        i4 = size2;
                    } else {
                        i4 = size2;
                        i2 = i5;
                        if (pin3.isVertical() != pin.isVertical()) {
                            z = true;
                            break;
                        }
                        if (pin3.isVertical()) {
                            if (pin3.isOut()) {
                                i10++;
                            } else {
                                i7++;
                            }
                        } else if (pin3.isOut()) {
                            i6++;
                            pin2 = pin3;
                        } else {
                            i9++;
                        }
                    }
                    i8++;
                    size2 = i4;
                    i5 = i2;
                }
                if (z || pin.isVertical() || i6 != 1 || pin2 == null) {
                    z2 = false;
                    break;
                }
                if (!pin.isOut()) {
                    z2 = !pin.linkAble(pin2);
                } else {
                    int size3 = pinsByNetName.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size3) {
                            z2 = false;
                            break;
                        }
                        Pin pin4 = pinsByNetName.get(i11);
                        if (pin4 != null && !pin4.isOut() && !pin4.linkAble(pin)) {
                            z2 = true;
                            break;
                        }
                        i11++;
                    }
                }
                int size4 = task.getNetPeerPins(pin).size();
                if (z) {
                    z3 = true;
                } else {
                    if (pin.isVertical()) {
                        i3 = 1;
                        if (i7 > 1) {
                            z3 = true;
                        }
                    } else {
                        i3 = 1;
                    }
                    if ((pin.isVertical() || i6 <= i3) && !z2) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                }
                boolean z4 = !z3 && ((pin.isVertical() && (i7 == 0 || i10 == 0)) || ((!pin.isVertical() && (i6 == 0 || i9 == 0)) || size4 == 0));
                pinNode2.netPeerCount = size4;
                pinNode2.netHasConflict = z3;
                pinNode2.netIsOrphan = z4;
                if (size4 > 1) {
                    netName = netName + " ×" + size4;
                }
                Intrinsics.checkNotNull(netName);
                String strEllipsizeText = ellipsizeText(netName, 9.5f * gridSize, f3, false);
                pinNode2.netFlagEllipsized = strEllipsizeText;
                float fMax = Math.max(3.4f * gridSize, this.measurer.measureWidth(strEllipsizeText, f3, false) + (1.65f * gridSize));
                float f4 = node.worldRect.left + pinNode2.slotLocalX;
                float f5 = node.worldRect.top + pinNode2.slotLocalY;
                if (!pinNode2.isVertical) {
                    if (!pinNode2.isOut) {
                        float f6 = node.worldRect.left - f;
                        float f7 = 0.5f * f2;
                        pinNode2.netFlagWorldRect.set(f6 - fMax, f5 - f7, f6, f5 + f7);
                    } else {
                        float f8 = node.worldRect.right + f;
                        float f9 = 0.5f * f2;
                        pinNode2.netFlagWorldRect.set(f8, f5 - f9, fMax + f8, f5 + f9);
                    }
                } else if (!pinNode2.isOut) {
                    float f10 = node.worldRect.top - f;
                    float f11 = fMax * 0.5f;
                    pinNode2.netFlagWorldRect.set(f4 - f11, f10 - f2, f4 + f11, f10);
                } else {
                    float f12 = node.worldRect.bottom + f;
                    float f13 = fMax * 0.5f;
                    pinNode2.netFlagWorldRect.set(f4 - f13, f12, f4 + f13, f12 + f2);
                }
            }
            i5 = i2 + 1;
            size = i;
        }
    }

    final <T> T readScaleAbleValue(PinScaleAble<T> pinBase) {
        if (pinBase.getScreen() != 0 || pinBase.getTargetWidth() > 0) {
            return pinBase.getValue();
        }
        try {
            Field declaredField = PinScaleAble.class.getDeclaredField("value");
            declaredField.setAccessible(true);
            return (T) declaredField.get(pinBase);
        } catch (Throwable th) {
            return null;
        }
    }
}
