package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.list.ListActionLinkEventHandler;
import top.bogey.touch_tool.bean.action.list.MakeListAction;
import top.bogey.touch_tool.bean.action.map.MakeMapAction;
import top.bogey.touch_tool.bean.action.map.MapActionLinkEventHandler;
import top.bogey.touch_tool.bean.action.normal.InputConfigAction;
import top.bogey.touch_tool.bean.action.parent.DynamicPinsAction;
import top.bogey.touch_tool.bean.action.task.CustomEndAction;
import top.bogey.touch_tool.bean.action.task.CustomStartAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.PinInfo;
import top.bogey.touch_tool.bean.pin.pin_objects.PinAdd;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinMap;
import top.bogey.touch_tool.bean.pin.pin_objects.PinObject;
import top.bogey.touch_tool.bean.pin.pin_objects.PinSubType;
import top.bogey.touch_tool.bean.pin.pin_objects.PinType;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinList;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_string.PinString;
import top.bogey.touch_tool.bean.pin.special_pin.NotShowPin;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.bean.task.Variable;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.DisplayUtil;
import top.bogey.touch_tool.utils.ui.IDragAbleRecycleViewAdapter;

/* JADX INFO: compiled from: CardInspectorBottomSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JP\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\"\b\u0002\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJ(\u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bH\u0002J6\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0002¨\u0006 "}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/CardInspectorBottomSheet;", "", "<init>", "()V", "show", "", "hostView", "Landroid/view/View;", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "onAssignNet", "Lkotlin/Function2;", "Ltop/bogey/touch_tool/bean/pin/Pin;", "Lkotlin/Function0;", "onMutated", "buildRowsForAction", "outRows", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/canvas/CardInspectorBottomSheet$RowItem;", "Lkotlin/collections/ArrayList;", "resolveGroupSize", "", "addCreateListButtons", "context", "Landroid/content/Context;", "bar", "Landroid/widget/LinearLayout;", "onChanged", "RowItem", "InspectorAdapter", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class CardInspectorBottomSheet {
    public static final CardInspectorBottomSheet INSTANCE = new CardInspectorBottomSheet();

    CardInspectorBottomSheet() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CardInspectorBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/CardInspectorBottomSheet$RowItem;", "", "pins", "", "Ltop/bogey/touch_tool/bean/pin/Pin;", "draggable", "", "customEditable", "<init>", "(Ljava/util/List;ZZ)V", "getPins", "()Ljava/util/List;", "getDraggable", "()Z", "getCustomEditable", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    static final class RowItem {
        final boolean customEditable;
        final boolean draggable;
        final List<Pin> pins;

        public RowItem(List<Pin> pins, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(pins, "pins");
            this.pins = pins;
            this.draggable = z;
            this.customEditable = z2;
        }

        public final List<Pin> getPins() {
            return this.pins;
        }

        public final boolean getDraggable() {
            return this.draggable;
        }

        public final boolean getCustomEditable() {
            return this.customEditable;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void show$default(CardInspectorBottomSheet cardInspectorBottomSheet, View view, Task task, Action action, Function2 function2, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function2 = null;
        }
        cardInspectorBottomSheet.show(view, task, action, function2, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, top.bogey.touch_tool.ui.blueprint.canvas.CardInspectorBottomSheet$InspectorAdapter] */
    public final void show(View hostView, Task task, Action action, Function2<Pin, Function0<Unit>, Unit> onAssignNet, Function0<Unit> onMutated) {
        Ref.ObjectRef objectRef;
        LinearLayout linearLayout;
        InspectorAdapter inspectorAdapter;
        InspectorAdapter inspectorAdapter2;
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onMutated, "onMutated");
        Context context = hostView.getContext();
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        int iDp2px = (int) DisplayUtil.dp2px(context, 12.0f);
        int i = iDp2px / 2;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        TextView textView = new TextView(context);
        textView.setText(action.getTitle() + " · " + context.getString(R.string.blueprint_inspector_title));
        textView.setTextSize(16.0f);
        textView.setTextColor(DisplayUtil.getAttrColor(context, com.google.android.material.R.attr.colorOnSurface));
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout3.addView(textView);
        MaterialButton materialButton = new MaterialButton(context, null, com.google.android.material.R.attr.materialButtonTonalStyle);
        materialButton.setText(context.getString(R.string.close));
        materialButton.setOnClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda14(bottomSheetDialog));
        linearLayout3.addView(materialButton);
        linearLayout2.addView(linearLayout3);
        TextView textView2 = new TextView(context);
        textView2.setText(context.getString(R.string.blueprint_inspector_reorder_hint));
        textView2.setTextSize(12.0f);
        textView2.setTextColor(DisplayUtil.getAttrColor(context, com.google.android.material.R.attr.colorOnSurfaceVariant));
        textView2.setPadding(0, i / 2, 0, i);
        linearLayout2.addView(textView2);
        ArrayList arrayList = new ArrayList();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout4.setPadding(0, 0, 0, i);
        boolean z = action instanceof CustomStartAction;
        if (z || (action instanceof CustomEndAction)) {
            objectRef = objectRef2;
            MaterialButton materialButton2 = new MaterialButton(context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
            materialButton2.setText(context.getString(R.string.blueprint_inspector_add_param));
            materialButton2.setOnClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda15(action, z, onMutated, arrayList, objectRef));
            linearLayout = linearLayout4;
            linearLayout.addView(materialButton2);
            linearLayout.addView(new View(context), new LinearLayout.LayoutParams(i, 1));
            MaterialButton materialButton3 = new MaterialButton(context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
            materialButton3.setText(context.getString(R.string.blueprint_inspector_add_exec));
            materialButton3.setOnClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda1(action, z, onMutated, arrayList, objectRef));
            linearLayout.addView(materialButton3);
        } else {
            if (action instanceof InputConfigAction) {
                MaterialButton materialButton4 = new MaterialButton(context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
                materialButton4.setText(context.getString(R.string.blueprint_inspector_add_param));
                materialButton4.setOnClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda2(action, onMutated, arrayList, objectRef2));
                linearLayout4.addView(materialButton4);
            } else if ((action instanceof MakeListAction) || (action instanceof MakeMapAction)) {
                Intrinsics.checkNotNull(context);
                objectRef = objectRef2;
                addCreateListButtons(context, task, action, linearLayout4, new CardInspectorBottomSheet$$ExternalSyntheticLambda3(onMutated, arrayList, action, objectRef2));
                linearLayout = linearLayout4;
            } else if (action instanceof DynamicPinsAction) {
                List<Pin> pins = action.getPins();
                Intrinsics.checkNotNullExpressionValue(pins, "getPins(...)");
                List<Pin> list = pins;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<Pin> it = list.iterator();
                    while (it.hasNext()) {
                        if (((Pin) it.next()).getValue() instanceof PinAdd) {
                            MaterialButton materialButton5 = new MaterialButton(context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
                            materialButton5.setText(context.getString(R.string.blueprint_inspector_add_param));
                            materialButton5.setOnClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda4(action, onMutated, arrayList, objectRef2));
                            linearLayout4.addView(materialButton5);
                            break;
                        }
                    }
                }
            }
            linearLayout = linearLayout4;
            objectRef = objectRef2;
        }
        if (linearLayout.getChildCount() > 0) {
            linearLayout2.addView(linearLayout);
        }
        RecyclerView recyclerView = new RecyclerView(context);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        Intrinsics.checkNotNull(context);
        Ref.ObjectRef objectRef3 = objectRef;
        objectRef3.element = new InspectorAdapter(context, hostView, task, action, arrayList, onAssignNet, new CardInspectorBottomSheet$$ExternalSyntheticLambda5(onMutated, arrayList, action, objectRef3), onMutated);
        if (objectRef3.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            inspectorAdapter = null;
        } else {
            inspectorAdapter = (InspectorAdapter) objectRef3.element;
        }
        recyclerView.setAdapter(inspectorAdapter);
        show$rebuildRows(arrayList, action, objectRef3);
        if (objectRef3.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            inspectorAdapter2 = null;
        } else {
            inspectorAdapter2 = (InspectorAdapter) objectRef3.element;
        }
        new ItemTouchHelper(new CardInspectorBottomSheet$show$touchHelper$1(arrayList, inspectorAdapter2)).attachToRecyclerView(recyclerView);
        linearLayout2.addView(recyclerView, new LinearLayout.LayoutParams(-1, (int) (DisplayUtil.getScreenSize(context).getHeight() * 0.55f)));
        bottomSheetDialog.setContentView(linearLayout2);
        bottomSheetDialog.getBehavior().setState(3);
        bottomSheetDialog.setOnDismissListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda6(onMutated));
        bottomSheetDialog.show();
    }

    static final void show$rebuildRows(ArrayList<RowItem> arrayList, Action action, Ref.ObjectRef<InspectorAdapter> objectRef) {
        InspectorAdapter inspectorAdapter;
        arrayList.clear();
        INSTANCE.buildRowsForAction(action, arrayList);
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            inspectorAdapter = null;
        } else {
            inspectorAdapter = objectRef.element;
        }
        inspectorAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$8$lambda$7(Action action, boolean z, Function0 function0, ArrayList arrayList, Ref.ObjectRef objectRef, View view) {
        action.addPin(new Pin(new PinString(), 0, z, true));
        show$rebuildRows(arrayList, action, objectRef);
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$10$lambda$9(Action action, boolean z, Function0 function0, ArrayList arrayList, Ref.ObjectRef objectRef, View view) {
        action.addPin(new Pin(new PinExecute(), 0, z, true));
        show$rebuildRows(arrayList, action, objectRef);
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$14$lambda$13(Action action, Function0 function0, ArrayList arrayList, Ref.ObjectRef objectRef, View view) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Pin pin = new Pin(new PinString(), 0, false, true);
        pin.setUid(string);
        Pin pin2 = new Pin(new PinString(), 0, true, false);
        pin2.setUid(string);
        action.addPin(pin);
        action.addPin(pin2);
        show$rebuildRows(arrayList, action, objectRef);
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$15(Function0 function0, ArrayList arrayList, Action action, Ref.ObjectRef objectRef) {
        show$rebuildRows(arrayList, action, objectRef);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$20$lambda$19(Action action, Function0 function0, ArrayList arrayList, Ref.ObjectRef objectRef, View view) {
        Object next;
        List<Pin> pins = action.getPins();
        Intrinsics.checkNotNullExpressionValue(pins, "getPins(...)");
        Iterator<Pin> it = pins.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Pin) next).getValue() instanceof PinAdd));
        Pin pin = (Pin) next;
        PinAdd pinAdd = pin != null ? (PinAdd) pin.getValue() : null;
        if (pin == null || pinAdd == null) {
            return;
        }
        for (Pin pin2 : pinAdd.getPins()) {
            Pin pinNewCopy = pin2.newCopy();
            pinNewCopy.setUid(UUID.randomUUID().toString());
            pinNewCopy.setTitleId(pin2.getTitleId());
            pinNewCopy.setDynamic(true);
            action.addPin(pin, pinNewCopy);
        }
        show$rebuildRows(arrayList, action, objectRef);
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$22(Function0 function0, ArrayList arrayList, Action action, Ref.ObjectRef objectRef) {
        show$rebuildRows(arrayList, action, objectRef);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void buildRowsForAction(Action action, ArrayList<RowItem> outRows) {
        if ((action instanceof MakeListAction) || (action instanceof MakeMapAction)) {
            List<Pin> dynamicPins = ((DynamicPinsAction) action).getDynamicPins();
            int i = action instanceof MakeMapAction ? 2 : 1;
            for (int i2 = 0; i2 < dynamicPins.size(); i2 += i) {
                ArrayList arrayList = new ArrayList(i);
                for (int i3 = 0; i3 < i; i3++) {
                    int i4 = i2 + i3;
                    if (i4 < dynamicPins.size()) {
                        arrayList.add(dynamicPins.get(i4));
                    }
                }
                outRows.add(new RowItem(arrayList, true, false));
            }
            return;
        }
        if ((action instanceof CustomStartAction) || (action instanceof CustomEndAction) || (action instanceof InputConfigAction)) {
            for (Pin pin : action.getPins()) {
                if (pin.isDynamic()) {
                    outRows.add(new RowItem(CollectionsKt.mutableListOf(pin), true, true));
                }
            }
            return;
        }
        int iResolveGroupSize = resolveGroupSize(action);
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = null;
            for (Pin pin2 : action.getPins()) {
                if (!(pin2 instanceof NotShowPin) && !(pin2.getValue() instanceof PinAdd)) {
                    if (pin2.isDynamic()) {
                        boolean z = !(pin2.getValue() instanceof PinExecute) && action.getType().name().contains("START");
                        if (iResolveGroupSize > 1) {
                            if (arrayList2 == null || i5 % iResolveGroupSize == 0) {
                                arrayList2 = new ArrayList(iResolveGroupSize);
                                outRows.add(new RowItem(arrayList2, true, false));
                            }
                            Intrinsics.checkNotNull(pin2);
                            arrayList2.add(pin2);
                            i5++;
                        } else {
                            outRows.add(new RowItem(CollectionsKt.mutableListOf(pin2), true, z));
                        }
                    } else {
                        outRows.add(new RowItem(CollectionsKt.mutableListOf(pin2), false, false));
                    }
                }
            }
            return;
        }
    }

    final int resolveGroupSize(Action action) {
        Iterator<Pin> it = action.getPins().iterator();
        while (it.hasNext()) {
            PinBase value = it.next().getValue();
            if (value instanceof PinAdd) {
                return Math.max(1, ((PinAdd) value).getPins().size());
            }
        }
        return 1;
    }

    final void addCreateListButtons(Context context, Task task, Action action, LinearLayout bar, Function0<Unit> onChanged) {
        String title;
        String title2;
        String title3;
        Map<PinType, List<PinInfo>> customPinInfoMap = PinInfo.getCustomPinInfoMap();
        if (action instanceof MakeListAction) {
            MaterialButton materialButton = new MaterialButton(context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
            PinInfo pinInfo = PinInfo.getPinInfo(((PinList) ((MakeListAction) action).getListPin().getValue()).getValueType());
            materialButton.setText((pinInfo == null || (title3 = pinInfo.getTitle()) == null) ? "" : title3);
            materialButton.setOnClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda10(materialButton, action, task, onChanged, context, customPinInfoMap));
            bar.addView(materialButton);
        } else if (action instanceof MakeMapAction) {
            PinMap pinMap = (PinMap) ((MakeMapAction) action).getMapPin().getValue();
            MaterialButton materialButton2 = new MaterialButton(context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
            PinInfo pinInfo2 = PinInfo.getPinInfo(pinMap.getKeyType());
            materialButton2.setText((pinInfo2 == null || (title2 = pinInfo2.getTitle()) == null) ? "" : title2);
            materialButton2.setOnClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda11(materialButton2, action, task, onChanged, context, customPinInfoMap));
            bar.addView(materialButton2);
            bar.addView(new View(context), new LinearLayout.LayoutParams((int) DisplayUtil.dp2px(context, 8.0f), 1));
            MaterialButton materialButton3 = new MaterialButton(context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
            PinInfo pinInfo3 = PinInfo.getPinInfo(pinMap.getValueType());
            materialButton3.setText((pinInfo3 == null || (title = pinInfo3.getTitle()) == null) ? "" : title);
            materialButton3.setOnClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda12(materialButton3, action, task, onChanged, context, customPinInfoMap));
            bar.addView(materialButton3);
        }
        MaterialButton materialButton4 = new MaterialButton(context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
        materialButton4.setText("+");
        materialButton4.setOnClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda13(action, onChanged));
        bar.addView(new View(context), new LinearLayout.LayoutParams((int) DisplayUtil.dp2px(context, 8.0f), 1));
        bar.addView(materialButton4);
    }

    static final void addCreateListButtons$showTypePicker(Context context, Map<PinType, List<PinInfo>> map, MaterialButton materialButton, Function1<PinInfo, Unit> function1) {
        ListPopupWindow listPopupWindow = new ListPopupWindow(context);
        ArrayList arrayList = new ArrayList();
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.widget_textview_item);
        Intrinsics.checkNotNull(map);
        Iterator<Map.Entry<PinType, List<PinInfo>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            List<PinInfo> value = it.next().getValue();
            Intrinsics.checkNotNull(value);
            for (PinInfo pinInfo : value) {
                arrayAdapter.add(pinInfo.getTitle());
                arrayList.add(pinInfo);
            }
        }
        listPopupWindow.setAdapter(arrayAdapter);
        listPopupWindow.setAnchorView(materialButton);
        listPopupWindow.setModal(true);
        listPopupWindow.setWidth(DisplayUtil.measureArrayAdapterContentWidth(context, arrayAdapter));
        listPopupWindow.setOnItemClickListener(new CardInspectorBottomSheet$$ExternalSyntheticLambda8(function1, arrayList, listPopupWindow));
        listPopupWindow.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addCreateListButtons$showTypePicker$lambda$26(Function1 function1, ArrayList arrayList, ListPopupWindow listPopupWindow, AdapterView adapterView, View view, int i, long j) {
        Object obj = arrayList.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        function1.invoke(obj);
        listPopupWindow.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addCreateListButtons$lambda$29(MaterialButton materialButton, Action action, Task task, Function0 function0, Context context, Map map, View view) {
        addCreateListButtons$showTypePicker(context, map, materialButton, new CardInspectorBottomSheet$$ExternalSyntheticLambda0(materialButton, action, task, function0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCreateListButtons$lambda$29$lambda$28(MaterialButton materialButton, Action action, Task task, Function0 function0, PinInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        materialButton.setText(info.getTitle());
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
        ListActionLinkEventHandler.onLinkedTo(makeListAction.getDynamicTypePins(), task, listPin, new Pin(info.newInstance()), true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addCreateListButtons$lambda$32(MaterialButton materialButton, Action action, Task task, Function0 function0, Context context, Map map, View view) {
        addCreateListButtons$showTypePicker(context, map, materialButton, new CardInspectorBottomSheet$$ExternalSyntheticLambda7(materialButton, action, task, function0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCreateListButtons$lambda$32$lambda$31(MaterialButton materialButton, Action action, Task task, Function0 function0, PinInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        materialButton.setText(info.getTitle());
        MakeMapAction makeMapAction = (MakeMapAction) action;
        Pin mapPin = makeMapAction.getMapPin();
        if (!((PinMap) mapPin.getValue()).isDynamicKey()) {
            List<Pin> dynamicKeyTypePins = makeMapAction.getDynamicKeyTypePins();
            Intrinsics.checkNotNullExpressionValue(dynamicKeyTypePins, "getDynamicKeyTypePins(...)");
            Iterator<Pin> it = dynamicKeyTypePins.iterator();
            while (it.hasNext()) {
                ((Pin) it.next()).clearLinks(task);
            }
            mapPin.clearLinks(task);
        }
        List<Pin> dynamicTypePins = makeMapAction.getDynamicTypePins();
        List<Pin> dynamicKeyTypePins2 = makeMapAction.getDynamicKeyTypePins();
        List<Pin> dynamicValueTypePins = makeMapAction.getDynamicValueTypePins();
        PinBase pinBaseNewInstance = info.newInstance();
        Intrinsics.checkNotNull(pinBaseNewInstance, "null cannot be cast to non-null type top.bogey.touch_tool.bean.pin.pin_objects.PinObject");
        MapActionLinkEventHandler.onLinkedTo(dynamicTypePins, dynamicKeyTypePins2, dynamicValueTypePins, task, mapPin, new Pin(new PinMap((PinObject) pinBaseNewInstance, new PinObject(PinSubType.DYNAMIC))), true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addCreateListButtons$lambda$35(MaterialButton materialButton, Action action, Task task, Function0 function0, Context context, Map map, View view) {
        addCreateListButtons$showTypePicker(context, map, materialButton, new CardInspectorBottomSheet$$ExternalSyntheticLambda9(materialButton, action, task, function0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCreateListButtons$lambda$35$lambda$34(MaterialButton materialButton, Action action, Task task, Function0 function0, PinInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        materialButton.setText(info.getTitle());
        MakeMapAction makeMapAction = (MakeMapAction) action;
        Pin mapPin = makeMapAction.getMapPin();
        if (!((PinMap) mapPin.getValue()).isDynamicValue()) {
            List<Pin> dynamicValueTypePins = makeMapAction.getDynamicValueTypePins();
            Intrinsics.checkNotNullExpressionValue(dynamicValueTypePins, "getDynamicValueTypePins(...)");
            Iterator<Pin> it = dynamicValueTypePins.iterator();
            while (it.hasNext()) {
                ((Pin) it.next()).clearLinks(task);
            }
            mapPin.clearLinks(task);
        }
        List<Pin> dynamicTypePins = makeMapAction.getDynamicTypePins();
        List<Pin> dynamicKeyTypePins = makeMapAction.getDynamicKeyTypePins();
        List<Pin> dynamicValueTypePins2 = makeMapAction.getDynamicValueTypePins();
        PinObject pinObject = new PinObject(PinSubType.DYNAMIC);
        PinBase pinBaseNewInstance = info.newInstance();
        Intrinsics.checkNotNull(pinBaseNewInstance, "null cannot be cast to non-null type top.bogey.touch_tool.bean.pin.pin_objects.PinObject");
        MapActionLinkEventHandler.onLinkedTo(dynamicTypePins, dynamicKeyTypePins, dynamicValueTypePins2, task, mapPin, new Pin(new PinMap(pinObject, (PinObject) pinBaseNewInstance)), true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addCreateListButtons$lambda$39$lambda$38(Action action, Function0 function0, View view) {
        Object next;
        List<Pin> pins = action.getPins();
        Intrinsics.checkNotNullExpressionValue(pins, "getPins(...)");
        Iterator<Pin> it = pins.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Pin) next).getValue() instanceof PinAdd));
        Pin pin = (Pin) next;
        PinAdd pinAdd = pin != null ? (PinAdd) pin.getValue() : null;
        if (pin == null || pinAdd == null) {
            return;
        }
        for (Pin pin2 : pinAdd.getPins()) {
            Pin pinNewCopy = pin2.newCopy();
            pinNewCopy.setUid(UUID.randomUUID().toString());
            pinNewCopy.setTitleId(pin2.getTitleId());
            pinNewCopy.setDynamic(true);
            action.addPin(pin, pinNewCopy);
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CardInspectorBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00013B}\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f\u0012 \u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001aH\u0016J\b\u0010$\u001a\u00020\u001aH\u0016J\u0018\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u001aH\u0016J\u0018\u0010(\u001a\u00020\u00142\u0006\u0010!\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0012H\u0002J\u001a\u0010+\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0,H\u0002J\u0018\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\u001aH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u001b\u001a&\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u001d0\u001d \u001e*\u0012\u0012\u000e\b\u0001\u0012\n \u001e*\u0004\u0018\u00010\u001d0\u001d0\u001c0\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f¨\u00064"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/CardInspectorBottomSheet$InspectorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Ltop/bogey/touch_tool/ui/blueprint/canvas/CardInspectorBottomSheet$InspectorAdapter$VH;", "Ltop/bogey/touch_tool/utils/ui/IDragAbleRecycleViewAdapter;", "context", "Landroid/content/Context;", "hostView", "Landroid/view/View;", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "rows", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/canvas/CardInspectorBottomSheet$RowItem;", "Lkotlin/collections/ArrayList;", "onAssignNet", "Lkotlin/Function2;", "Ltop/bogey/touch_tool/bean/pin/Pin;", "Lkotlin/Function0;", "", "onRebuild", "onMutated", "<init>", "(Landroid/content/Context;Landroid/view/View;Ltop/bogey/touch_tool/bean/task/Task;Ltop/bogey/touch_tool/bean/action/Action;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "pad", "", "typeNames", "", "", "kotlin.jvm.PlatformType", "[Ljava/lang/String;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemCount", "onBindViewHolder", "holder", "position", "bindCustomTypeBar", "Landroid/widget/LinearLayout;", "pin", "buildFilteredPinInfoMap", "", "Ltop/bogey/touch_tool/bean/pin/pin_objects/PinType;", "", "Ltop/bogey/touch_tool/bean/pin/PinInfo;", "swap", "from", "to", "VH", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class VH extends RecyclerView.ViewHolder {
        final MaterialCardView card;
        final LinearLayout container;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VH(MaterialCardView card, LinearLayout container) {
            super(card);
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(container, "container");
            this.card = card;
            this.container = container;
        }

        public final MaterialCardView getCard() {
            return this.card;
        }

        public final LinearLayout getContainer() {
            return this.container;
        }
    }

    static final class InspectorAdapter extends RecyclerView.Adapter<CardInspectorBottomSheet.VH> implements IDragAbleRecycleViewAdapter {
        final Action action;
        final Context context;
        final View hostView;
        final Function2<Pin, Function0<Unit>, Unit> onAssignNet;
        final Function0<Unit> onMutated;
        final Function0<Unit> onRebuild;
        final int pad;
        final ArrayList<RowItem> rows;
        final Task task;
        final String[] typeNames;

        /* JADX WARN: Multi-variable type inference failed */
        public InspectorAdapter(Context context, View hostView, Task task, Action action, ArrayList<RowItem> rows, Function2<Pin, Function0<Unit>, Unit> function2, Function0<Unit> onRebuild, Function0<Unit> onMutated) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(rows, "rows");
            Intrinsics.checkNotNullParameter(onRebuild, "onRebuild");
            Intrinsics.checkNotNullParameter(onMutated, "onMutated");
            this.context = context;
            this.hostView = hostView;
            this.task = task;
            this.action = action;
            this.rows = rows;
            this.onAssignNet = function2;
            this.onRebuild = onRebuild;
            this.onMutated = onMutated;
            this.pad = (int) DisplayUtil.dp2px(context, 8.0f);
            String[] stringArray = context.getResources().getStringArray(R.array.pin_simple_type);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            this.typeNames = stringArray;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public VH onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            MaterialCardView materialCardView = new MaterialCardView(this.context);
            materialCardView.setRadius(DisplayUtil.dp2px(materialCardView.getContext(), 10.0f));
            materialCardView.setStrokeWidth((int) DisplayUtil.dp2px(materialCardView.getContext(), 1.0f));
            materialCardView.setStrokeColor(DisplayUtil.getAttrColor(materialCardView.getContext(), com.google.android.material.R.attr.colorOutlineVariant));
            materialCardView.setCardBackgroundColor(DisplayUtil.getAttrColor(materialCardView.getContext(), com.google.android.material.R.attr.colorSurfaceVariant));
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
            layoutParams.bottomMargin = this.pad / 2;
            materialCardView.setLayoutParams(layoutParams);
            LinearLayout linearLayout = new LinearLayout(this.context);
            linearLayout.setOrientation(1);
            int i = this.pad;
            linearLayout.setPadding(i, i / 2, i, i / 2);
            materialCardView.addView(linearLayout);
            return new VH(materialCardView, linearLayout);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.rows.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(VH holder, int position) {
            int i;
            String string;
            String string2;
            String strTake;
            Intrinsics.checkNotNullParameter(holder, "holder");
            RowItem rowItem = this.rows.get(position);
            Intrinsics.checkNotNullExpressionValue(rowItem, "get(...)");
            RowItem rowItem2 = rowItem;
            holder.getContainer().removeAllViews();
            if (rowItem2.getPins().isEmpty()) {
                return;
            }
            Pin pin = rowItem2.getPins().get(0);
            LinearLayout linearLayout = new LinearLayout(this.context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            if (rowItem2.getDraggable()) {
                MaterialButton materialButton = new MaterialButton(this.context, null, R.attr.iconButton);
                materialButton.setIconResource(R.drawable.icon_drag_pan);
                materialButton.setClickable(false);
                linearLayout.addView(materialButton);
            }
            if (rowItem2.getCustomEditable()) {
                EditText editText = new EditText(this.context);
                editText.setText(pin.getTitle());
                editText.setHint(editText.getContext().getString(R.string.blueprint_pin_name_hint));
                editText.setSingleLine(true);
                editText.setTextSize(13.0f);
                editText.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                editText.addTextChangedListener(new CardInspectorBottomSheet$InspectorAdapter$onBindViewHolder$edit$1$1(pin, this));
                linearLayout.addView(editText);
            } else {
                TextView textView = new TextView(this.context);
                StringBuilder joinBuilder = new StringBuilder();
                for (Pin joinPin : rowItem2.getPins()) {
                    if (joinBuilder.length() > 0) joinBuilder.append(" / ");
                    joinBuilder.append(InspectorAdapter.onBindViewHolder$lambda$7$lambda$6(joinPin));
                }
                textView.setText(joinBuilder.toString());
                textView.setTextSize(13.0f);
                textView.setTextColor(DisplayUtil.getAttrColor(textView.getContext(), com.google.android.material.R.attr.colorOnSurface));
                textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout.addView(textView);
            }
            for (Pin pin2 : rowItem2.getPins()) {
                PinBase value = pin2.getValue();
                if (!(value instanceof PinExecute) && !pin2.isOut() && !pin2.isLinked()) {
                    PinInfo pinInfo = PinInfo.getPinInfo(value);
                    if ((pinInfo != null ? pinInfo.getWidget() : null) != null) {
                        MaterialButton materialButton2 = new MaterialButton(this.context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
                        String str = "...";
                        if (value != null && (string2 = value.toString()) != null && (strTake = StringsKt.take(string2, 10)) != null) {
                            String str2 = strTake;
                            str = str2.length() != 0 ? str2 : "...";
                        }
                        materialButton2.setText(str);
                        materialButton2.setTextSize(11.0f);
                        materialButton2.setMinHeight(0);
                        materialButton2.setMinimumHeight((int) DisplayUtil.dp2px(materialButton2.getContext(), 32.0f));
                        int i2 = this.pad;
                        materialButton2.setPadding(i2, 0, i2, 0);
                        materialButton2.setOnClickListener(new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda11(this, pin2, rowItem2, materialButton2));
                        linearLayout.addView(materialButton2);
                        linearLayout.addView(new View(this.context), new LinearLayout.LayoutParams(this.pad / 2, 1));
                    }
                }
            }
            if (rowItem2.getPins().size() == 1 && pin.linkAble() && this.onAssignNet != null) {
                if (pin.hasNetName()) {
                    i = com.google.android.material.R.attr.materialButtonTonalStyle;
                } else {
                    i = com.google.android.material.R.attr.materialButtonOutlinedStyle;
                }
                MaterialButton materialButton3 = new MaterialButton(this.context, null, i);
                if (pin.hasNetName()) {
                    string = "#" + pin.getNetName();
                } else {
                    string = materialButton3.getContext().getString(R.string.blueprint_net_badge_label);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                materialButton3.setText(string);
                materialButton3.setTextSize(11.0f);
                materialButton3.setMinHeight(0);
                materialButton3.setMinimumHeight((int) DisplayUtil.dp2px(materialButton3.getContext(), 32.0f));
                int i3 = this.pad;
                materialButton3.setPadding(i3, 0, i3, 0);
                materialButton3.setOnClickListener(new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda12(this, pin, holder));
                linearLayout.addView(materialButton3);
            }
            if (pin.isDynamic()) {
                MaterialButton materialButton4 = new MaterialButton(this.context, null, R.attr.iconButton);
                materialButton4.setIconResource(R.drawable.icon_remove);
                materialButton4.setOnClickListener(new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda13(this, pin));
                linearLayout.addView(materialButton4);
            }
            holder.getContainer().addView(linearLayout);
            if (rowItem2.getCustomEditable() && (pin.getValue() instanceof PinObject)) {
                bindCustomTypeBar(holder.getContainer(), pin);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence onBindViewHolder$lambda$7$lambda$6(Pin p) {
            PinInfo pinInfo;
            String str;
            Intrinsics.checkNotNullParameter(p, "p");
            String title = p.getTitle();
            String str2 = title;
            if ((str2 == null || str2.length() == 0) && ((pinInfo = PinInfo.getPinInfo(p.getValue())) == null || (title = pinInfo.getTitle()) == null)) {
                String id = p.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                title = StringsKt.take(id, 6);
            }
            if (p.isVertical() && p.isOut()) {
                str = " [出]";
            } else if (!p.isVertical() || p.isOut()) {
                str = (p.isVertical() || !p.isOut()) ? "" : " [输出]";
            } else {
                str = " [入]";
            }
            return title + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$12$lambda$11(InspectorAdapter inspectorAdapter, Pin pin, RowItem rowItem, MaterialButton materialButton, View view) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int[] iArr2 = new int[2];
            inspectorAdapter.hostView.getLocationInWindow(iArr2);
            int i = iArr[0];
            int i2 = iArr2[0];
            PinInlineEditPopup.INSTANCE.show(inspectorAdapter.hostView, new RectF(i - i2, iArr[1] - iArr2[1], (i - i2) + view.getWidth(), (iArr[1] - iArr2[1]) + view.getHeight()), inspectorAdapter.task, inspectorAdapter.action, pin, (448 & 32) != 0 ? false : rowItem.getCustomEditable(), (448 & 64) != 0 ? false : false, (448 & 128) != 0 ? false : false, (448 & 256) != 0 ? null : null, new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda0(materialButton, pin, inspectorAdapter));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onBindViewHolder$lambda$12$lambda$11$lambda$10(MaterialButton materialButton, Pin pin, InspectorAdapter inspectorAdapter) {
            String string;
            String strTake;
            PinBase value = pin.getValue();
            String str = "...";
            if (value != null && (string = value.toString()) != null && (strTake = StringsKt.take(string, 10)) != null) {
                String str2 = strTake;
                str = str2.length() != 0 ? str2 : "...";
            }
            materialButton.setText(str);
            inspectorAdapter.onMutated.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$15$lambda$14(InspectorAdapter inspectorAdapter, Pin pin, VH vh, View view) {
            inspectorAdapter.onAssignNet.invoke(pin, new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda9(inspectorAdapter, vh));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onBindViewHolder$lambda$15$lambda$14$lambda$13(InspectorAdapter inspectorAdapter, VH vh) {
            inspectorAdapter.notifyItemChanged(RangesKt.coerceAtLeast(vh.getBindingAdapterPosition(), 0));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$17$lambda$16(InspectorAdapter inspectorAdapter, Pin pin, View view) {
            inspectorAdapter.action.removePin(inspectorAdapter.task, pin);
            inspectorAdapter.onRebuild.invoke();
        }

        final void bindCustomTypeBar(LinearLayout parent, Pin pin) {
            String title;
            String title2;
            PinObject pinObject = (PinObject) pin.getValue();
            if (pinObject == null) {
                return;
            }
            PinBase pinBaseCopy = pinObject.copy();
            Intrinsics.checkNotNull(pinBaseCopy, "null cannot be cast to non-null type top.bogey.touch_tool.bean.pin.pin_objects.PinObject");
            Variable variable = new Variable((PinObject) pinBaseCopy);
            Map<PinType, List<PinInfo>> mapBuildFilteredPinInfoMap = buildFilteredPinInfoMap();
            LinearLayout linearLayout = new LinearLayout(this.context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            if (!(this.action instanceof InputConfigAction)) {
                MaterialButton materialButton = new MaterialButton(this.context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
                String[] strArr = this.typeNames;
                int iOrdinal = variable.getType().ordinal();
                materialButton.setText((iOrdinal < 0 || iOrdinal >= strArr.length) ? "" : strArr[iOrdinal]);
                materialButton.setTextSize(11.0f);
                materialButton.setMinHeight(0);
                materialButton.setMinimumHeight((int) DisplayUtil.dp2px(materialButton.getContext(), 32.0f));
                materialButton.setOnClickListener(new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda1(materialButton, this, variable, pin));
                linearLayout.addView(materialButton);
                linearLayout.addView(new View(this.context), new LinearLayout.LayoutParams(this.pad / 2, 1));
            }
            MaterialButton materialButton2 = new MaterialButton(this.context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
            PinInfo keyPinInfo = variable.getKeyPinInfo();
            materialButton2.setText((keyPinInfo == null || (title2 = keyPinInfo.getTitle()) == null) ? "" : title2);
            materialButton2.setTextSize(11.0f);
            materialButton2.setMinHeight(0);
            materialButton2.setMinimumHeight((int) DisplayUtil.dp2px(materialButton2.getContext(), 32.0f));
            materialButton2.setOnClickListener(new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda2(materialButton2, variable, pin, this, mapBuildFilteredPinInfoMap));
            linearLayout.addView(materialButton2);
            if (!(this.action instanceof InputConfigAction) && variable.getType() == Variable.VariableType.MAP) {
                linearLayout.addView(new View(this.context), new LinearLayout.LayoutParams(this.pad / 2, 1));
                MaterialButton materialButton3 = new MaterialButton(this.context, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
                PinInfo valuePinInfo = variable.getValuePinInfo();
                materialButton3.setText((valuePinInfo == null || (title = valuePinInfo.getTitle()) == null) ? "" : title);
                materialButton3.setTextSize(11.0f);
                materialButton3.setMinHeight(0);
                materialButton3.setMinimumHeight((int) DisplayUtil.dp2px(materialButton3.getContext(), 32.0f));
                materialButton3.setOnClickListener(new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda3(materialButton3, variable, pin, this, mapBuildFilteredPinInfoMap));
                linearLayout.addView(materialButton3);
            }
            if (!(this.action instanceof InputConfigAction)) {
                linearLayout.addView(new View(this.context), new LinearLayout.LayoutParams(0, 1, 1.0f));
                MaterialButton materialButton4 = new MaterialButton(this.context, null, R.attr.iconButton);
                materialButton4.setIconResource(pin.isHide() ? R.drawable.icon_visibility_off : R.drawable.icon_visibility);
                materialButton4.setOnClickListener(new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda4(pin, materialButton4, this));
                linearLayout.addView(materialButton4);
            }
            parent.addView(linearLayout);
        }

        static final void bindCustomTypeBar$showPinTypeDialog(InspectorAdapter inspectorAdapter, Map<PinType, List<PinInfo>> map, MaterialButton materialButton, Function1<PinInfo, Unit> function1) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(inspectorAdapter.context);
            ArrayList arrayList = new ArrayList();
            ArrayAdapter arrayAdapter = new ArrayAdapter(inspectorAdapter.context, R.layout.widget_textview_item);
            Iterator<Map.Entry<PinType, List<PinInfo>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                for (PinInfo pinInfo : it.next().getValue()) {
                    arrayAdapter.add(pinInfo.getTitle());
                    arrayList.add(pinInfo);
                }
            }
            listPopupWindow.setAdapter(arrayAdapter);
            listPopupWindow.setAnchorView(materialButton);
            listPopupWindow.setModal(true);
            listPopupWindow.setWidth(DisplayUtil.measureArrayAdapterContentWidth(inspectorAdapter.context, arrayAdapter));
            listPopupWindow.setOnItemClickListener(new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda6(function1, arrayList, listPopupWindow));
            listPopupWindow.show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCustomTypeBar$showPinTypeDialog$lambda$21(Function1 function1, ArrayList arrayList, ListPopupWindow listPopupWindow, AdapterView adapterView, View view, int i, long j) {
            Object obj = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            function1.invoke(obj);
            listPopupWindow.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCustomTypeBar$lambda$25$lambda$24(MaterialButton materialButton, InspectorAdapter inspectorAdapter, Variable variable, Pin pin, View view) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(materialButton.getContext());
            ArrayAdapter arrayAdapter = new ArrayAdapter(materialButton.getContext(), R.layout.widget_textview_item, inspectorAdapter.typeNames);
            listPopupWindow.setAdapter(arrayAdapter);
            listPopupWindow.setAnchorView(view);
            listPopupWindow.setModal(true);
            listPopupWindow.setWidth(DisplayUtil.measureArrayAdapterContentWidth(materialButton.getContext(), arrayAdapter));
            listPopupWindow.setOnItemClickListener(new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda8(variable, pin, inspectorAdapter, listPopupWindow));
            listPopupWindow.show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCustomTypeBar$lambda$25$lambda$24$lambda$23(Variable variable, Pin pin, InspectorAdapter inspectorAdapter, ListPopupWindow listPopupWindow, AdapterView adapterView, View view, int i, long j) {
            variable.setType(Variable.VariableType.values()[i]);
            pin.setValue(inspectorAdapter.task, variable.getValue().copy());
            inspectorAdapter.onRebuild.invoke();
            listPopupWindow.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCustomTypeBar$lambda$28$lambda$27(MaterialButton materialButton, Variable variable, Pin pin, InspectorAdapter inspectorAdapter, Map map, View view) {
            bindCustomTypeBar$showPinTypeDialog(inspectorAdapter, map, materialButton, new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda5(variable, pin, inspectorAdapter));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bindCustomTypeBar$lambda$28$lambda$27$lambda$26(Variable variable, Pin pin, InspectorAdapter inspectorAdapter, PinInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            variable.setKeyPinInfo(info);
            pin.setValue(inspectorAdapter.task, variable.getValue().copy());
            inspectorAdapter.onRebuild.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCustomTypeBar$lambda$31$lambda$30(MaterialButton materialButton, Variable variable, Pin pin, InspectorAdapter inspectorAdapter, Map map, View view) {
            bindCustomTypeBar$showPinTypeDialog(inspectorAdapter, map, materialButton, new CardInspectorBottomSheet$InspectorAdapter$$ExternalSyntheticLambda7(variable, pin, inspectorAdapter));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bindCustomTypeBar$lambda$31$lambda$30$lambda$29(Variable variable, Pin pin, InspectorAdapter inspectorAdapter, PinInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            variable.setValuePinInfo(info);
            pin.setValue(inspectorAdapter.task, variable.getValue().copy());
            inspectorAdapter.onRebuild.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCustomTypeBar$lambda$33$lambda$32(Pin pin, MaterialButton materialButton, InspectorAdapter inspectorAdapter, View view) {
            pin.setHide(!pin.isHide());
            materialButton.setIconResource(pin.isHide() ? R.drawable.icon_visibility_off : R.drawable.icon_visibility);
            inspectorAdapter.onMutated.invoke();
        }

        final Map<PinType, List<PinInfo>> buildFilteredPinInfoMap() {
            ArrayList arrayListEmptyList;
            ArrayList arrayListEmptyList2;
            LinkedHashMap linkedHashMap = new LinkedHashMap(PinInfo.getCustomPinInfoMap());
            if (this.action instanceof InputConfigAction) {
                linkedHashMap.remove(PinType.APPS);
                linkedHashMap.remove(PinType.APP);
                linkedHashMap.remove(PinType.NODE);
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                PinType pinType = PinType.NUMBER;
                List list = (List) linkedHashMap.get(PinType.NUMBER);
                if (list == null) {
                    arrayListEmptyList = new ArrayList();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        PinInfo pinInfo = (PinInfo) obj;
                        if (pinInfo.getSubType() != PinSubType.DATE && pinInfo.getSubType() != PinSubType.TIME && pinInfo.getSubType() != PinSubType.PERIODIC) {
                            arrayList.add(obj);
                        }
                    }
                    arrayListEmptyList = arrayList;
                }
                linkedHashMap2.put(pinType, arrayListEmptyList);
                PinType pinType2 = PinType.STRING;
                List list2 = (List) linkedHashMap.get(PinType.STRING);
                if (list2 == null) {
                    arrayListEmptyList2 = new ArrayList();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list2) {
                        PinInfo pinInfo2 = (PinInfo) obj2;
                        if (pinInfo2.getSubType() != PinSubType.RINGTONE && pinInfo2.getSubType() != PinSubType.FILE_CONTENT && pinInfo2.getSubType() != PinSubType.SINGLE_LINE) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayListEmptyList2 = arrayList2;
                }
                linkedHashMap2.put(pinType2, arrayListEmptyList2);
            }
            return linkedHashMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // top.bogey.touch_tool.utils.ui.IDragAbleRecycleViewAdapter
        public void swap(int from, int to) {
            Object obj;
            Object next;
            if (from == to || from < 0 || to < 0 || from >= this.rows.size() || to >= this.rows.size()) {
                return;
            }
            int iMin = Math.min(from, to);
            int iMax = Math.max(from, to);
            if (iMin <= iMax) {
                while (this.rows.get(iMin).getDraggable()) {
                    if (iMin != iMax) {
                        iMin++;
                    }
                }
                return;
            }
            List<Pin> pins = this.action.getPins();
            if (this.action instanceof InputConfigAction) {
                Pin pin = this.rows.get(from).getPins().get(0);
                Pin pin2 = this.rows.get(to).getPins().get(0);
                List<Pin> dynamicPins = ((InputConfigAction) this.action).getDynamicPins();
                Intrinsics.checkNotNullExpressionValue(dynamicPins, "getDynamicPins(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : dynamicPins) {
                    if (((Pin) obj2).isOut()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                Iterator it = arrayList2.iterator();
                do {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((Pin) next).getUid(), pin.getUid()));
                Pin pin3 = (Pin) next;
                for (Object obj3 : arrayList2) {
                    if (Intrinsics.areEqual(((Pin) obj3).getUid(), pin2.getUid())) {
                        obj = obj3;
                        break;
                    }
                }
                Pin pin4 = (Pin) obj;
                ArrayList<RowItem> arrayList3 = this.rows;
                arrayList3.add(to, arrayList3.remove(from));
                int iIndexOf = pins.indexOf(pin);
                int iIndexOf2 = pins.indexOf(pin2);
                if (iIndexOf >= 0 && iIndexOf2 >= 0) {
                    pins.add(iIndexOf2, pins.remove(iIndexOf));
                }
                if (pin3 != null && pin4 != null) {
                    int iIndexOf3 = pins.indexOf(pin3);
                    int iIndexOf4 = pins.indexOf(pin4);
                    if (iIndexOf3 >= 0 && iIndexOf4 >= 0) {
                        pins.add(iIndexOf4, pins.remove(iIndexOf3));
                    }
                }
                notifyItemMoved(from, to);
                this.onMutated.invoke();
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            Iterator<RowItem> it2 = this.rows.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                RowItem next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                RowItem rowItem = next2;
                if (rowItem.getDraggable()) {
                    for (Pin pin5 : rowItem.getPins()) {
                        arrayList4.add(pin5);
                        int iIndexOf5 = pins.indexOf(pin5);
                        if (iIndexOf5 >= 0) {
                            arrayList5.add(Integer.valueOf(iIndexOf5));
                        }
                    }
                }
            }
            CollectionsKt.sort(arrayList5);
            if (arrayList5.size() != arrayList4.size()) {
                return;
            }
            ArrayList<RowItem> arrayList6 = this.rows;
            arrayList6.add(to, arrayList6.remove(from));
            ArrayList arrayList7 = new ArrayList();
            Iterator<RowItem> it3 = this.rows.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                RowItem next3 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                RowItem rowItem2 = next3;
                if (rowItem2.getDraggable()) {
                    Iterator<Pin> it4 = rowItem2.getPins().iterator();
                    while (it4.hasNext()) {
                        arrayList7.add(it4.next());
                    }
                }
            }
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                Object obj4 = arrayList5.get(i);
                Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                pins.set(((Number) obj4).intValue(), (Pin) arrayList7.get(i));
            }
            notifyItemMoved(from, to);
            this.onMutated.invoke();
        }
    }
}
