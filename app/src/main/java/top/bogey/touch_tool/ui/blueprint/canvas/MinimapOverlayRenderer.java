package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;
import top.bogey.touch_tool.ui.blueprint.engine.Camera2D;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.utils.DisplayUtil;

/* JADX INFO: compiled from: MinimapOverlayRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010=\u001a\u00020!2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\tJ.\u0010@\u001a\u00020A2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\t2\u0006\u0010B\u001a\u00020\t2\u0006\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020EJ8\u0010F\u001a\u00020A2\u0006\u0010G\u001a\u00020-2\u0006\u0010B\u001a\u00020\t2\u0006\u0010C\u001a\u00020\t2\u0006\u0010H\u001a\u00020I2\u0006\u0010D\u001a\u00020E2\b\b\u0002\u0010J\u001a\u00020!J \u0010K\u001a\u00020A2\u0006\u0010G\u001a\u00020-2\u0006\u0010L\u001a\u00020\t2\u0006\u0010J\u001a\u00020!H\u0002J\"\u0010M\u001a\u0004\u0018\u00010+2\u0006\u0010N\u001a\u00020/2\u0006\u0010O\u001a\u00020/2\u0006\u0010H\u001a\u00020IH\u0002JP\u0010P\u001a\u00020A2\u0006\u0010Q\u001a\u00020-2\u0006\u0010R\u001a\u00020\t2\u0006\u0010S\u001a\u00020\t2\u0006\u0010T\u001a\u00020\t2\u0006\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020\t2\u0006\u0010W\u001a\u00020\t2\u0006\u0010X\u001a\u00020!2\u0006\u0010H\u001a\u00020IH\u0002J\u0006\u0010Y\u001a\u00020AR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0012\u0010&\u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/MinimapOverlayRenderer;", "", "context", "Landroid/content/Context;", "palette", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintThemePalette;", "<init>", "(Landroid/content/Context;Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintThemePalette;)V", "mapWidthPx", "", "mapHeightPx", "marginRightPx", "marginBottomPortraitPx", "marginBottomLandscapePx", "cornerRadius", "contentPad", "scaleBadgeTextSize", "scaleBadgePadX", "scaleBadgePadY", "scaleBadgeMargin", "scaleBadgeRadius", "panelRect", "Landroid/graphics/RectF;", "scaleBadgeRect", "allBounds", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "unionBounds", "viewportWorld", "tempRect", "cachedSrcRect", "Landroid/graphics/Rect;", "cardsDstRect", "visible", "", "getVisible", "()Z", "setVisible", "(Z)V", "lastFrameCacheHit", "mapScale", "mapOriginX", "mapOriginY", "cachedBitmap", "Landroid/graphics/Bitmap;", "cachedCanvas", "Landroid/graphics/Canvas;", "cachedBitmapW", "", "cachedBitmapH", "cachedContentW", "cachedContentH", "cachedRevision", "cachedThemeVersion", "cachedAllLeft", "cachedAllTop", "cachedAllRight", "cachedAllBottom", "cachedScalePercent", "cachedScaleLabel", "", "cachedScaleTextWidth", "hitTest", "sx", "sy", "panCameraToScreenPoint", "", "viewW", "viewH", "camera", "Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;", "draw", "canvas", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "isTileMode", "drawScaleBadge", "scale", "ensureStaticCardsLayer", "availBmpW", "availBmpH", "drawStaticCardsToCanvas", "targetCanvas", "originX", "originY", "scaleX", "scaleY", "maxX", "maxY", "clampToBounds", "release", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class MinimapOverlayRenderer {
    final BoxF allBounds;
    float cachedAllBottom;
    float cachedAllLeft;
    float cachedAllRight;
    float cachedAllTop;
    Bitmap cachedBitmap;
    int cachedBitmapH;
    int cachedBitmapW;
    Canvas cachedCanvas;
    int cachedContentH;
    int cachedContentW;
    int cachedRevision;
    String cachedScaleLabel;
    int cachedScalePercent;
    float cachedScaleTextWidth;
    final Rect cachedSrcRect;
    int cachedThemeVersion;
    final RectF cardsDstRect;
    final float contentPad;
    final float cornerRadius;
    public boolean lastFrameCacheHit;
    final float mapHeightPx;
    float mapOriginX;
    float mapOriginY;
    float mapScale;
    final float mapWidthPx;
    final float marginBottomLandscapePx;
    final float marginBottomPortraitPx;
    final float marginRightPx;
    final BlueprintThemePalette palette;
    final RectF panelRect;
    final float scaleBadgeMargin;
    final float scaleBadgePadX;
    final float scaleBadgePadY;
    final float scaleBadgeRadius;
    final RectF scaleBadgeRect;
    final float scaleBadgeTextSize;
    final RectF tempRect;
    final BoxF unionBounds;
    final BoxF viewportWorld;
    boolean visible;

    public MinimapOverlayRenderer(Context context, BlueprintThemePalette palette) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(palette, "palette");
        this.palette = palette;
        this.mapWidthPx = DisplayUtil.dp2px(context, 132.0f);
        this.mapHeightPx = DisplayUtil.dp2px(context, 88.0f);
        this.marginRightPx = DisplayUtil.dp2px(context, 12.0f);
        this.marginBottomPortraitPx = DisplayUtil.dp2px(context, 112.0f);
        this.marginBottomLandscapePx = DisplayUtil.dp2px(context, 84.0f);
        this.cornerRadius = DisplayUtil.dp2px(context, 10.0f);
        this.contentPad = DisplayUtil.dp2px(context, 6.0f);
        this.scaleBadgeTextSize = DisplayUtil.dp2px(context, 9.5f);
        this.scaleBadgePadX = DisplayUtil.dp2px(context, 4.0f);
        this.scaleBadgePadY = DisplayUtil.dp2px(context, 1.5f);
        this.scaleBadgeMargin = DisplayUtil.dp2px(context, 4.0f);
        this.scaleBadgeRadius = DisplayUtil.dp2px(context, 4.0f);
        this.panelRect = new RectF();
        this.scaleBadgeRect = new RectF();
        this.allBounds = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.unionBounds = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.viewportWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.tempRect = new RectF();
        this.cachedSrcRect = new Rect();
        this.cardsDstRect = new RectF();
        this.visible = true;
        this.mapScale = 1.0f;
        this.cachedRevision = -1;
        this.cachedThemeVersion = -1;
        this.cachedScalePercent = -1;
        this.cachedScaleLabel = "";
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }

    public final boolean hitTest(float sx, float sy) {
        return this.visible && !this.panelRect.isEmpty() && this.panelRect.contains(sx, sy);
    }

    public final void panCameraToScreenPoint(float sx, float sy, float viewW, float viewH, Camera2D camera) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        if (this.panelRect.isEmpty() || this.mapScale <= 0.0f) {
            return;
        }
        float fCoerceIn = RangesKt.coerceIn(sx, this.panelRect.left + this.contentPad, this.panelRect.right - this.contentPad);
        float fCoerceIn2 = RangesKt.coerceIn(sy, this.panelRect.top + this.contentPad, this.panelRect.bottom - this.contentPad);
        float f = fCoerceIn - this.mapOriginX;
        float f2 = this.mapScale;
        float f3 = (fCoerceIn2 - this.mapOriginY) / f2;
        camera.tx = (viewW * 0.5f) - ((f / f2) * camera.scale);
        camera.ty = (viewH * 0.5f) - (f3 * camera.scale);
    }

    public static /* synthetic */ void draw$default(MinimapOverlayRenderer minimapOverlayRenderer, Canvas canvas, float f, float f2, BlueprintScene blueprintScene, Camera2D camera2D, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        minimapOverlayRenderer.draw(canvas, f, f2, blueprintScene, camera2D, z);
    }

    public final void draw(Canvas canvas, float viewW, float viewH, BlueprintScene scene, Camera2D camera, boolean isTileMode) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(camera, "camera");
        if (!this.visible || viewW <= 0.0f || viewH <= 0.0f || (scene.regularNodes.isEmpty() && scene.memoNodes.isEmpty())) {
            this.panelRect.setEmpty();
            return;
        }
        float f = viewH >= viewW ? this.marginBottomPortraitPx : this.marginBottomLandscapePx;
        float f2 = viewW - this.marginRightPx;
        float f3 = viewH - f;
        float f4 = f2 - this.mapWidthPx;
        float f5 = f3 - this.mapHeightPx;
        if (f4 < 0.0f || f5 < 0.0f) {
            this.panelRect.setEmpty();
            return;
        }
        this.panelRect.set(f4, f5, f2, f3);
        this.palette.fillPaint.setColor(this.palette.colorSurface);
        this.palette.fillPaint.setAlpha(215);
        RectF rectF = this.panelRect;
        float f6 = this.cornerRadius;
        canvas.drawRoundRect(rectF, f6, f6, this.palette.fillPaint);
        this.palette.fillPaint.setAlpha(255);
        this.palette.strokePaint.setColor(this.palette.colorOutlineVariant);
        this.palette.strokePaint.setAlpha(180);
        this.palette.strokePaint.setStrokeWidth(2.0f);
        RectF rectF2 = this.panelRect;
        float f7 = this.cornerRadius;
        canvas.drawRoundRect(rectF2, f7, f7, this.palette.strokePaint);
        this.palette.strokePaint.setAlpha(255);
        scene.computeAllCardsBounds(this.allBounds);
        if (this.allBounds.isEmpty()) {
            return;
        }
        camera.fillViewportWorldRect(viewW, viewH, this.viewportWorld);
        this.unionBounds.set(this.allBounds);
        this.unionBounds.union(this.viewportWorld);
        if (this.unionBounds.isEmpty()) {
            return;
        }
        float fMax = Math.max(1.0f, this.mapWidthPx - (this.contentPad * 2.0f));
        float fMax2 = Math.max(1.0f, this.mapHeightPx - (this.contentPad * 2.0f));
        this.mapScale = Math.min(fMax / Math.max(1.0f, this.unionBounds.getWidth()), fMax2 / Math.max(1.0f, this.unionBounds.getHeight()));
        float width = this.unionBounds.getWidth() * this.mapScale;
        float height = this.unionBounds.getHeight() * this.mapScale;
        this.mapOriginX = ((this.contentPad + f4) + ((fMax - width) * 0.5f)) - (this.unionBounds.left * this.mapScale);
        this.mapOriginY = ((this.contentPad + f5) + ((fMax2 - height) * 0.5f)) - (this.unionBounds.top * this.mapScale);
        canvas.save();
        canvas.clipRect(f4 + 2.0f, f5 + 2.0f, f2 - 2.0f, f3 - 2.0f);
        Bitmap bitmapEnsureStaticCardsLayer = ensureStaticCardsLayer(RangesKt.coerceAtLeast((int) Math.ceil(fMax), 2), RangesKt.coerceAtLeast((int) Math.ceil(fMax2), 2), scene);
        if (bitmapEnsureStaticCardsLayer != null && !bitmapEnsureStaticCardsLayer.isRecycled() && this.cachedContentW > 0 && this.cachedContentH > 0) {
            this.cardsDstRect.set(this.mapOriginX + (this.allBounds.left * this.mapScale), this.mapOriginY + (this.allBounds.top * this.mapScale), this.mapOriginX + ((this.allBounds.left + Math.max(1.0f, this.allBounds.getWidth())) * this.mapScale), this.mapOriginY + ((this.allBounds.top + Math.max(1.0f, this.allBounds.getHeight())) * this.mapScale));
            canvas.drawBitmap(bitmapEnsureStaticCardsLayer, this.cachedSrcRect, this.cardsDstRect, this.palette.minimapBitmapPaint);
        } else {
            this.lastFrameCacheHit = false;
            float f8 = this.mapOriginX;
            float f9 = this.mapOriginY;
            float f10 = this.mapScale;
            drawStaticCardsToCanvas(canvas, f8, f9, f10, f10, 0.0f, 0.0f, false, scene);
        }
        this.tempRect.set(this.mapOriginX + (this.viewportWorld.left * this.mapScale), this.mapOriginY + (this.viewportWorld.top * this.mapScale), this.mapOriginX + (this.viewportWorld.right * this.mapScale), this.mapOriginY + (this.viewportWorld.bottom * this.mapScale));
        this.palette.fillPaint.setColor(this.palette.colorPrimary);
        this.palette.fillPaint.setAlpha(32);
        canvas.drawRect(this.tempRect, this.palette.fillPaint);
        this.palette.fillPaint.setAlpha(255);
        this.palette.strokePaint.setColor(this.palette.colorPrimary);
        this.palette.strokePaint.setStrokeWidth(2.5f);
        canvas.drawRect(this.tempRect, this.palette.strokePaint);
        canvas.restore();
        drawScaleBadge(canvas, camera.scale, isTileMode);
    }

    final void drawScaleBadge(Canvas canvas, float scale, boolean isTileMode) {
        TextPaint textPaint = this.palette.rightTextPaint;
        textPaint.setTextSize(this.scaleBadgeTextSize);
        int iRoundToInt = MathKt.roundToInt(100.0f * scale);
        if (iRoundToInt != this.cachedScalePercent || this.cachedScaleLabel.length() == 0) {
            this.cachedScalePercent = iRoundToInt;
            String scaleLabel = MinimapProjection.INSTANCE.formatScaleLabel(scale);
            this.cachedScaleLabel = scaleLabel;
            this.cachedScaleTextWidth = textPaint.measureText(scaleLabel);
        }
        float fDescent = textPaint.descent() - textPaint.ascent();
        float f = this.cachedScaleTextWidth + (this.scaleBadgePadX * 2.0f);
        float f2 = fDescent + (this.scaleBadgePadY * 2.0f);
        float f3 = this.panelRect.right - this.scaleBadgeMargin;
        float f4 = this.panelRect.bottom - this.scaleBadgeMargin;
        float f5 = f3 - f;
        float f6 = f4 - f2;
        if (f5 < this.panelRect.left || f6 < this.panelRect.top) {
            return;
        }
        this.scaleBadgeRect.set(f5, f6, f3, f4);
        this.palette.fillPaint.setColor(this.palette.colorSurface);
        this.palette.fillPaint.setAlpha(145);
        RectF rectF = this.scaleBadgeRect;
        float f7 = this.scaleBadgeRadius;
        canvas.drawRoundRect(rectF, f7, f7, this.palette.fillPaint);
        this.palette.fillPaint.setAlpha(255);
        BlueprintThemePalette blueprintThemePalette = this.palette;
        textPaint.setColor(isTileMode ? blueprintThemePalette.colorPrimary : blueprintThemePalette.colorOnSurfaceVariant);
        textPaint.setAlpha(isTileMode ? 195 : 155);
        canvas.drawText(this.cachedScaleLabel, this.scaleBadgeRect.right - this.scaleBadgePadX, this.scaleBadgeRect.centerY() - ((textPaint.ascent() + textPaint.descent()) * 0.5f), textPaint);
        textPaint.setAlpha(255);
    }

    final Bitmap ensureStaticCardsLayer(int availBmpW, int availBmpH, BlueprintScene scene) {
        Bitmap bitmapCreateBitmap = this.cachedBitmap;
        if (bitmapCreateBitmap == null || bitmapCreateBitmap.isRecycled() || this.cachedBitmapW != availBmpW || this.cachedBitmapH != availBmpH) {
            if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                bitmapCreateBitmap.recycle();
            }
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(availBmpW, availBmpH, Bitmap.Config.ARGB_8888);
                this.cachedBitmap = bitmapCreateBitmap;
                this.cachedCanvas = new Canvas(bitmapCreateBitmap);
                this.cachedBitmapW = availBmpW;
                this.cachedBitmapH = availBmpH;
                this.cachedRevision = -1;
            } catch (Throwable unused) {
                this.cachedBitmap = null;
                this.cachedCanvas = null;
                this.cachedBitmapW = 0;
                this.cachedBitmapH = 0;
                return null;
            }
        }
        Bitmap bitmap = bitmapCreateBitmap;
        MinimapProjection.ContentSize contentSizeComputeContentBitmapSize = MinimapProjection.INSTANCE.computeContentBitmapSize(this.allBounds.getWidth(), this.allBounds.getHeight(), availBmpW, availBmpH);
        boolean zIsStaticCacheValid = MinimapProjection.INSTANCE.isStaticCacheValid(this.cachedRevision, scene.minimapRevision, this.cachedThemeVersion, this.palette.themeVersion, this.cachedContentW, contentSizeComputeContentBitmapSize.getWidth(), this.cachedContentH, contentSizeComputeContentBitmapSize.getHeight(), this.cachedAllLeft, this.cachedAllTop, this.cachedAllRight, this.cachedAllBottom, this.allBounds);
        this.lastFrameCacheHit = zIsStaticCacheValid;
        if (!zIsStaticCacheValid) {
            Canvas canvas = this.cachedCanvas;
            if (canvas == null) {
                return null;
            }
            bitmap.eraseColor(0);
            float fMax = Math.max(1.0f, this.allBounds.getWidth());
            float fMax2 = Math.max(1.0f, this.allBounds.getHeight());
            float width = contentSizeComputeContentBitmapSize.getWidth() / fMax;
            float height = contentSizeComputeContentBitmapSize.getHeight() / fMax2;
            drawStaticCardsToCanvas(canvas, (-this.allBounds.left) * width, (-this.allBounds.top) * height, width, height, contentSizeComputeContentBitmapSize.getWidth(), contentSizeComputeContentBitmapSize.getHeight(), true, scene);
            this.cachedSrcRect.set(0, 0, contentSizeComputeContentBitmapSize.getWidth(), contentSizeComputeContentBitmapSize.getHeight());
            this.cachedContentW = contentSizeComputeContentBitmapSize.getWidth();
            this.cachedContentH = contentSizeComputeContentBitmapSize.getHeight();
            this.cachedRevision = scene.minimapRevision;
            this.cachedThemeVersion = this.palette.themeVersion;
            this.cachedAllLeft = this.allBounds.left;
            this.cachedAllTop = this.allBounds.top;
            this.cachedAllRight = this.allBounds.right;
            this.cachedAllBottom = this.allBounds.bottom;
        }
        return bitmap;
    }

    final void drawStaticCardsToCanvas(Canvas targetCanvas, float originX, float originY, float scaleX, float scaleY, float maxX, float maxY, boolean clampToBounds, BlueprintScene scene) {
        int i;
        int size = scene.memoNodes.size();
        for (int i2 = 0; i2 < size; i2++) {
            CardNode cardNode = scene.memoNodes.get(i2);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            float f = originX + (cardNode2.worldRect.left * scaleX);
            float f2 = originY + (cardNode2.worldRect.top * scaleY);
            float fMin = originX + (cardNode2.worldRect.right * scaleX);
            float fMin2 = originY + (cardNode2.worldRect.bottom * scaleY);
            if (clampToBounds) {
                fMin = Math.min(maxX, fMin);
                fMin2 = Math.min(maxY, fMin2);
            }
            this.tempRect.set(f, f2, fMin, fMin2);
            this.palette.fillPaint.setColor(this.palette.colorPrimaryVariant);
            this.palette.fillPaint.setAlpha(55);
            targetCanvas.drawRect(this.tempRect, this.palette.fillPaint);
        }
        int size2 = scene.regularNodes.size();
        for (int i3 = 0; i3 < size2; i3++) {
            CardNode cardNode3 = scene.regularNodes.get(i3);
            Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
            CardNode cardNode4 = cardNode3;
            float fMax = originX + (cardNode4.worldRect.left * scaleX);
            float fMax2 = originY + (cardNode4.worldRect.top * scaleY);
            float fMax3 = Math.max(fMax + 2.0f, originX + (cardNode4.worldRect.right * scaleX));
            float fMax4 = Math.max(2.0f + fMax2, originY + (cardNode4.worldRect.bottom * scaleY));
            if (clampToBounds) {
                fMax3 = Math.min(maxX, fMax3);
                fMax4 = Math.min(maxY, fMax4);
                fMax = Math.max(0.0f, Math.min(fMax, Math.max(0.0f, fMax3 - 1.5f)));
                fMax2 = Math.max(0.0f, Math.min(fMax2, Math.max(0.0f, fMax4 - 1.5f)));
            }
            this.tempRect.set(fMax, fMax2, fMax3, fMax4);
            Paint paint = this.palette.fillPaint;
            if (cardNode4.errorSeverity >= 3) {
                i = this.palette.colorError;
            } else {
                i = cardNode4.selected ? this.palette.colorPrimary : this.palette.colorOnSurfaceVariant;
            }
            paint.setColor(i);
            this.palette.fillPaint.setAlpha((cardNode4.selected || cardNode4.errorSeverity >= 3) ? 220 : 150);
            targetCanvas.drawRect(this.tempRect, this.palette.fillPaint);
        }
        this.palette.fillPaint.setAlpha(255);
    }

    public final void release() {
        this.cachedCanvas = null;
        Bitmap bitmap = this.cachedBitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        this.cachedBitmap = null;
        this.cachedBitmapW = 0;
        this.cachedBitmapH = 0;
        this.cachedContentW = 0;
        this.cachedContentH = 0;
        this.cachedRevision = -1;
        this.cachedThemeVersion = -1;
    }
}
