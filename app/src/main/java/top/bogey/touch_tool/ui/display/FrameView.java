package top.bogey.touch_tool.ui.display;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * 只负责把一帧画面画出来。
 * 比 ImageView 省掉每帧创建 Drawable 的开销，配合硬件 Bitmap 是零拷贝直绘。
 *
 * 副屏状态栏叠加：私有虚拟屏上 SystemUI 不会画状态栏（它只画默认显示屏），
 * 应用按 inset 给状态栏留了位置但那里是空的。这里在显示层补一条真实时间/电量
 * 的状态栏——只画在控件上，不改画面位图，触摸坐标映射与图像识别截图都不受影响。
 */
public class FrameView extends View {
    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG);
    private final Rect src = new Rect();
    private final RectF dst = new RectF();
    private Bitmap frame;

    private final Paint barPaint = new Paint();
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final SimpleDateFormat clockFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
    private String clock = "";
    private int batteryPct = -1;
    private boolean showStatusBar = true;
    /** 副屏状态栏高度占副屏宽度的比例（按主屏 status_bar_height 推算）。 */
    private float statusBarRatio = 0.035f;

    public FrameView(Context context) {
        this(context, null);
    }

    public FrameView(Context context, AttributeSet attrs) {
        super(context, attrs);
        barPaint.setColor(0x66000000);
        textPaint.setColor(0xFFFFFFFF);
        textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        strokePaint.setColor(0xFFFFFFFF);
        strokePaint.setStyle(Paint.Style.STROKE);
        fillPaint.setColor(0xFFFFFFFF);
        try {
            int id = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            int barPx = id > 0 ? context.getResources().getDimensionPixelSize(id) : 0;
            int screenW = context.getResources().getDisplayMetrics().widthPixels;
            if (barPx > 0 && screenW > 0) statusBarRatio = barPx / (float) screenW;
        } catch (Throwable ignored) {
        }
    }

    public Bitmap getFrame() {
        return frame;
    }

    public void setFrame(Bitmap bitmap) {
        Bitmap old = this.frame;
        this.frame = bitmap;
        if (old != null && old != bitmap && !old.isRecycled()) {
            old.recycle();
        }
        invalidate();
    }

    public void setShowStatusBar(boolean show) {
        if (showStatusBar != show) {
            showStatusBar = show;
            invalidate();
        }
    }

    /** 由预览页秒级心跳喂进来：时间与电量变化才重绘，静止帧不产生额外绘制。 */
    public void setStatusBarInfo(String clockText, int batteryPercent) {
        boolean changed = false;
        if (clockText != null && !clockText.equals(clock)) {
            clock = clockText;
            changed = true;
        }
        if (batteryPercent != batteryPct) {
            batteryPct = batteryPercent;
            changed = true;
        }
        if (changed) invalidate();
    }

    /** 当前图片在控件内的显示矩形（fitCenter），用于坐标反算。 */
    public RectF imageRect() {
        RectF rect = new RectF(0, 0, getWidth(), getHeight());
        if (frame == null || getWidth() == 0 || frame.isRecycled()) return rect;
        float scale = Math.min(getWidth() / (float) frame.getWidth(), getHeight() / (float) frame.getHeight());
        float w = frame.getWidth() * scale;
        float h = frame.getHeight() * scale;
        float left = (getWidth() - w) / 2f;
        float top = (getHeight() - h) / 2f;
        return new RectF(left, top, left + w, top + h);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = frame;
        if (bitmap == null || bitmap.isRecycled()) return;
        src.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        dst.set(imageRect());
        canvas.drawBitmap(bitmap, src, dst, paint);
        if (showStatusBar) drawStatusBar(canvas, dst);
    }

    /** 在画面顶部画一条模拟状态栏：左侧时间，右侧电量。 */
    private void drawStatusBar(Canvas canvas, RectF imageRect) {
        float barH = imageRect.width() * statusBarRatio;
        if (barH < 8f) return;
        canvas.drawRect(imageRect.left, imageRect.top, imageRect.right, imageRect.top + barH, barPaint);
        float textSize = barH * 0.62f;
        textPaint.setTextSize(textSize);
        float pad = barH * 0.28f;
        float textY = imageRect.top + barH * 0.5f - (textPaint.ascent() + textPaint.descent()) / 2f;
        if (!clock.isEmpty()) {
            canvas.drawText(clock, imageRect.left + pad, textY, textPaint);
        }
        if (batteryPct >= 0) {
            String text = batteryPct + "%";
            float tw = textPaint.measureText(text);
            canvas.drawText(text, imageRect.right - pad - tw, textY, textPaint);
            // 简易电池图标
            float iconW = barH * 0.5f;
            float iconH = barH * 0.3f;
            float ix = imageRect.right - pad - tw - iconW - barH * 0.15f;
            float iy = imageRect.top + (barH - iconH) / 2f;
            strokePaint.setStrokeWidth(Math.max(1f, barH * 0.04f));
            canvas.drawRect(ix, iy, ix + iconW, iy + iconH, strokePaint);
            float fillW = iconW * Math.max(0f, Math.min(1f, batteryPct / 100f)) - strokePaint.getStrokeWidth();
            if (fillW > 0) {
                canvas.drawRect(ix + strokePaint.getStrokeWidth(), iy + strokePaint.getStrokeWidth(),
                        ix + strokePaint.getStrokeWidth() + fillW, iy + iconH - strokePaint.getStrokeWidth(), fillPaint);
            }
        }
    }
}
