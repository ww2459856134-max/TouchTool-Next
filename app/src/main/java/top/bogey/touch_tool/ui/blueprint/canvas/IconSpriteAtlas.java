package top.bogey.touch_tool.ui.blueprint.canvas;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconSpriteAtlas.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0003!\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u000f2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlas;", "", "<init>", "()V", "layout", "Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlasLayout;", "pages", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlas$AtlasPage;", "Lkotlin/collections/ArrayList;", "entries", "Landroid/util/SparseArray;", "Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlas$SpriteEntry;", "failedKeys", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "shieldPath", "Landroid/graphics/Path;", "shieldPaint", "Landroid/graphics/Paint;", "getOrRasterizeDrawable", "resId", "drawableProvider", "Lkotlin/Function0;", "Landroid/graphics/drawable/Drawable;", "getOrRasterizeShield", "isStroke", "", "ensurePage", "pageIndex", "release", "", "Companion", "SpriteEntry", "AtlasPage", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class IconSpriteAtlas {
    public static final int KEY_SHIELD_FILL = -1001;
    public static final int KEY_SHIELD_STROKE = -1002;
    final Paint shieldPaint;
    static final PorterDuffColorFilter WHITE_SRC_IN_FILTER = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    final IconSpriteAtlasLayout layout = new IconSpriteAtlasLayout();
    final ArrayList<AtlasPage> pages = new ArrayList<>(2);
    final SparseArray<SpriteEntry> entries = new SparseArray<>(64);
    final HashSet<Integer> failedKeys = new HashSet<>(8);
    final Path shieldPath = new Path();

    public IconSpriteAtlas() {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStrokeJoin(Paint.Join.MITER);
        this.shieldPaint = paint;
    }

    /* JADX INFO: compiled from: IconSpriteAtlas.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlas$SpriteEntry;", "", "bitmap", "Landroid/graphics/Bitmap;", "srcRect", "Landroid/graphics/Rect;", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getSrcRect", "()Landroid/graphics/Rect;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class SpriteEntry {
        final Bitmap bitmap;
        final Rect srcRect;

        public static /* synthetic */ SpriteEntry copy$default(SpriteEntry spriteEntry, Bitmap bitmap, Rect rect, int i, Object obj) {
            if ((i & 1) != 0) {
                bitmap = spriteEntry.bitmap;
            }
            if ((i & 2) != 0) {
                rect = spriteEntry.srcRect;
            }
            return spriteEntry.copy(bitmap, rect);
        }

        

        

        public final SpriteEntry copy(Bitmap bitmap, Rect srcRect) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(srcRect, "srcRect");
            return new SpriteEntry(bitmap, srcRect);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpriteEntry)) {
                return false;
            }
            SpriteEntry spriteEntry = (SpriteEntry) other;
            return Intrinsics.areEqual(this.bitmap, spriteEntry.bitmap) && Intrinsics.areEqual(this.srcRect, spriteEntry.srcRect);
        }

        public int hashCode() {
            return (this.bitmap.hashCode() * 31) + this.srcRect.hashCode();
        }

        public String toString() {
            return "SpriteEntry(bitmap=" + this.bitmap + ", srcRect=" + this.srcRect + ")";
        }

        public SpriteEntry(Bitmap bitmap, Rect srcRect) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(srcRect, "srcRect");
            this.bitmap = bitmap;
            this.srcRect = srcRect;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final Rect getSrcRect() {
            return this.srcRect;
        }
    }

    /* JADX INFO: compiled from: IconSpriteAtlas.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlas$AtlasPage;", "", "bitmap", "Landroid/graphics/Bitmap;", "canvas", "Landroid/graphics/Canvas;", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getCanvas", "()Landroid/graphics/Canvas;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    static final class AtlasPage {
        final Bitmap bitmap;
        final Canvas canvas;

        public AtlasPage(Bitmap bitmap, Canvas canvas) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.bitmap = bitmap;
            this.canvas = canvas;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final Canvas getCanvas() {
            return this.canvas;
        }
    }

    public final SpriteEntry getOrRasterizeDrawable(int resId, Function0<? extends Drawable> drawableProvider) {
        AtlasPage atlasPageEnsurePage;
        IconSpriteAtlasLayout.SlotAllocation slotAllocationAllocate;
        Intrinsics.checkNotNullParameter(drawableProvider, "drawableProvider");
        if (resId == 0 || this.failedKeys.contains(Integer.valueOf(resId))) {
            return null;
        }
        SpriteEntry spriteEntry = this.entries.get(resId);
        if (spriteEntry != null && !spriteEntry.getBitmap().isRecycled()) {
            return spriteEntry;
        }
        Drawable drawableInvoke = drawableProvider.invoke();
        if (drawableInvoke == null) {
            this.failedKeys.add(Integer.valueOf(resId));
            return null;
        }
        IconSpriteAtlasLayout.SlotAllocation slotAllocation = this.layout.get(resId);
        int pageIndex = slotAllocation != null ? slotAllocation.getPageIndex() : this.layout.nextPageIndex();
        if (pageIndex < 0 || (atlasPageEnsurePage = ensurePage(pageIndex)) == null || (slotAllocationAllocate = this.layout.allocate(resId)) == null) {
            return null;
        }
        ColorFilter colorFilter = drawableInvoke.getColorFilter();
        int alpha = drawableInvoke.getAlpha();
        try {
            try {
                drawableInvoke.setAlpha(255);
                drawableInvoke.setColorFilter(WHITE_SRC_IN_FILTER);
                drawableInvoke.setBounds(slotAllocationAllocate.getLeft(), slotAllocationAllocate.getTop(), slotAllocationAllocate.getRight(), slotAllocationAllocate.getBottom());
                drawableInvoke.draw(atlasPageEnsurePage.getCanvas());
                drawableInvoke.setColorFilter(colorFilter);
                drawableInvoke.setAlpha(alpha);
                SpriteEntry spriteEntry2 = new SpriteEntry(atlasPageEnsurePage.getBitmap(), new Rect(slotAllocationAllocate.getLeft(), slotAllocationAllocate.getTop(), slotAllocationAllocate.getRight(), slotAllocationAllocate.getBottom()));
                this.entries.put(resId, spriteEntry2);
                return spriteEntry2;
            } finally {
                drawableInvoke.setColorFilter(colorFilter);
                drawableInvoke.setAlpha(alpha);
            }
        } catch (Throwable unused) {
            this.failedKeys.add(Integer.valueOf(resId));
            return null;
        }
    }

    public final SpriteEntry getOrRasterizeShield(boolean isStroke) {
        AtlasPage atlasPageEnsurePage;
        IconSpriteAtlasLayout.SlotAllocation slotAllocationAllocate;
        int i = isStroke ? KEY_SHIELD_STROKE : KEY_SHIELD_FILL;
        if (this.failedKeys.contains(Integer.valueOf(i))) {
            return null;
        }
        SpriteEntry spriteEntry = this.entries.get(i);
        if (spriteEntry != null && !spriteEntry.getBitmap().isRecycled()) {
            return spriteEntry;
        }
        IconSpriteAtlasLayout.SlotAllocation slotAllocation = this.layout.get(i);
        int pageIndex = slotAllocation != null ? slotAllocation.getPageIndex() : this.layout.nextPageIndex();
        if (pageIndex < 0 || (atlasPageEnsurePage = ensurePage(pageIndex)) == null || (slotAllocationAllocate = this.layout.allocate(i)) == null) {
            return null;
        }
        float left = (slotAllocationAllocate.getLeft() + slotAllocationAllocate.getRight()) * 0.5f;
        float top2 = (slotAllocationAllocate.getTop() + slotAllocationAllocate.getBottom()) * 0.5f;
        this.shieldPath.rewind();
        float f = left - 42.666668f;
        float f2 = f + 20.148148f;
        float f3 = top2 - 42.666668f;
        this.shieldPath.moveTo(f2, f3);
        float f4 = left + 42.666668f;
        this.shieldPath.lineTo(f4 - 20.148148f, f3);
        float f5 = 20.148148f + f3;
        this.shieldPath.quadTo(f4, f3, f4, f5);
        float f6 = top2 + 42.666668f;
        float f7 = f6 - 40.296295f;
        this.shieldPath.lineTo(f4, f7);
        this.shieldPath.lineTo(f4 - 40.296295f, f6);
        this.shieldPath.lineTo(40.296295f + f, f6);
        this.shieldPath.lineTo(f, f7);
        this.shieldPath.lineTo(f, f5);
        this.shieldPath.quadTo(f, f3, f2, f3);
        this.shieldPath.close();
        this.shieldPaint.setStyle(isStroke ? Paint.Style.STROKE : Paint.Style.FILL);
        this.shieldPaint.setStrokeWidth(5.3333335f);
        atlasPageEnsurePage.getCanvas().drawPath(this.shieldPath, this.shieldPaint);
        SpriteEntry spriteEntry2 = new SpriteEntry(atlasPageEnsurePage.getBitmap(), new Rect(slotAllocationAllocate.getLeft(), slotAllocationAllocate.getTop(), slotAllocationAllocate.getRight(), slotAllocationAllocate.getBottom()));
        this.entries.put(i, spriteEntry2);
        return spriteEntry2;
    }

    final AtlasPage ensurePage(int pageIndex) {
        while (this.pages.size() <= pageIndex) {
            if (this.pages.size() >= 4) {
                return null;
            }
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1024, 1024, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNull(bitmapCreateBitmap);
                try {
                    bitmapCreateBitmap.setHasMipMap(true);
                } catch (Throwable unused) {
                }
                bitmapCreateBitmap.eraseColor(0);
                this.pages.add(new AtlasPage(bitmapCreateBitmap, new Canvas(bitmapCreateBitmap)));
            } catch (Throwable unused2) {
                return null;
            }
        }
        AtlasPage atlasPage = this.pages.get(pageIndex);
        Intrinsics.checkNotNullExpressionValue(atlasPage, "get(...)");
        AtlasPage atlasPage2 = atlasPage;
        if (atlasPage2.getBitmap().isRecycled()) {
            return null;
        }
        return atlasPage2;
    }

    public final void release() {
        this.entries.clear();
        this.pages.clear();
        this.layout.clear();
        this.failedKeys.clear();
    }
}
