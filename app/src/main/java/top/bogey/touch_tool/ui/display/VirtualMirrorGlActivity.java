package top.bogey.touch_tool.ui.display;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textview.MaterialTextView;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.service.display.MirrorDisplaySession;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/**
 * 虚拟屏直出预览：把 TextureView 的 SurfaceTexture 直接交给虚拟屏，
 * 系统渲染完由 TextureView 显示，不经过 Bitmap 拷贝，帧率接近 60。
 *
 * 代价：这块屏的生命周期跟着本页面，退出即销毁。
 */
public class VirtualMirrorGlActivity extends AppCompatActivity {
    private static final int WIDTH = 1080;
    private static final int HEIGHT = 1920;
    private static final int DPI = 320;

    private final MirrorDisplaySession session = new MirrorDisplaySession();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private TextureView textureView;
    private MaterialTextView statusView;
    private volatile int displayId = -1;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_virtual_mirror_gl);

        com.google.android.material.appbar.MaterialToolbar toolBar = findViewById(R.id.toolBar);
        toolBar.setNavigationOnClickListener(v -> finish());

        statusView = findViewById(R.id.txtStatus);
        textureView = findViewById(R.id.textureView);
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() {
            @Override
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
                // GPU 渲染目标必须是 SurfaceTexture，SurfaceView 的 Surface 不收虚拟屏的画面
                surfaceTexture.setDefaultBufferSize(WIDTH, HEIGHT);
                if (displayId <= 0) {
                    createDisplay(new Surface(surfaceTexture));
                }
            }

            @Override
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int width, int height) {
            }

            @Override
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                int id = displayId;
                displayId = -1;
                if (id > 0) {
                    new Thread(() -> ShizukuVirtualDisplayManager.closeDisplay(id), "vd-surface-stop").start();
                }
                return true;
            }

            @Override
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        });

        textureView.setOnTouchListener((v, event) -> {
            RectF rect = imageRect();
            float fx = (event.getX() - rect.left) / rect.width();
            float fy = (event.getY() - rect.top) / rect.height();
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN -> {
                    touchDown(fx, fy);
                    lastMoveTs = 0L;
                }
                case MotionEvent.ACTION_MOVE -> {
                    long now = System.currentTimeMillis();
                    // 节流，避免每个移动事件都走一次 binder
                    if (now - lastMoveTs >= 24L) {
                        lastMoveTs = now;
                        touchMove(fx, fy);
                    }
                }
                case MotionEvent.ACTION_UP -> touchUp(fx, fy);
                case MotionEvent.ACTION_CANCEL -> touchUp(fx, fy);
                default -> {
                }
            }
            return true;
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> sendKey(4));
        findViewById(R.id.btnEnter).setOnClickListener(v -> sendKey(66));
        findViewById(R.id.btnDelete).setOnClickListener(v -> sendKey(67));
        findViewById(R.id.btnPaste).setOnClickListener(v -> sendKey(279));
        findViewById(R.id.btnText).setOnClickListener(v -> promptText());
        findViewById(R.id.btnClose).setOnClickListener(v -> finish());
    }

    private void createDisplay(Surface surface) {
        statusView.setText("正在建屏（" + WIDTH + "×" + HEIGHT + "）…");
        new Thread(() -> {
            try {
                session.startWithSurface(WIDTH, HEIGHT, DPI, surface);
                displayId = session.getDisplayId();
                // 不自动拉起任何应用，避免被 ROM 忽略后开到主屏
                mainHandler.post(() -> statusView.setText("display #" + displayId + "　" + WIDTH + "×" + HEIGHT + "　直出"));
                mainHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || displayId <= 0) return;
                        long latency = ShizukuVirtualDisplayManager.getInputLatencyMs();
                        statusView.setText("display #" + displayId + "　" + WIDTH + "×" + HEIGHT
                                + "　直出　输入延迟 " + latency + "ms");
                        mainHandler.postDelayed(this, 1000L);
                    }
                }, 1000L);
            } catch (Throwable throwable) {
                mainHandler.post(() -> statusView.setText("失败：" + throwable.getMessage()));
            }
        }, "vd-gl-start").start();
    }

    private RectF imageRect() {
        RectF rect = new RectF(0, 0, textureView.getWidth(), textureView.getHeight());
        if (textureView.getWidth() == 0) return rect;
        float scale = Math.min(textureView.getWidth() / (float) WIDTH, textureView.getHeight() / (float) HEIGHT);
        float w = WIDTH * scale;
        float h = HEIGHT * scale;
        float left = (textureView.getWidth() - w) / 2f;
        float top = (textureView.getHeight() - h) / 2f;
        return new RectF(left, top, left + w, top + h);
    }

    private final java.util.concurrent.ExecutorService touchExecutor =
            java.util.concurrent.Executors.newSingleThreadExecutor(r -> new Thread(r, "vd-touch"));
    private long lastMoveTs = 0L;

    private int[] toDisplay(float fx, float fy) {
        return new int[]{
                Math.round(Math.max(0f, Math.min(1f, fx)) * WIDTH),
                Math.round(Math.max(0f, Math.min(1f, fy)) * HEIGHT)};
    }

    private void touchDown(float fx, float fy) {
        int id = displayId;
        if (id <= 0) return;
        int[] p = toDisplay(fx, fy);
        touchExecutor.execute(() -> ShizukuVirtualDisplayManager.touchDown(id, p[0], p[1]));
    }

    private void touchMove(float fx, float fy) {
        int id = displayId;
        if (id <= 0) return;
        int[] p = toDisplay(fx, fy);
        touchExecutor.execute(() -> ShizukuVirtualDisplayManager.touchMove(id, p[0], p[1]));
    }

    private void touchUp(float fx, float fy) {
        int id = displayId;
        if (id <= 0) return;
        int[] p = toDisplay(fx, fy);
        touchExecutor.execute(() -> ShizukuVirtualDisplayManager.touchUp(id, p[0], p[1]));
    }

    private void tap(float fx, float fy) {
        if (displayId <= 0) return;
        int x = Math.round(Math.max(0f, Math.min(1f, fx)) * WIDTH);
        int y = Math.round(Math.max(0f, Math.min(1f, fy)) * HEIGHT);
        ShizukuVirtualDisplayManager.async(this, (value, error) -> {
        }, () -> {
            ShizukuVirtualDisplayManager.tap(displayId, x, y);
            return null;
        });
    }

    private void sendKey(int keyCode) {
        int id = displayId;
        if (id <= 0) return;
        ShizukuVirtualDisplayManager.async(this, (value, error) -> {
        }, () -> {
            ShizukuVirtualDisplayManager.pressKey(id, keyCode);
            return null;
        });
    }

    private void promptText() {
        EditText editText = new EditText(this);
        editText.setInputType(InputType.TYPE_CLASS_TEXT);
        FrameLayout container = new FrameLayout(this);
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        container.setPadding(pad, pad, pad, 0);
        container.addView(editText);
        new MaterialAlertDialogBuilder(this)
                .setTitle("向副屏输入文字")
                .setView(container)
                .setPositiveButton("输入", (dialog, which) -> {
                    String text = editText.getText().toString();
                    if (text.isEmpty()) return;
                    ShizukuVirtualDisplayManager.async(this, (value, error) -> {
                        if (error != null) Toast.makeText(this, "输入失败：" + error, Toast.LENGTH_SHORT).show();
                    }, () -> {
                        ShizukuVirtualDisplayManager.inputText(getApplicationContext(), displayId, text);
                        return null;
                    });
                })
                .setNegativeButton("取消", null)
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        touchExecutor.shutdownNow();
        new Thread(() -> session.stop(), "vd-gl-stop").start();
    }
}
