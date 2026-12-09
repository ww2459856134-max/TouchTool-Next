package top.bogey.touch_tool.ui.blueprint;

import android.app.ActivityManager;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.widget.PopupMenu;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.start.StartAction;
import top.bogey.touch_tool.bean.action.task.CustomEndAction;
import top.bogey.touch_tool.bean.action.task.CustomStartAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.save.setting.SettingSaver;
import top.bogey.touch_tool.bean.save.task.TaskSaver;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.databinding.ViewBlueprintBinding;
import top.bogey.touch_tool.service.display.DisplayContextScope;
import top.bogey.touch_tool.ui.MainActivity;
import top.bogey.touch_tool.ui.blueprint.canvas.BlueprintCanvasView;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine;
import top.bogey.touch_tool.ui.blueprint.selecter.select_action.SelectActionDialog;
import top.bogey.touch_tool.ui.tool.log.LogFloatView;
import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.DisplayUtil;
import top.bogey.touch_tool.utils.ThreadUtil;
import top.bogey.touch_tool.utils.listener.TextChangedListener;

/* JADX INFO: loaded from: classes4.dex */
public class BlueprintView extends Fragment {
    private static final List<Action> copyActions = new ArrayList();
    private ViewBlueprintBinding binding;
    IBlueprintCanvas canvas;
    private final Stack<Task> taskStack = new Stack<>();
    private boolean needDelete = false;
    private boolean arranging = false;
    private final Handler autoSaveHandler = new Handler(Looper.getMainLooper());
    private final Runnable autoSaveRunnable = new BlueprintView$$ExternalSyntheticLambda28(this);
    private final OnBackPressedCallback callback = new AnonymousClass1(false);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (this.taskStack.empty()) {
            return;
        }
        IBlueprintCanvas iBlueprintCanvas = this.canvas;
        if (iBlueprintCanvas instanceof BlueprintCanvasView) {
            ((BlueprintCanvasView) iBlueprintCanvas).markSelfSaveTriggered();
        }
        this.taskStack.peek().saveAsync();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleAutoSave() {
        this.autoSaveHandler.removeCallbacks(this.autoSaveRunnable);
        this.autoSaveHandler.postDelayed(this.autoSaveRunnable, 1200L);
    }

    public static boolean tryPushStack(Task task) {
        Fragment currentFragment = MainActivity.getCurrentFragment();
        if (!(currentFragment instanceof BlueprintView)) {
            return false;
        }
        ((BlueprintView) currentFragment).pushStack(task);
        return true;
    }

    public static boolean tryFocusAction(Task task, Action action) {
        if (task != null && action != null) {
            Fragment currentFragment = MainActivity.getCurrentFragment();
            if (currentFragment instanceof BlueprintView) {
                BlueprintView blueprintView = (BlueprintView) currentFragment;
                if (blueprintView.canvas != null) {
                    if (!task.equals(blueprintView.taskStack.peek())) {
                        blueprintView.pushStack(task);
                        blueprintView.binding.getRoot().postDelayed(new BlueprintView$$ExternalSyntheticLambda0(blueprintView, action), 100L);
                    } else {
                        blueprintView.canvas.focusCard(action.getId());
                    }
                    try {
                        ((ActivityManager) blueprintView.requireActivity().getSystemService("activity")).moveTaskToFront(blueprintView.requireActivity().getTaskId(), 0);
                        return true;
                    } catch (Exception e) {
                        AppLog.e(e);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void tryRefreshPinView() {
        IBlueprintCanvas iBlueprintCanvas;
        Fragment currentFragment = MainActivity.getCurrentFragment();
        if (!(currentFragment instanceof BlueprintView) || (iBlueprintCanvas = ((BlueprintView) currentFragment).canvas) == null) {
            return;
        }
        iBlueprintCanvas.refreshPinView();
    }

    public static void tryShowFloatingToolBar(boolean z) {
        Fragment currentFragment = MainActivity.getCurrentFragment();
        if (currentFragment instanceof BlueprintView) {
            BlueprintView blueprintView = (BlueprintView) currentFragment;
            if (blueprintView.canvas != null) {
                boolean z2 = false;
                blueprintView.binding.floatingToolBar.setVisibility(z ? 0 : 8);
                blueprintView.binding.baseToolBar.setVisibility(z ? 8 : 0);
                if (z) {
                    Iterator<Action> it = blueprintView.canvas.getSelectedActions().iterator();
                    while (it.hasNext()) {
                        if (it.next().isLocked()) {
                            z2 = true;
                            break;
                        }
                    }
                    blueprintView.binding.lockButton.setIconResource(z2 ? R.drawable.icon_lock : R.drawable.icon_lock_open);
                    blueprintView.binding.lockButton.setChecked(z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: top.bogey.touch_tool.ui.blueprint.BlueprintView$1, reason: invalid class name */
    class AnonymousClass1 extends OnBackPressedCallback {
        AnonymousClass1(boolean z) {
            super(z);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            BlueprintView.this.popStack();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        refreshUI();
    }

    private void refreshUI() {
        if (DisplayUtil.isPortrait(requireContext())) {
            DisplayUtil.setViewMargin(this.binding.floatingToolBar, 0, 0, 0, (int) DisplayUtil.dp2px(requireContext(), 48.0f));
            DisplayUtil.setViewMargin(this.binding.baseToolBar, 0, 0, 0, (int) DisplayUtil.dp2px(requireContext(), 48.0f));
            DisplayUtil.setViewMargin(this.binding.cachedPinBar, 0, 0, 0, (int) DisplayUtil.dp2px(requireContext(), 30.0f));
        } else {
            DisplayUtil.setViewMargin(this.binding.floatingToolBar, 0, 0, 0, (int) DisplayUtil.dp2px(requireContext(), 24.0f));
            DisplayUtil.setViewMargin(this.binding.baseToolBar, 0, 0, 0, (int) DisplayUtil.dp2px(requireContext(), 24.0f));
            DisplayUtil.setViewMargin(this.binding.cachedPinBar, 0, 0, 0, (int) DisplayUtil.dp2px(requireContext(), 6.0f));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setHideActivityBackground(false);
        this.binding.getRoot().post(new BlueprintView$$ExternalSyntheticLambda39(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2() {
        IBlueprintCanvas iBlueprintCanvas = this.canvas;
        if (iBlueprintCanvas != null) {
            iBlueprintCanvas.initCacheBoxArea(this.binding.baseToolBar, this.binding.cachedPinBox);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            throw new IllegalArgumentException();
        }
        Task task = TaskSaver.getInstance().getTask(BlueprintViewArgs.fromBundle(arguments).getTaskId());
        if (task == null) {
            throw new IllegalArgumentException();
        }
        Window window = requireActivity().getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            window.getDecorView().setSystemUiVisibility(1600);
        }
        this.binding = ViewBlueprintBinding.inflate(layoutInflater, viewGroup, false);
        BlueprintCanvasView blueprintCanvasView = new BlueprintCanvasView(requireContext());
        blueprintCanvasView.setDirtyMutationListener(new Runnable() { // from class: top.bogey.touch_tool.ui.blueprint.BlueprintView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BlueprintView.this.scheduleAutoSave();
            }
        });
        this.canvas = blueprintCanvasView;
        this.binding.canvasContainer.removeAllViews();
        this.binding.canvasContainer.addView(this.canvas.asView(), new ViewGroup.LayoutParams(-1, -1));
        if (this.canvas.supportsEnhancedFeatures()) {
            this.binding.undoButton.setVisibility(0);
            this.binding.redoButton.setVisibility(0);
            this.binding.fitButton.setVisibility(0);
            this.binding.undoButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda13(this));
            this.binding.redoButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda19(this));
            this.binding.fitButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda20(this));
            this.canvas.setHistoryChangedListener(new BlueprintView$$ExternalSyntheticLambda21(this));
        }
        float fDp2px = DisplayUtil.dp2px(requireContext(), 8.0f);
        float statusBarHeight = DisplayUtil.getStatusBarHeight(requireContext());
        int i = (int) fDp2px;
        int i2 = (int) (fDp2px + statusBarHeight);
        DisplayUtil.setViewMargin(this.binding.backBox, i, i2, 0, 0);
        DisplayUtil.setViewMargin(this.binding.saveBox, 0, i2, i, 0);
        DisplayUtil.setViewMargin(this.binding.searchBox, 0, i2, 0, 0);
        DisplayUtil.setViewMargin(this.binding.searchOptionBox, 0, (int) ((fDp2px * 6.0f) + statusBarHeight), 0, 0);
        this.binding.backButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda23(this));
        this.binding.saveButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda24(this));
        this.binding.searchButton.addOnCheckedChangeListener(new BlueprintView$$ExternalSyntheticLambda25(this));
        ArrayList arrayList = new ArrayList();
        AtomicInteger atomicInteger = new AtomicInteger();
        this.binding.searchEdit.addTextChangedListener(new AnonymousClass2(arrayList));
        this.binding.nextButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda26(this, arrayList, atomicInteger));
        this.binding.preButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda27(this, arrayList, atomicInteger));
        this.binding.pinyinCheck.addOnCheckedChangeListener(new BlueprintView$$ExternalSyntheticLambda2(this, arrayList));
        this.binding.pinyinCheck.setChecked(SettingSaver.BLUEPRINT_SEARCH_WITH_PINYIN.get().booleanValue());
        this.binding.posCheck.addOnCheckedChangeListener(new BlueprintView$$ExternalSyntheticLambda3(this, arrayList));
        this.binding.posCheck.setChecked(SettingSaver.BLUEPRINT_SEARCH_WITH_POSITION.get().booleanValue());
        this.binding.caseCheck.addOnCheckedChangeListener(new BlueprintView$$ExternalSyntheticLambda4(this, arrayList));
        this.binding.caseCheck.setChecked(SettingSaver.BLUEPRINT_SEARCH_WITH_CASE.get().booleanValue());
        this.binding.regCheck.addOnCheckedChangeListener(new BlueprintView$$ExternalSyntheticLambda5(this, arrayList));
        this.binding.regCheck.setChecked(SettingSaver.BLUEPRINT_SEARCH_WITH_REGEX.get().booleanValue());
        this.binding.moreButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda6(this, task));
        this.binding.addButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda7(this));
        this.binding.sortButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda8(this));
        this.binding.editButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda9(this));
        this.binding.editButton.setChecked(!SettingSaver.BLUEPRINT_EDITABLE.get().booleanValue());
        this.canvas.setEditable(SettingSaver.BLUEPRINT_EDITABLE.get().booleanValue());
        this.binding.pasteButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda10(this));
        this.binding.pasteButton.setVisibility(copyActions.isEmpty() ? 8 : 0);
        this.binding.pasteButton.setOnLongClickListener(new BlueprintView$$ExternalSyntheticLambda12(this));
        this.binding.exchangeButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda14(this));
        this.binding.lockButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda15(this));
        this.binding.copyButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda16(this));
        this.binding.copyButton.setOnLongClickListener(new BlueprintView$$ExternalSyntheticLambda17(this));
        this.binding.deleteButton.setOnClickListener(new BlueprintView$$ExternalSyntheticLambda18(this));
        this.binding.cachedPinBox.setOnHierarchyChangeListener(new AnonymousClass3());
        refreshUI();
        pushStack(task);
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), this.callback);
        return this.binding.getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$3(View view) {
        this.canvas.undo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$4(View view) {
        this.canvas.redo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$5(View view) {
        this.canvas.fitToScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$6() {
        boolean zCanUndo = this.canvas.canUndo();
        boolean zCanRedo = this.canvas.canRedo();
        this.binding.undoButton.setEnabled(zCanUndo);
        this.binding.undoButton.setAlpha(zCanUndo ? 1.0f : 0.38f);
        this.binding.redoButton.setEnabled(zCanRedo);
        this.binding.redoButton.setAlpha(zCanRedo ? 1.0f : 0.38f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$7(View view) {
        if (this.taskStack.size() > 1) {
            popStack();
        } else {
            requireActivity().getOnBackPressedDispatcher().onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$8(View view) {
        this.autoSaveHandler.removeCallbacks(this.autoSaveRunnable);
        IBlueprintCanvas iBlueprintCanvas = this.canvas;
        if (iBlueprintCanvas instanceof BlueprintCanvasView) {
            ((BlueprintCanvasView) iBlueprintCanvas).markSelfSaveTriggered();
        }
        this.taskStack.peek().saveAsync();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$9(MaterialButton materialButton, boolean z) {
        this.binding.searchBox.setVisibility(z ? 0 : 8);
        this.binding.searchOptionBox.setVisibility(z ? 0 : 8);
        this.binding.searchEdit.setText("");
    }

    /* JADX INFO: renamed from: top.bogey.touch_tool.ui.blueprint.BlueprintView$2, reason: invalid class name */
    class AnonymousClass2 extends TextChangedListener {
        final /* synthetic */ List val$searchActions;

        AnonymousClass2(List list) {
            this.val$searchActions = list;
        }

        @Override // top.bogey.touch_tool.utils.listener.TextChangedListener, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.val$searchActions.clear();
            BlueprintView.this.binding.resultCount.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$10(List list, AtomicInteger atomicInteger, View view) {
        if (list.isEmpty()) {
            list.addAll(searchActions());
            this.binding.resultCount.setText(getString(R.string.search_card_count, 0, 0));
            if (list.isEmpty()) {
                return;
            }
            atomicInteger.set(0);
            tryFocusAction(this.taskStack.peek(), (Action) list.get(atomicInteger.get()));
            this.binding.resultCount.setText(getString(R.string.search_card_count, Integer.valueOf(atomicInteger.get() + 1), Integer.valueOf(list.size())));
            return;
        }
        atomicInteger.getAndIncrement();
        if (atomicInteger.get() >= list.size()) {
            atomicInteger.set(0);
        }
        tryFocusAction(this.taskStack.peek(), (Action) list.get(atomicInteger.get()));
        this.binding.resultCount.setText(getString(R.string.search_card_count, Integer.valueOf(atomicInteger.get() + 1), Integer.valueOf(list.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$11(List list, AtomicInteger atomicInteger, View view) {
        if (list.isEmpty()) {
            list.addAll(searchActions());
            this.binding.resultCount.setText(getString(R.string.search_card_count, 0, 0));
            if (list.isEmpty()) {
                return;
            }
            atomicInteger.set(list.size() - 1);
            tryFocusAction(this.taskStack.peek(), (Action) list.get(atomicInteger.get()));
            this.binding.resultCount.setText(getString(R.string.search_card_count, Integer.valueOf(atomicInteger.get() + 1), Integer.valueOf(list.size())));
            return;
        }
        atomicInteger.getAndDecrement();
        if (atomicInteger.get() < 0) {
            atomicInteger.set(list.size() - 1);
        }
        tryFocusAction(this.taskStack.peek(), (Action) list.get(atomicInteger.get()));
        this.binding.resultCount.setText(getString(R.string.search_card_count, Integer.valueOf(atomicInteger.get() + 1), Integer.valueOf(list.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$12(List list, MaterialButton materialButton, boolean z) {
        SettingSaver.BLUEPRINT_SEARCH_WITH_PINYIN.set(Boolean.valueOf(z));
        list.clear();
        this.binding.resultCount.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$13(List list, MaterialButton materialButton, boolean z) {
        SettingSaver.BLUEPRINT_SEARCH_WITH_POSITION.set(Boolean.valueOf(z));
        list.clear();
        this.binding.resultCount.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$14(List list, MaterialButton materialButton, boolean z) {
        SettingSaver.BLUEPRINT_SEARCH_WITH_CASE.set(Boolean.valueOf(z));
        list.clear();
        this.binding.resultCount.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$15(List list, MaterialButton materialButton, boolean z) {
        SettingSaver.BLUEPRINT_SEARCH_WITH_REGEX.set(Boolean.valueOf(z));
        list.clear();
        this.binding.resultCount.setText("");
    }

    /**
     * 调试用：把当前任务的卡片复制到 150 张，用来做压测。
     * 会直接改当前任务，所以先弹确认框。
     */
    private void runStressTest() {
        Task task = this.canvas.getTask();
        if (task == null) return;
        new com.google.android.material.dialog.MaterialAlertDialogBuilder(requireContext())
                .setTitle("压测")
                .setMessage("会在当前任务里复制卡片到 150 张（会修改当前任务，建议先在副本上做）。继续？")
                .setPositiveButton("开始", (dialog, which) -> {
                    List<Action> base = new ArrayList<>(task.getActions());
                    if (base.isEmpty()) return;
                    long startNs = System.nanoTime();
                    int index = 0;
                    while (task.getActions().size() < 150 && index < 1000) {
                        Action source = base.get(index % base.size());
                        Action copy = source.newCopy();
                        copy.setPos((index % 12) * 16, (index / 12) * 9);
                        task.addAction(copy);
                        index++;
                    }
                    task.saveAsync();
                    this.canvas.setTask(task);
                    top.bogey.touch_tool.utils.DevDiag.log("stress", "cards=" + task.getActions().size()
                            + " genMs=" + String.format(java.util.Locale.US, "%.1f", (System.nanoTime() - startNs) / 1000000.0d));
                    android.widget.Toast.makeText(requireContext(), "压测任务：" + task.getActions().size() + " 张卡", android.widget.Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$21(Task task, View view) {
        PopupMenu popupMenu = new PopupMenu(requireContext(), this.binding.saveBox);
        popupMenu.getMenuInflater().inflate(R.menu.menu_blueprint, popupMenu.getMenu());
        MenuItem menuItemFindItem = popupMenu.getMenu().findItem(R.id.taskDetailLog);
        menuItemFindItem.setChecked(task.hasFlag(1));
        menuItemFindItem.setVisible(task.getParent() == null);
        MenuItem menuItemFindItem2 = popupMenu.getMenu().findItem(R.id.taskFailScreenshot);
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setChecked(SettingSaver.TASK_LOG_FAIL_SCREENSHOT.get().booleanValue());
        }
        MenuItem menuItemFindItem3 = popupMenu.getMenu().findItem(R.id.taskMinimap);
        if (menuItemFindItem3 != null) {
            menuItemFindItem3.setVisible(this.canvas.supportsEnhancedFeatures());
            menuItemFindItem3.setChecked(this.canvas.isMinimapVisible());
        }
        MenuItem menuItemFindItem4 = popupMenu.getMenu().findItem(R.id.taskTileCache);
        if (menuItemFindItem4 != null) {
            // 恢复瓦片缓存开关：与缩略图一致，仅在不支持增强特性的设备上隐藏
            menuItemFindItem4.setVisible(this.canvas.supportsEnhancedFeatures());
            menuItemFindItem4.setChecked(this.canvas.isTileCacheEnabled());
        }
        MenuItem menuItemRunBadge = popupMenu.getMenu().findItem(R.id.taskRunBadge);
        if (menuItemRunBadge != null) {
            menuItemRunBadge.setChecked(SettingSaver.BLUEPRINT_RUN_BADGE.get());
        }
        MenuItem menuItemFindItem5 = popupMenu.getMenu().findItem(R.id.taskStressTest);
        if (menuItemFindItem5 != null) {
            menuItemFindItem5.setVisible(top.bogey.touch_tool.utils.DevDiag.enabled());
        }
        MenuItem menuItemFlingGain = popupMenu.getMenu().findItem(R.id.taskFlingGain);
        if (menuItemFlingGain != null) {
            menuItemFlingGain.setTitle(flingGainMenuTitle());
        }
        popupMenu.setOnMenuItemClickListener(new BlueprintView$$ExternalSyntheticLambda34(this));
        popupMenu.show();
    }

    private String flingGainName(int gain) {
        if (gain <= 0) return "极轻";
        if (gain == 1) return "轻柔";
        if (gain == 2) return "标准";
        return "原生";
    }

    private String flingGainMenuTitle() {
        return "惯性灵敏度：" + flingGainName(SettingSaver.BLUEPRINT_FLING_GAIN.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreateView$20(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.taskRunningLog) {
            Task taskPeek = this.taskStack.peek();
            while (taskPeek.getParent() != null) {
                taskPeek = taskPeek.getParent();
            }
            LogFloatView.openSmart(requireContext(), taskPeek, -1);
            return true;
        }
        if (itemId == R.id.taskDetailLog) {
            Task taskPeek2 = this.taskStack.peek();
            taskPeek2.toggleFlag(1);
            taskPeek2.saveAsync();
            menuItem.setChecked(taskPeek2.hasFlag(1));
            return true;
        }
        if (itemId == R.id.taskFailScreenshot) {
            boolean z = !SettingSaver.TASK_LOG_FAIL_SCREENSHOT.get().booleanValue();
            SettingSaver.TASK_LOG_FAIL_SCREENSHOT.set(Boolean.valueOf(z));
            menuItem.setChecked(z);
            return true;
        }
        if (itemId == R.id.taskCapture) {
            this.canvas.takeTaskCaptureAsync(new BlueprintView$$ExternalSyntheticLambda30(this));
            return true;
        }
        if (itemId == R.id.taskMinimap) {
            boolean z2 = !this.canvas.isMinimapVisible();
            SettingSaver.BLUEPRINT_SHOW_MINIMAP.set(Boolean.valueOf(z2));
            this.canvas.setMinimapVisible(z2);
            menuItem.setChecked(z2);
            return true;
        }
        if (itemId == R.id.taskRunBadge) {
            boolean checked = !SettingSaver.BLUEPRINT_RUN_BADGE.get();
            SettingSaver.BLUEPRINT_RUN_BADGE.set(checked);
            menuItem.setChecked(checked);
            this.canvas.refreshPinView();
            return true;
        }
        if (itemId == R.id.taskStressTest) {
            runStressTest();
            return true;
        }
        if (itemId != R.id.taskTileCache) {
            if (itemId == R.id.taskFlingGain) {
                // 惯性灵敏度四档循环：极轻(0.3x) → 轻柔(0.5x) → 标准(0.7x) → 原生(1.0x)
                int next = (SettingSaver.BLUEPRINT_FLING_GAIN.get() + 1) % 4;
                SettingSaver.BLUEPRINT_FLING_GAIN.set(Integer.valueOf(next));
                menuItem.setTitle(flingGainMenuTitle());
                android.widget.Toast.makeText(requireContext(), "惯性灵敏度：" + flingGainName(next), android.widget.Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        }
        boolean z3 = !this.canvas.isTileCacheEnabled();
        SettingSaver.BLUEPRINT_TILE_CACHE.set(Boolean.valueOf(z3));
        this.canvas.setTileCacheEnabled(z3);
        menuItem.setChecked(z3);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$19(Bitmap bitmap) {
        if (bitmap == null || getContext() == null) {
            return;
        }
        ShapeableImageView shapeableImageView = new ShapeableImageView(requireContext());
        shapeableImageView.setImageBitmap(bitmap);
        new MaterialAlertDialogBuilder(requireContext()).setTitle(R.string.task_capture).setView((View) shapeableImageView).setPositiveButton(R.string.save, (DialogInterface.OnClickListener) new BlueprintView$$ExternalSyntheticLambda11(this, bitmap)).setNegativeButton(R.string.share_to_action, (DialogInterface.OnClickListener) new BlueprintView$$ExternalSyntheticLambda22(this, bitmap)).setNeutralButton(R.string.cancel, (DialogInterface.OnClickListener) new BlueprintView$$ExternalSyntheticLambda33()).show();
        Size screenSize = DisplayUtil.getScreenSize(requireContext());
        DisplayUtil.setViewWidth(shapeableImageView, -1);
        DisplayUtil.setViewHeight(shapeableImageView, screenSize.getHeight() / 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$16(Bitmap bitmap, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        AppUtil.writePictureImage(requireContext(), bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$17(Bitmap bitmap, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        AppUtil.shareImage(requireContext(), bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$23(View view) {
        new SelectActionDialog(requireContext(), this.taskStack.peek(), new BlueprintView$$ExternalSyntheticLambda40(this)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$22(Action action) {
        if (this.canvas.addNewAction(action)) {
            this.canvas.initActionPos(action);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$26(View view) {
        IBlueprintCanvas iBlueprintCanvas;
        if (this.arranging || (iBlueprintCanvas = this.canvas) == null || !iBlueprintCanvas.getLoaded() || this.taskStack.empty()) {
            return;
        }
        this.arranging = true;
        ThreadUtil.execute(new BlueprintView$$ExternalSyntheticLambda38(this, this.taskStack.peek(), this.canvas.createCardSizeProvider(), this.canvas.asView(), this.canvas.captureActionPositions()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /**
     * 新画布的「整理布局」：交给 CardTreeArranger，行为与旧版 ActionArea 一致。
     * 只整理从开始动作能连线走到的卡片，未连线的卡片位置不动。
     */
    private boolean arrangeGridOnCanvas(IBlueprintCanvas canvas, Task task) {
        if (canvas == null || task == null) return false;
        CardLayoutHelper.CardSizeProvider provider = canvas.createCardSizeProvider();
        if (provider == null || provider.getGridSize() <= 0.0f) return false;
        try {
            new CardTreeArranger(task, provider).arrange();
            return true;
        } catch (Throwable throwable) {
            AppLog.e(throwable);
            return false;
        }
    }

    public /* synthetic */ void lambda$onCreateView$25(Task task, CardLayoutHelper.CardSizeProvider cardSizeProvider, View view, Map map) {
        BlueprintView$$ExternalSyntheticLambda29 blueprintView$$ExternalSyntheticLambda29;
        try {
            if (!(this.canvas instanceof CardLayoutView)) {
                // 新画布：按卡片实际尺寸重新排成网格
                boolean ok = arrangeGridOnCanvas(this.canvas, task);
                view.post(new BlueprintView$$ExternalSyntheticLambda29(this, ok, task, map));
                return;
            }
            List<Action> actions = task.getActions(StartAction.class);
            actions.addAll(task.getActions(CustomStartAction.class));
            CardLayoutHelper.ActionArea actionArea = new CardLayoutHelper.ActionArea((CardLayoutView) this.canvas, actions);
            actionArea.arrange(new PointF(), 0.0f);
            actionArea.compact();
            blueprintView$$ExternalSyntheticLambda29 = new BlueprintView$$ExternalSyntheticLambda29(this, true, task, map);
        } catch (Throwable th) {
            try {
                AppLog.e(th);
                blueprintView$$ExternalSyntheticLambda29 = new BlueprintView$$ExternalSyntheticLambda29(this, false, task, map);
            } catch (Throwable th2) {
                view.post(new BlueprintView$$ExternalSyntheticLambda29(this, false, task, map));
                throw th2;
            }
        }
        view.post(blueprintView$$ExternalSyntheticLambda29);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$24(boolean z, Task task, Map map) {
        this.arranging = false;
        if (!z || getContext() == null || this.canvas == null || this.taskStack.empty() || this.taskStack.peek() != task) {
            return;
        }
        this.canvas.onActionsArranged(map);
        this.autoSaveHandler.removeCallbacks(this.autoSaveRunnable);
        IBlueprintCanvas iBlueprintCanvas = this.canvas;
        if (iBlueprintCanvas instanceof BlueprintCanvasView) {
            ((BlueprintCanvasView) iBlueprintCanvas).markSelfSaveTriggered();
        }
        task.saveAsync();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$27(View view) {
        boolean z = !this.binding.editButton.isChecked();
        SettingSaver.BLUEPRINT_EDITABLE.set(Boolean.valueOf(z));
        this.canvas.setEditable(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$29(View view) {
        this.canvas.cleanSelectedCards();
        List<Action> list = copyActions;
        list.sort(Comparator.comparingInt(new BlueprintView$$ExternalSyntheticLambda32()));
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (Action action : list) {
            if (this.canvas.addNewAction(action)) {
                if (z) {
                    int i3 = action.getPos().x;
                    int i4 = action.getPos().y;
                    this.canvas.initActionPos(action);
                    int i5 = action.getPos().x - i3;
                    i2 = action.getPos().y - i4;
                    i = i5;
                    z = false;
                } else {
                    Point pos = action.getPos();
                    action.setPos(pos.x + i, pos.y + i2);
                }
                this.canvas.addSelectedCard(action);
            }
        }
        this.canvas.onActionsArranged();
        copyActions.clear();
        this.binding.pasteButton.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreateView$30(View view) {
        copyActions.clear();
        this.binding.pasteButton.setVisibility(8);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$32(View view) {
        AppUtil.showEditDialog(getContext(), R.string.task_exchange_to_custom, "", new BlueprintView$$ExternalSyntheticLambda37(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$31(String str) {
        if (str.isEmpty()) {
            return;
        }
        Task taskPeek = this.taskStack.peek();
        Task task = new Task();
        List<Action> selectedActionsCopy = this.canvas.getSelectedActionsCopy();
        Iterator<Action> it = selectedActionsCopy.iterator();
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            Point pos = it.next().getPos();
            iMin = Math.min(iMin, pos.x);
            iMin2 = Math.min(iMin2, pos.y);
        }
        for (Action action : selectedActionsCopy) {
            action.getPos().offset(-iMin, -iMin2);
            action.getPos().offset(20, 0);
        }
        Objects.requireNonNull(task);
        selectedActionsCopy.forEach(new BlueprintView$$ExternalSyntheticLambda36(task));
        task.addAction(new CustomStartAction());
        task.addAction(new CustomEndAction());
        task.setTitle(str);
        taskPeek.addTask(task);
        taskPeek.saveAsync();
        pushStack(task);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$33(View view) {
        boolean zIsChecked = this.binding.lockButton.isChecked();
        this.binding.lockButton.setIconResource(zIsChecked ? R.drawable.icon_lock : R.drawable.icon_lock_open);
        this.binding.lockButton.setChecked(zIsChecked);
        this.canvas.setSelectedCardsLocked(zIsChecked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$35(View view) {
        List<Action> selectedActionsCopy = this.canvas.getSelectedActionsCopy();
        this.canvas.cleanSelectedCards();
        selectedActionsCopy.forEach(new BlueprintView$$ExternalSyntheticLambda35(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$34(Action action) {
        this.canvas.addNewAction(action);
        this.canvas.addSelectedCard(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreateView$36(View view) {
        List<Action> list = copyActions;
        list.clear();
        list.addAll(this.canvas.getSelectedActionsCopy());
        this.binding.pasteButton.setVisibility(list.isEmpty() ? 8 : 0);
        this.canvas.cleanSelectedCards();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$38(View view) {
        if (this.needDelete) {
            this.canvas.removeSelectedCards();
            this.binding.floatingToolBar.setVisibility(8);
            this.needDelete = false;
            this.binding.deleteButton.setChecked(false);
            return;
        }
        this.binding.deleteButton.setChecked(true);
        this.needDelete = true;
        this.binding.deleteButton.postDelayed(new BlueprintView$$ExternalSyntheticLambda31(this), BlueprintGestureMachine.DELETE_CONFIRM_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$37() {
        this.binding.deleteButton.setChecked(false);
        this.needDelete = false;
    }

    /* JADX INFO: renamed from: top.bogey.touch_tool.ui.blueprint.BlueprintView$3, reason: invalid class name */
    class AnonymousClass3 implements ViewGroup.OnHierarchyChangeListener {
        AnonymousClass3() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            BlueprintView.this.binding.cachedPinBar.setVisibility(0);
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            BlueprintView.this.binding.cachedPinBar.setVisibility(BlueprintView.this.binding.cachedPinBox.getChildCount() == 0 ? 8 : 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        // 运行结束回到编辑页时兜底刷新角标（实时通知可能错过）
        if (this.canvas != null) {
            this.canvas.refreshPinView();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.arranging = false;
        DisplayContextScope.activeEditingTaskTarget = null;
        super.onDestroyView();
        this.autoSaveHandler.removeCallbacks(this.autoSaveRunnable);
        setHideActivityBackground(SettingSaver.APP_HIDE_ACTIVITY_BACKGROUND.get().booleanValue());
        while (!this.taskStack.empty()) {
            this.taskStack.pop().saveAsync();
        }
        IBlueprintCanvas iBlueprintCanvas = this.canvas;
        if (iBlueprintCanvas != null) {
            iBlueprintCanvas.destroyCanvas();
            this.canvas = null;
        }
        Window window = requireActivity().getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(true);
        } else {
            window.getDecorView().setSystemUiVisibility(0);
        }
    }

    public void pushStack(Task task) {
        if (task == null) {
            return;
        }
        this.autoSaveHandler.removeCallbacks(this.autoSaveRunnable);
        if (!this.taskStack.empty()) {
            this.taskStack.peek().saveAsync();
        }
        this.taskStack.remove(task);
        this.taskStack.push(task);
        setTask(task);
    }

    public void popStack() {
        if (this.taskStack.empty()) {
            return;
        }
        this.autoSaveHandler.removeCallbacks(this.autoSaveRunnable);
        this.taskStack.pop().saveAsync();
        if (this.taskStack.empty()) {
            return;
        }
        setTask(this.taskStack.peek());
    }

    public void setTask(Task task) {
        DisplayContextScope.activeEditingTaskTarget = task.getExecutionTarget();
        IBlueprintCanvas iBlueprintCanvas = this.canvas;
        if (iBlueprintCanvas != null) {
            iBlueprintCanvas.setTask(task);
        }
        this.binding.title.setText(task.getTitle());
        this.callback.setEnabled(this.taskStack.size() > 1);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a5  */
    private List<Action> searchActions() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        Editable text = this.binding.searchEdit.getText();
        if (text != null && text.length() != 0) {
            String string = text.toString();
            boolean zIsChecked = this.binding.pinyinCheck.isChecked();
            boolean zIsChecked2 = this.binding.posCheck.isChecked();
            boolean zIsChecked3 = this.binding.caseCheck.isChecked();
            boolean zIsChecked4 = this.binding.regCheck.isChecked();
            if (!zIsChecked3) {
                string = string.toLowerCase();
            }
            Pattern pattern = zIsChecked4 ? AppUtil.getPattern(string) : null;
            for (Action action : this.taskStack.peek().getActions()) {
                if (zIsChecked2) {
                    Point pos = action.getPos();
                    String str = pos.x + "," + pos.y;
                    if (zIsChecked4) {
                        if (pattern == null || !pattern.matcher(str).find()) {
                            z = false;
                        } else {
                            arrayList.add(action);
                            z = true;
                        }
                    } else if (str.contains(string)) {
                        arrayList.add(action);
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    String fullDescription = action.getFullDescription();
                    if (!zIsChecked3) {
                        fullDescription = fullDescription.toLowerCase();
                    }
                    if (zIsChecked4) {
                        if (pattern != null && pattern.matcher(fullDescription).find()) {
                            arrayList.add(action);
                            z = true;
                        }
                    } else if (fullDescription.contains(string)) {
                        arrayList.add(action);
                        z = true;
                    }
                }
                if (!z && zIsChecked && AppUtil.isPinyinContains(action.getFullDescription(), string)) {
                    arrayList.add(action);
                    z = true;
                }
                if (!z) {
                    for (Pin pin : action.getPins()) {
                        if (pin != null && pin.hasNetName()) {
                            String netName = pin.getNetName();
                            String lowerCase = zIsChecked3 ? netName : netName.toLowerCase();
                            if (!zIsChecked4 ? !(lowerCase.contains(string) || (zIsChecked && AppUtil.isPinyinContains(netName, string))) : !(pattern != null && pattern.matcher(lowerCase).find())) {
                                arrayList.add(action);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private void setHideActivityBackground(boolean z) {
        List<ActivityManager.AppTask> appTasks;
        int taskId = requireActivity().getTaskId();
        ActivityManager activityManager = (ActivityManager) requireActivity().getSystemService("activity");
        if (activityManager == null || (appTasks = activityManager.getAppTasks()) == null) {
            return;
        }
        for (ActivityManager.AppTask appTask : appTasks) {
            ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
            if (taskInfo != null && taskInfo.id == taskId) {
                appTask.setExcludeFromRecents(z);
            }
        }
    }
}
