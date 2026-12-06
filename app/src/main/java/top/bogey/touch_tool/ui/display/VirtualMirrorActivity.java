package top.bogey.touch_tool.ui.display;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textview.MaterialTextView;

import top.bogey.touch_tool.R;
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

    private FrameView imageView;
    private MaterialTextView statusView;
    private MaterialTextView placeholder;
    private int frames = 0;
    private long fpsWindowStart = 0L;
    private int fps = 0;
    private Bitmap lastBitmap;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_virtual_mirror);

        com.google.android.material.appbar.MaterialToolbar toolBar = findViewById(R.id.toolBar);
        toolBar.setNavigationOnClickListener(v -> finish());

        imageView = findViewById(R.id.imgScreen);
        statusView = findViewById(R.id.txtStatus);
        placeholder = findViewById(R.id.txtPlaceholder);

        findViewById(R.id.btnTapCenter).setOnClickListener(v -> tap(0.5f, 0.5f));
        findViewById(R.id.btnClose).setOnClickListener(v -> {
            if (attachedDisplayId > 0) {
                new Thread(() -> ShizukuVirtualDisplayManager.closeDisplay(attachedDisplayId), "vd-stop").start();
            }
            mainHandler.postDelayed(this::finish, 300L);
        });

        imageView.setOnTouchListener((v, event) -> {
            RectF rect = currentImageRect();
            float fx = (event.getX() - rect.left) / rect.width();
            float fy = (event.getY() - rect.top) / rect.height();
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN -> {
                    touchDown(fx, fy);
                    lastMoveTs = 0L;
                }
                case MotionEvent.ACTION_MOVE -> {
                    long now = System.currentTimeMillis();
                    if (now - lastMoveTs >= 24L) {
                        lastMoveTs = now;
                        touchMove(fx, fy);
                    }
                }
                case MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> touchUp(fx, fy);
                default -> {
                }
            }
            return true;
        });

        startSession();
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
            mainHandler.post(() -> showFrame(bitmap));
        }

        @Override
        public void onError(String message) {
            mainHandler.post(() -> statusView.setText("失败：" + message));
        }
    };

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
                // 管理页为了缩略图把帧率压到 1fps，进预览要调回来
                session.setMaxFps(90);
                session.setFrameListener(frameListener);
                statusView.setText("已附着副屏 #" + displayId + "，等待画面…");
                // 副屏静止时系统不出新帧，先立即显示缓存的最近一帧，避免一直"等待画面"
                android.graphics.Bitmap cached = session.getLastFrame();
                if (cached != null) {
                    showFrame(cached);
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
                session.setMaxFps(90);
                session.setFrameListener(frameListener);
                // 不再自动拉起应用：ActivityOptions 被 ROM 忽略时会把应用开到主屏，
                // 表现为“一打开就跳到设置页”。改为提示用户从管理页启动应用。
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
        imageView.setFrame(bitmap);
        placeholder.setVisibility(android.view.View.GONE);

        frames++;
        long now = System.currentTimeMillis();
        if (fpsWindowStart == 0L) fpsWindowStart = now;
        if (now - fpsWindowStart >= 1000L) {
            fps = (int) (frames * 1000L / (now - fpsWindowStart));
            frames = 0;
            fpsWindowStart = now;
        }
        statusView.setText("display #" + attachedDisplayId + "　" + displayWidth + "×" + displayHeight
                + "　" + fps + " fps　帧 " + session.getFrameCount());
    }

    /** ImageView 里图片实际占据的矩形（fitCenter）。 */
    private RectF currentImageRect() {
        RectF rect = new RectF(0, 0, imageView.getWidth(), imageView.getHeight());
        if (lastBitmap == null || imageView.getWidth() == 0) return rect;
        float scale = Math.min(imageView.getWidth() / (float) lastBitmap.getWidth(),
                imageView.getHeight() / (float) lastBitmap.getHeight());
        float w = lastBitmap.getWidth() * scale;
        float h = lastBitmap.getHeight() * scale;
        float left = (imageView.getWidth() - w) / 2f;
        float top = (imageView.getHeight() - h) / 2f;
        return new RectF(left, top, left + w, top + h);
    }

    private final java.util.concurrent.ExecutorService touchExecutor =
            java.util.concurrent.Executors.newSingleThreadExecutor(r -> new Thread(r, "vd-touch-img"));
    private long lastMoveTs = 0L;

    private int[] toDisplay(float fx, float fy) {
        return new int[]{
                Math.round(Math.max(0f, Math.min(1f, fx)) * displayWidth),
                Math.round(Math.max(0f, Math.min(1f, fy)) * displayHeight)};
    }

    private void touchDown(float fx, float fy) {
        int id = attachedDisplayId;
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
        touchExecutor.execute(() -> ShizukuVirtualDisplayManager.touchUp(id, p[0], p[1]));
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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (session != null) session.setFrameListener(null);
        if (lastBitmap != null && !lastBitmap.isRecycled()) lastBitmap.recycle();
        lastBitmap = null;
    }
}
