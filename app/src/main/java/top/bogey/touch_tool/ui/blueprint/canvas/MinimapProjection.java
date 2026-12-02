package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;

/* JADX INFO: compiled from: MinimapOverlayRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007Jn\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e¨\u0006 "}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/MinimapProjection;", "", "<init>", "()V", "computeContentBitmapSize", "Ltop/bogey/touch_tool/ui/blueprint/canvas/MinimapProjection$ContentSize;", "allWidth", "", "allHeight", "maxBmpW", "", "maxBmpH", "formatScaleLabel", "", "scale", "isStaticCacheValid", "", "cachedRevision", "currentRevision", "cachedThemeVersion", "currentThemeVersion", "cachedContentW", "targetContentW", "cachedContentH", "targetContentH", "cachedAllLeft", "cachedAllTop", "cachedAllRight", "cachedAllBottom", "allBounds", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "ContentSize", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class MinimapProjection {
    public static final MinimapProjection INSTANCE = new MinimapProjection();

    /* JADX INFO: compiled from: MinimapOverlayRenderer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/MinimapProjection$ContentSize;", "", "width", "", "height", "<init>", "(II)V", "getWidth", "()I", "getHeight", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class ContentSize {
        final int height;
        final int width;

        public static /* synthetic */ ContentSize copy$default(ContentSize contentSize, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = contentSize.width;
            }
            if ((i3 & 2) != 0) {
                i2 = contentSize.height;
            }
            return contentSize.copy(i, i2);
        }

        

        

        public final ContentSize copy(int width, int height) {
            return new ContentSize(width, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContentSize)) {
                return false;
            }
            ContentSize contentSize = (ContentSize) other;
            return this.width == contentSize.width && this.height == contentSize.height;
        }

        public int hashCode() {
            return (Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height);
        }

        public String toString() {
            return "ContentSize(width=" + this.width + ", height=" + this.height + ")";
        }

        public ContentSize(int i, int i2) {
            this.width = i;
            this.height = i2;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }
    }

    MinimapProjection() {
    }

    public final ContentSize computeContentBitmapSize(float allWidth, float allHeight, int maxBmpW, int maxBmpH) {
        float fMax = Math.max(1.0f, allWidth);
        float fMax2 = Math.max(1.0f, allHeight);
        int iMax = Math.max(2, maxBmpW);
        int iMax2 = Math.max(2, maxBmpH);
        float fMin = Math.min(iMax / fMax, iMax2 / fMax2);
        return new ContentSize(RangesKt.coerceIn((int) Math.ceil(fMax * fMin), 2, iMax), RangesKt.coerceIn((int) Math.ceil(fMax2 * fMin), 2, iMax2));
    }

    public final String formatScaleLabel(float scale) {
        if (Math.abs(scale) > Float.MAX_VALUE || scale <= 0.0f) {
            scale = 1.0f;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.2fx", Arrays.copyOf(new Object[]{Float.valueOf(scale)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean isStaticCacheValid(int cachedRevision, int currentRevision, int cachedThemeVersion, int currentThemeVersion, int cachedContentW, int targetContentW, int cachedContentH, int targetContentH, float cachedAllLeft, float cachedAllTop, float cachedAllRight, float cachedAllBottom, BoxF allBounds) {
        Intrinsics.checkNotNullParameter(allBounds, "allBounds");
        return cachedRevision == currentRevision && cachedThemeVersion == currentThemeVersion && cachedContentW == targetContentW && cachedContentH == targetContentH && Math.abs(cachedAllLeft - allBounds.left) < 0.5f && Math.abs(cachedAllTop - allBounds.top) < 0.5f && Math.abs(cachedAllRight - allBounds.right) < 0.5f && Math.abs(cachedAllBottom - allBounds.bottom) < 0.5f;
    }
}
