package top.bogey.touch_tool.ui.display;

import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textview.MaterialTextView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/**
 * 副屏管理页，界面沿用 App 现有的 Material3 风格：
 * 工具栏 + 引擎状态卡 + 每块副屏一张卡片。
 */
public class VirtualDisplayActivity extends AppCompatActivity {
    private LinearLayout sessionBox;
    private MaterialTextView txtQuota;
    private MaterialTextView txtChannelBadge;
    private MaterialTextView txtCapabilityDetail;
    private MaterialTextView txtEmpty;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_virtual_display);

        com.google.android.material.appbar.MaterialToolbar toolBar = findViewById(R.id.toolBar);
        toolBar.setNavigationOnClickListener(v -> finish());

        sessionBox = findViewById(R.id.sessionBox);
        txtQuota = findViewById(R.id.txtQuota);
        txtChannelBadge = findViewById(R.id.txtChannelBadge);
        txtCapabilityDetail = findViewById(R.id.txtCapabilityDetail);
        txtEmpty = findViewById(R.id.txtEmpty);

        // 创建副屏：下拉菜单选择分辨率预设（含横屏/多开）
        findViewById(R.id.btnCreate).setOnClickListener(v -> {
            androidx.appcompat.widget.PopupMenu menu = new androidx.appcompat.widget.PopupMenu(this, v);
            menu.getMenu().add("1080P 竖屏（1080×1920）").setOnMenuItemClickListener(item -> {
                create(ShizukuVirtualDisplayManager.PRESET_PORTRAIT_1080);
                return true;
            });
            menu.getMenu().add("720P 竖屏（720×1280）").setOnMenuItemClickListener(item -> {
                create(ShizukuVirtualDisplayManager.PRESET_PORTRAIT_720);
                return true;
            });
            menu.getMenu().add("900P 横屏（1600×900）").setOnMenuItemClickListener(item -> {
                create(ShizukuVirtualDisplayManager.PRESET_LANDSCAPE_900);
                return true;
            });
            menu.getMenu().add("本机尺寸").setOnMenuItemClickListener(item -> {
                String preset;
                try {
                    preset = ShizukuVirtualDisplayManager.nativePreset(this);
                } catch (Throwable throwable) {
                    toast("获取本机尺寸失败：" + throwable.getMessage());
                    return true;
                }
                toast("本机尺寸：" + preset.replace("/", " / "));
                create(preset);
                return true;
            });
            menu.getMenu().add("自定义分辨率…").setOnMenuItemClickListener(item -> {
                showCustomPresetDialog();
                return true;
            });
            // 已存档的自定义分辨率：点击直接创建
            for (String spec : ShizukuVirtualDisplayManager.customSpecs()) {
                menu.getMenu().add("已存： " + spec.replace("/", " / ")).setOnMenuItemClickListener(it -> {
                    create(spec);
                    return true;
                });
            }
            menu.getMenu().add("多开（选应用批量建屏）").setOnMenuItemClickListener(item -> {
                pickAppForAll();
                return true;
            });
            menu.show();
        });
        findViewById(R.id.btnRefresh).setOnClickListener(v -> refresh());
        findViewById(R.id.btnMirror).setOnClickListener(v ->
                startActivity(new android.content.Intent(this, VirtualMirrorActivity.class)));
        findViewById(R.id.btnProbeWindows).setOnClickListener(v -> {
            String result = top.bogey.touch_tool.service.display.NodeVisibilityProbe.run();
            toast(result);
        });
        findViewById(R.id.btnInjectDiag).setOnClickListener(v ->
                ShizukuVirtualDisplayManager.async(this, (text, error) -> {
                    if (error != null) {
                        toast("诊断失败：" + error);
                        return;
                    }
                    new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                            .setTitle("注入链路诊断")
                            .setMessage(text)
                            .setPositiveButton("好", null)
                            .show();
                }, ShizukuVirtualDisplayManager::diagnoseInjection));
        com.google.android.material.materialswitch.MaterialSwitch publicSwitch = findViewById(R.id.switchPublic);
        publicSwitch.setChecked(top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_PUBLIC.get());
        publicSwitch.setOnCheckedChangeListener((buttonView, isChecked) ->
                top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_PUBLIC.set(isChecked));

        // 副屏启动器：建屏后自动打开指定应用（默认关，开关联动选择应用）
        com.google.android.material.materialswitch.MaterialSwitch autoSwitch = findViewById(R.id.switchAutoLaunch);
        autoSwitch.setChecked(top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_AUTO_LAUNCH.get());
        autoSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_AUTO_LAUNCH.set(isChecked);
            if (isChecked && top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_AUTO_LAUNCH_PKG.get().isEmpty()) {
                pickAutoLaunchApp();
            } else if (isChecked) {
                toast("建屏后将自动打开 " + top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_AUTO_LAUNCH_PKG.get());
            }
        });
        findViewById(R.id.btnAutoLaunchApp).setOnClickListener(v -> pickAutoLaunchApp());
        updateAutoLaunchLabel();

        // 息屏挂机开关：熄屏时前台服务持有唤醒锁，保副屏合成与任务执行
        com.google.android.material.materialswitch.MaterialSwitch awakeSwitch = findViewById(R.id.switchKeepAwake);
        awakeSwitch.setChecked(top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_KEEP_AWAKE.get());
        awakeSwitch.setOnCheckedChangeListener((buttonView, isChecked) ->
                top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_KEEP_AWAKE.set(isChecked));

        findViewById(R.id.btnSavePreset).setOnClickListener(v -> savePreset());
        findViewById(R.id.btnApplyPreset).setOnClickListener(v -> applyPreset());
        findViewById(R.id.btnCloseAll).setOnClickListener(v -> closeAll());

        refresh();
    }

    private void refresh() {
        txtChannelBadge.setText("Shizuku 检测中");
        ShizukuVirtualDisplayManager.async(this, (sessions, error) -> {
            if (error != null) {
                txtChannelBadge.setText("不可用");
                txtCapabilityDetail.setText("Shizuku 未授权或未连接：" + error);
                render(new ArrayList<>());
                return;
            }
            txtChannelBadge.setText("Shizuku 就绪");
            txtCapabilityDetail.setText("在 shell 权限下建独立虚拟屏，带实时画面，可直接在预览里点按。");
            List<ShizukuVirtualDisplayManager.Session> list = sessions == null ? new ArrayList<>() : sessions;
            render(list);
            checkTargetAlive(list);
            VirtualDisplayNotifier.update(this, list);
            if (!list.isEmpty()) {
                top.bogey.touch_tool.service.display.VirtualScreenService.ensureRunning(getApplicationContext());
            }
        }, ShizukuVirtualDisplayManager::listSessions);
    }

    private void render(List<ShizukuVirtualDisplayManager.Session> sessions) {
        for (int i = 0; i < sessionBox.getChildCount(); i++) {
            View old = sessionBox.getChildAt(i);
            Object tag = old.getTag();
            if (tag instanceof ShizukuVirtualDisplayManager.Session s) {
                if (s.mirror != null) s.mirror.removeAuxListener(s.displayId);
            }
        }
        sessionBox.removeAllViews();
        txtQuota.setText(sessions.size() + " 块");
        txtEmpty.setVisibility(sessions.isEmpty() ? View.VISIBLE : View.GONE);
        LayoutInflater inflater = LayoutInflater.from(this);
        for (ShizukuVirtualDisplayManager.Session session : sessions) {
            View item = inflater.inflate(R.layout.item_virtual_display, sessionBox, false);
            item.setTag(session);
            ((MaterialTextView) item.findViewById(R.id.txtTitle)).setText("副屏 #" + session.displayId);
            ((MaterialTextView) item.findViewById(R.id.txtProfile)).setText(session.width + " × " + session.height);
            MaterialTextView running = item.findViewById(R.id.txtRunning);
            boolean hasApp = session.packageName != null && !session.packageName.isEmpty();
            running.setText(hasApp ? "运行 " + session.packageName : "未运行应用");
            // 卡片显示累计帧数：多屏时一眼看出哪块屏在出帧（挂机状态可视化）
            Long frames = ShizukuVirtualDisplayManager.frameCounts().get(session.displayId);
            if (frames != null) {
                MaterialTextView framesView = item.findViewById(R.id.txtFrames);
                if (framesView != null) framesView.setText("帧 " + frames);
            }

            ImageView thumb = item.findViewById(R.id.imgThumb);
            android.widget.TextView noPreview = item.findViewById(R.id.txtNoPreview);
            if (session.mirror != null) {
                session.mirror.setMaxFps(1);
                // 先立即显示缓存的最近一帧：副屏静止时不出新帧，不能只等回调
                android.graphics.Bitmap cachedThumb = session.mirror.getLastFrame();
                if (cachedThumb != null) {
                    thumb.setImageBitmap(cachedThumb);
                    thumb.setTag(cachedThumb);
                    noPreview.setVisibility(View.GONE);
                }
                session.mirror.setAuxListener(session.displayId, new top.bogey.touch_tool.service.display.MirrorDisplaySession.FrameListener() {
                    @Override
                    public void onFrame(android.graphics.Bitmap bitmap, long timestampMs) {
                        runOnUiThread(() -> {
                            Object oldTag = thumb.getTag();
                            thumb.setTag(bitmap);
                            thumb.setImageBitmap(bitmap);
                            noPreview.setVisibility(View.GONE);
                            if (oldTag instanceof android.graphics.Bitmap old && !old.isRecycled()) {
                                old.recycle();
                            }
                        });
                    }

                    @Override
                    public void onError(String message) {
                    }
                });
                noPreview.setVisibility(View.GONE);
            }

            MaterialButton launch = item.findViewById(R.id.btnLaunch);
            launch.setOnClickListener(v -> pickApp(session.displayId));
            item.findViewById(R.id.btnPreview).setOnClickListener(v -> openPreview(session.displayId));
            item.findViewById(R.id.btnRestart).setOnClickListener(v -> restartOne(session.displayId));
            // AQ1：热调分辨率（换新尺寸 Surface 热替换，不重建屏）
            item.findViewById(R.id.btnQuality).setOnClickListener(v -> showResizeDialog(session));
            // AQ4：副屏独立帧率
            item.findViewById(R.id.btnFps).setOnClickListener(v -> showFpsDialog(session));
            // 切换任务目标屏：识别/点击/截图整体路由到该副屏；再点一次切回主屏
            MaterialButton target = item.findViewById(R.id.btnTarget);
            int currentTarget = top.bogey.touch_tool.bean.save.setting.SettingSaver.TARGET_DISPLAY_ID.get();
            boolean isTarget = currentTarget == session.displayId;
            target.setText(isTarget ? "已识别此屏" : "识别到此屏");
            target.setOnClickListener(v -> {
                int now = top.bogey.touch_tool.bean.save.setting.SettingSaver.TARGET_DISPLAY_ID.get();
                int next = (now == session.displayId) ? 0 : session.displayId;
                top.bogey.touch_tool.bean.save.setting.SettingSaver.TARGET_DISPLAY_ID.set(next);
                toast(next == 0 ? "任务已切回主屏" : "任务目标已切到副屏 #" + session.displayId);
                refresh();
            });
            item.findViewById(R.id.btnClose).setOnClickListener(v -> {
                // 关屏时如果目标是它，自动切回主屏
                if (top.bogey.touch_tool.bean.save.setting.SettingSaver.TARGET_DISPLAY_ID.get() == session.displayId) {
                    top.bogey.touch_tool.bean.save.setting.SettingSaver.TARGET_DISPLAY_ID.set(0);
                }
                closeOne(session.displayId);
            });
            sessionBox.addView(item);
        }
    }

    /** AQ1：热调分辨率对话框——虚拟屏尺寸跟随 Surface，热替换不重建屏；DPI 无热改通道保持原值。 */
    private void showResizeDialog(ShizukuVirtualDisplayManager.Session session) {
        android.widget.EditText et = new android.widget.EditText(this);
        et.setSingleLine(true);
        et.setText(session.width + "x" + session.height);
        new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                .setTitle("调清晰度：副屏 #" + session.displayId)
                .setMessage("输入新分辨率（宽x高），热切换不闪退。DPI 保持原值；正在预览的页面会断流，重进预览即可恢复。")
                .setView(et)
                .setNegativeButton("取消", null)
                .setPositiveButton("应用", (d, w) -> {
                    String s = et.getText().toString().trim().toLowerCase();
                    if (!s.matches("\\d+x\\d+")) {
                        toast("格式不对：填 宽x高");
                        return;
                    }
                    int nw = Integer.parseInt(s.split("x")[0]);
                    int nh = Integer.parseInt(s.split("x")[1]);
                    if (nw < 120 || nh < 120 || nw > 4096 || nh > 4096) {
                        toast("数值超出范围（120~4096）");
                        return;
                    }
                    ShizukuVirtualDisplayManager.async(this, (ok, error) -> {
                        if (error != null || Boolean.FALSE.equals(ok)) {
                            toast("热调失败：" + (error == null ? "未知错误" : error));
                        } else {
                            toast("已切换为 " + nw + "×" + nh + "（DPI " + session.dpi + " 不变）");
                        }
                        refresh();
                    }, () -> {
                        String err = session.mirror.resizeTo(nw, nh);
                        if (err == null || err.isEmpty()) {
                            // M1：热调成功后同步 Session 元数据，否则悬浮窗/预览页触摸映射仍用旧尺寸
                            session.updateSize(nw, nh);
                            return true;
                        }
                        throw new IllegalStateException(err);
                    });
                })
                .show();
    }

    /** AQ4：副屏独立帧率——挂机屏 30 省电，操作屏 120 流畅，互不拖累。 */
    private void showFpsDialog(ShizukuVirtualDisplayManager.Session session) {
        String[] options = {"不限（120）", "90 fps", "60 fps", "30 fps", "15 fps（最省电）"};
        int[] values = {0, 90, 60, 30, 15};
        int checked = 0;
        for (int i = 0; i < values.length; i++) if (values[i] == session.mirror.getFpsCap()) checked = i;
        new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                .setTitle("副屏 #" + session.displayId + " 帧率")
                .setSingleChoiceItems(options, checked, (d, which) -> {
                    session.mirror.setFpsCap(values[which]);
                    toast("副屏 #" + session.displayId + " 帧率已设为 " + (values[which] == 0 ? "不限" : values[which] + " fps"));
                    d.dismiss();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    /** 自定义分辨率：宽/高/密度 + 横竖屏方向，创建过自动记档，可单条删除。 */
    private void showCustomPresetDialog() {
        android.widget.LinearLayout box = new android.widget.LinearLayout(this);
        box.setOrientation(android.widget.LinearLayout.VERTICAL);
        int pad = (int) (getResources().getDisplayMetrics().density * 20);
        box.setPadding(pad, pad, pad, 0);

        android.widget.EditText etSize = new android.widget.EditText(this);
        etSize.setSingleLine(true);
        etSize.setHint("分辨率，如 1920x1080");
        etSize.setText("1920x1080");
        box.addView(etSize);

        // 横竖屏方向：宽高谁前谁后自动整理（虚拟屏方向由 WxH 顺序决定）
        android.widget.RadioGroup dirGroup = new android.widget.RadioGroup(this);
        dirGroup.setOrientation(android.widget.RadioGroup.HORIZONTAL);
        android.widget.RadioButton rbPortrait = new android.widget.RadioButton(this);
        rbPortrait.setText("竖屏");
        rbPortrait.setId(android.view.View.generateViewId());
        android.widget.RadioButton rbLandscape = new android.widget.RadioButton(this);
        rbLandscape.setText("横屏");
        rbLandscape.setId(android.view.View.generateViewId());
        rbLandscape.setChecked(true);
        android.widget.RadioGroup.LayoutParams rlp =
                new android.widget.RadioGroup.LayoutParams(android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
                        android.view.ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.rightMargin = pad;
        dirGroup.addView(rbPortrait, rlp);
        dirGroup.addView(rbLandscape);
        box.addView(dirGroup);

        android.widget.EditText etDpi = new android.widget.EditText(this);
        etDpi.setSingleLine(true);
        etDpi.setHint("密度 DPI（常用 300~440）");
        etDpi.setText("320");
        box.addView(etDpi);

        // AQ2：DPI 微调滑条——同分辨率下 DPI 越低界面元素越小越精细（越"清晰"）
        android.widget.LinearLayout dpiRow = new android.widget.LinearLayout(this);
        dpiRow.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        android.widget.SeekBar dpiBar = new android.widget.SeekBar(this);
        dpiBar.setMax(480 - 120);
        dpiBar.setProgress(320 - 120);
        android.widget.TextView dpiLabel = new android.widget.TextView(this);
        dpiLabel.setText("密度 320");
        dpiLabel.setMinWidth((int) (getResources().getDisplayMetrics().density * 70));
        android.widget.LinearLayout.LayoutParams blp =
                new android.widget.LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        blp.leftMargin = pad / 2;
        dpiRow.addView(dpiLabel);
        dpiRow.addView(dpiBar, blp);
        dpiBar.setOnSeekBarChangeListener(new android.widget.SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(android.widget.SeekBar bar, int progress, boolean fromUser) {
                int dpi = 120 + progress;
                dpiLabel.setText("密度 " + dpi);
                if (fromUser) etDpi.setText(String.valueOf(dpi));
            }

            @Override
            public void onStartTrackingTouch(android.widget.SeekBar bar) {
            }

            @Override
            public void onStopTrackingTouch(android.widget.SeekBar bar) {
            }
        });
        box.addView(dpiRow);

        new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                .setTitle("自定义副屏分辨率")
                .setView(box)
                .setNegativeButton("取消", null)
                .setNeutralButton("管理存档", (d, w) -> showArchiveManager())
                .setPositiveButton("创建", (d, w) -> {
                    String size = etSize.getText().toString().trim().toLowerCase();
                    String dpi = etDpi.getText().toString().trim();
                    if (!size.matches("\\d+x\\d+") || !dpi.matches("\\d+")) {
                        toast("格式不对：分辨率填 宽x高，DPI 填数字");
                        return;
                    }
                    int w2 = Integer.parseInt(size.split("x")[0]);
                    int h2 = Integer.parseInt(size.split("x")[1]);
                    int d2 = Integer.parseInt(dpi);
                    if (w2 < 120 || h2 < 120 || w2 > 4096 || h2 > 4096 || d2 < 60 || d2 > 1000) {
                        toast("数值超出范围（分辨率 120~4096，DPI 60~1000）");
                        return;
                    }
                    // 按方向整理宽高：竖屏高>宽，横屏宽>高
                    if (rbPortrait.isChecked() && w2 > h2) {
                        int t = w2;
                        w2 = h2;
                        h2 = t;
                    } else if (rbLandscape.isChecked() && h2 > w2) {
                        int t = w2;
                        w2 = h2;
                        h2 = t;
                    }
                    String preset = w2 + "x" + h2 + "/" + d2;
                    toast("自定义副屏：" + preset.replace("/", " / "));
                    ShizukuVirtualDisplayManager.rememberCustom(preset);
                    create(preset);
                })
                .show();
    }

    /** 存档管理：点条目即删除该条。 */
    private void showArchiveManager() {
        java.util.List<String> list = ShizukuVirtualDisplayManager.customSpecs();
        if (list.isEmpty()) {
            toast("还没有自定义分辨率存档");
            return;
        }
        String[] items = new String[list.size()];
        for (int i = 0; i < list.size(); i++) items[i] = list.get(i).replace("/", " / ") + "　（点击删除）";
        new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                .setTitle("自定义分辨率存档")
                .setItems(items, (d, which) -> {
                    ShizukuVirtualDisplayManager.removeCustom(list.get(which));
                    toast("已删除：" + list.get(which).replace("/", " / "));
                })
                .setNegativeButton("关闭", null)
                .show();
    }

    private void create(String preset) {        txtCapabilityDetail.setText("正在创建副屏…");
        ShizukuVirtualDisplayManager.async(this, (displayId, error) -> {
            if (error != null) {
                toast("创建失败：" + error);
            } else {
                toast("副屏已创建，displayId=" + displayId);
                maybeAutoLaunch(displayId);
                refresh();
            }
        }, () -> ShizukuVirtualDisplayManager.createDisplay(preset));
    }

    /** 虚拟屏重建后 displayId 会变，旧任务目标会静默失败——进页面时检测并提醒。 */
    private int lastInvalidTargetToast = -1;

    private void checkTargetAlive(List<ShizukuVirtualDisplayManager.Session> sessions) {
        int target = top.bogey.touch_tool.bean.save.setting.SettingSaver.TARGET_DISPLAY_ID.get();
        if (target <= 0) return;
        for (ShizukuVirtualDisplayManager.Session session : sessions) {
            if (session.displayId == target) return;
        }
        if (lastInvalidTargetToast == target) return;
        lastInvalidTargetToast = target;
        toast("原任务目标副屏 #" + target + " 已不存在（虚拟屏重建后编号会变），"
                + "请点击对应副屏的「识别到此屏」重新指定，否则任务点击会失败");
    }

    /** 副屏启动器：开关打开且选了应用时，建屏完成后自动把应用拉到副屏。 */    private void maybeAutoLaunch(int displayId) {
        if (!top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_AUTO_LAUNCH.get()) return;
        String pkg = top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_AUTO_LAUNCH_PKG.get();
        if (pkg.isEmpty()) return;
        // 等副屏桌面就绪再拉应用，太早启动会被系统丢回主屏
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() ->
                ShizukuVirtualDisplayManager.async(this, (error, err) ->
                        toast(err == null ? "已自动在副屏 #" + displayId + " 打开 " + pkg : "自动启动失败：" + err),
                        () -> ShizukuVirtualDisplayManager.launchAppReliable(displayId, pkg)), 1500L);
    }

    private void closeAll() {
        ShizukuVirtualDisplayManager.async(this, (value, error) -> {
            toast(error == null ? "已关闭全部副屏" : "关闭失败：" + error);
            VirtualDisplayNotifier.cancel(this);
            refresh();
        }, () -> {
            ShizukuVirtualDisplayManager.closeAll();
            return null;
        });
    }

    private void openHome(int displayId) {
        ShizukuVirtualDisplayManager.async(this, (error, err) -> {
            if (err != null) toast("打开桌面失败：" + err);
        }, () -> ShizukuVirtualDisplayManager.launchHome(displayId));
    }

    private void openPreview(int displayId) {
        android.content.Intent intent = new android.content.Intent(this, VirtualMirrorActivity.class);
        intent.putExtra(VirtualMirrorActivity.EXTRA_DISPLAY_ID, displayId);
        startActivity(intent);
    }

    private void tapTest(ShizukuVirtualDisplayManager.Session session) {
        int x = session.width / 2;
        int y = session.height - 120;
        ShizukuVirtualDisplayManager.async(this, (value, error) -> {
            toast(error == null ? "已点击 (" + x + "," + y + ")" : "失败：" + error);
        }, () -> {
            ShizukuVirtualDisplayManager.tap(session.displayId, x, y);
            return null;
        });
    }

    /** 同一个应用在所有副屏各开一份。 */
    private void pickAppForAll() {
        if (sessionBox.getChildCount() == 0) {
            toast("先建一块副屏");
            return;
        }
        pickApp(-1);
    }

    private void savePreset() {
        ShizukuVirtualDisplayManager.async(this, (value, error) -> {
            toast(error == null ? "已保存当前布局" : "保存失败：" + error);
        }, () -> {
            ShizukuVirtualDisplayManager.savePreset();
            return null;
        });
    }

    private void applyPreset() {
        ShizukuVirtualDisplayManager.async(this, (value, error) -> {
            toast(error == null ? "已按预设恢复" : "恢复失败：" + error);
            refresh();
        }, ShizukuVirtualDisplayManager::applyPreset);
    }

    /** 重启副屏：按原尺寸重建并拉回原应用；目标屏自动迁移到新屏。应用被占用时自动热启动不杀进程 */
    private void restartOne(int displayId) {
        toast("正在重启副屏 #" + displayId + "…");
        ShizukuVirtualDisplayManager.async(this, (value, error) -> {
            if (error == null) {
                String decision = ShizukuVirtualDisplayManager.lastRestartDecision;
                toast("副屏已重启，新编号 #" + value + (decision.isEmpty() ? "" : "：" + decision));
            } else {
                toast("重启失败：" + error);
            }
            refresh();
        }, () -> ShizukuVirtualDisplayManager.restartDisplay(displayId));
    }

    private void closeOne(int displayId) {
        ShizukuVirtualDisplayManager.async(this, (value, error) -> {
            toast(error == null ? "已关闭副屏 #" + displayId : "关闭失败：" + error);
            refresh();
        }, () -> {
            ShizukuVirtualDisplayManager.closeDisplay(displayId);
            return null;
        });
    }

    private void pickApp(int displayId) {
        showAppPicker("选择要拉到副屏的应用", pkg -> launch(displayId, pkg));
    }

    /** 副屏启动器：只选择不启动，选完存设置供建屏后自动打开。 */
    private void pickAutoLaunchApp() {
        showAppPicker("选择建屏后自动打开的应用", pkg -> {
            top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_AUTO_LAUNCH_PKG.set(pkg);
            updateAutoLaunchLabel();
            toast("已设为自动启动：" + pkg);
        });
    }

    /** 按钮文本显示当前选中的自动启动应用。 */
    private void updateAutoLaunchLabel() {
        String pkg = top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_AUTO_LAUNCH_PKG.get();
        findViewById(R.id.btnAutoLaunchApp).setEnabled(true);
        ((android.widget.TextView) findViewById(R.id.btnAutoLaunchApp)).setText(
                pkg.isEmpty() ? "选择自动启动的应用" : "自动启动：" + pkg + "（点击更换）");
    }

    /** 通用应用选择器：带搜索过滤的应用列表，选中回调包名。 */
    private void showAppPicker(String title, java.util.function.Consumer<String> onPick) {
        PackageManager packageManager = getPackageManager();
        List<ResolveInfo> apps = packageManager.queryIntentActivities(
                new android.content.Intent(android.content.Intent.ACTION_MAIN)
                        .addCategory(android.content.Intent.CATEGORY_LAUNCHER), 0);
        List<ResolveInfo> sorted = new ArrayList<>(apps);
        sorted.sort(Comparator.comparing(o -> String.valueOf(o.loadLabel(packageManager))));
        List<String> allNames = new ArrayList<>();
        List<String> allPackages = new ArrayList<>();
        for (ResolveInfo info : sorted) {
            if (info.activityInfo == null) continue;
            String pkg = info.activityInfo.packageName;
            if (pkg.equals(getPackageName()) || allPackages.contains(pkg)) continue;
            allNames.add(info.loadLabel(packageManager) + "\n" + pkg);
            allPackages.add(pkg);
        }

        // 应用太多翻着累：标题下加搜索框，实时过滤（应用名和包名都能搜）
        android.widget.EditText search = new android.widget.EditText(this);
        search.setHint("搜索应用名或包名");
        search.setSingleLine(true);
        search.setTextSize(15f);

        List<String> shownNames = new ArrayList<>(allNames);
        List<String> shownPackages = new ArrayList<>(allPackages);
        android.widget.ArrayAdapter<String> adapter = new android.widget.ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, shownNames);
        android.widget.ListView list = new android.widget.ListView(this);
        list.setAdapter(adapter);
        list.setDividerHeight(0);

        android.widget.LinearLayout box = new android.widget.LinearLayout(this);
        box.setOrientation(android.widget.LinearLayout.VERTICAL);
        int pad = (int) top.bogey.touch_tool.utils.DisplayUtil.dp2px(this, 8);
        box.setPadding(pad, pad, pad, 0);
        box.addView(search);
        box.addView(list, new android.widget.LinearLayout.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                (int) top.bogey.touch_tool.utils.DisplayUtil.dp2px(this, 400)));

        androidx.appcompat.app.AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle(title)
                .setView(box)
                .setNegativeButton("取消", null)
                .create();
        list.setOnItemClickListener((parent, view, position, id) -> {
            String pkg = shownPackages.get(position);
            dialog.dismiss();
            onPick.accept(pkg);
        });
        search.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {
                String query = s.toString().trim().toLowerCase();
                shownNames.clear();
                shownPackages.clear();
                for (int i = 0; i < allNames.size(); i++) {
                    if (query.isEmpty() || allNames.get(i).toLowerCase().contains(query)) {
                        shownNames.add(allNames.get(i));
                        shownPackages.add(allPackages.get(i));
                    }
                }
                adapter.notifyDataSetChanged();
                list.setSelection(0);
            }
        });
        dialog.show();
    }

    private void launch(int displayId, String packageName) {
        if (displayId < 0) {
            ShizukuVirtualDisplayManager.async(this, (error, err) -> {
                if (err != null) {
                    toast("多开失败：" + err);
                } else {
                    toast("已在所有副屏启动 " + packageName);
                    refresh();
                }
            }, () -> ShizukuVirtualDisplayManager.launchOnAll(packageName));
            return;
        }
        ShizukuVirtualDisplayManager.async(this, (error, err) -> {
            if (err != null) {
                toast("启动失败：" + err);
            } else {
                toast("已在副屏 #" + displayId + " 启动");
                refresh();
            }
        }, () -> ShizukuVirtualDisplayManager.launchApp(getApplicationContext(), displayId, packageName));
    }

    private void toast(String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }
}
