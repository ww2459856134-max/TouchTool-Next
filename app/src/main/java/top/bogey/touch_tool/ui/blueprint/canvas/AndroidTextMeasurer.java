package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Typeface;
import android.text.TextPaint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.ui.blueprint.engine.TextMeasurer;

/* JADX INFO: compiled from: BlueprintThemePalette.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/AndroidTextMeasurer;", "Ltop/bogey/touch_tool/ui/blueprint/engine/TextMeasurer;", "<init>", "()V", "measurePaint", "Landroid/text/TextPaint;", "measureWidth", "", "text", "", "textSizePx", "bold", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class AndroidTextMeasurer implements TextMeasurer {
    final TextPaint measurePaint = new TextPaint(1);

    /** 按 (字号, 粗体) 分桶缓存测量结果；同名文本在大量卡片间复用，命中率很高。 */
    private final java.util.HashMap<Long, android.util.LruCache<String, Float>> widthCaches = new java.util.HashMap<>();

    @Override // top.bogey.touch_tool.ui.blueprint.engine.TextMeasurer
    public float measureWidth(String text, float textSizePx, boolean bold) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return 0.0f;
        }
        long bucketKey = (((long) Float.floatToIntBits(textSizePx)) << 1) | (bold ? 1L : 0L);
        android.util.LruCache<String, Float> cache = this.widthCaches.get(bucketKey);
        if (cache == null) {
            // 防止字号种类过多导致桶无限增长
            if (this.widthCaches.size() > 24) {
                this.widthCaches.clear();
            }
            cache = new android.util.LruCache<>(2048);
            this.widthCaches.put(bucketKey, cache);
        }
        Float cached = cache.get(text);
        if (cached != null) {
            return cached;
        }
        this.measurePaint.setTextSize(textSizePx);
        this.measurePaint.setTypeface(bold ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        float width = this.measurePaint.measureText(text);
        cache.put(text, width);
        return width;
    }
}
