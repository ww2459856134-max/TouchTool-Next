package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinObject;
import top.bogey.touch_tool.bean.pin.pin_objects.PinValueArea;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.DisplayUtil;

/* JADX INFO: compiled from: PinInlineEditPopup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007Jr\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aJ\"\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\nH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/PinInlineEditPopup;", "", "<init>", "()V", "activePopup", "Landroid/widget/PopupWindow;", "dismissActive", "", "show", "anchorParent", "Landroid/view/View;", "anchorScreenRect", "Landroid/graphics/RectF;", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "custom", "", "valueAreaUnlocked", "preferValueAreaMaxFocus", "onValueAreaLockChanged", "Lkotlin/Function1;", "onPinMutated", "Lkotlin/Function0;", "resolveTargetFocusEditText", "Landroid/widget/EditText;", "container", "Landroid/view/ViewGroup;", "findFirstEnabledEditText", "view", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class PinInlineEditPopup {
    public static final PinInlineEditPopup INSTANCE = new PinInlineEditPopup();
    static PopupWindow activePopup;

    PinInlineEditPopup() {
    }

    public final void dismissActive() {
        PopupWindow popupWindow = activePopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        activePopup = null;
    }

    public final void show(View anchorParent, RectF anchorScreenRect, Task task, Action action, Pin pin, boolean custom, boolean valueAreaUnlocked, boolean preferValueAreaMaxFocus, Function1<Boolean, Unit> onValueAreaLockChanged, Function0<Unit> onPinMutated) {
        int i;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(anchorParent, "anchorParent");
        Intrinsics.checkNotNullParameter(anchorScreenRect, "anchorScreenRect");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(onPinMutated, "onPinMutated");
        dismissActive();
        Context context = anchorParent.getContext();
        int iDp2px = (int) DisplayUtil.dp2px(context, 10.0f);
        int iDp2px2 = (int) DisplayUtil.dp2px(context, 4.0f);
        int iDp2px3 = (int) DisplayUtil.dp2px(context, 6.0f);
        int iDp2px4 = (int) DisplayUtil.dp2px(context, 8.0f);
        int iDp2px5 = (int) DisplayUtil.dp2px(context, 10.0f);
        int iDp2px6 = (int) DisplayUtil.dp2px(context, 32.0f);
        int iMin = Math.min((int) DisplayUtil.dp2px(context, 340.0f), RangesKt.coerceAtLeast((int) (anchorParent.getWidth() * 0.92f), (int) DisplayUtil.dp2px(context, 240.0f)));
        int iMin2 = Math.min((int) DisplayUtil.dp2px(context, 220.0f), iMin);
        int i2 = iDp2px * 2;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iMin - i2, 120);
        MaterialCardView materialCardView = new MaterialCardView(context);
        materialCardView.setRadius(DisplayUtil.dp2px(context, 14.0f));
        materialCardView.setCardElevation(DisplayUtil.dp2px(context, 8.0f));
        materialCardView.setStrokeWidth((int) DisplayUtil.dp2px(context, 1.0f));
        materialCardView.setStrokeColor(DisplayUtil.getAttrColor(context, R.attr.colorOutlineVariant));
        materialCardView.setCardBackgroundColor(DisplayUtil.getAttrColor(context, R.attr.colorSurface));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        materialCardView.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        TextView textView = new TextView(context);
        String title = pin.getTitle();
        if (title == null || title.length() == 0) {
            title = action.getTitle();
        }
        textView.setText(title);
        textView.setTextSize(14.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(DisplayUtil.getAttrColor(context, R.attr.colorOnSurface));
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        textView.setPadding(0, 0, iDp2px2, 0);
        linearLayout3.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        int i3 = iDp2px / 2;
        frameLayout.setPadding(0, i3, 0, i3);
        show$mountWidget(frameLayout, context, task, action, pin, custom, valueAreaUnlocked, true);
        if (pin.getValue() instanceof PinObject) {
            MaterialButton materialButton = new MaterialButton(context, null, R.attr.materialButtonOutlinedStyle);
            materialButton.setText(context.getString(PinClipboard.INSTANCE.canPasteTo(pin) ? top.bogey.touch_tool.R.string.blueprint_pin_paste : top.bogey.touch_tool.R.string.blueprint_pin_copy));
            materialButton.setTextSize(11.0f);
            show$styleHeaderButton(iDp2px6, iDp2px2, materialButton, iDp2px4);
            i = iDp2px6;
            materialButton.setOnClickListener(new PinInlineEditPopup$$ExternalSyntheticLambda0(pin, task, onPinMutated, context, materialButton, frameLayout, action, custom, valueAreaUnlocked));
            linearLayout = linearLayout3;
            linearLayout.addView(materialButton);
        } else {
            i = iDp2px6;
            linearLayout = linearLayout3;
        }
        MaterialButton materialButton2 = new MaterialButton(context, (android.util.AttributeSet) null, androidx.appcompat.R.attr.borderlessButtonStyle);
        materialButton2.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_pin_reset));
        materialButton2.setTextSize(11.0f);
        show$styleHeaderButton(i, iDp2px2, materialButton2, iDp2px3);
        materialButton2.setOnClickListener(new PinInlineEditPopup$$ExternalSyntheticLambda1(pin, task, onPinMutated, frameLayout, context, action, custom, valueAreaUnlocked));
        linearLayout.addView(materialButton2);
        PopupWindow popupWindow = new PopupWindow((View) materialCardView, -2, -2, true);
        MaterialButton materialButton3 = new MaterialButton(context, null, R.attr.materialButtonTonalStyle);
        materialButton3.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_pin_edit_done));
        materialButton3.setTextSize(12.0f);
        show$styleHeaderButton(i, iDp2px2, materialButton3, iDp2px5);
        materialButton3.setOnClickListener(new PinInlineEditPopup$$ExternalSyntheticLambda2(popupWindow));
        linearLayout.addView(materialButton3);
        linearLayout2.addView(linearLayout);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setVerticalScrollBarEnabled(true);
        scrollView.addView(frameLayout);
        int iDp2px7 = (int) DisplayUtil.dp2px(context, 260.0f);
        linearLayout2.addView(scrollView, new LinearLayout.LayoutParams(-2, -2));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int childCount = linearLayout.getChildCount();
        int measuredWidth = 0;
        for (int i4 = 1; i4 < childCount; i4++) {
            View childAt = linearLayout.getChildAt(i4);
            childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            measuredWidth += childAt.getMeasuredWidth() + (marginLayoutParams != null ? marginLayoutParams.getMarginStart() : 0) + (marginLayoutParams != null ? marginLayoutParams.getMarginEnd() : 0);
        }
        int iMin3 = measuredWidth + Math.min(textView.getMeasuredWidth(), (int) DisplayUtil.dp2px(context, 72.0f));
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast, Integer.MIN_VALUE), iMakeMeasureSpec);
        int iCoerceIn = RangesKt.coerceIn(Math.max(iMin3, frameLayout.getMeasuredWidth()) + i2, iMin2, iMin);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(iCoerceIn, -2));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        materialCardView.measure(View.MeasureSpec.makeMeasureSpec(iCoerceIn, 1073741824), View.MeasureSpec.makeMeasureSpec(iDp2px7 + ((int) DisplayUtil.dp2px(context, 96.0f)), Integer.MIN_VALUE));
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(materialCardView.getMeasuredHeight(), (int) DisplayUtil.dp2px(context, 96.0f));
        int[] iArr = new int[2];
        anchorParent.getLocationInWindow(iArr);
        int width = anchorParent.getWidth();
        int height = anchorParent.getHeight();
        int statusBarHeight = DisplayUtil.getStatusBarHeight(context);
        int iCoerceAtLeast3 = iArr[0] + ((int) anchorScreenRect.left);
        int iDp2px8 = iArr[1] + ((int) anchorScreenRect.bottom) + ((int) DisplayUtil.dp2px(context, 6.0f));
        int i5 = iCoerceAtLeast3 + iCoerceIn;
        int i6 = iArr[0];
        if (i5 > (i6 + width) - iDp2px) {
            iCoerceAtLeast3 = RangesKt.coerceAtLeast(((i6 + width) - iCoerceIn) - iDp2px, i6 + iDp2px);
        }
        int i7 = iDp2px8 + iCoerceAtLeast2;
        int i8 = iArr[1];
        if (i7 > (height + i8) - iDp2px) {
            iDp2px8 = RangesKt.coerceAtLeast(((i8 + ((int) anchorScreenRect.top)) - iCoerceAtLeast2) - ((int) DisplayUtil.dp2px(context, 6.0f)), iArr[1] + statusBarHeight + iDp2px);
        }
        popupWindow.setWidth(iCoerceIn);
        popupWindow.setHeight(-2);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setInputMethodMode(1);
        popupWindow.setSoftInputMode(16);
        popupWindow.setOnDismissListener(new PinInlineEditPopup$$ExternalSyntheticLambda3(popupWindow, onValueAreaLockChanged, pin, frameLayout, onPinMutated));
        activePopup = popupWindow;
        popupWindow.showAtLocation(anchorParent, 0, iCoerceAtLeast3, iDp2px8);
        materialCardView.post(new PinInlineEditPopup$$ExternalSyntheticLambda4(frameLayout, pin, preferValueAreaMaxFocus, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$mountWidget(FrameLayout frameLayout, Context context, Task task, Action action, Pin pin, boolean z, boolean z2, boolean z3) {
        MaterialButton materialButton;
        frameLayout.removeAllViews();
        DetachedPinWidgetHost detachedPinWidgetHost = DetachedPinWidgetHost.INSTANCE;
        Intrinsics.checkNotNull(context);
        View viewCreatePinWidget = detachedPinWidgetHost.createPinWidget(context, task, action, pin, z);
        if (viewCreatePinWidget != null) {
            frameLayout.addView(viewCreatePinWidget, new FrameLayout.LayoutParams(-2, -2));
            if (z3 && z2 && (pin.getValue() instanceof PinValueArea) && (materialButton = (MaterialButton) viewCreatePinWidget.findViewById(top.bogey.touch_tool.R.id.lockButton)) != null && materialButton.isChecked()) {
                materialButton.performClick();
            }
        }
    }

    static final void show$styleHeaderButton(int i, int i2, MaterialButton materialButton, int i3) {
        materialButton.setMaxLines(1);
        materialButton.setSingleLine(true);
        materialButton.setMinWidth(0);
        materialButton.setMinimumWidth(0);
        materialButton.setMinHeight(0);
        materialButton.setMinimumHeight(i);
        materialButton.setInsetTop(0);
        materialButton.setInsetBottom(0);
        materialButton.setPadding(i3, 0, i3, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(i2);
        materialButton.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$7$lambda$6(Pin pin, Task task, Function0 function0, Context context, MaterialButton materialButton, FrameLayout frameLayout, Action action, boolean z, boolean z2, View view) {
        if (PinClipboard.INSTANCE.canPasteTo(pin)) {
            if (PinClipboard.INSTANCE.pasteInto(task, pin)) {
                show$mountWidget(frameLayout, context, task, action, pin, z, z2, false);
                function0.invoke();
                return;
            }
            return;
        }
        if (PinClipboard.INSTANCE.copyFrom(pin)) {
            Toast.makeText(context, top.bogey.touch_tool.R.string.copy_tips, 0).show();
            materialButton.setText(context.getString(top.bogey.touch_tool.R.string.blueprint_pin_paste));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$9$lambda$8(Pin pin, Task task, Function0 function0, FrameLayout frameLayout, Context context, Action action, boolean z, boolean z2, View view) {
        PinBase value = pin.getValue();
        if (value != null) {
            value.reset();
        }
        pin.notifyValueUpdated(task);
        show$mountWidget(frameLayout, context, task, action, pin, z, z2, false);
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$13(PopupWindow popupWindow, Function1 function1, Pin pin, FrameLayout frameLayout, Function0 function0) {
        MaterialButton materialButton;
        if (activePopup == popupWindow) {
            activePopup = null;
        }
        if (function1 != null && (pin.getValue() instanceof PinValueArea) && (materialButton = (MaterialButton) frameLayout.findViewById(top.bogey.touch_tool.R.id.lockButton)) != null) {
            function1.invoke(Boolean.valueOf(!materialButton.isChecked()));
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$14(FrameLayout frameLayout, Pin pin, boolean z, Context context) {
        EditText editTextResolveTargetFocusEditText = INSTANCE.resolveTargetFocusEditText(frameLayout, pin, z);
        if (editTextResolveTargetFocusEditText != null) {
            editTextResolveTargetFocusEditText.requestFocus();
            Editable text = editTextResolveTargetFocusEditText.getText();
            editTextResolveTargetFocusEditText.setSelection(text != null ? text.length() : 0);
            Object systemService = context.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editTextResolveTargetFocusEditText, 1);
            }
        }
    }

    final EditText resolveTargetFocusEditText(ViewGroup container, Pin pin, boolean preferValueAreaMaxFocus) {
        EditText editText;
        return (preferValueAreaMaxFocus && (pin.getValue() instanceof PinValueArea) && (editText = (EditText) container.findViewById(top.bogey.touch_tool.R.id.highEdit)) != null && editText.isEnabled() && editText.getVisibility() == 0) ? editText : findFirstEnabledEditText(container);
    }

    final EditText findFirstEnabledEditText(View view) {
        if (view instanceof EditText) {
            EditText editText = (EditText) view;
            if (editText.isEnabled() && editText.getVisibility() == 0) {
                return editText;
            }
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            EditText editTextFindFirstEnabledEditText = findFirstEnabledEditText(childAt);
            if (editTextFindFirstEnabledEditText != null) {
                return editTextFindFirstEnabledEditText;
            }
        }
        return null;
    }
}
