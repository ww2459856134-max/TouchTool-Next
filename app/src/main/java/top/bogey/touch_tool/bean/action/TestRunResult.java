package top.bogey.touch_tool.bean.action;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/**
 * 单卡试跑结果：带命中框标注的截图副本 + 分数/耗时/阈值建议。
 */
public class TestRunResult {
    public final Bitmap annotated;
    public final boolean hit;
    public final int score;
    public final int threshold;
    public final long costMs;
    // Q3 阈值建议（历史分数分布），-1 表示无建议
    public final int suggestThreshold;

    public TestRunResult(Bitmap annotated, boolean hit, int score, int threshold, long costMs, int suggestThreshold) {
        this.annotated = annotated;
        this.hit = hit;
        this.score = score;
        this.threshold = threshold;
        this.costMs = costMs;
        this.suggestThreshold = suggestThreshold;
    }

    /**
     * 截图上画标注框（命中绿框 / 未命中红框），返回副本，不动原图。
     * rect 为 null 时只复制不画框。
     */
    public static TestRunResult build(Bitmap frame, Rect rect, int score, int threshold, long costMs, int suggestThreshold) {
        Bitmap annotated = frame.copy(Bitmap.Config.ARGB_8888, true);
        if (rect != null && !rect.isEmpty() && annotated != null) {
            Canvas canvas = new Canvas(annotated);
            Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(Math.max(3, annotated.getWidth() / 250));
            paint.setColor(score >= threshold ? 0xFF2ECC40 : 0xFFFF4136);
            canvas.drawRect(rect, paint);
        }
        return new TestRunResult(annotated, rect != null && score >= threshold, score, threshold, costMs, suggestThreshold);
    }
}
