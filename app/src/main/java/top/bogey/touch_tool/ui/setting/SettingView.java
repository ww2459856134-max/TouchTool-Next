package top.bogey.touch_tool.ui.setting;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.annotation.Nullable;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.google.android.material.chip.Chip;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.save.setting.SettingSaver;
import top.bogey.touch_tool.databinding.DialogLogBinding;
import top.bogey.touch_tool.databinding.ViewSettingBinding;
import top.bogey.touch_tool.service.MainAccessibilityService;
import top.bogey.touch_tool.service.TaskInfoSummary;
import top.bogey.touch_tool.service.notification.NotificationService;
import top.bogey.touch_tool.service.super_user.ISuperUser;
import top.bogey.touch_tool.service.super_user.SuperUser;
import top.bogey.touch_tool.service.super_user.root.RootSuperUser;
import top.bogey.touch_tool.service.super_user.shizuku.ShizukuSuperUser;
import top.bogey.touch_tool.ui.MainActivity;
import top.bogey.touch_tool.ui.blueprint.picker.ColorPickerPreview;
import top.bogey.touch_tool.ui.tool.task_manager.ExportTaskDialog;
import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.DisplayUtil;

public class SettingView extends Fragment {
    private ViewSettingBinding binding;

    private final MenuProvider menuProvider = new MenuProvider() {

        @Override
        public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
            menuInflater.inflate(R.menu.menu_setting, menu);
        }

        @Override
        public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
            if (menuItem.getItemId() == R.id.autoGiveCapturePermission) {
                MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(requireContext())
                        .setTitle(R.string.setting_auto_give_capture_permission)
                        .setMessage(R.string.setting_auto_give_capture_permission_des);
                String cmd = String.format("appops set %s PROJECT_MEDIA allow", requireActivity().getPackageName());
                if (SuperUser.getInstance().isValid()) {
                    builder.setPositiveButton(R.string.setting_execute_shell, (dialog, which) -> SuperUser.getInstance().runCommand(cmd))
                            .setNegativeButton(R.string.setting_copy_shell, (dialog, which) -> AppUtil.copyToClipboard(requireContext(), cmd))
                            .setNeutralButton(R.string.cancel, null)
                            .show();
                } else {
                    builder.setPositiveButton(R.string.setting_copy_shell, (dialog, which) -> AppUtil.copyToClipboard(requireContext(), cmd))
                            .setNegativeButton(R.string.cancel, null)
                            .show();
                }
                return true;
            } else if (menuItem.getItemId() == R.id.helpDoc) {
                AppUtil.gotoUrl(requireContext(), getString(R.string.setting_help_doc_url));
            } else if (menuItem.getItemId() == R.id.helpVideo) {
                AppUtil.gotoUrl(requireContext(), getString(R.string.setting_help_video_url));
            }
            return false;
        }
    };

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        getParentFragmentManager().beginTransaction().detach(this).commitAllowingStateLoss();
        getParentFragmentManager().beginTransaction().attach(this).commitAllowingStateLoss();
    }

    @Override
    public void onResume() {
        super.onResume();
        // 从系统设置返回后刷新服务状态、角标权限与忽略电量。
        // 状态守卫（setChecked/setCornerIcon 值未变即跳过重绘）保证刷新近零成本，
        // 同步执行让首帧就是最终状态——延迟刷新反而造成页面切入后"二次跳动"
        if (binding == null || !isAdded()) return;
        MainAccessibilityService serv = MainApplication.getInstance().getService();
        binding.enableHero.setChecked(serv != null && serv.isEnabled());
        refreshHeroCorner((MainActivity) requireActivity());
        refreshIgnoreBattery();
    }

    /** Tab 切换视图缓存：设置页布局大，避免每次切换重新 inflate */
    private android.view.View cachedRoot;

    /** 预热绑定：设置页在 Nav 里是栈顶，后退切走即销毁实例，再进就是全量重建——
     * 转场首帧前的 XML 解析+几十个自定义控件创建就是"卡一下才显示"。
     * 主线程空闲时提前把视图树造好存这里，切换时直接取用。 */
    private static ViewSettingBinding prewarmedBinding;

    public static boolean hasPrewarmed() {
        return prewarmedBinding != null;
    }

    public static void prewarm(LayoutInflater inflater) {
        if (prewarmedBinding != null) return;
        try {
            prewarmedBinding = ViewSettingBinding.inflate(inflater, null, false);
        } catch (Throwable ignored) {
            prewarmedBinding = null;
        }
    }

    @Override
    public void onViewCreated(@androidx.annotation.NonNull View view, @androidx.annotation.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // 菜单随 viewLifecycle 注册：视图缓存复用后每次视图重建仍需重新挂（旧 owner 已自动注销）
        if (binding != null) {
            binding.toolBar.addMenuProvider(menuProvider, getViewLifecycleOwner());
            // 复用缓存的设置页视图时，刷新 ESP32 HID 设备的在线状态显示
            refreshHidDevice();
            refreshHidBle();
        }
    }

    @SuppressLint("SetTextI18n")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // 视图缓存：已建过则直接复用
        if (cachedRoot != null) return cachedRoot;
        MainActivity activity = (MainActivity) requireActivity();

        // 优先用预热好的视图树（零解析成本），没有才现场 inflate
        binding = prewarmedBinding;
        prewarmedBinding = null;
        if (binding == null) binding = ViewSettingBinding.inflate(inflater, container, false);


        // 功能启用：点击整块切换服务开关
        binding.enableHero.setOnClickListener(v -> {
            MainAccessibilityService service = MainApplication.getInstance().getService();
            boolean enable = false;
            if (!binding.enableHero.isChecked()) {
                if (AppUtil.isAccessibilityServiceEnabled(activity)) {
                    if (service != null) {
                        enable = true;
                        service.setEnabled(true);
                    }
                } else {
                    // 无障碍未开启时只做引导，不写入总开关
                    if (SettingSaver.SHOW_APP_SERVICE_ENABLE_TIPS.get()) {
                        startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
                    } else {
                        AppUtil.showDialog(activity, getString(R.string.app_setting_enable_tips, getString(R.string.app_name)), result -> {
                            if (result) {
                                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
                            }
                        });
                        SettingSaver.SHOW_APP_SERVICE_ENABLE_TIPS.set(true);
                    }
                }
            } else {
                if (service != null) {
                    service.setEnabled(false);
                }
            }
            binding.enableHero.setChecked(enable);
            SettingSaver.APP_SERVICE.set(enable);
        });

        MainAccessibilityService serv = MainApplication.getInstance().getService();
        binding.enableHero.setChecked(serv != null && serv.isEnabled());
        refreshHeroCorner(activity);

        // 隐藏后台
        binding.hideBackSwitch.setOnSwitchClickListener(v -> SettingSaver.APP_HIDE_ACTIVITY_BACKGROUND.set(activity, binding.hideBackSwitch.isChecked()));
        binding.hideBackSwitch.setChecked(SettingSaver.APP_HIDE_ACTIVITY_BACKGROUND.get());

        // 忽略电量限制：已忽略则去应用详情，否则去授权页
        binding.ignoreBatterySetting.setOnClickListener(v -> {
            if (AppUtil.isIgnoredBattery(activity)) {
                AppUtil.gotoAppDetailView(activity);
            } else {
                AppUtil.gotoIgnoreBattery(activity);
            }
        });
        refreshIgnoreBattery();

        // 前台服务
        binding.forgeServiceSwitch.setOnSwitchClickListener(v -> SettingSaver.APP_KEEP_ALIVE_SERVICE.set(activity, binding.forgeServiceSwitch.isChecked()));
        binding.forgeServiceSwitch.setChecked(SettingSaver.APP_KEEP_ALIVE_SERVICE.get());

        // 自动备份
        binding.autoBackupSelect.setOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                View view = group.findViewById(checkedId);
                int index = group.indexOfChild(view);
                SettingSaver.TASK_AUTO_BACKUP.set(index);
                MainAccessibilityService service = MainApplication.getInstance().getService();
                if (service != null && service.isEnabled()) {
                    service.addAlarm();
                }
            }
        });
        binding.autoBackupSelect.checkIndex(SettingSaver.TASK_AUTO_BACKUP.get());
        binding.autoBackupSelect.setOnCornerClickListener(v -> {
            ExportTaskDialog.autoBackup(activity);
            Toast.makeText(activity, R.string.app_setting_auto_backup_tips, Toast.LENGTH_SHORT).show();
        });

        // 清理缓存
        binding.cleanCacheButton.setOnClickListener(v -> {
            String[] dirs = new String[]{AppUtil.LOG_DIR_NAME, AppUtil.TASK_DIR_NAME, AppUtil.DOCUMENT_DIR_NAME};
            String[] dirNames = getResources().getStringArray(R.array.cache_dir_name);

            File[] files = new File[dirs.length];
            boolean[] isChecked = new boolean[dirs.length];
            for (int i = 0; i < dirs.length; i++) {
                String dir = dirs[i];
                File file = new File(activity.getCacheDir(), dir);
                files[i] = file;
                String sizeString = AppUtil.getFileSizeString(file);
                dirNames[i] += " (" + sizeString + ")";
                isChecked[i] = file.exists();
            }
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle(R.string.app_setting_clean_cache)
                    .setPositiveButton(R.string.enter, (dialog, which) -> {
                        boolean flag = true;
                        for (int i = 0; i < isChecked.length; i++) {
                            boolean checked = isChecked[i];
                            if (checked) {
                                AppUtil.deleteFile(files[i]);
                            } else {
                                flag = false;
                            }
                        }
                        if (flag) AppUtil.deleteFile(activity.getCacheDir());
                        binding.cleanCacheButton.setDescription(getString(R.string.app_setting_clean_cache_desc, AppUtil.getCacheDirsSizeString(activity)));
                    })
                    .setNegativeButton(R.string.cancel, null)
                    .setMultiChoiceItems(dirNames, isChecked, (dialog, which, checked) -> isChecked[which] = checked)
                    .show();
        });
        binding.cleanCacheButton.setDescription(getString(R.string.app_setting_clean_cache_desc, AppUtil.getCacheDirsSizeString(activity)));

        // 超级用户
        binding.superUserSelect.setOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                View view = group.findViewById(checkedId);
                int index = group.indexOfChild(view);
                SettingSaver.PERMISSION_SUPER_USER.set(index);

                // 尝试超级用户
                ISuperUser instance = SuperUser.getInstance();
                if (instance != null) {
                    instance.init(result -> {
                        if (!result) {
                            SettingSaver.PERMISSION_SUPER_USER.set(0);
                            binding.superUserSelect.checkIndex(0);

                            if (instance instanceof ShizukuSuperUser) Toast.makeText(activity, R.string.permission_setting_super_user_no_shizuku, Toast.LENGTH_SHORT).show();
                            else if (instance instanceof RootSuperUser) Toast.makeText(activity, R.string.permission_setting_super_user_no_root, Toast.LENGTH_SHORT).show();
                        }
                    });
                }
                refreshNotificationCmd();
                refreshHeroCorner(activity);
            }
        });
        binding.superUserSelect.checkIndex(SettingSaver.PERMISSION_SUPER_USER.get());

        // 通知来源
        binding.notificationTypeSelect.checkIndex(SettingSaver.PERMISSION_NOTIFICATION.get());
        binding.notificationTypeSelect.setOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                View view = group.findViewById(checkedId);
                int index = group.indexOfChild(view);
                if (index == 0) {
                    SettingSaver.PERMISSION_NOTIFICATION.set(0);
                    activity.stopService(new Intent(activity, NotificationService.class));
                } else {
                    if (NotificationService.isEnabled()) {
                        SettingSaver.PERMISSION_NOTIFICATION.set(1);
                    } else {
                        NotificationService.requestConnect(activity);
                        SettingSaver.PERMISSION_NOTIFICATION.set(0);
                        binding.notificationTypeSelect.checkIndex(0);
                    }
                }
                refreshNotificationCmd();
            }
        });

        binding.notificationTypeCmd.setOnClickListener(v -> {
            MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(requireContext())
                    .setTitle(R.string.permission_setting_notification_type_sensitive_dialog_title)
                    .setMessage(R.string.permission_setting_notification_type_sensitive_dialog_message);
            String cmd = String.format("appops set %s RECEIVE_SENSITIVE_NOTIFICATIONS allow", requireActivity().getPackageName());
            if (SuperUser.getInstance().isValid()) {
                builder.setPositiveButton(R.string.setting_execute_shell, (dialog, which) -> SuperUser.getInstance().runCommand(cmd))
                        .setNegativeButton(R.string.setting_copy_shell, (dialog, which) -> AppUtil.copyToClipboard(requireContext(), cmd))
                        .setNeutralButton(R.string.cancel, null)
                        .show();
            } else {
                builder.setPositiveButton(R.string.setting_copy_shell, (dialog, which) -> AppUtil.copyToClipboard(requireContext(), cmd))
                        .setNegativeButton(R.string.cancel, null)
                        .show();
            }
        });
        refreshNotificationCmd();

        // 精确定时
        AlarmManager alarmManager = (AlarmManager) activity.getSystemService(Context.ALARM_SERVICE);
        binding.alarmSwitch.setOnSwitchClickListener(v -> {
            if (binding.alarmSwitch.isChecked()) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    if (alarmManager.canScheduleExactAlarms()) {
                        SettingSaver.PERMISSION_EXACT_ALARM.set(true);
                    } else {
                        Intent intent = new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
                        startActivity(intent);
                        binding.alarmSwitch.setChecked(false);
                    }
                } else {
                    binding.alarmSwitch.setChecked(true);
                }
            } else {
                SettingSaver.PERMISSION_EXACT_ALARM.set(false);
            }
            if (binding.alarmSwitch.isChecked()) {
                MainAccessibilityService service = MainApplication.getInstance().getService();
                if (service != null && service.isEnabled()) {
                    service.resetAllAlarm();
                }
            }
        });
        binding.alarmSwitch.setChecked(Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && alarmManager.canScheduleExactAlarms() && SettingSaver.PERMISSION_EXACT_ALARM.get());
        binding.alarmSwitch.setVisibility(Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ? View.VISIBLE : View.GONE);

        // 蓝牙监听
        binding.bluetoothSwitch.setOnSwitchClickListener(v -> {
            if (binding.bluetoothSwitch.isChecked()) {
                binding.bluetoothSwitch.setChecked(false);
                activity.launcherBluetooth((code, data) -> {
                    boolean enable = code == Activity.RESULT_OK;
                    SettingSaver.PERMISSION_BLUETOOTH.set(enable);
                    binding.bluetoothSwitch.setChecked(enable);
                });
            } else {
                SettingSaver.PERMISSION_BLUETOOTH.set(false);
            }
        });
        binding.bluetoothSwitch.setChecked(SettingSaver.PERMISSION_BLUETOOTH.get());

        // 定位
        binding.locationSwitch.setOnSwitchClickListener(v -> {
            if (binding.locationSwitch.isChecked()) {
                binding.locationSwitch.setChecked(false);
                activity.launcherFineLocation((code, data) -> {
                    boolean enable = code == Activity.RESULT_OK;
                    enable &= activity.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
                    SettingSaver.PERMISSION_LOCATION.set(enable);
                    binding.locationSwitch.setChecked(enable);
                    if (enable) {
                        TaskInfoSummary.getInstance().setWifiInfo(AppUtil.getWifiInfo(activity));
                    }
                });
            } else {
                SettingSaver.PERMISSION_LOCATION.set(false);
            }
        });
        binding.locationSwitch.setChecked(SettingSaver.PERMISSION_LOCATION.get());

        // 短信监听
        binding.smsSwitch.setOnSwitchClickListener(v -> {
            if (binding.smsSwitch.isChecked()) {
                binding.smsSwitch.setChecked(false);
                activity.launcherReceiveSms((code, data) -> {
                    boolean enable = code == Activity.RESULT_OK && activity.checkSelfPermission(Manifest.permission.RECEIVE_SMS) == PackageManager.PERMISSION_GRANTED;
                    SettingSaver.PERMISSION_SMS.set(enable);
                    binding.smsSwitch.setChecked(enable);
                    MainAccessibilityService service = MainApplication.getInstance().getService();
                    if (service != null && service.isEnabled()) service.resetSmsReceiver();
                });
            } else {
                SettingSaver.PERMISSION_SMS.set(false);
                MainAccessibilityService service = MainApplication.getInstance().getService();
                if (service != null) service.cancelSmsReceiver();
            }
        });
        binding.smsSwitch.setChecked(SettingSaver.PERMISSION_SMS.get());


        // 手势轨迹
        binding.showTouchSwitch.setOnSwitchClickListener(v -> SettingSaver.TASK_GESTURE_TRACE.set(binding.showTouchSwitch.isChecked()));
        binding.showTouchSwitch.setChecked(SettingSaver.TASK_GESTURE_TRACE.get());

        // 标记目标区域
        binding.showTargetAreaSwitch.setOnSwitchClickListener(v -> SettingSaver.TASK_TARGET_MARK.set(binding.showTargetAreaSwitch.isChecked()));
        binding.showTargetAreaSwitch.setChecked(SettingSaver.TASK_TARGET_MARK.get());

        // 任务提示
        binding.taskTipsSwitch.setOnSwitchClickListener(v -> SettingSaver.TASK_RUNNING_TIPS.set(binding.taskTipsSwitch.isChecked()));
        binding.taskTipsSwitch.setChecked(SettingSaver.TASK_RUNNING_TIPS.get());

        // 详细日志
        binding.detailLogSwitch.setOnSwitchClickListener(v -> SettingSaver.TASK_DETAIL_LOG.set(binding.detailLogSwitch.isChecked()));
        binding.detailLogSwitch.setChecked(SettingSaver.TASK_DETAIL_LOG.get());

        // 日志重置
        binding.resetLogSwitch.setOnSwitchClickListener(v -> SettingSaver.TASK_RESET_DETAIL_LOG.set(binding.resetLogSwitch.isChecked()));
        binding.resetLogSwitch.setChecked(SettingSaver.TASK_RESET_DETAIL_LOG.get());

        // 音量键退出
        binding.volumeButtonExitSwitch.setOnSwitchClickListener(v -> SettingSaver.TASK_VOLUME_KEY_STOP.set(binding.volumeButtonExitSwitch.isChecked()));
        binding.volumeButtonExitSwitch.setChecked(SettingSaver.TASK_VOLUME_KEY_STOP.get());


        // 卡片默认展开状态
        binding.cardTypeSelect.setOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                View view = group.findViewById(checkedId);
                int index = group.indexOfChild(view);
                SettingSaver.BLUEPRINT_CARD_EXPAND_STATE.set(index);
            }
        });
        binding.cardTypeSelect.checkIndex(SettingSaver.BLUEPRINT_CARD_EXPAND_STATE.get());

        // 卡片整理时的间隔
        binding.arrangeCardOffset.setSliderOnChangeListener((slider, value, fromUser) -> SettingSaver.BLUEPRINT_CARD_ARRANGE_PADDING.set((int) value));
        binding.arrangeCardOffset.setValue(SettingSaver.BLUEPRINT_CARD_ARRANGE_PADDING.get());


        // 手动执行悬浮窗
        binding.manualPlaySetting.setOnClickListener(v -> {
            NavController controller = Navigation.findNavController(MainApplication.getInstance().getActivity(), R.id.conView);
            controller.navigate(SettingViewDirections.actionSettingToSettingPlayView());
        });

        // 小窗优化
        binding.supportFreeFormSwitch.setOnSwitchClickListener(v -> SettingSaver.FREE_FORM_OPTIMIZE.set(binding.supportFreeFormSwitch.isChecked()));
        binding.supportFreeFormSwitch.setChecked(SettingSaver.FREE_FORM_OPTIMIZE.get());

        // 暗色模式
        binding.themeSelect.setOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                View view = group.findViewById(checkedId);
                int index = group.indexOfChild(view);
                SettingSaver.NIGHT_MODE.set(index);
            }
        });
        binding.themeSelect.checkIndex(SettingSaver.NIGHT_MODE.get());

        // 动态颜色
        binding.dynamicColorSwitch.setOnSwitchClickListener(v -> SettingSaver.DYNAMIC_COLOR.set(activity, binding.dynamicColorSwitch.isChecked()));
        binding.dynamicColorSwitch.setOnClickListener(v -> ColorPickerPreview.showPicker(result -> SettingSaver.DYNAMIC_COLOR_OPTIONS.set(activity, result.getColor()), SettingSaver.DYNAMIC_COLOR_OPTIONS.get()));
        binding.dynamicColorSwitch.setChecked(SettingSaver.DYNAMIC_COLOR.get());

        PackageManager packageManager = activity.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(activity.getPackageName(), 0);
            binding.versionText.setText(packageInfo.versionName + "(" + packageInfo.versionCode + ")");
        } catch (Exception e) {
            AppLog.e(e);
        }
        // 点击版本号查看应用内日志
        binding.versionText.setOnClickListener(v -> showLogDialog());

        // ---------------- ESP32 HID 设备（硬件注入通道） ----------------
        binding.hidDevice.setOnClickListener(v -> new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.setting_hid_device)
                .setItems(new CharSequence[]{
                        getString(R.string.setting_hid_manual),
                        getString(R.string.setting_hid_discover),
                        getString(R.string.setting_hid_test),
                        getString(R.string.setting_hid_check),
                        getString(R.string.setting_hid_ota)}, (dialog, which) -> {
                    if (which == 0) {
                        editHidDevice();
                    } else if (which == 1) {
                        discoverHidDevice();
                    } else if (which == 2) {
                        testHidDevice();
                    } else if (which == 3) {
                        refreshHidDevice();
                    } else {
                        startHidOta();
                    }
                })
                .setNegativeButton(R.string.cancel, null)
                .show());
        refreshHidDevice();

        // UDP 口令（固件 v1.5.17+ 校验，防同 WiFi 下他人伪造点击）
        binding.hidUdpToken.setOnClickListener(v -> AppUtil.showEditDialog(requireContext(),
                R.string.setting_hid_udp_token, SettingSaver.HID_UDP_TOKEN.get(), result ->
                SettingSaver.HID_UDP_TOKEN.set(result == null ? "" : result.trim())));

        // 蓝牙直连开关：打开时请求 BLUETOOTH_CONNECT 权限（Android 12+）
        binding.hidBleMode.setOnSwitchClickListener(v -> {
            if (binding.hidBleMode.isChecked()) {
                binding.hidBleMode.setChecked(false);
                ensureBlePermission(granted -> {
                    if (granted) {
                        SettingSaver.HID_USE_BLE.set(true);
                        binding.hidBleMode.setChecked(true);
                        Toast.makeText(requireContext(), "蓝牙直连已开启，HID 指令将优先走蓝牙发送", Toast.LENGTH_SHORT).show();
                    }
                    refreshHidBle();
                });
            } else {
                SettingSaver.HID_USE_BLE.set(false);
                top.bogey.touch_tool.utils.BleHidClient.disconnect();
                refreshHidBle();
            }
        });
        binding.hidBleMode.setChecked(SettingSaver.HID_USE_BLE.get());

        binding.hidBleDevice.setOnClickListener(v -> pickBleDevice());
        refreshHidBle();

        cachedRoot = binding.getRoot();
        return cachedRoot;
    }

    // 版本号弹窗：查看应用内日志，纯文本展示时间、分类、标签与内容，可按分类筛选
    private void showLogDialog() {
        List<AppLog.Entry> logs = AppLog.getLogs();

        DialogLogBinding dialogBinding = DialogLogBinding.inflate(getLayoutInflater());
        LogAdapter adapter = new LogAdapter();
        adapter.setLogs(logs);
        dialogBinding.recyclerView.setAdapter(adapter);
        refreshLogEmpty(dialogBinding, adapter);

        // 分类筛选：全部加日志里出现过的分类，单选
        List<String> categories = new ArrayList<>();
        categories.add(null);
        for (AppLog.Entry log : logs) {
            if (!categories.contains(log.category())) categories.add(log.category());
        }
        for (String category : categories) {
            Chip chip = new Chip(requireContext());
            chip.setText(category == null ? getString(R.string.app_setting_log_filter_all) : category);
            chip.setCheckable(true);
            chip.setCheckedIconVisible(true);
            chip.setChecked(category == null);
            chip.setOnClickListener(v -> {
                adapter.setCategoryFilter(category);
                refreshLogEmpty(dialogBinding, adapter);
            });
            dialogBinding.categoryGroup.addView(chip);
        }

        AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.app_setting_log_title)
                .setView(dialogBinding.getRoot())
                .setNeutralButton(R.string.clear, (dialog1, which) -> AppLog.clear())
                .setPositiveButton(R.string.close, null)
                .create();
        // 宽高按屏幕比例定尺：宽度定死内容才会按固定宽度测量，否则卡片按文字宽度收缩、撑不满整宽；
        // 高度取屏幕可用高度的七成，列表撑满剩余部分，只有数条时不至于把窗口撑到全屏。
        // 要在 show 之前设好，窗口首次布局就是目标尺寸；放到 show 之后再改会先按内容排一次、再跳到目标尺寸
        Window window = dialog.getWindow();
        if (window != null) {
            Rect area = DisplayUtil.getScreenArea(requireContext());
            WindowManager.LayoutParams params = window.getAttributes();
            params.width = Math.round(area.width() * 0.9f);
            params.height = Math.round(area.height() * 0.7f);
            window.setAttributes(params);
        }
        dialog.setOnShowListener(d -> fillLogDialogHeight(dialog));
        dialog.show();
    }

    // 日志只有几条时按钮会跟着内容上移，把自定义视图补到标题与按钮之外的剩余高度，按钮始终贴底
    private void fillLogDialogHeight(AlertDialog dialog) {
        View panel = dialog.findViewById(androidx.appcompat.R.id.parentPanel);
        View custom = dialog.findViewById(androidx.appcompat.R.id.custom);
        if (!(panel instanceof ViewGroup) || custom == null) return;
        ViewGroup group = (ViewGroup) panel;
        ViewGroup.LayoutParams panelParams = group.getLayoutParams();
        panelParams.height = ViewGroup.LayoutParams.MATCH_PARENT;
        group.setLayoutParams(panelParams);
        // 先让标题与按钮按新高度排一遍，再量它们占掉的高度；窗口还没按目标高度排好时留着监听等下一次布局
        int[] attempts = {0};
        group.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                int used = 0;
                for (int i = 0; i < group.getChildCount(); i++) {
                    View child = group.getChildAt(i);
                    if (child == custom.getParent() || child.getVisibility() == View.GONE) continue;
                    used += child.getHeight();
                    ViewGroup.LayoutParams childParams = child.getLayoutParams();
                    if (childParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginParams = (ViewGroup.MarginLayoutParams) childParams;
                        used += marginParams.topMargin + marginParams.bottomMargin;
                    }
                }
                int height = group.getHeight() - used;
                if (height <= 0 && attempts[0]++ < 3) return;
                group.removeOnLayoutChangeListener(this);
                if (height <= 0) return;
                ViewGroup.LayoutParams customParams = custom.getLayoutParams();
                customParams.height = height;
                custom.setLayoutParams(customParams);
            }
        });
    }

    // 筛选后没有条目时显示空态
    private void refreshLogEmpty(DialogLogBinding binding, LogAdapter adapter) {
        binding.emptyText.setVisibility(adapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);
    }

    private void refreshNotificationCmd() {
        int notificationType = SettingSaver.PERMISSION_NOTIFICATION.get();
        boolean version = Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM;
        binding.notificationTypeCmd.setVisibility(notificationType == 1 && version ? View.VISIBLE : View.GONE);
    }

    // 有写安全设置权限时角标是重启图标，没有时是写入权限的图标，两者同一套淡底配色
    private void refreshHeroCorner(MainActivity activity) {
        boolean granted = activity.checkSelfPermission(Manifest.permission.WRITE_SECURE_SETTINGS) == PackageManager.PERMISSION_GRANTED;
        if (granted) {
            binding.enableHero.setCornerIcon(R.drawable.icon_refresh, getString(R.string.app_setting_reload_button_text));
            binding.enableHero.setOnCornerClickListener(v -> {
                v.setEnabled(false);
                if (activity.stopAccessibilityServiceBySecurePermission()) {
                    binding.getRoot().postDelayed(() -> {
                        SettingSaver.APP_SERVICE.set(true);
                        activity.restartAccessibilityServiceBySecurePermission();
                        Toast.makeText(activity, R.string.app_setting_reload_success, Toast.LENGTH_SHORT).show();
                        try {
                            binding.enableHero.setChecked(true);
                            v.setEnabled(true);
                        } catch (Exception ignored) {
                        }
                    }, 1000);
                } else {
                    Toast.makeText(activity, R.string.app_setting_reload_error, Toast.LENGTH_SHORT).show();
                    v.setEnabled(true);
                }
            });
        } else {
            binding.enableHero.setCornerIcon(R.drawable.icon_adb, getString(R.string.app_setting_write_secure_settings));
            binding.enableHero.setOnCornerClickListener(v -> {
                MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(requireContext())
                        .setTitle(R.string.app_setting_auto_reload_title)
                        .setMessage(R.string.app_setting_auto_reload_message);
                String cmd = String.format("pm grant %s %s", activity.getPackageName(), Manifest.permission.WRITE_SECURE_SETTINGS);
                if (SuperUser.getInstance().isValid()) {
                    builder.setPositiveButton(R.string.setting_execute_shell, (dialog, which) -> {
                                SuperUser.getInstance().runCommand(cmd);
                                binding.getRoot().postDelayed(() -> refreshHeroCorner(activity), 500);
                            })
                            .setNegativeButton(R.string.setting_copy_shell, (dialog, which) -> AppUtil.copyToClipboard(requireContext(), cmd))
                            .setNeutralButton(R.string.cancel, null)
                            .show();
                } else {
                    builder.setPositiveButton(R.string.setting_copy_shell, (dialog, which) -> AppUtil.copyToClipboard(requireContext(), cmd))
                            .setNegativeButton(R.string.cancel, null)
                            .show();
                }
            });
        }
    }

    // 忽略电量行的说明随当前状态变化
    private void refreshIgnoreBattery() {
        boolean ignored = AppUtil.isIgnoredBattery(requireContext());
        binding.ignoreBatterySetting.setDescription(getString(ignored ? R.string.app_setting_ignore_battery_on : R.string.app_setting_ignore_battery_off));
    }

    // ---------------- ESP32 HID 设备（硬件注入通道） ----------------

    private java.util.function.Consumer<Boolean> blePermCallback;
    // 固件升级 .bin 文件选择器：字段初始化时注册（Fragment 支持构造期注册）
    private String otaPendingIp;
    private final androidx.activity.result.ActivityResultLauncher<String[]> otaFileLauncher =
            registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts.OpenDocument(), uri -> {
                if (uri == null || !isAdded()) return;
                confirmOta(otaPendingIp, uri, queryDisplayName(uri));
            });
    // 蓝牙权限请求器：字段初始化时注册（Fragment 支持构造期注册）
    private final androidx.activity.result.ActivityResultLauncher<String> blePermissionLauncher =
            registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts.RequestPermission(), granted -> {
                java.util.function.Consumer<Boolean> cb = blePermCallback;
                blePermCallback = null;
                if (cb != null) cb.accept(granted);
            });

    private void runOnUi(Runnable r) {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(() -> {
            if (isAdded()) r.run();
        });
    }

    /** 确保 BLUETOOTH_CONNECT 权限（Android 12+），低版本直接回调 true */
    private void ensureBlePermission(java.util.function.Consumer<Boolean> callback) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
            callback.accept(true);
            return;
        }
        if (requireContext().checkSelfPermission(android.Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED) {
            callback.accept(true);
            return;
        }
        blePermCallback = callback;
        blePermissionLauncher.launch(android.Manifest.permission.BLUETOOTH_CONNECT);
    }

    @SuppressLint("SetTextI18n")
    private void refreshHidDevice() {
        String ip = SettingSaver.HID_DEVICE_IP.get();
        int port = SettingSaver.HID_DEVICE_PORT.get();
        if (ip == null || ip.isEmpty()) {
            binding.hidDevice.setDescription(getString(R.string.setting_hid_device_desc));
            return;
        }
        binding.hidDevice.setDescription(ip + ":" + port + "  ● 检测中…");
        // 异步探活（走 TCP，UDP 探活不可靠），结果回填状态点、延迟与固件版本
        new Thread(() -> {
            long start = System.currentTimeMillis();
            String ping = top.bogey.touch_tool.utils.HidClient.httpPing(ip, 80, 1500);
            if (ping == null) top.bogey.touch_tool.utils.HidClient.markOffline();
            else top.bogey.touch_tool.utils.HidClient.markOnline();
            long cost = System.currentTimeMillis() - start;
            String desc;
            if (ping == null) {
                desc = ip + ":" + port + "  ● 不可达";
            } else {
                // 新固件返回 "pong 1.1.0"，老固件只能退回根页面判断
                String version = ping.startsWith("pong") ? ping.substring(Math.min(4, ping.length())).trim() : "";
                desc = ip + ":" + port + "  ● 在线 " + cost + "ms" + (version.isEmpty() ? "" : "  v" + version);
            }
            String finalDesc = desc;
            runOnUi(() -> {
                if (isAdded() && binding != null) binding.hidDevice.setDescription(finalDesc);
            });
        }, "hid-status").start();
    }

    // 手动输入 IP 与端口
    private void editHidDevice() {
        String currentIp = SettingSaver.HID_DEVICE_IP.get();
        AppUtil.showEditDialog(requireContext(), R.string.setting_hid_manual, currentIp, result -> {
            String ip = result == null ? "" : result.trim();
            SettingSaver.HID_DEVICE_IP.set(ip);
            int currentPort = SettingSaver.HID_DEVICE_PORT.get();
            AppUtil.showEditDialog(requireContext(), R.string.hid_relay_port, String.valueOf(currentPort), portResult -> {
                try {
                    int port = Integer.parseInt(portResult == null ? "" : portResult.trim());
                    SettingSaver.HID_DEVICE_PORT.set(Math.max(1, Math.min(65535, port)));
                } catch (NumberFormatException ignored) {
                }
                refreshHidDevice();
            });
            refreshHidDevice();
        });
    }

    // 自动发现：扫描局域网找 ESP32 配置页
    private void discoverHidDevice() {
        android.app.ProgressDialog progress = new android.app.ProgressDialog(requireContext());
        progress.setMessage(getString(R.string.setting_hid_discover) + "（约3秒）…");
        progress.setCancelable(false);
        progress.show();
        new Thread(() -> {
            List<String> found = top.bogey.touch_tool.utils.HidClient.discoverDevices();
            runOnUi(() -> {
                progress.dismiss();
                if (found.isEmpty()) {
                    Toast.makeText(requireContext(), "未发现 ESP32 设备，请确认手机与设备连同一个WiFi", Toast.LENGTH_LONG).show();
                    return;
                }
                new MaterialAlertDialogBuilder(requireContext())
                        .setTitle(R.string.setting_hid_discover)
                        .setItems(found.toArray(new CharSequence[0]), (dialog, which) -> {
                            SettingSaver.HID_DEVICE_IP.set(found.get(which));
                            refreshHidDevice();
                            Toast.makeText(requireContext(), "已选择 " + found.get(which), Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton(R.string.cancel, null)
                        .show();
            });
        }, "hid-discover").start();
    }

    // 测试连接：访问设备配置页，顺带取固件信息
    private void testHidDevice() {
        String ip = SettingSaver.HID_DEVICE_IP.get();
        if (ip == null || ip.isEmpty()) {
            Toast.makeText(requireContext(), "请先配置设备IP", Toast.LENGTH_SHORT).show();
            return;
        }
        Toast.makeText(requireContext(), "正在测试 " + ip + " …", Toast.LENGTH_SHORT).show();
        new Thread(() -> {
            String body = top.bogey.touch_tool.utils.HidClient.httpGet(ip, 80, 3000);
            runOnUi(() -> {
                if (!isAdded()) return;
                if (body == null) {
                    Toast.makeText(requireContext(), "连接失败：设备不可达（检查IP与WiFi）", Toast.LENGTH_LONG).show();
                } else {
                    new MaterialAlertDialogBuilder(requireContext())
                            .setTitle("连接成功 " + ip + ":" + SettingSaver.HID_DEVICE_PORT.get())
                            .setMessage(body)
                            .setPositiveButton(R.string.enter, null)
                            .show();
                }
            });
        }, "hid-test").start();
    }

    private void refreshHidBle() {
        String mac = SettingSaver.HID_BLE_MAC.get();
        if (mac == null || mac.trim().isEmpty()) {
            binding.hidBleDevice.setDescription(getString(R.string.setting_hid_ble_device_desc));
        } else {
            binding.hidBleDevice.setDescription(mac + (SettingSaver.HID_USE_BLE.get() ? "  ● 蓝牙直连中" : "  ○ 已选择"));
        }
    }

    // 从已配对蓝牙设备中选择 ESP32 HID 设备（需先在系统蓝牙里完成配对）
    private void pickBleDevice() {
        ensureBlePermission(granted -> {
            if (!granted || !isAdded()) return;
            android.bluetooth.BluetoothManager bm = (android.bluetooth.BluetoothManager)
                    requireContext().getSystemService(Context.BLUETOOTH_SERVICE);
            if (bm == null || bm.getAdapter() == null) {
                Toast.makeText(requireContext(), "蓝牙不可用", Toast.LENGTH_SHORT).show();
                return;
            }
            java.util.Set<android.bluetooth.BluetoothDevice> bonded;
            try {
                bonded = bm.getAdapter().getBondedDevices();
            } catch (SecurityException e) {
                return;
            }
            if (bonded == null || bonded.isEmpty()) {
                Toast.makeText(requireContext(), "没有已配对设备，请先在系统蓝牙里配对", Toast.LENGTH_LONG).show();
                return;
            }
            List<android.bluetooth.BluetoothDevice> list = new ArrayList<>(bonded);
            CharSequence[] names = new CharSequence[list.size()];
            for (int i = 0; i < list.size(); i++) {
                android.bluetooth.BluetoothDevice d = list.get(i);
                String name;
                try {
                    name = d.getName();
                } catch (SecurityException e) {
                    name = null;
                }
                names[i] = (name == null || name.isEmpty() ? "未命名设备" : name) + "  (" + d.getAddress() + ")";
            }
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle(R.string.setting_hid_ble_device)
                    .setItems(names, (dialog, which) -> {
                        SettingSaver.HID_BLE_MAC.set(list.get(which).getAddress());
                        refreshHidBle();
                    })
                    .setNeutralButton(getString(R.string.setting_hid_ble_device) + " - 清除", (dialog, which) -> {
                        SettingSaver.HID_BLE_MAC.set("");
                        refreshHidBle();
                    })
                    .setNegativeButton(R.string.cancel, null)
                    .show();
        });
    }

    // ---------------- HID 固件 OTA 升级 ----------------
    // 流程：读 /info 确认设备可升级 → 选本地 .bin → 分块上传到 /update → 设备写另一分区并重启

    private void startHidOta() {
        String ip = SettingSaver.HID_DEVICE_IP.get();
        if (ip == null || ip.isEmpty()) {
            Toast.makeText(requireContext(), "请先配置设备IP", Toast.LENGTH_SHORT).show();
            return;
        }
        Toast.makeText(requireContext(), "正在读取设备信息…", Toast.LENGTH_SHORT).show();
        new Thread(() -> {
            String info = top.bogey.touch_tool.utils.HidOtaClient.fetchInfo(ip, 80, 3000);
            runOnUi(() -> {
                if (!isAdded()) return;
                if (info == null) {
                    new MaterialAlertDialogBuilder(requireContext())
                            .setTitle("无法连接设备")
                            .setMessage("读取 http://" + ip + ":80/info 失败。\n\n"
                                    + "请确认：\n1. 手机与设备在同一 WiFi\n2. 设备已刷入支持 OTA 的固件（v1.1.0+）\n3. IP 地址正确")
                            .setPositiveButton(R.string.enter, null)
                            .show();
                    return;
                }
                showOtaDialog(ip, info);
            });
        }, "hid-ota-info").start();
    }

    private void showOtaDialog(String ip, String info) {
        // 从 /info 的 JSON 里粗略取版本与芯片，取不到就原样展示
        String version = "-";
        String chip = "-";
        try {
            org.json.JSONObject json = new org.json.JSONObject(info);
            version = json.optString("fw", "-");
            chip = json.optString("chip", "-");
        } catch (Exception ignored) {
        }

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("固件升级 " + ip)
                .setMessage("当前固件：" + version + "\n芯片：" + chip + "\n\n"
                        + "选择编译好的 firmware.bin 上传。上传期间不要断电，"
                        + "完成后设备会自动重启，原有 WiFi 配置和蓝牙配对保留。")
                .setPositiveButton("选择 .bin 文件", (d, w) -> {
                    otaPendingIp = ip;
                    otaFileLauncher.launch(new String[]{"application/octet-stream"});
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private String queryDisplayName(android.net.Uri uri) {
        android.database.Cursor cursor = null;
        try {
            cursor = requireContext().getContentResolver().query(uri,
                    new String[]{android.provider.OpenableColumns.DISPLAY_NAME}, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                int index = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME);
                if (index >= 0) return cursor.getString(index);
            }
        } catch (Exception ignored) {
        } finally {
            if (cursor != null) cursor.close();
        }
        return "firmware.bin";
    }

    private void confirmOta(String ip, android.net.Uri uri, String fileName) {
        if (fileName == null || !fileName.toLowerCase().endsWith(".bin")) {
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle("文件类型不对")
                    .setMessage("请选择 PlatformIO 编译产出的 firmware.bin。\n\n"
                            + "注意：不要选 firmware-merged.bin 这种整片镜像，"
                            + "OTA 只能刷应用分区，整片镜像会导致升级后无法启动。")
                    .setPositiveButton(R.string.enter, null)
                    .show();
            return;
        }
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("确认升级")
                .setMessage("即将把 " + fileName + " 写入设备 " + ip + "\n\n"
                        + "⚠️ 升级过程中不要断电或断网。若固件与芯片型号不匹配，设备会启动失败，需要用数据线重刷。")
                .setPositiveButton("开始升级", (d, w) -> doOtaUpload(ip, uri, fileName))
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void doOtaUpload(String ip, android.net.Uri uri, String fileName) {
        android.app.ProgressDialog progress = new android.app.ProgressDialog(requireContext());
        progress.setTitle("正在升级固件");
        progress.setMessage("准备中…");
        progress.setProgressStyle(android.app.ProgressDialog.STYLE_HORIZONTAL);
        progress.setMax(100);
        progress.setCancelable(false);
        progress.show();

        top.bogey.touch_tool.utils.HidOtaClient.uploadFirmware(ip, 80, uri, fileName, new top.bogey.touch_tool.utils.HidOtaClient.Progress() {
            @Override
            public void onProgress(int percent, long sent, long total) {
                runOnUi(() -> {
                    if (!isAdded()) return;
                    progress.setProgress(Math.max(0, percent));
                    progress.setMessage("已上传 " + (sent / 1024) + " KB / " + (total / 1024) + " KB");
                });
            }

            @Override
            public void onResult(boolean ok, String message) {
                runOnUi(() -> {
                    if (!isAdded()) return;
                    progress.dismiss();
                    if (!ok) {
                        new MaterialAlertDialogBuilder(requireContext())
                                .setTitle("升级失败")
                                .setMessage(message + "\n\n"
                                        + "设备原固件未被破坏，可直接重试。\n"
                                        + "常见原因：\n"
                                        + "· 选的不是 firmware.bin（整片镜像 / 老版本固件）\n"
                                        + "· 上传中途断网或锁屏导致进程被挂起\n"
                                        + "· 固件不是本工程编译的，缺少 /update 接口")
                                .setPositiveButton(R.string.enter, null)
                                .show();
                        return;
                    }
                    // 成功也再确认一次：等设备重启完成后读 /ping 看版本号是否真的变了
                    verifyOta(ip, message);
                });
            }
        });
    }

    private void verifyOta(String ip, String successMessage) {
        android.app.ProgressDialog wait = new android.app.ProgressDialog(requireContext());
        wait.setMessage("设备重启中，正在确认版本…");
        wait.setCancelable(false);
        wait.show();
        new Thread(() -> {
            String version = null;
            long deadline = System.currentTimeMillis() + 30000L;
            while (System.currentTimeMillis() < deadline) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException ignored) {
                }
                String ping = top.bogey.touch_tool.utils.HidClient.httpPing(ip, 80, 1500);
                if (ping != null && ping.startsWith("pong")) {
                    version = ping.substring(4).trim();
                    break;
                }
            }
            String finalVersion = version;
            runOnUi(() -> {
                if (!isAdded()) return;
                wait.dismiss();
                top.bogey.touch_tool.utils.HidClient.markOffline();  // 清缓存，强制下次重新探活
                refreshHidDevice();
                new MaterialAlertDialogBuilder(requireContext())
                        .setTitle(finalVersion != null ? "升级成功" : "已上传，待确认")
                        .setMessage(finalVersion != null
                                ? successMessage + "\n\n设备当前固件：v" + finalVersion + "\n"
                                  + "现在可以使用 HID 按键、键盘输入、拖拽/长按/连点了。"
                                : "固件已写入，但 30 秒内没读到设备新版本号。\n\n"
                                  + "可能还在重启，稍后点「检测连接状态」看版本号即可。\n"
                                  + "若版本号长期不变，说明上传的文件不是本工程编译的 firmware.bin。")
                        .setPositiveButton(R.string.enter, null)
                        .show();
            });
        }, "hid-ota-verify").start();
    }
}
