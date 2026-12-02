package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.GravityCompat;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.DisplayUtil;

/* JADX INFO: compiled from: NetLabelDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJP\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJ*\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010\u001e\u001a\u00020\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001dH\u0002¨\u0006$"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/NetLabelDialog;", "", "<init>", "()V", "showAssignDialog", "", "hostView", "Landroid/view/View;", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "onMutated", "Lkotlin/Function0;", "showNetInspectorSheet", "editable", "", "onFocusCard", "Lkotlin/Function1;", "", "collectCompatibleNets", "", "Lkotlin/Pair;", "", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "targetPin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "isNetCompatibleWithPin", "netPins", "resolveRoleText", "context", "Landroid/content/Context;", "pin", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class NetLabelDialog {
    public static final NetLabelDialog INSTANCE = new NetLabelDialog();

    NetLabelDialog() {
    }

    public final void showAssignDialog(View hostView, BlueprintScene scene, CardNode card, PinNode pinNode, Function0<Unit> onMutated) {
        TextInputEditText textInputEditText;
        LinearLayout linearLayout;
        Task task;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        Intrinsics.checkNotNullParameter(onMutated, "onMutated");
        Task currentTask = scene.getCurrentTask();
        if (currentTask == null) {
            return;
        }
        Context context = hostView.getContext();
        Pin pin = pinNode.pin;
        if (pin.linkAble()) {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
            int iDp2px = (int) DisplayUtil.dp2px(context, 14.0f);
            int i4 = iDp2px / 2;
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
            String str = pinNode.title;
            if (str.length() == 0) {
                String title = pin.getTitle();
                if (title.length() == 0) {
                    NetLabelDialog netLabelDialog = INSTANCE;
                    Intrinsics.checkNotNull(context);
                    title = netLabelDialog.resolveRoleText(context, pin);
                }
                str = title;
            }
            TextView textView = new TextView(context);
            textView.setText(card.title + " · " + str);
            textView.setTextSize(16.0f);
            textView.setTextColor(DisplayUtil.getAttrColor(context, R.attr.colorOnSurface));
            linearLayout2.addView(textView);
            TextView textView2 = new TextView(context);
            String string = context.getString(top.bogey.touch_tool.R.string.blueprint_net_assign_title);
            NetLabelDialog netLabelDialog2 = INSTANCE;
            Intrinsics.checkNotNull(context);
            textView2.setText(string + " · " + netLabelDialog2.resolveRoleText(context, pin));
            textView2.setTextSize(12.0f);
            textView2.setTextColor(DisplayUtil.getAttrColor(context, R.attr.colorOnSurfaceVariant));
            int i5 = i4 / 2;
            textView2.setPadding(0, i5, 0, i4);
            linearLayout2.addView(textView2);
            TextInputLayout textInputLayout = new TextInputLayout(context, null, R.attr.textInputOutlinedStyle);
            textInputLayout.setHint(context.getString(top.bogey.touch_tool.R.string.blueprint_net_name_hint));
            textInputLayout.setEndIconMode(2);
            TextInputEditText textInputEditText2 = new TextInputEditText(textInputLayout.getContext());
            textInputEditText2.setText(pin.getNetName());
            Editable text = textInputEditText2.getText();
            textInputEditText2.setSelection(text != null ? text.length() : 0);
            textInputEditText2.setSingleLine(true);
            textInputEditText2.setInputType(1);
            textInputEditText2.setImeOptions(6);
            textInputLayout.addView(textInputEditText2);
            linearLayout2.addView(textInputLayout);
            TextView textView3 = new TextView(context);
            textView3.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_existing_compatible));
            textView3.setTextSize(12.0f);
            textView3.setTextColor(DisplayUtil.getAttrColor(context, androidx.appcompat.R.attr.colorPrimary));
            textView3.setPadding(0, iDp2px, 0, i4);
            linearLayout2.addView(textView3);
            List<Pair<String, Integer>> listCollectCompatibleNets = collectCompatibleNets(currentTask, pin);
            if (listCollectCompatibleNets.isEmpty()) {
                TextView textView4 = new TextView(context);
                textView4.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_no_compatible));
                textView4.setTextSize(12.0f);
                textView4.setTextColor(DisplayUtil.getAttrColor(context, R.attr.colorOutline));
                textView4.setPadding(0, 0, 0, i4);
                linearLayout2.addView(textView4);
                textInputEditText = textInputEditText2;
                linearLayout = linearLayout2;
                task = currentTask;
                i = iDp2px;
                i2 = -2;
            } else {
                ScrollView scrollView = new ScrollView(context);
                scrollView.setVerticalScrollBarEnabled(true);
                ChipGroup chipGroup = new ChipGroup(context);
                chipGroup.setChipSpacingHorizontal(i4);
                chipGroup.setChipSpacingVertical(i5);
                for (Pair<String, Integer> pair : listCollectCompatibleNets) {
                    String strComponent1 = pair.component1();
                    int iIntValue = pair.component2().intValue();
                    Chip chip = new Chip(context);
                    ScrollView scrollView2 = scrollView;
                    chip.setText(iIntValue > 0 ? strComponent1 + " (" + iIntValue + ")" : strComponent1);
                    chip.setCheckable(true);
                    chip.setChecked(Intrinsics.areEqual(strComponent1, pin.getNetName()));
                    ChipGroup chipGroup2 = chipGroup;
                    chip.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda7(scene, pin, strComponent1, onMutated, bottomSheetDialog));
                    chipGroup2.addView(chip);
                    scrollView = scrollView2;
                    linearLayout2 = linearLayout2;
                    chipGroup = chipGroup2;
                    currentTask = currentTask;
                    iDp2px = iDp2px;
                    textInputEditText2 = textInputEditText2;
                }
                ScrollView scrollView3 = scrollView;
                textInputEditText = textInputEditText2;
                linearLayout = linearLayout2;
                task = currentTask;
                i = iDp2px;
                i2 = -2;
                scrollView3.addView(chipGroup);
                int iDp2px2 = (int) DisplayUtil.dp2px(context, 140.0f);
                ScrollView scrollView4 = scrollView3;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.bottomMargin = i4;
                if (listCollectCompatibleNets.size() > 8) {
                    layoutParams.height = iDp2px2;
                }
                Unit unit = Unit.INSTANCE;
                linearLayout.addView(scrollView4, layoutParams);
            }
            if (pin.hasDirectLinks()) {
                MaterialButton materialButton = new MaterialButton(context, null, R.attr.materialButtonTonalStyle);
                materialButton.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_convert_from_wire));
                materialButton.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda8(textInputEditText, context, scene, pin, onMutated, bottomSheetDialog, pinNode, card));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, i2);
                i3 = i4;
                layoutParams2.topMargin = i3;
                Unit unit2 = Unit.INSTANCE;
                linearLayout.addView(materialButton, layoutParams2);
            } else {
                i3 = i4;
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(GravityCompat.END);
            linearLayout3.setPadding(0, i, 0, 0);
            String netName = pin.getNetName();
            Intrinsics.checkNotNull(netName);
            String str2 = netName;
            boolean z = str2.length() > 0 && task.getPinsByNetName(netName).size() > 1;
            if (str2.length() > 0) {
                MaterialButton materialButton2 = new MaterialButton(context, null, R.attr.materialButtonOutlinedStyle);
                materialButton2.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_remove));
                materialButton2.setTextColor(DisplayUtil.getAttrColor(context, androidx.appcompat.R.attr.colorError));
                materialButton2.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda9(scene, pin, onMutated, bottomSheetDialog));
                linearLayout3.addView(materialButton2);
                linearLayout3.addView(new View(context), new LinearLayout.LayoutParams(0, 1, 1.0f));
            } else {
                MaterialButton materialButton3 = new MaterialButton(context, null, R.attr.materialButtonOutlinedStyle);
                materialButton3.setText(context.getString(top.bogey.touch_tool.R.string.cancel));
                materialButton3.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda10(bottomSheetDialog));
                linearLayout3.addView(materialButton3);
                linearLayout3.addView(new View(context), new LinearLayout.LayoutParams(i3, 1));
            }
            if (z) {
                MaterialButton materialButton4 = new MaterialButton(context, null, R.attr.materialButtonOutlinedStyle);
                materialButton4.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_apply_single));
                materialButton4.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda11(textInputEditText, context, scene, pin, onMutated, bottomSheetDialog));
                linearLayout3.addView(materialButton4);
                linearLayout3.addView(new View(context), new LinearLayout.LayoutParams(i3, 1));
                MaterialButton materialButton5 = new MaterialButton(context);
                materialButton5.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_rename_all));
                materialButton5.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda1(textInputEditText, context, scene, netName, onMutated, bottomSheetDialog));
                linearLayout3.addView(materialButton5);
            } else {
                MaterialButton materialButton6 = new MaterialButton(context);
                materialButton6.setText(context.getString(top.bogey.touch_tool.R.string.enter));
                materialButton6.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda2(textInputEditText, context, scene, pin, onMutated, bottomSheetDialog));
                linearLayout3.addView(materialButton6);
            }
            linearLayout.addView(linearLayout3);
            bottomSheetDialog.setContentView(linearLayout);
            bottomSheetDialog.getBehavior().setState(3);
            bottomSheetDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAssignDialog$lambda$12$lambda$11(BlueprintScene blueprintScene, Pin pin, String str, Function0 function0, BottomSheetDialog bottomSheetDialog, View view) {
        if (blueprintScene.setPinNetWithUndo(pin, str)) {
            function0.invoke();
        }
        bottomSheetDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAssignDialog$lambda$17$lambda$16(TextInputEditText textInputEditText, Context context, BlueprintScene blueprintScene, Pin pin, Function0 function0, BottomSheetDialog bottomSheetDialog, PinNode pinNode, CardNode cardNode, View view) {
        String string;
        Editable text = textInputEditText.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        if (string2 == null) {
            string2 = "";
        }
        String str = string2;
        if (str.length() == 0) {
            String str2 = pinNode.title;
            if (str2.length() == 0) {
                str2 = cardNode.title;
            }
            str = str2;
        }
        String str3 = str;
        if (str3.length() == 0) {
            Toast.makeText(context, top.bogey.touch_tool.R.string.blueprint_net_invalid_name, 0).show();
            return;
        }
        if (blueprintScene.convertDirectLinksToNetWithUndo(pin, str3)) {
            function0.invoke();
        }
        bottomSheetDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAssignDialog$lambda$21$lambda$20(BlueprintScene blueprintScene, Pin pin, Function0 function0, BottomSheetDialog bottomSheetDialog, View view) {
        if (blueprintScene.setPinNetWithUndo(pin, "")) {
            function0.invoke();
        }
        bottomSheetDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAssignDialog$lambda$25$lambda$24(TextInputEditText textInputEditText, Context context, BlueprintScene blueprintScene, Pin pin, Function0 function0, BottomSheetDialog bottomSheetDialog, View view) {
        Editable text = textInputEditText.getText();
        String strNormalizeNetName = Pin.normalizeNetName(text != null ? text.toString() : null);
        Intrinsics.checkNotNull(strNormalizeNetName);
        if (strNormalizeNetName.length() == 0) {
            Toast.makeText(context, top.bogey.touch_tool.R.string.blueprint_net_invalid_name, 0).show();
            return;
        }
        if (blueprintScene.setPinNetWithUndo(pin, strNormalizeNetName)) {
            function0.invoke();
        }
        bottomSheetDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAssignDialog$lambda$27$lambda$26(TextInputEditText textInputEditText, Context context, BlueprintScene blueprintScene, String str, Function0 function0, BottomSheetDialog bottomSheetDialog, View view) {
        Editable text = textInputEditText.getText();
        String strNormalizeNetName = Pin.normalizeNetName(text != null ? text.toString() : null);
        Intrinsics.checkNotNull(strNormalizeNetName);
        if (strNormalizeNetName.length() == 0) {
            Toast.makeText(context, top.bogey.touch_tool.R.string.blueprint_net_invalid_name, 0).show();
            return;
        }
        Intrinsics.checkNotNull(str);
        if (blueprintScene.renameNetWithUndo(str, strNormalizeNetName)) {
            function0.invoke();
        }
        bottomSheetDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAssignDialog$lambda$29$lambda$28(TextInputEditText textInputEditText, Context context, BlueprintScene blueprintScene, Pin pin, Function0 function0, BottomSheetDialog bottomSheetDialog, View view) {
        Editable text = textInputEditText.getText();
        String strNormalizeNetName = Pin.normalizeNetName(text != null ? text.toString() : null);
        Intrinsics.checkNotNull(strNormalizeNetName);
        if (strNormalizeNetName.length() == 0) {
            Toast.makeText(context, top.bogey.touch_tool.R.string.blueprint_net_invalid_name, 0).show();
            return;
        }
        if (blueprintScene.setPinNetWithUndo(pin, strNormalizeNetName)) {
            function0.invoke();
        }
        bottomSheetDialog.dismiss();
    }

    public final void showNetInspectorSheet(View hostView, BlueprintScene scene, CardNode card, PinNode pinNode, boolean editable, Function1<String, Unit> onFocusCard, Function0<Unit> onMutated) {
        int attrColor;
        String string;
        int attrColor2;
        String title;
        BlueprintScene scene2 = scene;
        PinNode pinNode2 = pinNode;
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Intrinsics.checkNotNullParameter(scene2, "scene");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode2, "pinNode");
        Intrinsics.checkNotNullParameter(onFocusCard, "onFocusCard");
        Intrinsics.checkNotNullParameter(onMutated, "onMutated");
        Task currentTask = scene.getCurrentTask();
        if (currentTask == null) {
            return;
        }
        String str = pinNode2.netName;
        if (str.length() == 0) {
            return;
        }
        scene2.activeNetName = str;
        hostView.invalidate();
        Context context = hostView.getContext();
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        int iDp2px = (int) DisplayUtil.dp2px(context, 14.0f);
        int i = iDp2px / 2;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(context);
        textView.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_inspector_title, str));
        textView.setTextSize(16.0f);
        textView.setTextColor(DisplayUtil.getAttrColor(context, R.attr.colorOnSurface));
        int i2 = -2;
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(textView);
        MaterialButton materialButton = new MaterialButton(context, null, R.attr.materialButtonTonalStyle);
        materialButton.setText(context.getString(top.bogey.touch_tool.R.string.close));
        materialButton.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda0(bottomSheetDialog));
        linearLayout2.addView(materialButton);
        linearLayout.addView(linearLayout2);
        MaterialCardView materialCardView = new MaterialCardView(context);
        materialCardView.setRadius(DisplayUtil.dp2px(context, 10.0f));
        materialCardView.setStrokeWidth(0);
        if (pinNode2.netHasConflict) {
            attrColor = DisplayUtil.getAttrColor(context, androidx.appcompat.R.attr.colorError);
        } else {
            attrColor = pinNode2.netIsOrphan ? DisplayUtil.getAttrColor(context, R.attr.colorTertiary) : DisplayUtil.getAttrColor(context, R.attr.colorPrimaryContainer);
        }
        materialCardView.setCardBackgroundColor(attrColor);
        TextView textView2 = new TextView(context);
        if (pinNode2.netHasConflict) {
            string = context.getString(top.bogey.touch_tool.R.string.blueprint_net_status_conflict);
        } else {
            string = pinNode2.netIsOrphan ? context.getString(top.bogey.touch_tool.R.string.blueprint_net_status_orphan) : context.getString(top.bogey.touch_tool.R.string.blueprint_net_status_ok, Integer.valueOf(pinNode2.netPeerCount));
        }
        textView2.setText(string);
        textView2.setTextSize(12.0f);
        if (pinNode2.netHasConflict) {
            attrColor2 = DisplayUtil.getAttrColor(context, R.attr.colorOnError);
        } else {
            attrColor2 = pinNode2.netIsOrphan ? DisplayUtil.getAttrColor(context, R.attr.colorOnTertiary) : DisplayUtil.getAttrColor(context, R.attr.colorOnPrimaryContainer);
        }
        textView2.setTextColor(attrColor2);
        textView2.setPadding(iDp2px, i, iDp2px, i);
        materialCardView.addView(textView2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i;
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(materialCardView, layoutParams);
        TextView textView3 = new TextView(context);
        textView3.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_peers_header));
        textView3.setTextSize(12.0f);
        textView3.setTextColor(DisplayUtil.getAttrColor(context, androidx.appcompat.R.attr.colorPrimary));
        textView3.setPadding(0, i / 2, 0, i);
        linearLayout.addView(textView3);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        List<Pin> pinsByNetName = currentTask.getPinsByNetName(str);
        Iterator<Pin> it = pinsByNetName.iterator();
        while (it.hasNext()) {
            Pin next = it.next();
            if (next != null) {
                Action action = currentTask.getAction(next.getOwnerId());
                if (action == null) {
                    i2 = -2;
                } else {
                    Task task = currentTask;
                    CardNode cardNode = scene2.nodeMap.get(action.getId());
                    if (cardNode == null || (title = cardNode.title) == null) {
                        title = action.getTitle();
                    }
                    String title2 = next.getTitle();
                    if (title2.length() == 0) {
                        NetLabelDialog netLabelDialog = INSTANCE;
                        Intrinsics.checkNotNull(context);
                        title2 = netLabelDialog.resolveRoleText(context, next);
                    }
                    String str2 = title2;
                    String str3 = str;
                    boolean z = next == pinNode2.pin;
                    MaterialCardView materialCardView2 = new MaterialCardView(context);
                    LinearLayout linearLayout4 = linearLayout;
                    materialCardView2.setRadius(DisplayUtil.dp2px(context, 10.0f));
                    materialCardView2.setStrokeWidth((int) DisplayUtil.dp2px(context, 1.0f));
                    materialCardView2.setStrokeColor(DisplayUtil.getAttrColor(context, z ? androidx.appcompat.R.attr.colorPrimary : R.attr.colorOutlineVariant));
                    materialCardView2.setCardBackgroundColor(DisplayUtil.getAttrColor(context, z ? R.attr.colorSecondaryContainer : R.attr.colorSurfaceVariant));
                    materialCardView2.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda3(bottomSheetDialog, onFocusCard, action));
                    TextView textView4 = new TextView(context);
                    int i3 = action.getPos().x;
                    int i4 = action.getPos().y;
                    NetLabelDialog netLabelDialog2 = INSTANCE;
                    Intrinsics.checkNotNull(context);
                    textView4.setText(title + " (" + i3 + "," + i4 + ") · " + netLabelDialog2.resolveRoleText(context, next) + " · " + str2);
                    textView4.setTextSize(13.0f);
                    textView4.setTextColor(DisplayUtil.getAttrColor(context, R.attr.colorOnSurface));
                    textView4.setPadding(iDp2px, i, iDp2px, i);
                    materialCardView2.addView(textView4);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.bottomMargin = i;
                    Unit unit2 = Unit.INSTANCE;
                    linearLayout3.addView(materialCardView2, layoutParams2);
                    scene2 = scene;
                    pinNode2 = pinNode;
                    i2 = -2;
                    linearLayout = linearLayout4;
                    currentTask = task;
                    str = str3;
                }
            } else {
                scene2 = scene;
                pinNode2 = pinNode;
                i2 = -2;
            }
        }
        String str4 = str;
        int i5 = i2;
        LinearLayout linearLayout5 = linearLayout;
        scrollView.addView(linearLayout3);
        linearLayout5.addView(scrollView, new LinearLayout.LayoutParams(-1, pinsByNetName.size() > 4 ? (int) DisplayUtil.dp2px(context, 220.0f) : i5));
        if (editable) {
            LinearLayout linearLayout6 = new LinearLayout(context);
            linearLayout6.setOrientation(0);
            linearLayout6.setGravity(GravityCompat.END);
            linearLayout6.setPadding(0, i, 0, 0);
            MaterialButton materialButton2 = new MaterialButton(context, null, R.attr.materialButtonOutlinedStyle);
            materialButton2.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_remove));
            materialButton2.setTextColor(DisplayUtil.getAttrColor(context, androidx.appcompat.R.attr.colorError));
            materialButton2.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda4(scene, pinNode, onMutated, bottomSheetDialog));
            linearLayout6.addView(materialButton2);
            linearLayout6.addView(new View(context), new LinearLayout.LayoutParams(0, 1, 1.0f));
            if (!pinNode.netHasConflict && !pinNode.netIsOrphan && pinNode.netPeerCount > 0) {
                MaterialButton materialButton3 = new MaterialButton(context, null, R.attr.materialButtonOutlinedStyle);
                materialButton3.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_convert_to_wire));
                materialButton3.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda5(scene, str4, onMutated, bottomSheetDialog, context));
                linearLayout6.addView(materialButton3);
                linearLayout6.addView(new View(context), new LinearLayout.LayoutParams(i, 1));
            }
            MaterialButton materialButton4 = new MaterialButton(context);
            materialButton4.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_net_edit_rename));
            materialButton4.setOnClickListener(new NetLabelDialog$$ExternalSyntheticLambda6(bottomSheetDialog, hostView, scene, card, pinNode, onMutated));
            linearLayout6.addView(materialButton4);
            linearLayout5.addView(linearLayout6);
        }
        bottomSheetDialog.setContentView(linearLayout5);
        bottomSheetDialog.getBehavior().setState(3);
        bottomSheetDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetInspectorSheet$lambda$42$lambda$41(BottomSheetDialog bottomSheetDialog, Function1 function1, Action action, View view) {
        bottomSheetDialog.dismiss();
        String id = action.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        function1.invoke(id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetInspectorSheet$lambda$47$lambda$46(BlueprintScene blueprintScene, PinNode pinNode, Function0 function0, BottomSheetDialog bottomSheetDialog, View view) {
        if (blueprintScene.setPinNetWithUndo(pinNode.pin, "")) {
            function0.invoke();
        }
        bottomSheetDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetInspectorSheet$lambda$49$lambda$48(BlueprintScene blueprintScene, String str, Function0 function0, BottomSheetDialog bottomSheetDialog, Context context, View view) {
        if (blueprintScene.convertNetToDirectLinksWithUndo(str)) {
            function0.invoke();
            bottomSheetDialog.dismiss();
        } else {
            Toast.makeText(context, top.bogey.touch_tool.R.string.blueprint_net_convert_failed, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetInspectorSheet$lambda$51$lambda$50(BottomSheetDialog bottomSheetDialog, View view, BlueprintScene blueprintScene, CardNode cardNode, PinNode pinNode, Function0 function0, View view2) {
        bottomSheetDialog.dismiss();
        INSTANCE.showAssignDialog(view, blueprintScene, cardNode, pinNode, function0);
    }

    final List<Pair<String, Integer>> collectCompatibleNets(Task task, Pin targetPin) {
        ArrayList arrayList = new ArrayList();
        for (String str : task.getAllNetNames()) {
            List<Pin> pinsByNetName = task.getPinsByNetName(str);
            Intrinsics.checkNotNull(pinsByNetName);
            if (isNetCompatibleWithPin(pinsByNetName, targetPin)) {
                arrayList.add(TuplesKt.to(str, Integer.valueOf(pinsByNetName.size())));
            }
        }
        return arrayList;
    }

    final boolean isNetCompatibleWithPin(List<? extends Pin> netPins, Pin targetPin) {
        if (netPins.isEmpty()) {
            return true;
        }
        Iterator<? extends Pin> it = netPins.iterator();
        while (it.hasNext()) {
            if (it.next().isVertical() != targetPin.isVertical()) {
                return false;
            }
        }
        if (targetPin.isVertical()) {
            if (!targetPin.isOut()) {
                for (Pin pin : netPins) {
                    if (!pin.isOut() && pin != targetPin) {
                        return false;
                    }
                }
            }
            return true;
        }
        Pin pin2 = null;
        for (Pin pin3 : netPins) {
            if (pin3.isOut()) {
                if (targetPin.isOut() && pin3 != targetPin) {
                    return false;
                }
                pin2 = pin3;
            }
        }
        if (!targetPin.isOut()) {
            return pin2 == null || targetPin.linkAble(pin2);
        }
        for (Pin pin4 : netPins) {
            if (!pin4.isOut() && !pin4.linkAble(targetPin)) {
                return false;
            }
        }
        return true;
    }

    final String resolveRoleText(Context context, Pin pin) {
        int i;
        if (pin.isVertical() && !pin.isOut()) {
            i = top.bogey.touch_tool.R.string.blueprint_net_role_exec_in;
        } else if (pin.isVertical() && pin.isOut()) {
            i = top.bogey.touch_tool.R.string.blueprint_net_role_exec_out;
        } else {
            i = (pin.isVertical() || pin.isOut()) ? top.bogey.touch_tool.R.string.blueprint_net_role_data_out : top.bogey.touch_tool.R.string.blueprint_net_role_data_in;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
