package top.bogey.touch_tool.ui.display;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textview.MaterialTextView;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.service.MainAccessibilityService;
import top.bogey.touch_tool.service.display.MirrorDisplaySession;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/**
 * 虚拟屏预览页（v1）：ImageReader 抓帧 → ImageView 显示，点击反算坐标后 input -d 注入。
 * 帧率受 Bitmap 拷贝限制，先保证链路通，后续再换 SurfaceTexture + GL。
 */
public class VirtualMirrorActivity extends AppCompatActivity {
    public static final String EXTRA_DISPLAY_ID = "extra_display_id";
    // 创建新会话时用的默认尺寸；附着已有会话时会改成该会话的真实尺寸
    private int displayWidth = 720;
    private int displayHeight = 1280;
    private static final int DPI = 320;

    private MirrorDisplaySession session;
    private int attachedDisplayId = -1;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private TextureView imageView;
    /** 帧路径回退显示：直渲不可用的 ROM 上仍用 ImageReader + Bitmap 绘制 */
    private FrameView frameView;
    /** 直渲模式：虚拟屏输出直接切到预览 SurfaceTexture，零拷贝 120fps */
    private volatile boolean directRender = false;
    /** 直渲使用的 SurfaceTexture Surface：切回 ImageReader 时要重新切回来 */
    private Surface previewSurface;
    /** 父容器未 layout 时挂起的 fitCenter 布局回调标志，防重复 post */
    private boolean fitLayoutPending = false;
    /** 直渲的 SurfaceTexture：建屏完成后要按真实分辨率重设 buffer（available 可能早于建屏） */
    private SurfaceTexture previewTexture;
    private MaterialTextView statusView;
    private MaterialTextView placeholder;
    private int frames = 0;
    private long fpsWindowStart = 0L;
    private int fps = 0;
    private Bitmap lastBitmap;
    // 最后一次点按的副屏坐标（"弹键盘"重放用）与输入法可见性（主屏侧 insets 监听）
    private int lastTapX = -1;
    private int lastTapY = -1;
    private volatile boolean imeVisible = false;
    private long lastAutoRescueMs = 0L;
    private long lastA11yHintMs = 0L;
    // 最近一次副屏触摸时间：输入框兜底检测的触发门槛（主动收键盘不算副屏触摸）
    private volatile long lastTouchMs = 0L;
    // 副屏窗口连续不可见计数与上次无障碍重启时间：自动重启无障碍服务的门槛
    private int windowlessStreak = 0;
    private volatile long lastA11yRestartMs = 0L;
    private int rescueFails = 0;
    private volatile boolean imeWatchRunning = false;
    private volatile boolean watchStopped = false;
    // 监视循环的实时诊断状态，拼在预览页状态栏末尾，方便定位"该修没修"卡在哪一环
    private volatile String imeDiag = "";
    /** 上次状态栏刷新时间：即时刷新节流用。 */
    private long lastStatusRefresh = 0L;
    private boolean statusTickRunning = false;

    /**
     * 状态栏秒级心跳：与帧回调解耦。副屏静止时系统不出新帧（showFrame 不被调用），
     * 状态栏若靠帧回调驱动就会永远停在"等待画面…"——v40 优化 #5 引入的回归，v41 修复。
     */
    private final Runnable statusTick = new Runnable() {
        @Override
        public void run() {
            if (isFinishing() || watchStopped) return;
            updateStatusText();
            checkDirectRenderHealth();
            mainHandler.postDelayed(this, 1000L);
        }
    };

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_virtual_mirror);

        // 底部按键避让系统导航条：内容列垫上导航条高度的 padding，
        // 否则最下面一排按钮（返回/主页/多任务）被裁掉半截
        android.view.ViewGroup contentRoot = findViewById(R.id.contentRoot);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(contentRoot, (v, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(
                    androidx.core.view.WindowInsetsCompat.Type.systemBars()
                            | androidx.core.view.WindowInsetsCompat.Type.displayCutout());
            v.setPadding(0, 0, 0, bars.bottom);
            return insets;
        });

        com.google.android.material.appbar.MaterialToolbar toolBar = findViewById(R.id.toolBar);
        toolBar.setNavigationOnClickListener(v -> finish());

        imageView = findViewById(R.id.imgScreen);
        frameView = findViewById(R.id.imgFrame);
        statusView = findViewById(R.id.txtStatus);
        placeholder = findViewById(R.id.txtPlaceholder);
        // 状态栏秒级心跳与帧回调解耦：副屏静止无新帧时状态栏也要照常显示/更新
        startStatusTick();
        // 直渲监听：SurfaceTexture 可用后把虚拟屏输出切到预览 Surface（120fps 零拷贝）
        imageView.setSurfaceTextureListener(directRenderListener);
        // 触摸挂到两个显示通道上，统一反算副屏坐标
        android.view.View.OnTouchListener touchHandler = (v, event) -> handleTouch(v, event);
        imageView.setOnTouchListener(touchHandler);
        frameView.setOnTouchListener(touchHandler);

        findViewById(R.id.btnTapCenter).setOnClickListener(v -> tap(0.5f, 0.5f));
        // 输入法收起一次后再也弹不起（虚拟屏下 IME 状态卡死的系统老问题）：
        // 重启输入法服务清掉卡死状态，再重放上次点击位置重新触发弹出
        findViewById(R.id.btnIme).setOnClickListener(v -> rescueIme());
        // 绕过输入法的文字输入：副屏 IME 弹起受系统单输入法路由限制，时灵时不灵，
        // 改走剪贴板 + 粘贴键注入，稳定且支持中文
        findViewById(R.id.btnInput).setOnClickListener(v -> showTextInputDialog());
        // 导航三键：注入 keyevent，应用内返回失效/退出应用的兜底操作
        findViewById(R.id.btnBack).setOnClickListener(v -> pressKey(4)); // KEYCODE_BACK
        // 副屏没有系统桌面（MIUI 桌面单实例钉死主屏），系统 HOME 在副屏上无效——
        // 「主页」改为打开自家副屏桌面（应用图标网格，点图标在本屏打开应用）
        findViewById(R.id.btnHome).setOnClickListener(v -> openVdHome());
        findViewById(R.id.btnRecents).setOnClickListener(v -> pressKey(187)); // KEYCODE_APP_SWITCH
        // 监听输入法可见性：弹键盘修复后用它在主屏侧判断是否弹出来了
        getWindow().getDecorView().setOnApplyWindowInsetsListener((v, insets) -> {
            imeVisible = insets.isVisible(android.view.WindowInsets.Type.ime());
            return v.onApplyWindowInsets(insets);
        });
        // AQ3：预览画质档位切换（高清=120fps 帧率上限 / 流畅=30fps 省电更稳）
        findViewById(R.id.btnQuality).setOnClickListener(v -> {
            boolean toHq = !top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_PREVIEW_HQ.get();
            top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_PREVIEW_HQ.set(toHq);
            setupPreviewBuffer();
            Toast.makeText(this, toHq ? "预览画质：高清（120fps）" : "预览画质：流畅（30fps 更省电）", Toast.LENGTH_SHORT).show();
        });
        // 悬浮窗模式：把画面缩成可拖动小窗（Service 会等本页退场后接管直渲 Surface）
        findViewById(R.id.btnFloat).setOnClickListener(v -> {
            int id = attachedDisplayId;
            if (id <= 0) return;
            if (top.bogey.touch_tool.service.display.VirtualFloatController.show(id)) finish();
        });
        findViewById(R.id.btnClose).setOnClickListener(v -> {
            if (attachedDisplayId > 0) {
                new Thread(() -> ShizukuVirtualDisplayManager.closeDisplay(attachedDisplayId), "vd-stop").start();
            }
            mainHandler.postDelayed(this::finish, 300L);
        });

        startSession();
    }

    /**
     * 触摸反算：把预览视图坐标换算成副屏坐标。
     * 直渲模式下 TextureView 布局与副屏同比例（布局级 fitCenter），直接线性映射；
     * 帧回退模式用 FrameView 的图像显示矩形；两者都不可用时按线性拉伸兜底。
     */
    private boolean handleTouch(View source, MotionEvent event) {
        float fx, fy;
        if (directRender && source == imageView) {
            fx = event.getX() / Math.max(1, imageView.getWidth());
            fy = event.getY() / Math.max(1, imageView.getHeight());
        } else if (source == frameView) {
            RectF rect = frameView.imageRect();
            fx = (event.getX() - rect.left) / rect.width();
            fy = (event.getY() - rect.top) / rect.height();
        } else {
            fx = event.getX() / Math.max(1, source.getWidth());
            fy = event.getY() / Math.max(1, source.getHeight());
        }
        fx = Math.max(0f, Math.min(1f, fx));
        fy = Math.max(0f, Math.min(1f, fy));
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN -> {
                touchDown(fx, fy);
                lastMoveTs = 0L;
            }
            case MotionEvent.ACTION_MOVE -> {
                long now = System.currentTimeMillis();
                // #2：节流 24ms→8ms。24ms 只覆盖 41 次/秒，超过一半 vsync 没有移动事件，
                // 滚动跟手慢半拍；注入走反射 injectInputEvent 单次 <2ms，8ms 扛得住
                if (now - lastMoveTs >= 8L) {
                    lastMoveTs = now;
                    touchMove(fx, fy);
                }
            }
            case MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> touchUp(fx, fy);
            default -> {
            }
        }
        return true;
    }

    private final Object pendingLock = new Object();
    private Bitmap pendingFrame;
    private boolean drawScheduled = false;

    /** 每帧只画最新一张，避免 UI 线程排队积压。 */
    private void drainFrame() {
        Bitmap bitmap;
        synchronized (pendingLock) {
            bitmap = pendingFrame;
            pendingFrame = null;
            drawScheduled = false;
        }
        if (bitmap != null) showFrame(bitmap);
    }

    private final MirrorDisplaySession.FrameListener frameListener = new MirrorDisplaySession.FrameListener() {
        @Override
        public void onFrame(Bitmap bitmap, long timestampMs) {
            // P2：帧线程硬件 Canvas 直绘（悬浮窗 v97 同款）——预览不再占用主线程，
            // 主屏繁忙时预览滑动也不掉帧。老系统（API<23 / Surface 失效）兜底走
            // FrameView 主线程路径
            if (android.os.Build.VERSION.SDK_INT >= 23
                    && previewSurface != null && previewSurface.isValid()) {
                drawFrameHardware(bitmap);
                return;
            }
            Bitmap toRecycle = null;
            boolean schedule;
            synchronized (pendingLock) {
                if (pendingFrame != null && pendingFrame != bitmap) toRecycle = pendingFrame;
                pendingFrame = bitmap;
                schedule = !drawScheduled;
                drawScheduled = true;
            }
            if (toRecycle != null) toRecycle.recycle();
            if (schedule) mainHandler.post(VirtualMirrorActivity.this::drainFrame);
        }

        @Override
        public void onError(String message) {
            mainHandler.post(() -> statusView.setText("失败：" + message));
        }
    };

    private final android.graphics.Rect hwDst = new android.graphics.Rect();

    /** P2：帧线程硬件 Canvas 直绘预览——帧位图直接 GPU blit 到 TextureView，零拷贝、
     *  不进主线程；directRender 标志在首帧绘制成功后置位（复用触摸映射的 imageView 分支）。 */
    private void drawFrameHardware(Bitmap bitmap) {
        android.view.Surface s = previewSurface;
        if (s == null || !s.isValid() || bitmap == null || bitmap.isRecycled()) return;
        try {
            android.graphics.Canvas canvas = s.lockHardwareCanvas();
            if (canvas == null) canvas = s.lockCanvas(new android.graphics.Rect());
            if (canvas == null) return;
            try {
                hwDst.set(0, 0, canvas.getWidth(), canvas.getHeight());
                canvas.drawColor(android.graphics.Color.BLACK);
                canvas.drawBitmap(bitmap, null, hwDst, null);
            } finally {
                s.unlockCanvasAndPost(canvas);
            }
            frames++;
            long now = System.currentTimeMillis();
            if (fpsWindowStart == 0L) fpsWindowStart = now;
            if (now - fpsWindowStart >= 1000L) {
                fps = (int) (frames * 1000L / (now - fpsWindowStart));
                frames = 0;
            }
            if (!directRender) {
                directRender = true;
                mainHandler.post(() -> {
                    frameView.setVisibility(View.INVISIBLE);
                    imageView.setVisibility(View.VISIBLE);
                    placeholder.setVisibility(View.GONE);
                    placeholder.setText("等待画面…");
                    refreshStatusNow();
                });
            }
        } catch (Throwable ignored) {
        }
    }

    private void startSession() {
        int displayId = getIntent().getIntExtra(EXTRA_DISPLAY_ID, -1);
        if (displayId > 0) {
            // 附着到管理页里已经建好的会话
            ShizukuVirtualDisplayManager.Session existing = ShizukuVirtualDisplayManager.getSession(displayId);
            if (existing != null) {
                session = existing.mirror;
                attachedDisplayId = displayId;
                displayWidth = existing.width;
                displayHeight = existing.height;
                // 管理页为了缩略图把帧率压到 1fps，进预览要调回来（高清档=120fps）
                session.setFrameListener(frameListener);
                setupPreviewBuffer();
                statusView.setText("已附着副屏 #" + displayId + "，等待画面…");
                startImeWatch();
                updateStatusText();
                // 会话已附着、displayWidth 已是真实分辨率：同步直渲 buffer 并切直渲
                // （TextureView 的 available 可能早于本调用，buffer 当时按默认值设置）
                mainHandler.post(() -> {
                    setupPreviewBuffer();
                    if (previewSurface != null && imageView.isAvailable()) switchToPreview();
                });
                // 副屏静止时系统不出新帧，先立即显示缓存的最近一帧，避免一直"等待画面"
                android.graphics.Bitmap cached = session.getLastFrame();
                if (cached != null && !directRender) {
                    if (android.os.Build.VERSION.SDK_INT >= 23
                            && previewSurface != null && previewSurface.isValid()) {
                        drawFrameHardware(cached);
                    } else {
                        showFrame(cached);
                    }
                }
                return;
            }
        }
        statusView.setText("正在建屏（" + displayWidth + "×" + displayHeight + "）…");
        new Thread(() -> {
            try {
                int id = ShizukuVirtualDisplayManager.createDisplay(displayWidth + "x" + displayHeight + "/" + DPI);
                ShizukuVirtualDisplayManager.Session created = ShizukuVirtualDisplayManager.getSession(id);
                if (created == null) {
                    mainHandler.post(() -> statusView.setText("建屏失败"));
                    return;
                }
                session = created.mirror;
                attachedDisplayId = id;
                session.setFrameListener(frameListener);
                setupPreviewBuffer();
                // 不再自动拉起应用：ActivityOptions 被 ROM 忽略时会把应用开到主屏，
                // 表现为“一打开就跳到设置页”。改为提示用户从管理页启动应用。
                startImeWatch();
                // 建屏完成：把直渲 buffer 按真实分辨率重设并切直渲
                // （TextureView available 早于建屏，此前 buffer 尺寸是错的）
                mainHandler.post(() -> {
                    setupPreviewBuffer();
                    if (previewSurface != null && imageView.isAvailable()) switchToPreview();
                });
            } catch (Throwable throwable) {
                mainHandler.post(() -> statusView.setText("失败：" + throwable.getMessage()));
            }
        }, "vd-start").start();
    }

    private void showFrame(Bitmap bitmap) {
        if (isFinishing()) {
            bitmap.recycle();
            return;
        }
        lastBitmap = bitmap;
        frameView.setFrame(bitmap);
        placeholder.setVisibility(android.view.View.GONE);
        placeholder.setText("等待画面…");

        frames++;
        long now = System.currentTimeMillis();
        if (fpsWindowStart == 0L) fpsWindowStart = now;
        // 只做 fps 统计；状态栏文本由秒级心跳（statusTick）刷新，与帧回调解耦
        if (now - fpsWindowStart >= 1000L) {
            fps = (int) (frames * 1000L / (now - fpsWindowStart));
            frames = 0;
            fpsWindowStart = now;
        }
    }

    /** 状态栏文本统一在这里拼装（UI 线程）。 */
    private void updateStatusText() {
        lastStatusRefresh = System.currentTimeMillis();
        int rot = 0;
        try {
            android.view.Display d = ((android.hardware.display.DisplayManager) getSystemService(DISPLAY_SERVICE))
                    .getDisplay(attachedDisplayId);
            if (d != null) rot = d.getRotation() * 90;
        } catch (Throwable ignored) {
        }
        statusView.setText("display #" + attachedDisplayId + "　" + displayWidth + "×" + displayHeight
                + " rot" + rot
                + "　" + (directRender ? "直渲 " : "") + fps + " fps"
                + (imeDiag.isEmpty() ? "" : "　" + imeDiag));
    }

    /** IME 诊断变化时立即刷新状态栏（300ms 节流，秒级心跳兜底）。 */
    private void refreshStatusNow() {
        if (System.currentTimeMillis() - lastStatusRefresh < 300L) return;
        updateStatusText();
    }

    private void startStatusTick() {
        if (statusTickRunning) return;
        statusTickRunning = true;
        mainHandler.post(statusTick);
    }

    /**
     * 直渲监听：虚拟屏输出切到预览 SurfaceTexture，系统直接把副屏内容渲染进预览，
     * 绕过 ImageReader/Bitmap/主线程重绘三步，帧率与延迟达到链路上限。
     * 失败（ROM 不支持热替换）自动回退 ImageReader + Bitmap 帧路径。
     */
    private final TextureView.SurfaceTextureListener directRenderListener = new TextureView.SurfaceTextureListener() {
        @Override
        public void onSurfaceTextureAvailable(@androidx.annotation.NonNull SurfaceTexture st, int width, int height) {
            previewTexture = st;
            // 此时 attachedDisplayId 可能还没就绪（新建屏在后台线程），buffer 尺寸先按当前
            // displayWidth 设置，附着/建屏完成后 setupPreviewBuffer 会按真实分辨率再同步一次
            previewTexture.setDefaultBufferSize(displayWidth, displayHeight);
            applyFitTransform(width, height);
            previewSurface = new Surface(st);
            switchToPreview();
        }

        @Override
        public void onSurfaceTextureSizeChanged(@androidx.annotation.NonNull SurfaceTexture st, int width, int height) {
            previewTexture.setDefaultBufferSize(displayWidth, displayHeight);
            applyFitTransform(width, height);
        }

        @Override
        public boolean onSurfaceTextureDestroyed(@androidx.annotation.NonNull SurfaceTexture st) {
            // P2：预览恒走帧路径（不再切虚拟屏输出），这里只需释放绘制目标并复位状态
            previewSurface = null;
            previewTexture = null;
            directRender = false;
            mainHandler.post(() -> {
                frameView.setVisibility(View.VISIBLE);
                imageView.setVisibility(View.INVISIBLE);
            });
            return true;
        }

        @Override
        public void onSurfaceTextureUpdated(@androidx.annotation.NonNull SurfaceTexture st) {
            onDirectFrame();
        }
    };

    /** 画质档位：帧路径下调整帧率上限（高清=120fps / 流畅=30fps），帧率由镜像会话 maxFps 控制。 */
    private void setupPreviewBuffer() {
        if (session == null) return;
        session.setMaxFps(top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_PREVIEW_HQ.get() ? 120 : 30);
    }

    /**
     * TextureView 布局级 fitCenter：视图宽高按「完整显示」缩放（取较小的缩放比），
     * 副屏画面全部可见（状态栏/底部栏一个不少），比例不一致时在卡片内居中留边。
     * 视图与副屏同比例，TextureView 默认拉伸填充无失真；触摸线性映射精确。
     */
    private void applyFitTransform(int viewWidth, int viewHeight) {
        android.view.ViewParent p = imageView.getParent();
        if (!(p instanceof android.view.ViewGroup parent)) return;
        int pw = parent.getWidth();
        int ph = parent.getHeight();
        if (pw <= 0 || ph <= 0 || displayWidth <= 0) {
            // 父容器还没 layout：等布局完成后再算
            if (!fitLayoutPending) {
                fitLayoutPending = true;
                imageView.post(() -> {
                    fitLayoutPending = false;
                    applyFitTransform(0, 0);
                });
            }
            return;
        }
        // 完整显示：取 min（center-crop 会裁掉画面的上下/左右，用户要求整幅可见）
        float scale = Math.min(pw / (float) displayWidth, ph / (float) displayHeight);
        int w = Math.round(displayWidth * scale);
        int h = Math.round(displayHeight * scale);
        android.view.ViewGroup.LayoutParams lp = imageView.getLayoutParams();
        if (lp.width != w || lp.height != h) {
            // 尺寸变化会重新触发 onSurfaceTextureSizeChanged，循环在这里自然收敛
            android.widget.FrameLayout.LayoutParams flp =
                    new android.widget.FrameLayout.LayoutParams(w, h, android.view.Gravity.CENTER);
            imageView.setLayoutParams(flp);
        }
        imageView.setTransform(null);
    }

    private void switchToPreview() {
        // MIUI 直渲合成实测会把副屏画面放大裁边：内容按约 0.61 缩放显示（应为 0.453），
        // 右侧约 14% 的画面被裁掉（桌面网格/应用右侧内容被切）。
        // ImageReader 帧通道画面完整（截图路由/悬浮窗均为证），因此预览恒走帧路径，
        // 不再把虚拟屏输出切到预览 Surface。帧路径用 FrameView 硬件位图零拷贝直绘，
        // 帧率上限 60fps，画质与触摸映射都不受影响。
        directRender = false;
        frameView.setVisibility(View.VISIBLE);
        imageView.setVisibility(View.INVISIBLE);
        placeholder.setVisibility(View.GONE);
        refreshStatusNow();
    }

    private void switchBackToReader() {
        // P2：预览不再切换虚拟屏输出（MIUI 热替换因合成裁边已废弃），
        // 这里只复位界面状态——帧输出本来就没离开过 ImageReader
        directRender = false;
        frameView.setVisibility(View.VISIBLE);
        imageView.setVisibility(View.INVISIBLE);
    }

    /** 直渲帧到达：只做 fps 统计与占位隐藏，绘制由 TextureView 自主完成。 */
    private void onDirectFrame() {
        placeholder.setVisibility(android.view.View.GONE);
        // 部分 ROM 帧回调后 TextureView 不自动重绘（白屏），主动触发一次
        imageView.invalidate();
        frames++;
        long now = System.currentTimeMillis();
        if (fpsWindowStart == 0L) fpsWindowStart = now;
        if (now - fpsWindowStart >= 1000L) {
            fps = (int) (frames * 1000L / (now - fpsWindowStart));
            frames = 0;
            fpsWindowStart = now;
        }
    }

    // ===== 直渲显示自检：部分 ROM 切换 Surface 后画面渲染不出来（持续纯白/纯黑），自动回退 =====
    private int blankStreak = 0;
    private int directCheckCount = 0;

    /** 抽样 TextureView 实际渲染内容：持续单色白/黑超过 12 秒判定直渲渲染失败，回退帧模式。 */
    private void checkDirectRenderHealth() {
        if (!directRender || imageView == null || !imageView.isAvailable() || isFinishing()) return;
        directCheckCount++;
        if (directCheckCount % 2 != 0) return; // statusTick 每秒跑，这里每 2 秒抽一次
        Bitmap sample = null;
        try {
            sample = imageView.getBitmap(32, 56);
        } catch (Throwable ignored) {
        }
        if (sample == null) return;
        try {
            // 统计亮暗极值：全图接近纯白或纯黑即视为"无有效画面"
            int min = 255, max = 0;
            long sum = 0;
            int n = sample.getWidth() * sample.getHeight();
            for (int y = 0; y < sample.getHeight(); y++) {
                for (int x = 0; x < sample.getWidth(); x++) {
                    int c = sample.getPixel(x, y);
                    int lum = (android.graphics.Color.red(c) * 299
                            + android.graphics.Color.green(c) * 587
                            + android.graphics.Color.blue(c) * 114) / 1000;
                    if (lum < min) min = lum;
                    if (lum > max) max = lum;
                    sum += lum;
                }
            }
            int avg = (int) (sum / Math.max(1, n));
            boolean blank = (min > 240 && max > 240) || (max < 12 && min < 12) || (max - min < 6 && (avg > 245 || avg < 10));
            if (blank) blankStreak++;
            else blankStreak = 0;
            if (blankStreak >= 6) {
                blankStreak = 0;
                switchBackToReader();
                mainHandler.post(() -> Toast.makeText(this,
                        "直渲画面异常（渲染不出内容），已自动回退帧模式", Toast.LENGTH_LONG).show());
            }
        } finally {
            sample.recycle();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // 页面不可见时切回 ImageReader（帧缓存供任务截图持续更新），
        // 并摘掉帧监听、把帧率压回省电档：M1 修复——此前帧路径恒挂监听，
        // 预览退后台/熄屏后仍按 60fps 收帧并在主线程重绘，白白耗电
        switchBackToReader();
        if (session != null) {
            session.setFrameListener(null);
            session.setMaxFps(10);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 回到前台：恢复帧率并重新挂帧监听（onPause 摘掉过）
        if (session != null && attachedDisplayId > 0) {
            session.setFrameListener(frameListener);
            setupPreviewBuffer();
            switchToPreview();
        }
    }

    /** ImageView 里图片实际占据的矩形（fitCenter）——已由 FrameView.imageRect() 取代。 */

    private final java.util.concurrent.ExecutorService touchExecutor =
            java.util.concurrent.Executors.newSingleThreadExecutor(r -> new Thread(r, "vd-touch-img"));
    private long lastMoveTs = 0L;

    private int[] toDisplay(float fx, float fy) {
        int lx = Math.round(Math.max(0f, Math.min(1f, fx)) * displayWidth);
        int ly = Math.round(Math.max(0f, Math.min(1f, fy)) * displayHeight);
        // 横屏副屏 MIUI 会旋转显示，注入需按副屏实际 rotation 换算成物理坐标
        return ShizukuVirtualDisplayManager.mapRotation(attachedDisplayId, lx, ly, displayWidth, displayHeight);
    }

    /** 副屏桌面：经 shell am start --display 开到副屏，失败原因直接 Toast 回显。 */
    private void openVdHome() {
        int id = attachedDisplayId;
        if (id <= 0) return;
        new Thread(() -> {
            // -f 0x18000000 = NEW_TASK|MULTIPLE_TASK：本应用在主屏已有任务栈，
            // 不加会被 MIUI 并进主屏任务，Activity 落错屏后被 displayId 保护秒退，表现为“没反应”；
            // 类名必须用真实全限定名——debug 包 applicationId 带 .coop 后缀，
            // 相对写法「包名/.ui.display.X」会被展开成不存在的 coop.ui.display.X（Error type 3）
            String output = ShizukuVirtualDisplayManager.run(
                    "am start --display " + id + " -f 0x18000000 -n " + getPackageName()
                            + "/" + VirtualHomeActivity.class.getName() + " --ei displayId " + id);
            String trimmed = output == null ? "无输出（命令未执行）" : output.replace("\n", " ").trim();
            // 错误信息（SecurityException/Warning 等）在输出后半段，截尾部显示
            String finalOutput = trimmed.length() > 160
                    ? "…" + trimmed.substring(trimmed.length() - 160) : trimmed;
            mainHandler.post(() -> Toast.makeText(this, finalOutput, Toast.LENGTH_LONG).show());
        }, "vd-home").start();
    }

    /** 向副屏注入按键（返回/主页/多任务等），复用触摸注入线程。 */
    private void pressKey(int keyCode) {
        int id = attachedDisplayId;
        if (id <= 0) return;
        touchExecutor.execute(() -> ShizukuVirtualDisplayManager.pressKey(id, keyCode));
    }

    private void touchDown(float fx, float fy) {        int id = attachedDisplayId;
        if (id <= 0) return;
        int[] p = toDisplay(fx, fy);
        touchExecutor.execute(() -> ShizukuVirtualDisplayManager.touchDown(id, p[0], p[1]));
    }

    private void touchMove(float fx, float fy) {
        int id = attachedDisplayId;
        if (id <= 0) return;
        int[] p = toDisplay(fx, fy);
        touchExecutor.execute(() -> ShizukuVirtualDisplayManager.touchMove(id, p[0], p[1]));
    }

    private void touchUp(float fx, float fy) {
        int id = attachedDisplayId;
        if (id <= 0) return;
        int[] p = toDisplay(fx, fy);
        // 记录最后一次点按位置："弹键盘"兜底重放用
        lastTapX = p[0];
        lastTapY = p[1];
        lastTouchMs = System.currentTimeMillis();
        touchExecutor.execute(() -> ShizukuVirtualDisplayManager.touchUp(id, p[0], p[1]));
    }

    /**
     * 输入法监视循环：预览页存活期间每 2 秒检查一次，只更新状态栏诊断显示。
     * 自动修复已移除（会在用户不需要键盘时把键盘拉起），键盘修复只走手动「弹键盘」。
     * 窗口列表是 1 次 IPC；节点树遍历（每节点 1 次 IPC）只在 12 秒内点过副屏时执行。
     */
    private void startImeWatch() {
        if (imeWatchRunning) return;
        imeWatchRunning = true;
        new Thread(() -> {
            while (!watchStopped && !isFinishing()) {
                try {
                    Thread.sleep(2000L);
                } catch (InterruptedException e) {
                    break;
                }
                int displayId = attachedDisplayId;
                if (displayId <= 0) continue;
                StringBuilder diag = new StringBuilder();
                if (isImeVisible()) {
                    mainHandler.post(this::refreshStatusNow);
                    imeDiag = "IME弹";
                    continue;
                }
                MainAccessibilityService service = MainApplication.getInstance().getService();
                if (service == null || !service.isEnabled()) {
                    // 无障碍是"文字直通输入"的必要设施；服务掉了（重启写坏/系统关闭）Shizuku 自动救回
                    if (System.currentTimeMillis() - lastA11yHintMs > 12000L) {
                        lastA11yHintMs = System.currentTimeMillis();
                        String err = ShizukuVirtualDisplayManager.ensureAccessibilityService();
                        mainHandler.post(() -> Toast.makeText(this,
                                err != null ? "无障碍未连上且自动恢复失败：" + err + "；请到系统设置手动开启"
                                        : "无障碍服务已自动恢复",
                                Toast.LENGTH_LONG).show());
                    }
                    mainHandler.post(this::refreshStatusNow);
                    imeDiag = "IME收·无障碍未连";
                    continue;
                }
                // 惰性遍历：窗口列表是 1 次 IPC，节点树遍历是每节点 1 次 IPC（微信几百节点）。
                // 没有近期触摸时全树遍历的结果一定不会被使用（兜底修复要求 12 秒内点过副屏），
                // 跳过遍历只做窗口诊断，把每秒几百次 IPC 省下来
                boolean recentTouch = System.currentTimeMillis() - lastTouchMs <= 12000L;
                findFocusedEditableNode(displayId, diag, recentTouch);
                // 副屏窗口数 0：服务开启后才建的虚拟屏进不了窗口缓存（ROM 已知行为），
                // 连续 3 轮仍如此就自动重启无障碍服务重建缓存
                if (diag.indexOf("窗0") >= 0) {
                    windowlessStreak++;
                    if (windowlessStreak >= 3 && System.currentTimeMillis() - lastA11yRestartMs > 30000L) {
                        windowlessStreak = 0;
                        lastA11yRestartMs = System.currentTimeMillis();
                        mainHandler.post(() -> Toast.makeText(this, "无障碍看不到副屏窗口，正在重启无障碍服务…", Toast.LENGTH_SHORT).show());
                        String err = ShizukuVirtualDisplayManager.restartAccessibilityService();
                        if (err != null) {
                            final String msg = err;
                            mainHandler.post(() -> Toast.makeText(this,
                                    "重启无障碍失败：" + msg + "；请到系统设置手动关闭再开启无障碍", Toast.LENGTH_LONG).show());
                        }
                        // 服务重启 + 窗口缓存重建需要几秒
                        try {
                            Thread.sleep(5000L);
                        } catch (InterruptedException ignored) {
                        }
                        continue;
                    }
                } else {
                    windowlessStreak = 0;
                }
                // 只显示状态，不再自动修复——自动重启输入法+重放点击会在用户不需要键盘时
                // 把键盘拉起来（点副屏任意位置 12 秒内都可能误触发）。键盘修复只走手动「弹键盘」按钮
                mainHandler.post(this::refreshStatusNow);
                imeDiag = "IME收·" + diag;
            }
        }, "vd-ime-watch").start();
    }

    /**
     * 副屏上聚焦且可编辑的输入框节点。三级匹配，diag 输出每级看到的数据便于定位：
     * 1) 树里 isFocused && isEditable 的节点（精确）；
     * 2) 副屏有持焦窗口（window.isFocused）时，取该窗口里第一个 isEditable 节点；
     * 3) 全都不行时，取副屏任意窗口里**屏幕位置最低的可见可编辑节点**——
     *    聊天输入框都在底部，完全不依赖焦点标志（微信等自绘输入框的 focus 标志不刷新）。
     * diag 形如 "窗2焦1编3"，窗数/持焦窗数/可编辑节点数。
     * deepSearch=false 时跳过节点树遍历（每节点 1 次 binder IPC，微信几百节点开销大），
     * 只做窗口诊断——没有近期触摸时遍历结果不会被用到（兜底修复要求 12 秒内点过副屏）。
     */
    private android.view.accessibility.AccessibilityNodeInfo findFocusedEditableNode(
            int displayId, StringBuilder diag, boolean deepSearch) {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null || !service.isEnabled()) {
            diag.append("无障碍未开");
            return null;
        }
        try {
            android.util.SparseArray<java.util.List<android.view.accessibility.AccessibilityWindowInfo>> all =
                    service.getWindowsOnAllDisplays();
            if (all == null || all.size() == 0) {
                diag.append("无窗口数据");
                return null;
            }
            java.util.List<android.view.accessibility.AccessibilityWindowInfo> windows = all.get(displayId);
            if (windows == null || windows.isEmpty()) {
                diag.append("屏").append(displayId).append("窗0·共").append(all.size()).append("屏");
                return null;
            }
            if (!deepSearch) {
                int focusedWindows = 0;
                for (android.view.accessibility.AccessibilityWindowInfo window : windows) {
                    if (window.isFocused()) focusedWindows++;
                }
                diag.append("窗").append(windows.size()).append("焦").append(focusedWindows);
                return null;
            }
            int focusedWindows = 0;
            int editableCount = 0;
            android.view.accessibility.AccessibilityNodeInfo lowestEditable = null;
            int lowestBottom = -1;
            android.graphics.Rect tmp = new android.graphics.Rect();
            for (android.view.accessibility.AccessibilityWindowInfo window : windows) {
                if (window.isFocused()) focusedWindows++;
                android.view.accessibility.AccessibilityNodeInfo root = window.getRoot();
                if (root == null) continue;
                android.view.accessibility.AccessibilityNodeInfo found = findFocusedEditable(root, 0);
                if (found != null) {
                    // 提前返回也要带上诊断，否则状态栏只剩"IME收·"后面一片空白
                    diag.append("窗").append(windows.size()).append("焦").append(focusedWindows)
                            .append("·有聚焦输入框");
                    return found;
                }
                if (window.isFocused()) {
                    android.view.accessibility.AccessibilityNodeInfo editable = findFirstEditable(root, 0);
                    if (editable != null) {
                        diag.append("窗").append(windows.size()).append("焦").append(focusedWindows)
                                .append("·持焦窗有输入框");
                        return editable;
                    }
                }
                // 第三级候选：记录所有可见可编辑节点，最后取最靠下的
                java.util.List<android.view.accessibility.AccessibilityNodeInfo> editables = new java.util.ArrayList<>();
                collectEditables(root, 0, editables);
                for (android.view.accessibility.AccessibilityNodeInfo node : editables) {
                    editableCount++;
                    node.getBoundsInScreen(tmp);
                    if (tmp.isEmpty() || tmp.bottom <= 0) continue;
                    if (tmp.bottom > lowestBottom) {
                        lowestBottom = tmp.bottom;
                        lowestEditable = node;
                    }
                }
            }
            diag.append("窗").append(windows.size()).append("焦").append(focusedWindows)
                    .append("编").append(editableCount);
            if (lowestEditable != null) diag.append("·兜底");
            return lowestEditable;
        } catch (Throwable t) {
            diag.append("err:").append(t.getClass().getSimpleName());
            return null;
        }
    }

    /** 深度优先收集所有可编辑节点（用于第三级兜底与诊断计数）。 */
    private static void collectEditables(android.view.accessibility.AccessibilityNodeInfo node, int depth,
                                         java.util.List<android.view.accessibility.AccessibilityNodeInfo> out) {
        if (node == null || depth > 40) return;
        try {
            if (node.isEditable()) out.add(node);
        } catch (Throwable ignored) {
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            android.view.accessibility.AccessibilityNodeInfo child = node.getChild(i);
            collectEditables(child, depth + 1, out);
        }
    }

    /** 深度优先找第一个可编辑节点（不要求聚焦标志）。 */
    private static android.view.accessibility.AccessibilityNodeInfo findFirstEditable(
            android.view.accessibility.AccessibilityNodeInfo node, int depth) {
        if (node == null || depth > 40) return null;
        if (node.isEditable()) return node;
        for (int i = 0; i < node.getChildCount(); i++) {
            android.view.accessibility.AccessibilityNodeInfo child = node.getChild(i);
            if (child == null) continue;
            android.view.accessibility.AccessibilityNodeInfo found = findFirstEditable(child, depth + 1);
            if (found != null) return found;
        }
        return null;
    }

    /** 深度优先找"聚焦且可编辑"的节点。 */
    private static android.view.accessibility.AccessibilityNodeInfo findFocusedEditable(
            android.view.accessibility.AccessibilityNodeInfo node, int depth) {
        if (node == null || depth > 40) return null;
        if (node.isEditable() && node.isFocused()) return node;
        for (int i = 0; i < node.getChildCount(); i++) {
            android.view.accessibility.AccessibilityNodeInfo child = node.getChild(i);
            if (child == null) continue;
            android.view.accessibility.AccessibilityNodeInfo found = findFocusedEditable(child, depth + 1);
            if (found != null) return found;
        }
        return null;
    }

    /** 手动兜底：优先重放最后一次点击位置，位置无效时用聚焦输入框的坐标。 */
    private void rescueIme() {
        int displayId = attachedDisplayId;
        if (displayId <= 0) {
            Toast.makeText(this, "副屏还没就绪", Toast.LENGTH_SHORT).show();
            return;
        }
        Toast.makeText(this, "正在重置输入法…", Toast.LENGTH_SHORT).show();
        new Thread(() -> {
            int x = lastTapX;
            int y = lastTapY;
            if (x < 0 || y < 0) {
                android.view.accessibility.AccessibilityNodeInfo focused = findFocusedEditableNode(displayId, new StringBuilder(), true);
                if (focused != null) {
                    android.graphics.Rect bounds = new android.graphics.Rect();
                    focused.getBoundsInScreen(bounds);
                    focused.recycle();
                    if (!bounds.isEmpty()) {
                        x = bounds.centerX();
                        y = bounds.centerY();
                    }
                }
            }
            boolean ok = runImeRescue(displayId, x, y);
            mainHandler.post(() -> Toast.makeText(this,
                    ok ? "键盘已弹出" : "仍未弹出：再点一下输入框重试；反复失败可重启副屏",
                    Toast.LENGTH_LONG).show());
        }, "vd-ime").start();
    }

    /** 修复核心。三招递进：
     * 1) 无障碍 ACTION_CLICK 点输入框节点——TextView.performClick 对已聚焦的输入框会直接
     *    请求显示输入法，绕过"焦点没变化就不弹"的状态卡死（滑动回点正是焦点不变的场景），
     *    且无需重启输入法，最轻量；
     * 2) 重启输入法进程清掉卡死状态 → 等进程就绪 → 重放点击触发完整弹出流程；
     * 3) 每轮之间再补一次 ACTION_CLICK，然后轮询确认（dumpsys 权威信号）。 */
    private boolean runImeRescue(int displayId, int tapX, int tapY) {
        // 第一招：轻量点击，不重启输入法
        if (clickFocusedEditable(displayId)) {
            for (int i = 0; i < 4; i++) {
                try {
                    Thread.sleep(400L);
                } catch (InterruptedException ignored) {
                }
                if (isImeVisible()) return true;
            }
        }
        // 第二招：重启输入法
        String imePackage = ShizukuVirtualDisplayManager.restartImeService();
        if (imePackage == null) {
            mainHandler.post(() -> Toast.makeText(this, "重置失败：拿不到当前输入法", Toast.LENGTH_SHORT).show());
            return false;
        }
        // force-stop 后 IME 是惰性启动：重放点击才会拉起进程、绑定并显示，直接轮询确认
        try {
            Thread.sleep(300L);
        } catch (InterruptedException ignored) {
        }
        boolean shown = false;
        for (int round = 0; round < 2 && !shown; round++) {
            // 点击之外补一次无障碍 ACTION_CLICK（焦点不变时注入点击不触发 show，ACTION_CLICK 会）
            if (round == 0) clickFocusedEditable(displayId);
            if (tapX >= 0 && tapY >= 0) ShizukuVirtualDisplayManager.tap(displayId, tapX, tapY);
            // 轮询确认弹出，最多等 3 秒（IME 冷启动 1~2 秒）；没有就再重放一轮
            for (int i = 0; i < 6; i++) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException ignored) {
                }
                if (isImeVisible()) {
                    shown = true;
                    break;
                }
            }
            try {
                Thread.sleep(400L);
            } catch (InterruptedException ignored) {
            }
        }
        return shown;
    }

    /** 无障碍 ACTION_CLICK 点副屏输入框节点：已聚焦的输入框收到 click 会主动 showSoftInput。 */
    private boolean clickFocusedEditable(int displayId) {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null || !service.isEnabled()) return false;
        try {
            android.view.accessibility.AccessibilityNodeInfo node =
                    findFocusedEditableNode(displayId, new StringBuilder(), true);
            if (node == null) return false;
            boolean ok;
            try {
                ok = node.performAction(android.view.accessibility.AccessibilityNodeInfo.ACTION_CLICK);
            } finally {
                node.recycle();
            }
            return ok;
        } catch (Throwable ignored) {
            return false;
        }
    }

    /**
     * 输入法是否可见：三信号取或，任一为真都算弹出。
     * dumpsys（IMMS 状态）最权威；a11y IME 窗口次之；insets 回调最不可靠仅作补充。
     * 之前只有 insets 一个信号，收不到回调就误判"没弹"，把已弹出的键盘杀掉。
     */
    private boolean isImeVisible() {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service != null && service.isEnabled()) {
            // a11y 连着时以窗口列表为准：IME 窗口（TYPE_INPUT_METHOD）存在才算弹出。
            // 不能再看 dumpsys——ROM 上 mInputShown 在键盘实际隐藏后仍保持 true，
            // 会让监视循环一直以为键盘在弹着、永远不触发修复（录屏实证）
            try {
                android.util.SparseArray<java.util.List<android.view.accessibility.AccessibilityWindowInfo>> all =
                        service.getWindowsOnAllDisplays();
                if (all != null) {
                    for (int i = 0; i < all.size(); i++) {
                        java.util.List<android.view.accessibility.AccessibilityWindowInfo> windows = all.valueAt(i);
                        if (windows == null) continue;
                        for (android.view.accessibility.AccessibilityWindowInfo window : windows) {
                            if (window.getType() == android.view.accessibility.AccessibilityWindowInfo.TYPE_INPUT_METHOD) return true;
                        }
                    }
                }
            } catch (Throwable ignored) {
            }
            return false;
        }
        // a11y 不可用时才退回 dumpsys / insets
        if (ShizukuVirtualDisplayManager.isImeShown()) return true;
        return imeVisible;
    }

    private void tap(float fx, float fy) {
        int displayId = attachedDisplayId;
        if (displayId <= 0) {
            Toast.makeText(this, "副屏还没就绪", Toast.LENGTH_SHORT).show();
            return;
        }
        int x = Math.round(Math.max(0f, Math.min(1f, fx)) * displayWidth);
        int y = Math.round(Math.max(0f, Math.min(1f, fy)) * displayHeight);
        ShizukuVirtualDisplayManager.async(this, (value, error) -> {
            if (error != null) Toast.makeText(this, "点击失败：" + error, Toast.LENGTH_SHORT).show();
        }, () -> {
            ShizukuVirtualDisplayManager.tap(displayId, x, y);
            return null;
        });
    }

    /**
     * 输入文字对话框（直通模式）：主屏打字，文字经无障碍 ACTION_SET_TEXT 直接写进
     * 副屏焦点输入框——全程不经输入法，副屏键盘弹不弹都无所谓。
     * 写入失败时回退剪贴板+粘贴键注入。
     */
    private void showTextInputDialog() {
        int displayId = attachedDisplayId;
        if (displayId <= 0) {
            Toast.makeText(this, "副屏还没就绪", Toast.LENGTH_SHORT).show();
            return;
        }
        android.widget.EditText editText = new android.widget.EditText(this);
        editText.setMinLines(2);
        editText.setMaxLines(6);
        editText.setHint("输入要送到副屏的文字（中文可用）");
        editText.setTextSize(16f);
        android.widget.FrameLayout box = new android.widget.FrameLayout(this);
        android.widget.FrameLayout.LayoutParams lp = new android.widget.FrameLayout.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT, android.view.ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins((int) top.bogey.touch_tool.utils.DisplayUtil.dp2px(this, 20), (int) top.bogey.touch_tool.utils.DisplayUtil.dp2px(this, 4),
                (int) top.bogey.touch_tool.utils.DisplayUtil.dp2px(this, 20), 0);
        box.addView(editText, lp);

        new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                .setTitle("输入文字到副屏 #" + displayId)
                .setMessage("先点一下副屏的输入框，再在这里输入。文字直接写进输入框，全程不需要副屏键盘。")
                .setView(box)
                .setNegativeButton("取消", null)
                .setPositiveButton("输入", (dialog, which) ->
                        sendDirectText(displayId, editText.getText().toString(), false))
                .setNeutralButton("输入并发送", (dialog, which) ->
                        sendDirectText(displayId, editText.getText().toString(), true))
                .show();
    }

    /** 文字直通：无障碍 SET_TEXT 写入 → 失败回退剪贴板粘贴 → 发送时找"发送"按钮点击，找不到注入回车。 */
    private void sendDirectText(int displayId, String text, boolean sendAfter) {
        if (text == null || text.isEmpty()) {
            Toast.makeText(this, "没有输入文字", Toast.LENGTH_SHORT).show();
            return;
        }
        Toast.makeText(this, "正在输入…", Toast.LENGTH_SHORT).show();
        new Thread(() -> {
            String err = writeTextToFocusedEditable(displayId, text);
            if (err != null) {
                // 回退：剪贴板 + 粘贴键注入
                String pasteErr = ShizukuVirtualDisplayManager.pasteText(displayId, text, false);
                if (pasteErr == null) err = null;
            }
            if (err != null) {
                final String msg = err;
                mainHandler.post(() -> Toast.makeText(this, "输入失败：" + msg + "；先点一下副屏输入框再试", Toast.LENGTH_LONG).show());
                return;
            }
            String sendErr = null;
            if (sendAfter) {
                // 优先点副屏上的"发送"按钮；找不到再注入回车
                if (!clickSendButton(displayId)) {
                    sendErr = ShizukuVirtualDisplayManager.pressEnter(displayId);
                }
            }
            final String finalSendErr = sendErr;
            mainHandler.post(() -> {
                if (finalSendErr != null) {
                    Toast.makeText(this, "文字已输入，但发送失败：" + finalSendErr, Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, sendAfter ? "已输入并发送" : "已输入", Toast.LENGTH_SHORT).show();
                }
            });
        }, "vd-input").start();
    }

    /** 无障碍直接写文本：追加进副屏焦点输入框，完全不经输入法。返回 null 成功。 */
    private String writeTextToFocusedEditable(int displayId, String text) {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null || !service.isEnabled()) return "无障碍服务未连上";
        StringBuilder diag = new StringBuilder();
        android.view.accessibility.AccessibilityNodeInfo node = findFocusedEditableNode(displayId, diag, true);
        if (node == null) return "没找到副屏输入框（" + diag + "）";
        try {
            CharSequence existing = node.getText();
            String merged = (existing == null ? "" : existing.toString()) + text;
            android.os.Bundle args = new android.os.Bundle();
            args.putCharSequence(
                    android.view.accessibility.AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, merged);
            if (node.performAction(android.view.accessibility.AccessibilityNodeInfo.ACTION_SET_TEXT, args)) return null;
            return "输入框拒绝写入";
        } catch (Throwable t) {
            return t.getMessage();
        } finally {
            node.recycle();
        }
    }

    /** 点副屏上的"发送"按钮（聊天场景），找不到返回 false。 */
    private boolean clickSendButton(int displayId) {
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null || !service.isEnabled()) return false;
        try {
            android.util.SparseArray<java.util.List<android.view.accessibility.AccessibilityWindowInfo>> all =
                    service.getWindowsOnAllDisplays();
            if (all == null) return false;
            java.util.List<android.view.accessibility.AccessibilityWindowInfo> windows = all.get(displayId);
            if (windows == null) return false;
            for (android.view.accessibility.AccessibilityWindowInfo window : windows) {
                android.view.accessibility.AccessibilityNodeInfo root = window.getRoot();
                if (root == null) continue;
                android.view.accessibility.AccessibilityNodeInfo send = findNodeWithText(root, "发送", 0);
                if (send != null) {
                    boolean ok = send.performAction(android.view.accessibility.AccessibilityNodeInfo.ACTION_CLICK);
                    send.recycle();
                    if (ok) return true;
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    /** 深度优先找文本为指定内容的可见节点。 */
    private static android.view.accessibility.AccessibilityNodeInfo findNodeWithText(
            android.view.accessibility.AccessibilityNodeInfo node, String text, int depth) {
        if (node == null || depth > 40) return null;
        CharSequence label = node.getText();
        if (label != null && text.contentEquals(label)) return node;
        for (int i = 0; i < node.getChildCount(); i++) {
            android.view.accessibility.AccessibilityNodeInfo child = node.getChild(i);
            if (child == null) continue;
            android.view.accessibility.AccessibilityNodeInfo found = findNodeWithText(child, text, depth + 1);
            if (found != null) return found;
        }
        return null;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 预览页退出后把帧监听交还悬浮窗（悬浮窗显示中时）
        if (MainApplication.getInstance().getService() != null
                && MainApplication.getInstance().getService().isVirtualFloatShowing()) {
            MainApplication.getInstance().getService().retakeVirtualFloatListener();
        }
        watchStopped = true;
        statusTickRunning = false;
        mainHandler.removeCallbacks(statusTick);
        // 直渲模式下先把输出切回 ImageReader（onSurfaceTextureDestroyed 可能先于/晚于本方法）
        switchBackToReader();
        if (session != null) session.setFrameListener(null);
        if (lastBitmap != null && !lastBitmap.isRecycled()) lastBitmap.recycle();
        lastBitmap = null;
    }
}
