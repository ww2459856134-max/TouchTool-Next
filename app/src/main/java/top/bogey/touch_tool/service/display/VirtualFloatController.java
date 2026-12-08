package top.bogey.touch_tool.service.display;

import android.annotation.SuppressLint;
import android.graphics.PixelFormat;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import top.bogey.touch_tool.MainApplication;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.service.MainAccessibilityService;

/**
 * 副屏悬浮窗（贴图样式）：挂在无障碍服务的 TYPE_ACCESSIBILITY_OVERLAY 上，
 * 与自动化 App 的「贴图到屏幕上」同一实现——免「显示在应用上层」权限、层级更高。
 * 白色圆角卡片，右上角收起/关闭，可拖动、右下角拉伸调大小，收起为帧数小球。
 */
public class VirtualFloatController {
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private final MainAccessibilityService service;
    private WindowManager windowManager;
    private View rootView;
    private TextureView texture;

    private int displayId = -1;
    private ShizukuVirtualDisplayManager.Session session;
    private SurfaceTexture previewTexture;
    private android.view.Surface previewSurface;
    private volatile boolean directRender = false;

    private boolean ballMode = false;
    private long lastTitleTap = 0L;
    private long lastMoveTs = 0L;
    /** 把手外延区：窗口右/下侧留白，缩放弧挂在外面不遮挡画面 */
    private int overhang = 0;

    public VirtualFloatController(MainAccessibilityService service) {
        this.service = service;
        windowManager = service.getSystemService(WindowManager.class);
    }

    /** 显示悬浮窗：依赖无障碍服务（贴图通道），未开启时提示并返回 false。 */
    public static boolean show(int displayId) {
        if (displayId <= 0) return false;
        MainAccessibilityService service = MainApplication.getInstance().getService();
        if (service == null) {
            Toast.makeText(MainApplication.getInstance(), "需要先开启无障碍服务（贴图悬浮窗走无障碍通道）", Toast.LENGTH_LONG).show();
            return false;
        }
        service.showVirtualFloat(displayId);
        return true;
    }

    public void attach(int displayId) {
        ShizukuVirtualDisplayManager.Session attached = ShizukuVirtualDisplayManager.getSession(displayId);
        if (attached == null) {
            Toast.makeText(service, "虚拟屏 #" + displayId + " 不存在或已关闭", Toast.LENGTH_SHORT).show();
            return;
        }
        if (rootView != null) detachSurface();
        this.displayId = displayId;
        session = attached;
        if (rootView == null) buildWindow();
        // 预览页 finish 时会把输出切回 ImageReader，稍等它收尾再切到悬浮窗，避免抢 Surface
        mainHandler.postDelayed(this::attachSurface, 600L);
    }

    public void dismiss() {
        mainHandler.removeCallbacksAndMessages(null);
        try {
            detachSurface();
        } catch (Exception ignored) {
        }
        if (rootView != null && windowManager != null) {
            try {
                windowManager.removeView(rootView);
            } catch (Exception ignored) {
            }
            rootView = null;
        }
        session = null;
        displayId = -1;
    }

    @SuppressLint("InflateParams")
    private void buildWindow() {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams();
        // 贴图通道：无障碍 overlay，免悬浮窗权限，层级高于普通应用窗口
        params.type = WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY;
        params.format = PixelFormat.RGBA_8888;
        // NOT_FOCUSABLE：不抢主屏焦点，否则会拦截外面手机的输入法弹起；
        // NOT_TOUCH_MODAL：窗口外触摸透传给主屏
        params.flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                | WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL;
        params.gravity = Gravity.TOP | Gravity.START;
        int screenW = service.getResources().getDisplayMetrics().widthPixels;
        int screenH = service.getResources().getDisplayMetrics().heightPixels;
        overhang = Math.round(service.getResources().getDisplayMetrics().density * 24);
        int w = Math.round(screenW * 0.42f);
        int h = Math.round(w * (float) session.height / Math.max(1, session.width));
        // 窗口总尺寸 = 画面 + 右/下外延（缩放弧挂在外面）；
        // 高度必须补上标题栏 36dp——否则 TextureView 高度被压缩，宽高比偏离副屏比例，
        // 触摸纵向映射整体偏移（表现为点击全部点错位置）
        params.width = w + overhang;
        params.height = h + overhang + titleBarPx();
        params.x = screenW - w - overhang - 24;
        params.y = Math.round(screenH * 0.18f);

        rootView = android.view.LayoutInflater.from(service).inflate(R.layout.float_virtual_display, null);
        applyOverhang(rootView);
        // 圆角裁剪必须挂在带圆角背景的卡片层（rootView 无背景是矩形轮廓，
        // 挂在根上时画面会把底部两个圆角盖成方角）
        rootView.findViewById(R.id.contentBox).setClipToOutline(true);
        texture = rootView.findViewById(R.id.textureFloat);

        texture.setSurfaceTextureListener(directRenderListener);
        texture.setOnTouchListener(this::handlePreviewTouch);

        bindDrag(rootView.findViewById(R.id.titleBar), true);
        bindDrag(rootView.findViewById(R.id.floatBall), false);
        bindResize(rootView.findViewById(R.id.btnResize));
        rootView.findViewById(R.id.btnMin).setOnClickListener(v -> setBallMode(true));

        rootView.findViewById(R.id.btnFBack).setOnClickListener(v -> pressKey(4));
        // 副屏没有系统桌面（MIUI 桌面单实例钉死主屏），主页打开自家副屏桌面
        rootView.findViewById(R.id.btnFHome).setOnClickListener(v -> new Thread(() -> ShizukuVirtualDisplayManager.run(
                "am start --display " + displayId + " -f 0x18000000 -n " + service.getPackageName()
                        + "/" + top.bogey.touch_tool.ui.display.VirtualHomeActivity.class.getName()
                        + " --ei displayId " + displayId), "vd-float-home").start());
        rootView.findViewById(R.id.btnFClose).setOnClickListener(v -> service.hideVirtualFloat());

        windowManager.addView(rootView, params);
        startStatusTick();
    }

    /** 右/下留白外延：画面缩在左上，缩放弧悬在右下角画面外。 */
    private void applyOverhang(View root) {
        root.setPadding(0, 0, overhang, overhang);
    }

    /** 标题栏高度像素值（与布局 titleBar 36dp 保持一致）。 */
    private int titleBarPx() {
        return Math.round(service.getResources().getDisplayMetrics().density * 36);
    }

    /** 收起/展开：小球模式隐藏完整窗口，只留圆形帧数球，窗口尺寸跟随切换。 */
    private void setBallMode(boolean toBall) {
        if (rootView == null) return;
        ballMode = toBall;
        rootView.findViewById(R.id.contentBox).setVisibility(toBall ? View.GONE : View.VISIBLE);
        View ball = rootView.findViewById(R.id.floatBall);
        ball.setVisibility(toBall ? View.VISIBLE : View.GONE);
        View resize = rootView.findViewById(R.id.btnResize);
        resize.setVisibility(toBall ? View.GONE : View.VISIBLE);
        WindowManager.LayoutParams params = (WindowManager.LayoutParams) rootView.getLayoutParams();
        if (toBall) {
            rootView.setPadding(0, 0, 0, 0);
            params.width = WindowManager.LayoutParams.WRAP_CONTENT;
            params.height = WindowManager.LayoutParams.WRAP_CONTENT;
        } else {
            applyOverhang(rootView);
            int screenW = service.getResources().getDisplayMetrics().widthPixels;
            int w = Math.round(screenW * 0.42f);
            // 同 buildWindow：高度补标题栏，保证 TextureView 宽高比 = 副屏比例
            params.width = w + overhang;
            params.height = Math.round(w * (float) session.height / Math.max(1, session.width)) + overhang + titleBarPx();
        }
        windowManager.updateViewLayout(rootView, params);
    }

    /**
     * 拖动 + 点击判别：位移小于阈值视为点击。
     * 标题栏连点两次（300ms 内）收起成小球；小球点击展开完整窗口。
     */
    private void bindDrag(View view, boolean isTitleBar) {
        view.setOnTouchListener((v, event) -> {
            if (rootView == null) return false;
            WindowManager.LayoutParams params = (WindowManager.LayoutParams) rootView.getLayoutParams();
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN -> {
                    v.setTag(new float[]{event.getRawX(), event.getRawY(), params.x, params.y, 0});
                    return true;
                }
                case MotionEvent.ACTION_MOVE -> {
                    float[] o = (float[]) v.getTag();
                    if (o == null) return false;
                    int nx = Math.round(o[2] + event.getRawX() - o[0]);
                    int ny = Math.round(o[3] + event.getRawY() - o[1]);
                    int ddx = nx - params.x, ddy = ny - params.y;
                    if (ddx * ddx + ddy * ddy > 25) o[4] = 1;
                    params.x = nx;
                    params.y = ny;
                    windowManager.updateViewLayout(rootView, params);
                    return true;
                }
                case MotionEvent.ACTION_UP -> {
                    float[] o = (float[]) v.getTag();
                    v.setTag(null);
                    if (o != null && o[4] == 0) {
                        long now = System.currentTimeMillis();
                        if (isTitleBar) {
                            if (now - lastTitleTap < 300L) {
                                setBallMode(true);
                                lastTitleTap = 0L;
                            } else {
                                lastTitleTap = now;
                            }
                        } else if (ballMode) {
                            setBallMode(false);
                        }
                    }
                    return true;
                }
                default -> {
                    return false;
                }
            }
        });
    }

    /**
     * 右下角拉伸调大小：按住把手拖拽改变窗口宽高，高按副屏比例联动（保持比例不失真）。
     * 画面 buffer 分辨率不变，只是缩放显示，触摸按视图实际尺寸线性映射，天然适配任意大小。
     */
    private void bindResize(View handle) {
        handle.setOnTouchListener((v, event) -> {
            if (rootView == null) return false;
            WindowManager.LayoutParams params = (WindowManager.LayoutParams) rootView.getLayoutParams();
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN -> {
                    // 记录按下时手指位置、窗口尺寸、窗口左上角屏幕坐标（缩放固定点）
                    int[] loc = new int[2];
                    rootView.getLocationOnScreen(loc);
                    v.setTag(new float[]{event.getRawX(), event.getRawY(), params.width, params.height, loc[0], loc[1]});
                    return true;
                }
                case MotionEvent.ACTION_MOVE -> {
                    float[] o = (float[]) v.getTag();
                    if (o == null) return false;
                    // 对角缩放：以窗口左上角为固定点，按手指到固定点的距离比例缩放，
                    // 任意方向拖动都跟手（等价 Windows 窗口角拖拽手感）
                    float d0 = (float) Math.hypot(o[0] - o[4], o[1] - o[5]);
                    float d1 = (float) Math.hypot(event.getRawX() - o[4], event.getRawY() - o[5]);
                    if (d0 < 1f) d0 = 1f;
                    float scale = d1 / d0;
                    int screenW = service.getResources().getDisplayMetrics().widthPixels;
                    int minTotal = Math.round(service.getResources().getDisplayMetrics().density * 120) + overhang + titleBarPx();
                    int maxTotal = Math.round(screenW * 0.92f) + overhang + titleBarPx();
                    // 对画面部分（扣除标题栏与外延）等比缩放，标题栏高度固定不缩
                    int totalW = Math.round((o[2] - overhang) * scale) + overhang;
                    int totalH = Math.round((o[3] - overhang - titleBarPx()) * scale) + overhang + titleBarPx();
                    totalW = Math.max(minTotal, Math.min(maxTotal, totalW));
                    params.width = totalW;
                    params.height = totalH;
                    windowManager.updateViewLayout(rootView, params);
                    return true;
                }
                case MotionEvent.ACTION_UP -> {
                    v.setTag(null);
                    return true;
                }
                default -> {
                    return false;
                }
            }
        });
    }

    private void startStatusTick() {
        mainHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (rootView == null || displayId <= 0) return;
                Long frames = ShizukuVirtualDisplayManager.frameCounts().get(displayId);
                int fps = frames == null ? 0 : frames.intValue();
                View ball = rootView.findViewById(R.id.floatBall);
                if (ball.getVisibility() == View.VISIBLE) {
                    // 帧数 + 最近注入状态：点击无效时可一眼看出注入层是否成功
                    Boolean upOk = ShizukuVirtualDisplayManager.lastUpOk;
                    String diag = upOk == null ? "" : (upOk ? " ✓" : " ✗注入");
                    ((TextView) ball).setText(fps + diag);
                }
                mainHandler.postDelayed(this, 1000L);
            }
        }, 1000L);
    }

    private final TextureView.SurfaceTextureListener directRenderListener = new TextureView.SurfaceTextureListener() {
        @Override
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture st, int width, int height) {
            previewTexture = st;
            if (session != null) {
                // AQ3：画质档位——流畅档 buffer 减半，省电帧率优先
                int bw = session.width, bh = session.height;
                if (!top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_PREVIEW_HQ.get()) {
                    bw = Math.max(320, session.width / 2);
                    bh = Math.max(320, session.height / 2);
                }
                st.setDefaultBufferSize(bw, bh);
            }
            attachSurface();
        }

        @Override
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture st, int width, int height) {
            if (session != null) {
                // AQ3：画质档位——流畅档 buffer 减半，省电帧率优先
                int bw = session.width, bh = session.height;
                if (!top.bogey.touch_tool.bean.save.setting.SettingSaver.VD_PREVIEW_HQ.get()) {
                    bw = Math.max(320, session.width / 2);
                    bh = Math.max(320, session.height / 2);
                }
                st.setDefaultBufferSize(bw, bh);
            }
        }

        @Override
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture st) {
            detachSurface();
            return true;
        }

        @Override
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture st) { }
    };

    /** 把虚拟屏输出切到悬浮窗的 SurfaceTexture。 */
    private void attachSurface() {
        if (session == null || previewTexture == null || previewSurface != null) return;
        previewSurface = new android.view.Surface(previewTexture);
        String err = session.mirror.switchSurface(previewSurface);
        // C2 修复：switchSurface 成功返回空串（非 null），只判 null 会把成功当失败——
        // release 掉刚切换成功的 Surface 且误报错误（与预览页 switchToPreview 判断一致）
        if (err == null || err.isEmpty()) {
            directRender = true;
        } else {
            previewSurface.release();
            previewSurface = null;
            Toast.makeText(service, "悬浮窗直渲失败：" + err, Toast.LENGTH_LONG).show();
        }
    }

    /** 释放悬浮窗画面：切回 ImageReader 通道，虚拟屏继续在后台跑。 */
    private void detachSurface() {
        if (session == null) return;
        if (directRender) {
            android.view.Surface reader = session.mirror.getReaderSurface();
            if (reader != null) session.mirror.switchSurface(reader);
            directRender = false;
        }
        if (previewSurface != null) {
            previewSurface.release();
            previewSurface = null;
        }
    }

    /** 预览触摸：线性映射到副屏坐标，点按/滑动自动判别，走注入通道。 */
    private boolean handlePreviewTouch(View v, MotionEvent event) {
        int id = displayId;
        if (id <= 0 || session == null) return false;
        float fx = event.getX() / Math.max(1, v.getWidth());
        float fy = event.getY() / Math.max(1, v.getHeight());
        int x = Math.round(Math.max(0f, Math.min(1f, fx)) * session.width);
        int y = Math.round(Math.max(0f, Math.min(1f, fy)) * session.height);
        // 横屏副屏 MIUI 会旋转显示，注入需按副屏实际 rotation 换算成物理坐标
        int[] m = ShizukuVirtualDisplayManager.mapRotation(id, x, y, session.width, session.height);
        x = m[0];
        y = m[1];
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN -> {
                v.setTag(new int[]{x, y, (int) System.currentTimeMillis(), 0});
                ShizukuVirtualDisplayManager.touchDown(id, x, y);
            }
            case MotionEvent.ACTION_MOVE -> {
                int[] st = (int[]) v.getTag();
                if (st == null) return false;
                int dx = x - st[0], dy = y - st[1];
                if (dx * dx + dy * dy > 40) st[3] = 1;
                long now = System.currentTimeMillis();
                if (now - lastMoveTs < 8L) return true; // ~120fps 注入节流
                lastMoveTs = now;
                ShizukuVirtualDisplayManager.touchMove(id, x, y);
            }
            case MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                int[] st = (int[]) v.getTag();
                v.setTag(null);
                // C1 修复：ACTION_DOWN 时已经 touchDown 注入过按下，
                // 点击只需抬起收尾——再调 tap() 会二次注入 down+up，副屏收到双击
                ShizukuVirtualDisplayManager.touchUp(id, x, y);
            }
        }
        return true;
    }

    private void pressKey(int keyCode) {
        int id = displayId;
        if (id <= 0) return;
        new Thread(() -> ShizukuVirtualDisplayManager.pressKey(id, keyCode), "vd-float-key").start();
    }
}
