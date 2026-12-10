package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ListPopupWindow;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.timepicker.MaterialTimePicker;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.ActionType;
import top.bogey.touch_tool.bean.action.list.ListActionLinkEventHandler;
import top.bogey.touch_tool.bean.action.list.MakeListAction;
import top.bogey.touch_tool.bean.action.map.MakeMapAction;
import top.bogey.touch_tool.bean.action.map.MapActionLinkEventHandler;
import top.bogey.touch_tool.bean.action.normal.InputConfigAction;
import top.bogey.touch_tool.bean.action.normal.ShowTextAction;
import top.bogey.touch_tool.bean.action.task.CustomStartAction;
import top.bogey.touch_tool.bean.action.task.ExecuteTaskAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.PinInfo;
import top.bogey.touch_tool.bean.pin.pin_objects.PinAdd;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBoolean;
import top.bogey.touch_tool.bean.pin.pin_objects.PinMap;
import top.bogey.touch_tool.bean.pin.pin_objects.PinObject;
import top.bogey.touch_tool.bean.pin.pin_objects.PinSubType;
import top.bogey.touch_tool.bean.pin.pin_objects.PinType;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_application.PinApplication;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinIconExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinApplications;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinMultiSelect;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinDate;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinPeriodic;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_number.PinTime;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinArea;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinColor;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinPoint;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinTouchPath;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinNodePathString;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinNodePathTextString;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinSingleSelect;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.service.display.DisplayContextScope;
import top.bogey.touch_tool.ui.InstantActivity;
import top.bogey.touch_tool.ui.MainActivity;
import top.bogey.touch_tool.ui.blueprint.BlueprintView;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;
import top.bogey.touch_tool.ui.blueprint.engine.Camera2D;
import top.bogey.touch_tool.ui.blueprint.engine.CardButtonHit;
import top.bogey.touch_tool.ui.blueprint.engine.CardButtonKind;
import top.bogey.touch_tool.ui.blueprint.engine.CardLayoutEngine;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinWidgetKind;
import top.bogey.touch_tool.ui.blueprint.picker.AreaPickerPreview;
import top.bogey.touch_tool.ui.blueprint.picker.ColorPickerPreview;
import top.bogey.touch_tool.ui.blueprint.picker.ImagePicker;
import top.bogey.touch_tool.ui.blueprint.picker.ImagePickerPreview;
import top.bogey.touch_tool.ui.blueprint.picker.NodePickerPreview;
import top.bogey.touch_tool.ui.blueprint.picker.PointPickerPreview;
import top.bogey.touch_tool.ui.blueprint.picker.TouchPickerPreview;
import top.bogey.touch_tool.ui.blueprint.preview.ActionPreviewer;
import top.bogey.touch_tool.ui.blueprint.preview.ActionTrialRunner;
import top.bogey.touch_tool.ui.blueprint.selecter.SelectVariableDialog;
import top.bogey.touch_tool.ui.blueprint.selecter.multi_select.MultiSelectDialog;
import top.bogey.touch_tool.ui.blueprint.selecter.select_action.SelectActionByAllActionDialog;
import top.bogey.touch_tool.ui.blueprint.selecter.select_action.SelectActionByCustomActionDialog;
import top.bogey.touch_tool.ui.blueprint.selecter.select_app.SelectAppDialog;
import top.bogey.touch_tool.ui.blueprint.selecter.select_icon.SelectIconDialog;
import top.bogey.touch_tool.ui.custom.TouchPathView;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.DisplayUtil;

/* JADX INFO: compiled from: PinActionDispatcher.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0010J\u0016\u0010!\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0018J\u0016\u0010#\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0018J\u0016\u0010$\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0018J \u0010%\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020'J \u0010(\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u0019H\u0002J\u001e\u0010*\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u0019J*\u0010+\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020/H\u0002J\u0018\u00100\u001a\u0002012\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u00102\u001a\u000203H\u0002J(\u00104\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00182\u0006\u00105\u001a\u0002062\u0006\u0010,\u001a\u00020-H\u0002J(\u00107\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-2\u0006\u00108\u001a\u000209H\u0002J0\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020<2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020?H\u0002J0\u0010@\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020<2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00112\u0006\u0010A\u001a\u00020BH\u0002J0\u0010C\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020<2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00112\u0006\u0010D\u001a\u00020EH\u0002J0\u0010F\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020<2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00112\u0006\u0010G\u001a\u00020HH\u0002J(\u0010I\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00112\u0006\u0010J\u001a\u00020KH\u0002J \u0010L\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020<2\u0006\u0010,\u001a\u00020-2\u0006\u00108\u001a\u000209H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R:\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R4\u0010\u0017\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016¨\u0006M"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/PinActionDispatcher;", "", "hostView", "Landroid/view/View;", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "camera", "Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;", "onRefreshCard", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/view/View;Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;Lkotlin/jvm/functions/Function1;)V", "onOpenNetAssign", "Lkotlin/Function3;", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "Ltop/bogey/touch_tool/bean/pin/Pin;", "Lkotlin/Function0;", "getOnOpenNetAssign", "()Lkotlin/jvm/functions/Function3;", "setOnOpenNetAssign", "(Lkotlin/jvm/functions/Function3;)V", "onStartInlineEdit", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "", "getOnStartInlineEdit", "setOnStartInlineEdit", "dispatchCardButton", "card", "button", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "dispatchMemoEdit", "dispatchPinRemove", "pinNode", "dispatchPinCopy", "dispatchPinPicker", "dispatchPinWidget", "tapWorldX", "", "startInlineEdit", "subField", "fallbackOpenInlinePopup", "openInlinePopup", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "preferValueAreaMaxFocus", "", "worldBoxToScreenRect", "Landroid/graphics/RectF;", "localBox", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "showSingleSelectPopup", "sel", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_string/PinSingleSelect;", "showCreateListTypePopup", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "pickImageForPin", "context", "Landroid/content/Context;", "pin", "pinImage", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_scale_able/PinImage;", "showDatePicker", "date", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_number/PinDate;", "showTimePicker", "time", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_number/PinTime;", "showPeriodicPicker", "periodic", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_number/PinPeriodic;", "launchRingtonePicker", "strPin", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_string/PinString;", "launchPinShortcut", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class PinActionDispatcher {
    final Camera2D camera;
    final View hostView;
    Function3<CardNode, Pin, Function0<Unit>, Unit> onOpenNetAssign;
    final Function1<String, Unit> onRefreshCard;
    Function3<CardNode, PinNode, Integer, Unit> onStartInlineEdit;
    final BlueprintScene scene;

    /* JADX INFO: compiled from: PinActionDispatcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 0)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[CardButtonKind.values().length];
            try {
                iArr[CardButtonKind.EDIT_DESC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardButtonKind.EXPAND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardButtonKind.PREVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CardButtonKind.TRIAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CardButtonKind.LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CardButtonKind.COPY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CardButtonKind.OPEN_SUBTASK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CardButtonKind.ADD_PARAM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CardButtonKind.ADD_EXEC.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CardButtonKind.INSPECTOR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CardButtonKind.KEY_TYPE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CardButtonKind.VALUE_TYPE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PinSubType.values().length];
            try {
                iArr2[PinSubType.NODE_PATH_TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[PinSubType.FILE_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[PinSubType.URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[PinSubType.SHORTCUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[PinSubType.RINGTONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[PinSubType.NODE_PATH.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[PinSubType.TASK_ID.ordinal()] = 7;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[PinSubType.ALL_TASK_ID.ordinal()] = 8;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[PinSubType.NORMAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[PinSubType.WITH_ICON.ordinal()] = 10;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PinWidgetKind.values().length];
            try {
                iArr3[PinWidgetKind.AREA.ordinal()] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[PinWidgetKind.POINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[PinWidgetKind.COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[PinWidgetKind.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[PinWidgetKind.TOUCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[PinWidgetKind.APP.ordinal()] = 6;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[PinWidgetKind.APPS.ordinal()] = 7;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[PinWidgetKind.EXECUTE_ICON.ordinal()] = 8;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[PinWidgetKind.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr3[PinWidgetKind.ADD.ordinal()] = 10;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr3[PinWidgetKind.BOOLEAN.ordinal()] = 11;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr3[PinWidgetKind.SELECT.ordinal()] = 12;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr3[PinWidgetKind.MULTI_SELECT.ordinal()] = 13;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr3[PinWidgetKind.NUMBER.ordinal()] = 14;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr3[PinWidgetKind.EXECUTE_STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr3[PinWidgetKind.VALUE_AREA.ordinal()] = 16;
            } catch (NoSuchFieldError unused38) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[CardLayoutEngine.ValueAreaSubRegion.values().length];
            try {
                iArr4[CardLayoutEngine.ValueAreaSubRegion.LOCK_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr4[CardLayoutEngine.ValueAreaSubRegion.MIN_FIELD.ordinal()] = 2;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr4[CardLayoutEngine.ValueAreaSubRegion.MAX_FIELD.ordinal()] = 3;
            } catch (NoSuchFieldError unused41) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PinActionDispatcher(View hostView, BlueprintScene scene, Camera2D camera, Function1<String, Unit> onRefreshCard) {
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(onRefreshCard, "onRefreshCard");
        this.hostView = hostView;
        this.scene = scene;
        this.camera = camera;
        this.onRefreshCard = onRefreshCard;
    }

    public final Function3<CardNode, Pin, Function0<Unit>, Unit> getOnOpenNetAssign() {
        return this.onOpenNetAssign;
    }

    public final void setOnOpenNetAssign(Function3<CardNode, Pin, Function0<Unit>, Unit> function3) {
        this.onOpenNetAssign = function3;
    }

    public final Function3<CardNode, PinNode, Integer, Unit> getOnStartInlineEdit() {
        return this.onStartInlineEdit;
    }

    public final void setOnStartInlineEdit(Function3<CardNode, PinNode, Integer, Unit> function3) {
        this.onStartInlineEdit = function3;
    }

    public final void dispatchCardButton(CardNode card, CardButtonHit button) {
        Task task;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(button, "button");
        Context context = this.hostView.getContext();
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
        }
        Action action = card.action;
        switch (WhenMappings.$EnumSwitchMapping$0[button.kind.ordinal()]) {
            case 1:
                int i = R.string.action_add_des;
                String description = action.getDescription();
                if (description == null) {
                    description = "";
                }
                AppUtil.showEditDialog(context, i, description, new PinActionDispatcher$$ExternalSyntheticLambda7(action, this, card));
                break;
            case 2:
                this.scene.cycleCardExpand(card);
                break;
            case 3:
                ActionPreviewer.preview(context, currentTask, action);
                break;
            case 4:
                ActionTrialRunner.run(context, currentTask, action);
                break;
            case 5:
                this.scene.toggleCardsLock(CollectionsKt.listOf(action), !action.isLocked());
                break;
            case 6:
                Action actionNewCopy = action.newCopy();
                actionNewCopy.setUid(UUID.randomUUID().toString());
                BlueprintScene blueprintScene = this.scene;
                Intrinsics.checkNotNull(actionNewCopy);
                blueprintScene.addAction(actionNewCopy, true);
                break;
            case 7:
                ExecuteTaskAction executeTaskAction = action instanceof ExecuteTaskAction ? (ExecuteTaskAction) action : null;
                if (executeTaskAction != null && (task = executeTaskAction.getTask(currentTask)) != null) {
                    BlueprintView.tryPushStack(task);
                }
                break;
            case 8:
                boolean z = action instanceof CustomStartAction;
                if (z || action.getType() == ActionType.CUSTOM_END) {
                    action.addPin(new Pin(new PinString(), 0, z, true));
                } else if (action instanceof InputConfigAction) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Pin pin = new Pin(new PinString(), 0, false, true);
                    pin.setUid(string);
                    Pin pin2 = new Pin(new PinString(), 0, true, false);
                    pin2.setUid(string);
                    action.addPin(pin);
                    action.addPin(pin2);
                } else {
                    action.addPin(new Pin(new PinString(), 0, true, true));
                }
                this.onRefreshCard.invoke(card.actionId);
                break;
            case 9:
                action.addPin(new Pin(new PinExecute(), 0, action instanceof CustomStartAction, true));
                this.onRefreshCard.invoke(card.actionId);
                break;
            case 10:
                CardInspectorBottomSheet.INSTANCE.show(this.hostView, currentTask, action, new PinActionDispatcher$$ExternalSyntheticLambda8(this, card), new PinActionDispatcher$$ExternalSyntheticLambda9(this, card));
                break;
            case 11:
            case 12:
                showCreateListTypePopup(card, button, currentTask, action);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchCardButton$lambda$0(Action action, PinActionDispatcher pinActionDispatcher, CardNode cardNode, String str) {
        action.setDescription(str);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchCardButton$lambda$3(PinActionDispatcher pinActionDispatcher, CardNode cardNode, Pin pin, Function0 afterAssign) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(afterAssign, "afterAssign");
        Function3<CardNode, Pin, Function0<Unit>, Unit> function3 = pinActionDispatcher.onOpenNetAssign;
        if (function3 != null) {
            function3.invoke(cardNode, pin, afterAssign);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchCardButton$lambda$4(PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
        return Unit.INSTANCE;
    }

    public final void dispatchMemoEdit(CardNode card) {
        Intrinsics.checkNotNullParameter(card, "card");
        Action action = card.action;
        ShowTextAction showTextAction = action instanceof ShowTextAction ? (ShowTextAction) action : null;
        if (showTextAction == null) {
            return;
        }
        Context context = this.hostView.getContext();
        EditText editText = new EditText(context);
        String description = showTextAction.getDescription();
        if (description == null) {
            description = "";
        }
        editText.setText(description);
        editText.setMinLines(3);
        editText.setMaxLines(10);
        editText.setInputType(131073);
        int iDp2px = (int) DisplayUtil.dp2px(context, 16.0f);
        editText.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
        new MaterialAlertDialogBuilder(context).setTitle(R.string.blueprint_memo_edit_title).setView((View) editText).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(R.string.enter, (DialogInterface.OnClickListener) new PinActionDispatcher$$ExternalSyntheticLambda26(showTextAction, editText, this, card)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchMemoEdit$lambda$6(ShowTextAction showTextAction, EditText editText, PinActionDispatcher pinActionDispatcher, CardNode cardNode, DialogInterface dialogInterface, int i) {
        String string;
        Editable text = editText.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        showTextAction.setDescription(string);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    public final void dispatchPinRemove(CardNode card, PinNode pinNode) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
            return;
        }
        card.action.removePin(currentTask, pinNode.pin);
        this.onRefreshCard.invoke(card.actionId);
    }

    public final void dispatchPinInsert(CardNode card, PinNode pinNode) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
            return;
        }
        Pin pin = pinNode.pin;
        if (!(pin.getValue() instanceof PinString) || (pin.getValue() instanceof PinSingleSelect)) {
            return;
        }
        Context context = this.hostView.getContext();
        new SelectVariableDialog(context, currentTask, new top.bogey.touch_tool.utils.callback.ResultCallback<String>() {
            @Override
            public void onResult(String name) {
                PinString str = (PinString) pin.getValue();
                String old = str.getValue();
                String insert = "{" + name + "}";
                str.setValue(old == null || old.isEmpty() ? insert : old + insert);
                pin.notifyValueUpdated(currentTask);
                PinActionDispatcher.this.onRefreshCard.invoke(card.actionId);
            }
        }).show();
    }

    public final void dispatchPinCopy(CardNode card, PinNode pinNode) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
            return;
        }
        Context context = this.hostView.getContext();
        if (PinClipboard.INSTANCE.canPasteTo(pinNode.pin)) {
            if (PinClipboard.INSTANCE.pasteInto(currentTask, pinNode.pin)) {
                this.onRefreshCard.invoke(card.actionId);
            }
        } else if (PinClipboard.INSTANCE.copyFrom(pinNode.pin)) {
            Toast.makeText(context, R.string.copy_tips, 0).show();
            for (CardNode cardNode : this.scene.nodeMap.values()) {
                Intrinsics.checkNotNullExpressionValue(cardNode, "next(...)");
                cardNode.renderVersion++;
            }
            this.hostView.invalidate();
        }
    }

    public final void dispatchPinPicker(CardNode card, PinNode pinNode) {
        PinApplications pinApplications;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        Context context = this.hostView.getContext();
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
        }
        Pin pin = pinNode.pin;
        switch (WhenMappings.$EnumSwitchMapping$2[pinNode.widgetKind.ordinal()]) {
            case 1:
                PinArea pinArea = (PinArea) pin.getValue();
                if (pinArea != null) {
                    Rect value = pinArea.getValue();
                    pinArea.setValue(value);
                    new AreaPickerPreview(context, new PinActionDispatcher$$ExternalSyntheticLambda31(value, pin, currentTask, this, card), value).show();
                    break;
                }
                break;
            case 2:
                PinPoint pinPoint = (PinPoint) pin.getValue();
                if (pinPoint != null) {
                    Point value2 = pinPoint.getValue();
                    pinPoint.setValue(value2);
                    new PointPickerPreview(context, new PinActionDispatcher$$ExternalSyntheticLambda32(value2, pin, currentTask, this, card), value2).show();
                    break;
                }
                break;
            case 3:
                PinColor pinColor = (PinColor) pin.getValue();
                if (pinColor != null) {
                    PinColor.ColorInfo value3 = pinColor.getValue();
                    pinColor.setValue(value3);
                    new ColorPickerPreview(context, new PinActionDispatcher$$ExternalSyntheticLambda33(value3, pin, currentTask, this, card), value3).show();
                    break;
                }
                break;
            case 4:
                PinImage pinImage = (PinImage) pin.getValue();
                if (pinImage != null) {
                    Intrinsics.checkNotNull(context);
                    pickImageForPin(context, currentTask, card, pin, pinImage);
                    break;
                }
                break;
            case 5:
                PinTouchPath pinTouchPath = (PinTouchPath) pin.getValue();
                if (pinTouchPath != null) {
                    new TouchPickerPreview(context, new PinActionDispatcher$$ExternalSyntheticLambda34(pinTouchPath, pin, currentTask, this, card), pinTouchPath).show();
                    break;
                }
                break;
            case 6:
                PinApplication pinApplication = (PinApplication) pin.getValue();
                if (pinApplication != null) {
                    if (pinApplication.getSubType() == PinSubType.NORMAL) {
                        pinApplications = new PinApplications(PinSubType.SINGLE_APP_WITH_ACTIVITY);
                    } else {
                        pinApplications = new PinApplications(pinApplication.getSubType());
                    }
                    PinApplications pinApplications2 = pinApplications;
                    String packageName = pinApplication.getPackageName();
                    if (packageName != null && packageName.length() != 0) {
                        pinApplications2.add((PinObject) pinApplication);
                    }
                    new SelectAppDialog(context, pinApplications2, new PinActionDispatcher$$ExternalSyntheticLambda35(pinApplications2, pinApplication, pin, currentTask, this, card)).show();
                    break;
                }
                break;
            case 7:
                PinApplications pinApplications3 = (PinApplications) pin.getValue();
                if (pinApplications3 != null) {
                    new SelectAppDialog(context, pinApplications3, new PinActionDispatcher$$ExternalSyntheticLambda36(pin, currentTask, this, card)).show();
                    break;
                }
                break;
            case 8:
                PinIconExecute pinIconExecute = (PinIconExecute) pin.getValue();
                if (pinIconExecute != null) {
                    new SelectIconDialog(context, new PinActionDispatcher$$ExternalSyntheticLambda1(pinIconExecute, pin, currentTask, this, card)).show();
                    break;
                }
                break;
            case 9:
                PinString pinString = (PinString) pin.getValue();
                if (pinString != null) {
                    PinSubType subType = pinString.getSubType();
                    int i = subType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[subType.ordinal()];
                    if (i == 1) {
                        PinNodePathTextString pinNodePathTextString = pinString instanceof PinNodePathTextString ? (PinNodePathTextString) pinString : null;
                        if (pinNodePathTextString != null) {
                            new NodePickerPreview(context, new PinActionDispatcher$$ExternalSyntheticLambda2(pinNodePathTextString, pin, currentTask, this, card), null).show();
                            break;
                        }
                    } else if (i == 2) {
                        MainActivity activity = MainApplication.getInstance().getActivity();
                        if (activity != null) {
                            activity.launcherOpenDocument(new PinActionDispatcher$$ExternalSyntheticLambda3(context, pinString, pin, currentTask, this, card), "*/*");
                            break;
                        }
                    } else {
                        dispatchPinWidget$default(this, card, pinNode, 0.0f, 4, null);
                        break;
                    }
                }
                break;
            default:
                dispatchPinWidget$default(this, card, pinNode, 0.0f, 4, null);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinPicker$lambda$7(Rect rect, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, Rect rect2) {
        rect.set(rect2);
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinPicker$lambda$8(Point point, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, Point point2) {
        point.set(point2.x, point2.y);
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinPicker$lambda$9(PinColor.ColorInfo colorInfo, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, PinColor.ColorInfo colorInfo2) {
        colorInfo.setColor(colorInfo2.getColor());
        colorInfo.setMinArea(colorInfo2.getMinArea());
        colorInfo.setMaxArea(colorInfo2.getMaxArea());
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinPicker$lambda$10(PinTouchPath pinTouchPath, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, PinTouchPath pinTouchPath2) {
        pinTouchPath.setValue(pinTouchPath2.getValue());
        pinTouchPath.setAnchor(pinTouchPath2.getAnchor());
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinPicker$lambda$11(PinApplications pinApplications, PinApplication pinApplication, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, Boolean bool) {
        if (pinApplications.isEmpty()) {
            pinApplication.reset();
        } else {
            PinObject pinObject = pinApplications.get(0);
            ArrayList arrayList = null;
            PinApplication pinApplication2 = pinObject instanceof PinApplication ? (PinApplication) pinObject : null;
            if (pinApplication2 != null) {
                pinApplication.setPackageName(pinApplication2.getPackageName());
                List<String> activityClasses = pinApplication2.getActivityClasses();
                if (activityClasses != null && !activityClasses.isEmpty()) {
                    arrayList = new ArrayList(activityClasses);
                }
                pinApplication.setActivityClasses(arrayList);
            }
        }
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinPicker$lambda$12(Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, Boolean bool) {
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinPicker$lambda$13(PinIconExecute pinIconExecute, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, Bitmap bitmap) {
        pinIconExecute.setImage(bitmap);
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinPicker$lambda$14(PinNodePathTextString pinNodePathTextString, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, String str) {
        pinNodePathTextString.setValue(AppUtil.formatRegex(str));
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinPicker$lambda$15(Context context, PinString pinString, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, int i, Intent intent) {
        String str;
        if (i != -1 || intent == null) {
            return;
        }
        Uri data = intent.getData();
        if (data != null) {
            byte[] file = AppUtil.readFile(context, data);
            Intrinsics.checkNotNullExpressionValue(file, "readFile(...)");
            str = new String(file, Charsets.UTF_8);
        } else {
            str = "";
        }
        pinString.setValue(str);
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    public static /* synthetic */ void dispatchPinWidget$default(PinActionDispatcher pinActionDispatcher, CardNode cardNode, PinNode pinNode, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = Float.NaN;
        }
        pinActionDispatcher.dispatchPinWidget(cardNode, pinNode, f);
    }

    public final void dispatchPinWidget(CardNode card, PinNode pinNode, float tapWorldX) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        Context context = this.hostView.getContext();
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
            return;
        }
        Action action = card.action;
        Pin pin = pinNode.pin;
        if (pinNode.isCustomPin) {
            CardInspectorBottomSheet.INSTANCE.show(this.hostView, currentTask, action, new PinActionDispatcher$$ExternalSyntheticLambda13(this, card), new PinActionDispatcher$$ExternalSyntheticLambda14(this, card));
            return;
        }
        switch (WhenMappings.$EnumSwitchMapping$2[pinNode.widgetKind.ordinal()]) {
            case 1:
            case 2:
            case 8:
            case 15:
                startInlineEdit(card, pinNode, 0);
                return;
            case 3:
            case 6:
            case 7:
                dispatchPinPicker(card, pinNode);
                return;
            case 4:
                PinImage pinImage = (PinImage) pin.getValue();
                if (pinImage == null) {
                    return;
                }
                Bitmap image = pinImage.getImage();
                if (image == null) {
                    Intrinsics.checkNotNull(context);
                    pickImageForPin(context, currentTask, card, pin, pinImage);
                    return;
                }
                ShapeableImageView shapeableImageView = new ShapeableImageView(context);
                shapeableImageView.setImageBitmap(image);
                ShapeableImageView shapeableImageView2 = shapeableImageView;
                new MaterialAlertDialogBuilder(context).setPositiveButton(R.string.enter, (DialogInterface.OnClickListener) null).setNeutralButton(R.string.picker_image_crop, (DialogInterface.OnClickListener) new PinActionDispatcher$$ExternalSyntheticLambda16(context, image, pinImage, pin, currentTask, this, card)).setNegativeButton(R.string.clear, (DialogInterface.OnClickListener) new PinActionDispatcher$$ExternalSyntheticLambda17(pinImage, pin, currentTask, this, card)).setView((View) shapeableImageView2).show();
                int iDp2px = (int) DisplayUtil.dp2px(context, 16.0f);
                DisplayUtil.setViewMargin(shapeableImageView2, iDp2px, iDp2px, iDp2px, iDp2px);
                return;
            case 5:
                PinTouchPath pinTouchPath = (PinTouchPath) pin.getValue();
                if (pinTouchPath == null) {
                    return;
                }
                List<PinTouchPath.PathPart> pathParts = pinTouchPath.getPathParts();
                if (pathParts == null || pathParts.isEmpty()) {
                    dispatchPinPicker(card, pinNode);
                } else {
                    new MaterialAlertDialogBuilder(context).setPositiveButton(R.string.enter, (DialogInterface.OnClickListener) null).setView((View) new TouchPathView(context, pinTouchPath.getPathParts(), true)).show();
                }
                return;
            case 9:
                PinString pinString = (PinString) pin.getValue();
                if (pinString == null) {
                    return;
                }
                PinSubType subType = pinString.getSubType();
                switch (subType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[subType.ordinal()]) {
                    case 3:
                        AppUtil.copyToClipboard(context, "tt://do_action?TASK_ID=" + currentTask.getId() + "&ACTION_ID=" + action.getId());
                        break;
                    case 4:
                        Intrinsics.checkNotNull(context);
                        launchPinShortcut(context, currentTask, action);
                        break;
                    case 5:
                        launchRingtonePicker(currentTask, card, pin, pinString);
                        break;
                    case 6:
                        PinNodePathString pinNodePathString = pinString instanceof PinNodePathString ? (PinNodePathString) pinString : null;
                        if (pinNodePathString == null) {
                            return;
                        } else {
                            new NodePickerPreview(context, new PinActionDispatcher$$ExternalSyntheticLambda18(pinNodePathString, pin, currentTask, this, card), pinNodePathString.getValue()).show();
                        }
                        break;
                    case 7:
                    case 8:
                        PinActionDispatcher$$ExternalSyntheticLambda19 pinActionDispatcher$$ExternalSyntheticLambda19 = new PinActionDispatcher$$ExternalSyntheticLambda19(currentTask, pinString, pin, action, this, card);
                        if (pinString.getSubType() == PinSubType.TASK_ID) {
                            new SelectActionByCustomActionDialog(context, currentTask, pinActionDispatcher$$ExternalSyntheticLambda19).show();
                        } else {
                            new SelectActionByAllActionDialog(context, currentTask, pinActionDispatcher$$ExternalSyntheticLambda19).show();
                        }
                        break;
                    default:
                        startInlineEdit(card, pinNode, 0);
                        break;
                }
                return;
            case 10:
                PinAdd pinAdd = (PinAdd) pin.getValue();
                if (pinAdd == null) {
                    return;
                }
                for (Pin pin2 : pinAdd.getPins()) {
                    Pin pinNewCopy = pin2.newCopy();
                    pinNewCopy.setUid(UUID.randomUUID().toString());
                    pinNewCopy.setTitleId(pin2.getTitleId());
                    pinNewCopy.setDynamic(true);
                    action.addPin(pin, pinNewCopy);
                }
                this.onRefreshCard.invoke(card.actionId);
                return;
            case 11:
                PinBoolean pinBoolean = (PinBoolean) pin.getValue();
                if (pinBoolean == null) {
                    return;
                }
                pinBoolean.setValue(!pinBoolean.getValue());
                pin.notifyValueUpdated(currentTask);
                this.onRefreshCard.invoke(card.actionId);
                return;
            case 12:
                PinSingleSelect pinSingleSelect = (PinSingleSelect) pin.getValue();
                if (pinSingleSelect == null) {
                    return;
                }
                showSingleSelectPopup(card, pinNode, pinSingleSelect, currentTask);
                return;
            case 13:
                PinMultiSelect pinMultiSelect = (PinMultiSelect) pin.getValue();
                if (pinMultiSelect == null) {
                    return;
                }
                MultiSelectDialog multiSelectDialog = new MultiSelectDialog(context, pinMultiSelect);
                new MaterialAlertDialogBuilder(context).setTitle(R.string.multi_select).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(R.string.enter, (DialogInterface.OnClickListener) new PinActionDispatcher$$ExternalSyntheticLambda15(pinMultiSelect, multiSelectDialog, pin, currentTask, this, card)).setView((View) multiSelectDialog).show();
                return;
            case 14:
                PinObject pinObject = (PinObject) pin.getValue();
                if (pinObject instanceof PinDate) {
                    Intrinsics.checkNotNull(context);
                    showDatePicker(context, currentTask, card, pin, (PinDate) pinObject);
                } else if (pinObject instanceof PinTime) {
                    Intrinsics.checkNotNull(context);
                    showTimePicker(context, currentTask, card, pin, (PinTime) pinObject);
                } else if (pinObject instanceof PinPeriodic) {
                    Intrinsics.checkNotNull(context);
                    showPeriodicPicker(context, currentTask, card, pin, (PinPeriodic) pinObject);
                } else {
                    startInlineEdit(card, pinNode, 0);
                }
                return;
            case 16:
                if (Float.isNaN(tapWorldX) || pinNode.widgetLocalRect.isEmpty()) {
                    startInlineEdit(card, pinNode, 1);
                } else {
                    int i = WhenMappings.$EnumSwitchMapping$3[CardLayoutEngine.INSTANCE.hitTestValueAreaSubRegion(pinNode.widgetLocalRect, tapWorldX - card.worldRect.left, this.scene.gridSize).ordinal()];
                    if (i == 1) {
                        this.scene.toggleValueAreaLock(card, pinNode);
                        this.onRefreshCard.invoke(card.actionId);
                    } else if (i == 2) {
                        startInlineEdit(card, pinNode, 1);
                    } else {
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        startInlineEdit(card, pinNode, this.scene.isValueAreaLocked(pinNode.pin) ? 1 : 2);
                    }
                }
                return;
            default:
                openInlinePopup$default(this, card, pinNode, currentTask, false, 8, null);
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchPinWidget$lambda$16(PinActionDispatcher pinActionDispatcher, CardNode cardNode, Pin targetPin, Function0 afterAssign) {
        Intrinsics.checkNotNullParameter(targetPin, "targetPin");
        Intrinsics.checkNotNullParameter(afterAssign, "afterAssign");
        Function3<CardNode, Pin, Function0<Unit>, Unit> function3 = pinActionDispatcher.onOpenNetAssign;
        if (function3 != null) {
            function3.invoke(cardNode, targetPin, afterAssign);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchPinWidget$lambda$17(PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinWidget$lambda$19(PinMultiSelect pinMultiSelect, MultiSelectDialog multiSelectDialog, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, DialogInterface dialogInterface, int i) {
        pinMultiSelect.clear();
        pinMultiSelect.addAll(multiSelectDialog.getSelectedObjects());
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinWidget$lambda$21(Context context, Bitmap bitmap, PinImage pinImage, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, DialogInterface dialogInterface, int i) {
        ImagePicker.forCropExisting(context, new PinActionDispatcher$$ExternalSyntheticLambda12(pinImage, pin, task, pinActionDispatcher, cardNode), bitmap).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinWidget$lambda$21$lambda$20(PinImage pinImage, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, Bitmap bitmap) {
        if (bitmap != null) {
            pinImage.replaceImageKeepingScale(bitmap);
            pin.notifyValueUpdated(task);
            pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinWidget$lambda$22(PinImage pinImage, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, DialogInterface dialogInterface, int i) {
        pinImage.setImage(null);
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinWidget$lambda$23(PinNodePathString pinNodePathString, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, String str) {
        pinNodePathString.setValue(str);
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchPinWidget$lambda$24(Task task, PinString pinString, Pin pin, Action action, PinActionDispatcher pinActionDispatcher, CardNode cardNode, Action action2) {
        Task task2;
        ExecuteTaskAction executeTaskAction = action2 instanceof ExecuteTaskAction ? (ExecuteTaskAction) action2 : null;
        if (executeTaskAction == null || (task2 = executeTaskAction.getTask(task)) == null) {
            return;
        }
        pinString.setValue(task2.getId());
        pin.notifyValueUpdated(task);
        if (action instanceof ExecuteTaskAction) {
            ((ExecuteTaskAction) action).sync(task, task2);
        }
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    final void startInlineEdit(CardNode card, PinNode pinNode, int subField) {
        Function3<CardNode, PinNode, Integer, Unit> function3 = this.onStartInlineEdit;
        if (function3 != null) {
            function3.invoke(card, pinNode, Integer.valueOf(subField));
        } else {
            fallbackOpenInlinePopup(card, pinNode, subField);
        }
    }

    public final void fallbackOpenInlinePopup(CardNode card, PinNode pinNode, int subField) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
            return;
        }
        openInlinePopup(card, pinNode, currentTask, subField == 2);
    }

    static /* synthetic */ void openInlinePopup$default(PinActionDispatcher pinActionDispatcher, CardNode cardNode, PinNode pinNode, Task task, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        pinActionDispatcher.openInlinePopup(cardNode, pinNode, task, z);
    }

    final void openInlinePopup(CardNode card, PinNode pinNode, Task task, boolean preferValueAreaMaxFocus) {
        RectF rectFWorldBoxToScreenRect = worldBoxToScreenRect(card, pinNode.widgetLocalRect);
        boolean z = pinNode.widgetKind == PinWidgetKind.VALUE_AREA;
        PinInlineEditPopup.INSTANCE.show(this.hostView, rectFWorldBoxToScreenRect, task, card.action, pinNode.pin, pinNode.isCustomPin, z && !this.scene.isValueAreaLocked(pinNode.pin), preferValueAreaMaxFocus, z ? new PinActionDispatcher$$ExternalSyntheticLambda5(this, pinNode) : null, new PinActionDispatcher$$ExternalSyntheticLambda6(this, card));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openInlinePopup$lambda$25(PinActionDispatcher pinActionDispatcher, PinNode pinNode, boolean z) {
        pinActionDispatcher.scene.setValueAreaUnlocked(pinNode.pinId, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openInlinePopup$lambda$26(PinActionDispatcher pinActionDispatcher, CardNode cardNode) {
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
        return Unit.INSTANCE;
    }

    final RectF worldBoxToScreenRect(CardNode card, BoxF localBox) {
        return new RectF(this.camera.worldToScreenX(card.worldRect.left + localBox.left), this.camera.worldToScreenY(card.worldRect.top + localBox.top), this.camera.worldToScreenX(card.worldRect.left + localBox.right), this.camera.worldToScreenY(card.worldRect.top + localBox.bottom));
    }

    final void showSingleSelectPopup(CardNode card, PinNode pinNode, PinSingleSelect sel, Task task) {
        Context context = this.hostView.getContext();
        View view = new View(context);
        RectF rectFWorldBoxToScreenRect = worldBoxToScreenRect(card, pinNode.widgetLocalRect);
        ViewParent parent = this.hostView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        ListPopupWindow listPopupWindow = new ListPopupWindow(context);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.widget_textview_item, sel.getOptions());
        listPopupWindow.setAdapter(arrayAdapter);
        listPopupWindow.setWidth(DisplayUtil.measureArrayAdapterContentWidth(context, arrayAdapter));
        listPopupWindow.setModal(true);
        if (viewGroup != null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(RangesKt.coerceAtLeast((int) rectFWorldBoxToScreenRect.width(), 1), RangesKt.coerceAtLeast((int) rectFWorldBoxToScreenRect.height(), 1)));
            view.setX(this.hostView.getX() + rectFWorldBoxToScreenRect.left);
            view.setY(this.hostView.getY() + rectFWorldBoxToScreenRect.top);
            viewGroup.addView(view);
            listPopupWindow.setAnchorView(view);
            listPopupWindow.setOnDismissListener(new PinActionDispatcher$$ExternalSyntheticLambda27(viewGroup, view));
        } else {
            listPopupWindow.setAnchorView(this.hostView);
        }
        listPopupWindow.setOnItemClickListener(new PinActionDispatcher$$ExternalSyntheticLambda28(sel, arrayAdapter, pinNode, task, this, card, listPopupWindow));
        listPopupWindow.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSingleSelectPopup$lambda$28(PinSingleSelect pinSingleSelect, ArrayAdapter arrayAdapter, PinNode pinNode, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, ListPopupWindow listPopupWindow, AdapterView adapterView, View view, int i, long j) {
        pinSingleSelect.setValue((String) arrayAdapter.getItem(i));
        pinNode.pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
        listPopupWindow.dismiss();
    }

    final void showCreateListTypePopup(CardNode card, CardButtonHit button, Task task, Action action) {
        Context context = this.hostView.getContext();
        ViewParent parent = this.hostView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        RectF rectFWorldBoxToScreenRect = worldBoxToScreenRect(card, button.localRect);
        View view = new View(context);
        view.setLayoutParams(new ViewGroup.LayoutParams(RangesKt.coerceAtLeast((int) rectFWorldBoxToScreenRect.width(), 1), RangesKt.coerceAtLeast((int) rectFWorldBoxToScreenRect.height(), 1)));
        view.setX(this.hostView.getX() + rectFWorldBoxToScreenRect.left);
        view.setY(this.hostView.getY() + rectFWorldBoxToScreenRect.top);
        viewGroup.addView(view);
        Map<PinType, List<PinInfo>> customPinInfoMap = PinInfo.getCustomPinInfoMap();
        ArrayList arrayList = new ArrayList();
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.widget_textview_item);
        Intrinsics.checkNotNull(customPinInfoMap);
        Iterator<Map.Entry<PinType, List<PinInfo>>> it = customPinInfoMap.entrySet().iterator();
        while (it.hasNext()) {
            List<PinInfo> value = it.next().getValue();
            Intrinsics.checkNotNull(value);
            for (PinInfo pinInfo : value) {
                arrayAdapter.add(pinInfo.getTitle());
                arrayList.add(pinInfo);
            }
        }
        ListPopupWindow listPopupWindow = new ListPopupWindow(context);
        listPopupWindow.setAdapter(arrayAdapter);
        listPopupWindow.setAnchorView(view);
        listPopupWindow.setModal(true);
        listPopupWindow.setWidth(DisplayUtil.measureArrayAdapterContentWidth(context, arrayAdapter));
        listPopupWindow.setOnDismissListener(new PinActionDispatcher$$ExternalSyntheticLambda20(viewGroup, view));
        listPopupWindow.setOnItemClickListener(new PinActionDispatcher$$ExternalSyntheticLambda21(arrayList, action, task, button, this, card, listPopupWindow));
        listPopupWindow.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCreateListTypePopup$lambda$36(ArrayList arrayList, Action action, Task task, CardButtonHit cardButtonHit, PinActionDispatcher pinActionDispatcher, CardNode cardNode, ListPopupWindow listPopupWindow, AdapterView adapterView, View view, int i, long j) {
        Object obj = arrayList.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        PinInfo pinInfo = (PinInfo) obj;
        if (action instanceof MakeListAction) {
            MakeListAction makeListAction = (MakeListAction) action;
            Pin listPin = makeListAction.getListPin();
            if (!listPin.getValue().isDynamic()) {
                List<Pin> dynamicTypePins = makeListAction.getDynamicTypePins();
                Intrinsics.checkNotNullExpressionValue(dynamicTypePins, "getDynamicTypePins(...)");
                Iterator<Pin> it = dynamicTypePins.iterator();
                while (it.hasNext()) {
                    ((Pin) it.next()).clearLinks(task);
                }
            }
            ListActionLinkEventHandler.onLinkedTo(makeListAction.getDynamicTypePins(), task, listPin, new Pin(pinInfo.newInstance()), true);
        } else if (action instanceof MakeMapAction) {
            MakeMapAction makeMapAction = (MakeMapAction) action;
            Pin mapPin = makeMapAction.getMapPin();
            PinMap pinMap = (PinMap) mapPin.getValue();
            if (cardButtonHit.kind == CardButtonKind.KEY_TYPE) {
                if (!pinMap.isDynamicKey()) {
                    List<Pin> dynamicKeyTypePins = makeMapAction.getDynamicKeyTypePins();
                    Intrinsics.checkNotNullExpressionValue(dynamicKeyTypePins, "getDynamicKeyTypePins(...)");
                    Iterator<Pin> it2 = dynamicKeyTypePins.iterator();
                    while (it2.hasNext()) {
                        ((Pin) it2.next()).clearLinks(task);
                    }
                    mapPin.clearLinks(task);
                }
                List<Pin> dynamicTypePins2 = makeMapAction.getDynamicTypePins();
                List<Pin> dynamicKeyTypePins2 = makeMapAction.getDynamicKeyTypePins();
                List<Pin> dynamicValueTypePins = makeMapAction.getDynamicValueTypePins();
                PinBase pinBaseNewInstance = pinInfo.newInstance();
                Intrinsics.checkNotNull(pinBaseNewInstance, "null cannot be cast to non-null type top.bogey.touch_tool.bean.pin.pin_objects.PinObject");
                MapActionLinkEventHandler.onLinkedTo(dynamicTypePins2, dynamicKeyTypePins2, dynamicValueTypePins, task, mapPin, new Pin(new PinMap((PinObject) pinBaseNewInstance, new PinObject(PinSubType.DYNAMIC))), true);
            } else {
                if (!pinMap.isDynamicValue()) {
                    List<Pin> dynamicValueTypePins2 = makeMapAction.getDynamicValueTypePins();
                    Intrinsics.checkNotNullExpressionValue(dynamicValueTypePins2, "getDynamicValueTypePins(...)");
                    Iterator<Pin> it3 = dynamicValueTypePins2.iterator();
                    while (it3.hasNext()) {
                        ((Pin) it3.next()).clearLinks(task);
                    }
                    mapPin.clearLinks(task);
                }
                List<Pin> dynamicTypePins3 = makeMapAction.getDynamicTypePins();
                List<Pin> dynamicKeyTypePins3 = makeMapAction.getDynamicKeyTypePins();
                List<Pin> dynamicValueTypePins3 = makeMapAction.getDynamicValueTypePins();
                PinObject pinObject = new PinObject(PinSubType.DYNAMIC);
                PinBase pinBaseNewInstance2 = pinInfo.newInstance();
                Intrinsics.checkNotNull(pinBaseNewInstance2, "null cannot be cast to non-null type top.bogey.touch_tool.bean.pin.pin_objects.PinObject");
                MapActionLinkEventHandler.onLinkedTo(dynamicTypePins3, dynamicKeyTypePins3, dynamicValueTypePins3, task, mapPin, new Pin(new PinMap(pinObject, (PinObject) pinBaseNewInstance2)), true);
            }
        }
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
        listPopupWindow.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, top.bogey.touch_tool.ui.blueprint.picker.ImagePickerPreview] */
    final void pickImageForPin(Context context, Task task, CardNode card, Pin pin, PinImage pinImage) {
        PinSubType subType = pinImage.getSubType();
        int i = subType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[subType.ordinal()];
        if (i == 2) {
            MainActivity activity = MainApplication.getInstance().getActivity();
            if (activity == null) {
                return;
            }
            activity.launcherPickMedia(new PinActionDispatcher$$ExternalSyntheticLambda25(activity, pinImage, pin, task, this, card), ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE);
            return;
        }
        if (i != 9) {
            if (i != 10) {
                return;
            }
            new SelectIconDialog(context, new PinActionDispatcher$$ExternalSyntheticLambda24(pinImage, pin, task, this, card)).show();
        } else {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new ImagePickerPreview(context, new PinActionDispatcher$$ExternalSyntheticLambda23(objectRef, pin, task, this, card, pinImage), pinImage.getImage());
            ((ImagePickerPreview) objectRef.element).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void pickImageForPin$lambda$38(Ref.ObjectRef objectRef, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, PinImage pinImage, Bitmap bitmap) {
        ImagePickerPreview imagePickerPreview = (ImagePickerPreview) objectRef.element;
        DisplayContextScope.withContextRunnable(DisplayContextScope.currentEditingContext(), new PinActionDispatcher$$ExternalSyntheticLambda30(imagePickerPreview != null ? imagePickerPreview.isRepickedFromScreen() : true, pinImage, bitmap));
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickImageForPin$lambda$38$lambda$37(boolean z, PinImage pinImage, Bitmap bitmap) {
        if (z) {
            pinImage.setImage(bitmap);
        } else {
            pinImage.replaceImageKeepingScale(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickImageForPin$lambda$39(PinImage pinImage, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, Bitmap bitmap) {
        pinImage.setImage(bitmap);
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r3v0, types: [top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public static final void pickImageForPin$lambda$41(MainActivity mainActivity, PinImage pinImage, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, int i, Intent intent) {
        if (i == -1 && intent != null) {
            try {
                Uri data = intent.getData();
                if (data != null) {
                    InputStream inputStream = mainActivity.getContentResolver().openInputStream(data);
                    if (inputStream != null) {
                        try {
                            pinImage.setImage(BitmapFactory.decodeStream(inputStream));
                        } finally {
                            inputStream.close();
                        }
                    }
                }
            } catch (IOException ignored) {
            }
        }
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    final void showDatePicker(Context context, Task task, CardNode card, Pin pin, PinDate date) {
        MainActivity mainActivity = context instanceof MainActivity ? (MainActivity) context : null;
        if (mainActivity == null) {
            MainActivity activity = MainApplication.getInstance().getActivity();
            if (activity == null) {
                return;
            } else {
                mainActivity = activity;
            }
        }
        CalendarConstraints calendarConstraintsBuild = new CalendarConstraints.Builder().setValidator(DateValidatorPointForward.from(System.currentTimeMillis() - 172800000)).build();
        Intrinsics.checkNotNullExpressionValue(calendarConstraintsBuild, "build(...)");
        MaterialDatePicker<Long> materialDatePickerBuild = MaterialDatePicker.Builder.datePicker().setSelection(date.getValue()).setInputMode(0).setCalendarConstraints(calendarConstraintsBuild).build();
        Intrinsics.checkNotNullExpressionValue(materialDatePickerBuild, "build(...)");
        materialDatePickerBuild.addOnPositiveButtonClickListener(new PinActionDispatcher$$ExternalSyntheticLambda11(new PinActionDispatcher$$ExternalSyntheticLambda0(date, pin, task, this, card)));
        materialDatePickerBuild.show(mainActivity.getSupportFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDatePicker$lambda$42(PinDate pinDate, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, Long l) {
        pinDate.setValue(l);
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
        return Unit.INSTANCE;
    }

    final void showTimePicker(Context context, Task task, CardNode card, Pin pin, PinTime time) {
        MainActivity mainActivity = context instanceof MainActivity ? (MainActivity) context : null;
        if (mainActivity == null) {
            MainActivity activity = MainApplication.getInstance().getActivity();
            if (activity == null) {
                return;
            } else {
                mainActivity = activity;
            }
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time.getValue().longValue());
        MaterialTimePicker materialTimePickerBuild = new MaterialTimePicker.Builder().setInputMode(0).setTimeFormat(1).setHour(calendar.get(11)).setMinute(calendar.get(12)).build();
        Intrinsics.checkNotNullExpressionValue(materialTimePickerBuild, "build(...)");
        materialTimePickerBuild.addOnPositiveButtonClickListener(new PinActionDispatcher$$ExternalSyntheticLambda10(calendar, materialTimePickerBuild, time, pin, task, this, card));
        materialTimePickerBuild.show(mainActivity.getSupportFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTimePicker$lambda$45(Calendar calendar, MaterialTimePicker materialTimePicker, PinTime pinTime, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, View view) {
        calendar.set(11, materialTimePicker.getHour());
        calendar.set(12, materialTimePicker.getMinute());
        calendar.set(13, 0);
        pinTime.setValue(Long.valueOf(calendar.getTimeInMillis()));
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    final void showPeriodicPicker(Context context, Task task, CardNode card, Pin pin, PinPeriodic periodic) {
        MainActivity mainActivity = context instanceof MainActivity ? (MainActivity) context : null;
        if (mainActivity == null) {
            MainActivity activity = MainApplication.getInstance().getActivity();
            if (activity == null) {
                return;
            } else {
                mainActivity = activity;
            }
        }
        MaterialTimePicker.Builder timeFormat = new MaterialTimePicker.Builder().setInputMode(0).setTimeFormat(1);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Long value = periodic.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        MaterialTimePicker.Builder hour = timeFormat.setHour((int) (timeUnit.toHours(value.longValue()) % ((long) 24)));
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        Long value2 = periodic.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        MaterialTimePicker materialTimePickerBuild = hour.setMinute((int) timeUnit2.toMinutes(value2.longValue())).setTitleText(R.string.time_start_action_tips).build();
        Intrinsics.checkNotNullExpressionValue(materialTimePickerBuild, "build(...)");
        materialTimePickerBuild.addOnPositiveButtonClickListener(new PinActionDispatcher$$ExternalSyntheticLambda29(periodic, materialTimePickerBuild, pin, task, this, card));
        materialTimePickerBuild.show(mainActivity.getSupportFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPeriodicPicker$lambda$46(PinPeriodic pinPeriodic, MaterialTimePicker materialTimePicker, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, View view) {
        Long value = pinPeriodic.getValue();
        pinPeriodic.setValue(Long.valueOf(TimeUnit.HOURS.toMillis(materialTimePicker.getHour()) + TimeUnit.MINUTES.toMillis(materialTimePicker.getMinute())));
        if (materialTimePicker.getHour() == 0 && materialTimePicker.getMinute() == 0) {
            long millis = 0;
            if (value != null && value.longValue() == 0) {
                millis = TimeUnit.HOURS.toMillis(24L);
            }
            pinPeriodic.setValue(Long.valueOf(millis));
            pin.notifyValueUpdated(task);
        } else {
            pin.notifyValueUpdated(task);
        }
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    final void launchRingtonePicker(Task task, CardNode card, Pin pin, PinString strPin) {
        MainActivity activity = MainApplication.getInstance().getActivity();
        if (activity == null) {
            return;
        }
        activity.launcherRingtone(strPin.getValue(), new PinActionDispatcher$$ExternalSyntheticLambda22(strPin, pin, task, this, card));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchRingtonePicker$lambda$47(PinString pinString, Pin pin, Task task, PinActionDispatcher pinActionDispatcher, CardNode cardNode, int i, Intent intent) {
        if (i != -1 || intent == null) {
            return;
        }
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
        pinString.setValue(uri != null ? uri.toString() : null);
        pin.notifyValueUpdated(task);
        pinActionDispatcher.onRefreshCard.invoke(cardNode.actionId);
    }

    final void launchPinShortcut(Context context, Task task, Action action) {
        Object systemService = context.getSystemService("shortcut");
        ShortcutManager shortcutManager = systemService instanceof ShortcutManager ? (ShortcutManager) systemService : null;
        if (shortcutManager != null && shortcutManager.isRequestPinShortcutSupported()) {
            new SelectIconDialog(context, new PinActionDispatcher$$ExternalSyntheticLambda4(context, action, task, shortcutManager)).show();
            Toast.makeText(context, R.string.select_icon_tips, 0).show();
        } else {
            Toast.makeText(context, R.string.device_not_support_shortcut, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchPinShortcut$lambda$49(Context context, Action action, Task task, ShortcutManager shortcutManager, Bitmap bitmap) {
        Intent intent = new Intent(context, (Class<?>) InstantActivity.class);
        intent.setAction(InstantActivity.INTENT_KEY_DO_ACTION);
        intent.addFlags(268435456);
        intent.putExtra(InstantActivity.TASK_ID, task.getId());
        intent.putExtra(InstantActivity.ACTION_ID, action.getId());
        String description = action.getDescription();
        String str = description;
        if (str == null || str.length() == 0) {
            description = task.getTitle();
        }
        ShortcutInfo shortcutInfoBuild = new ShortcutInfo.Builder(context, action.getId()).setShortLabel(description).setIcon(Icon.createWithBitmap(bitmap)).setIntent(intent).build();
        Intrinsics.checkNotNullExpressionValue(shortcutInfoBuild, "build(...)");
        shortcutManager.requestPinShortcut(shortcutInfoBuild, null);
    }
}
