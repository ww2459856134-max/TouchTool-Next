package top.bogey.touch_tool.ui.blueprint;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.callback.ResultCallback;

/* JADX INFO: compiled from: IBlueprintCanvas.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH&J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0013\u001a\u00020\u0005H&J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0018\u001a\u00020\u0005H&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u001aH&J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u001aH&J\b\u0010\u001c\u001a\u00020\u0005H&J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\rH&J\b\u0010 \u001a\u00020\u0005H&J\b\u0010!\u001a\u00020\u0005H&J\u0018\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%H&J\n\u0010&\u001a\u0004\u0018\u00010'H&J\u0018\u0010(\u001a\u00020\u00052\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0*H&J\b\u0010+\u001a\u00020,H&J\u0016\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0016J\b\u00100\u001a\u00020\u0005H&J\u001e\u00100\u001a\u00020\u00052\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0016J\b\u00102\u001a\u00020\u0005H\u0016J\b\u00103\u001a\u00020\rH\u0016J\b\u00104\u001a\u00020\rH\u0016J\b\u00105\u001a\u00020\rH\u0016J\b\u00106\u001a\u00020\rH\u0016J\u0012\u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0010\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\rH\u0016J\b\u0010<\u001a\u00020\rH\u0016J\u0010\u0010=\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\rH\u0016J\b\u0010?\u001a\u00020\rH\u0016J\b\u0010@\u001a\u00020\rH\u0016J\b\u0010A\u001a\u00020\u0005H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006BÀ\u0006\u0001"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/IBlueprintCanvas;", "", "asView", "Landroid/view/View;", "setTask", "", AppUtil.TASK_DIR_NAME, "Ltop/bogey/touch_tool/bean/task/Task;", "getTask", "getScale", "", "setEditable", "editable", "", "isLoaded", "addNewAction", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "initActionPos", "removeSelectedCards", "focusCard", "actionId", "", "addSelectedCard", "cleanSelectedCards", "getSelectedActions", "", "getSelectedActionsCopy", "refreshPinView", "refreshCardLockState", "setSelectedCardsLocked", "locked", "syncCards", "checkCards", "initCacheBoxArea", "areaView", "cacheBox", "Landroid/view/ViewGroup;", "takeTaskCapture", "Landroid/graphics/Bitmap;", "takeTaskCaptureAsync", "callback", "Ltop/bogey/touch_tool/utils/callback/ResultCallback;", "createCardSizeProvider", "Ltop/bogey/touch_tool/ui/blueprint/CardLayoutHelper$CardSizeProvider;", "captureActionPositions", "", "", "onActionsArranged", "beforePositions", "fitToScreen", "undo", "redo", "canUndo", "canRedo", "setHistoryChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Ljava/lang/Runnable;", "setMinimapVisible", "visible", "isMinimapVisible", "setTileCacheEnabled", "enabled", "isTileCacheEnabled", "supportsEnhancedFeatures", "destroyCanvas", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public interface IBlueprintCanvas {
    boolean addNewAction(Action action);

    void addSelectedCard(Action action);

    View asView();

    default boolean canRedo() {
        return false;
    }

    default boolean canUndo() {
        return false;
    }

    default Map<String, Long> captureActionPositions() {
        return null;
    }

    void checkCards();

    void cleanSelectedCards();

    CardLayoutHelper.CardSizeProvider createCardSizeProvider();

    default void destroyCanvas() {
    }

    default void fitToScreen() {
    }

    void focusCard(String actionId);

    float getScale();

    List<Action> getSelectedActions();

    List<Action> getSelectedActionsCopy();

    Task getTask();

    void initActionPos(Action action);

    void initCacheBoxArea(View areaView, ViewGroup cacheBox);

    /* JADX INFO: renamed from: isLoaded */
    boolean getLoaded();

    default boolean isMinimapVisible() {
        return false;
    }

    default boolean isTileCacheEnabled() {
        return false;
    }

    void onActionsArranged();

    default boolean redo() {
        return false;
    }

    void refreshCardLockState(Action action);

    void refreshPinView();

    void removeSelectedCards();

    void setEditable(boolean editable);

    default void setHistoryChangedListener(Runnable listener) {
    }

    default void setMinimapVisible(boolean visible) {
    }

    void setSelectedCardsLocked(boolean locked);

    void setTask(Task task);

    default void setTileCacheEnabled(boolean enabled) {
    }

    default boolean supportsEnhancedFeatures() {
        return false;
    }

    void syncCards();

    Bitmap takeTaskCapture();

    void takeTaskCaptureAsync(ResultCallback<Bitmap> callback);

    default boolean undo() {
        return false;
    }

    default void onActionsArranged(Map<String, Long> beforePositions) {
        onActionsArranged();
    }
}
