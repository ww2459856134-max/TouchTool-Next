package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.PinInfo;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.card.ActionCard;
import top.bogey.touch_tool.ui.blueprint.pin.PinView;
import top.bogey.touch_tool.ui.blueprint.pin_widget.PinWidget;
import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.AppUtil;

/* JADX INFO: compiled from: DetachedPinWidgetHost.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f¨\u0006\u0012"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/DetachedPinWidgetHost;", "", "<init>", "()V", "createPinWidget", "Landroid/view/View;", "context", "Landroid/content/Context;", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "custom", "", "DetachedActionCardHost", "DetachedPinViewHost", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class DetachedPinWidgetHost {
    public static final DetachedPinWidgetHost INSTANCE = new DetachedPinWidgetHost();

    DetachedPinWidgetHost() {
    }

    /* JADX INFO: compiled from: DetachedPinWidgetHost.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/DetachedPinWidgetHost$DetachedActionCardHost;", "Ltop/bogey/touch_tool/ui/blueprint/card/ActionCard;", "context", "Landroid/content/Context;", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "<init>", "(Landroid/content/Context;Ltop/bogey/touch_tool/bean/task/Task;Ltop/bogey/touch_tool/bean/action/Action;)V", "init", "", "refreshCardInfo", "refreshCardLockState", "check", "", "addPinView", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "offset", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class DetachedActionCardHost extends ActionCard {
        @Override // top.bogey.touch_tool.ui.blueprint.card.ActionCard
        public void addPinView(Pin pin, int offset) {
        }

        @Override // top.bogey.touch_tool.ui.blueprint.card.ActionCard
        public boolean check() {
            return true;
        }

        @Override // top.bogey.touch_tool.ui.blueprint.card.ActionCard
        public void init() {
        }

        @Override // top.bogey.touch_tool.ui.blueprint.card.ActionCard
        public void refreshCardInfo() {
        }

        @Override // top.bogey.touch_tool.ui.blueprint.card.ActionCard
        public void refreshCardLockState() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DetachedActionCardHost(Context context, Task task, Action action) {
            super(context, task, action);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(action, "action");
            action.removeListener(this);
        }
    }

    /* JADX INFO: compiled from: DetachedPinWidgetHost.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/DetachedPinWidgetHost$DetachedPinViewHost;", "Ltop/bogey/touch_tool/ui/blueprint/pin/PinView;", "context", "Landroid/content/Context;", "cardHost", "Ltop/bogey/touch_tool/ui/blueprint/canvas/DetachedPinWidgetHost$DetachedActionCardHost;", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "custom", "", "<init>", "(Landroid/content/Context;Ltop/bogey/touch_tool/ui/blueprint/canvas/DetachedPinWidgetHost$DetachedActionCardHost;Ltop/bogey/touch_tool/bean/pin/Pin;Z)V", "stubTitleView", "Landroid/widget/TextView;", "stubSlotBox", "Landroid/widget/FrameLayout;", "stubWidgetBox", "getRemoveButton", "Landroid/widget/Button;", "getSlotBox", "Landroid/view/ViewGroup;", "getTitleView", "getWidgetBox", "getCopyAndPasteButton", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class DetachedPinViewHost extends PinView {
        final FrameLayout stubSlotBox;
        final TextView stubTitleView;
        final FrameLayout stubWidgetBox;

        @Override // top.bogey.touch_tool.ui.blueprint.pin.PinView
        public Button getCopyAndPasteButton() {
            return null;
        }

        @Override // top.bogey.touch_tool.ui.blueprint.pin.PinView
        public Button getRemoveButton() {
            return null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DetachedPinViewHost(Context context, DetachedActionCardHost cardHost, Pin pin, boolean z) {
            super(context, cardHost, pin, z);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cardHost, "cardHost");
            Intrinsics.checkNotNullParameter(pin, "pin");
            this.stubTitleView = new TextView(context);
            this.stubSlotBox = new FrameLayout(context);
            this.stubWidgetBox = new FrameLayout(context);
            pin.removeListener(this);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.pin.PinView
        public ViewGroup getSlotBox() {
            return this.stubSlotBox;
        }

        @Override // top.bogey.touch_tool.ui.blueprint.pin.PinView
        /* JADX INFO: renamed from: getTitleView, reason: from getter */
        public TextView getTitleView() {
            return this.stubTitleView;
        }

        @Override // top.bogey.touch_tool.ui.blueprint.pin.PinView
        public ViewGroup getWidgetBox() {
            return this.stubWidgetBox;
        }
    }

    public static /* synthetic */ View createPinWidget$default(DetachedPinWidgetHost detachedPinWidgetHost, Context context, Task task, Action action, Pin pin, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return detachedPinWidgetHost.createPinWidget(context, task, action, pin, z);
    }

    public final View createPinWidget(Context context, Task task, Action action, Pin pin, boolean custom) {
        PinInfo pinInfo;
        Class<? extends PinWidget<? extends PinBase>> widget;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(pin, "pin");
        PinBase value = pin.getValue();
        if (value == null || (pinInfo = PinInfo.getPinInfo(value)) == null || (widget = pinInfo.getWidget()) == null) {
            return null;
        }
        DetachedActionCardHost detachedActionCardHost = new DetachedActionCardHost(context, task, action);
        try {
            return widget.getConstructor(Context.class, ActionCard.class, PinView.class, pinInfo.getClazz(), Boolean.TYPE).newInstance(context, detachedActionCardHost, new DetachedPinViewHost(context, detachedActionCardHost, pin, custom), value, Boolean.valueOf(custom));
        } catch (Throwable th) {
            AppLog.e("PinWidgetHost", "createPinWidget failed for " + pinInfo.getClazz().getSimpleName(), th);
            return null;
        }
    }
}
