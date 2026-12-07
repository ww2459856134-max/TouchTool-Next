package top.bogey.touch_tool.service.display;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import top.bogey.touch_tool.R;

/**
 * 副屏悬浮窗（方案A第一期）：把副屏画面缩成主屏上的可拖动小窗，
 * 复用直渲通道（TextureView SurfaceTexture + switchSurface）和触摸注入，
 * 主屏刷视频/聊天时副屏在角落飘着，点它直接操作副屏。
 * 标题栏双击（或点「—」）收成小球（只显示帧数），点小球展开。
 */
public class VirtualFloatService extends android.app.Service {
    private static final String TAG_DISPLAY_ID = "displayId";

    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private WindowManager windowManager;
    private View rootView;
    private TextureView texture;
    private TextView titleView;

    private int displayId = -1;
    private ShizukuVirtualDisplayManager.Session session;
    private SurfaceTexture previewTexture;
    private android.view.Surface previewSurface;
    private volatile boolean directRender = false;

    private boolean ballMode = false;
    private long lastTitleTap = 0L;
    private long lastMoveTs = 0L;

    /** 悬浮窗模式入口：无悬浮窗权限时跳系统设置并返回 false。 */
    public static boolean start(android.content.Context context, int displayId) {
        if (displayId <= 0) return false;
        if (!Settings.canDrawOverlays(context)) {
            Toast.makeText(context, "需要「显示在应用上层」权限，请在设置中授权 TouchTool", Toast.LENGTH_LONG).show();
            try {
                context.startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:" + context.getPackageName())));
            } catch (Exception ignored) {
            }
            return false;
        }
        Intent intent = new Intent(context, VirtualFloatService.class);
        intent.putExtra(TAG_DISPLAY_ID, displayId);
        context.startService(intent);
        return true;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        windowManager = getSystemService(WindowManager.class);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null || intent.getIntExtra(TAG_DISPLAY_ID, -1) <= 0) {
            stopSelf();
            return START_NOT_STICKY;
        }
        int id = intent.getIntExtra(TAG_DISPLAY_ID, -1);
        ShizukuVirtualDisplayManager.Session attached = ShizukuVirtualDisplayManager.getSession(id);
        if (attached == null) {
            Toast.makeText(this, "虚拟屏 #" + id + " 不存在或已关闭", Toast.LENGTH_SHORT).show();
            stopSelf();
            return START_NOT_STICKY;
        }
        if (rootView != null) detachSurface();
        displayId = id;
        session = attached;
        if (rootView == null) buildWindow();
        // 预览页 finish 时会把输出切回 ImageReader，稍等它收尾再切到悬浮窗，避免抢 Surface
        mainHandler.postDelayed(this::attachSurface, 600L);
        return START_NOT_STICKY;
    }

    @SuppressLint("InflateParams")
    private void buildWindow() {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams();
        params.type = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        params.format = PixelFormat.RGBA_8888;
        params.flags = WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL;
        params.gravity = Gravity.TOP | Gravity.START;
        int screenW = getResources().getDisplayMetrics().widthPixels;
        int screenH = getResources().getDisplayMetrics().heightPixels;
        int w = Math.round(screenW * 0.42f);
        int h = Math.round(w * (float) session.height / Math.max(1, session.width));
        params.width = w;
        params.height = h;
        params.x = screenW - w - 24;
        params.y = Math.round(screenH * 0.18f);

        rootView = android.view.LayoutInflater.from(this).inflate(R.layout.float_virtual_display, null);
        // 画面跟随卡片圆角裁剪（贴图参考样式：白色圆角窗口）
        rootView.setClipToOutline(true);
        texture = rootView.findViewById(R.id.textureFloat);
        titleView = rootView.findViewById(R.id.txtFloatTitle);

        texture.setSurfaceTextureListener(directRenderListener);
        texture.setOnTouchListener(this::handlePreviewTouch);

        bindDrag(rootView.findViewById(R.id.titleBar), true);
        bindDrag(rootView.findViewById(R.id.floatBall), false);
        bindResize(rootView.findViewById(R.id.btnResize));
        rootView.findViewById(R.id.btnMin).setOnClickListener(v -> setBallMode(true));

        rootView.findViewById(R.id.btnFBack).setOnClickListener(v -> pressKey(4));
        // 副屏没有系统桌面（MIUI 桌面单实例钉死主屏），主页打开自家副屏桌面
        rootView.findViewById(R.id.btnFHome).setOnClickListener(v -> new Thread(() -> ShizukuVirtualDisplayManager.run(
                "am start --display " + displayId + " -f 0x18000000 -n " + getPackageName()
                        + "/" + top.bogey.touch_tool.ui.display.VirtualHomeActivity.class.getName()
                        + " --ei displayId " + displayId), "vd-float-home").start());
        rootView.findViewById(R.id.btnFClose).setOnClickListener(v -> stopSelf());

        windowManager.addView(rootView, params);
        startStatusTick();
    }

    /** 收起/展开：小球模式隐藏完整窗口，只留圆形帧数球，窗口尺寸跟随切换。 */
    private void setBallMode(boolean toBall) {
        if (rootView == null) return;
        ballMode = toBall;
        rootView.findViewById(R.id.contentBox).setVisibility(toBall ? View.GONE : View.VISIBLE);
        View ball = rootView.findViewById(R.id.floatBall);
        ball.setVisibility(toBall ? View.VISIBLE : View.GONE);
        WindowManager.LayoutParams params = (WindowManager.LayoutParams) rootView.getLayoutParams();
        if (toBall) {
            params.width = WindowManager.LayoutParams.WRAP_CONTENT;
            params.height = WindowManager.LayoutParams.WRAP_CONTENT;
        } else {
            int screenW = getResources().getDisplayMetrics().widthPixels;
            int w = Math.round(screenW * 0.42f);
            params.width = w;
            params.height = Math.round(w * (float) session.height / Math.max(1, session.width));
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
     * 下限 120dp 宽，上限 92% 屏宽。画面 buffer 分辨率不变，只是缩放显示，
     * 触摸按视图实际尺寸线性映射，天然适配任意窗口大小。
     */
    private void bindResize(View handle) {
        handle.setOnTouchListener((v, event) -> {
            if (rootView == null) return false;
            WindowManager.LayoutParams params = (WindowManager.LayoutParams) rootView.getLayoutParams();
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN -> {
                    v.setTag(new float[]{event.getRawX(), event.getRawY(), params.width, params.height});
                    return true;
                }
                case MotionEvent.ACTION_MOVE -> {
                    float[] o = (float[]) v.getTag();
                    if (o == null) return false;
                    int screenW = getResources().getDisplayMetrics().widthPixels;
                    float ratio = (float) session.height / Math.max(1, session.width);
                    int w = Math.round(o[2] + event.getRawX() - o[0]);
                    int min = Math.round(getResources().getDisplayMetrics().density * 120);
                    int max = Math.round(screenW * 0.92f);
                    w = Math.max(min, Math.min(max, w));
                    int h = Math.round(w * ratio);
                    params.width = w;
                    params.height = h;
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
                titleView.setText("副屏#" + displayId + (directRender ? " 直渲 " : " ") + fps + " 帧");
                View ball = rootView.findViewById(R.id.floatBall);
                if (ball.getVisibility() == View.VISIBLE) ((TextView) ball).setText(String.valueOf(fps));
                mainHandler.postDelayed(this, 1000L);
            }
        }, 1000L);
    }

    private final TextureView.SurfaceTextureListener directRenderListener = new TextureView.SurfaceTextureListener() {
        @Override
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture st, int width, int height) {
            previewTexture = st;
            if (session != null) st.setDefaultBufferSize(session.width, session.height);
            attachSurface();
        }

        @Override
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture st, int width, int height) {
            if (session != null) st.setDefaultBufferSize(session.width, session.height);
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
        if (err == null) {
            directRender = true;
        } else {
            previewSurface.release();
            previewSurface = null;
            titleView.setText("直渲失败：" + err);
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
                long duration = st == null ? 999L : System.currentTimeMillis() - st[2];
                if (st != null && st[3] == 0 && duration < 400L) {
                    ShizukuVirtualDisplayManager.tap(id, x, y);
                } else {
                    ShizukuVirtualDisplayManager.touchUp(id, x, y);
                }
            }
        }
        return true;
    }

    private void pressKey(int keyCode) {
        int id = displayId;
        if (id <= 0) return;
        new Thread(() -> ShizukuVirtualDisplayManager.pressKey(id, keyCode), "vd-float-key").start();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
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

    @Override
    public android.os.IBinder onBind(Intent intent) {
        return null;
    }
}
