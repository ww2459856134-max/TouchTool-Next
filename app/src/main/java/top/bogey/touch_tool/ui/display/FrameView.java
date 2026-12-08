package top.bogey.touch_tool.ui.display;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/**
 * 只负责把一帧画面画出来。
 * 比 ImageView 省掉每帧创建 Drawable 的开销，配合硬件 Bitmap 是零拷贝直绘。
 */
public class FrameView extends View {
    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG);
    private final Rect src = new Rect();
    private final RectF dst = new RectF();
    private Bitmap frame;

    public FrameView(Context context) {
        this(context, null);
    }

    public FrameView(Context context, AttributeSet attrs) {
        super(context, attrs);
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

    /** 当前图片在控件内的显示矩形（fitCenter 完整显示，不裁画面），用于坐标反算。 */
    public RectF imageRect() {
        RectF rect = new RectF(0, 0, getWidth(), getHeight());
        if (frame == null || getWidth() == 0 || frame.isRecycled()) return rect;
        // 完整显示：取 min 缩放比，整幅画面都可见，比例不一致时居中留边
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
    }
}
