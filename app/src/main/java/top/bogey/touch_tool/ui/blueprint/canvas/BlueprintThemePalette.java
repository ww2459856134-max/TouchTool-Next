package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseArray;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import top.bogey.touch_tool.bean.pin.PinInfo;
import top.bogey.touch_tool.bean.pin.pin_objects.PinSubType;
import top.bogey.touch_tool.bean.pin.pin_objects.PinType;
import top.bogey.touch_tool.ui.blueprint.engine.PinColorKeyUtil;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;
import top.bogey.touch_tool.utils.DisplayUtil;

/* JADX INFO: compiled from: BlueprintThemePalette.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010;\u001a\u00020<2\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010=\u001a\u00020<2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0007H\u0007J\u0010\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020BH\u0007J\u0018\u0010C\u001a\u0004\u0018\u00010)2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\u0007J\u0018\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\u0007J\b\u0010G\u001a\u0004\u0018\u00010FJ\b\u0010H\u001a\u0004\u0018\u00010FJ\u0006\u0010I\u001a\u00020<J\u0016\u0010J\u001a\u00020!2\u0006\u0010K\u001a\u00020\u001e2\u0006\u0010L\u001a\u00020!J\u0018\u0010M\u001a\u00020+2\b\b\u0001\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u0007R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070%j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020+0%j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020+`&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0002078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0002078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0002078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0002078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintThemePalette;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "themeVersion", "", "colorSurface", "colorSurfaceVariant", "colorSecondaryContainer", "colorPrimary", "colorPrimaryVariant", "colorOnPrimary", "colorOnSurface", "colorOnSurfaceVariant", "colorPrimaryInverse", "colorSecondary", "colorOutline", "colorOutlineVariant", "colorSurfaceContainerHighest", "colorPrimaryContainer", "colorOnPrimaryContainer", "colorError", "colorOnError", "colorTertiary", "colorOnTertiary", "selectedPinMul", "selectedPinAdd", "valueAreaMinLabel", "", "valueAreaMaxLabel", "cachedValueAreaHintSize", "", "cachedMinLabelWidth", "cachedMaxLabelWidth", "pinColorTable", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "iconCache", "Landroid/util/SparseArray;", "Landroid/graphics/drawable/Drawable;", "iconTintFilterCache", "Landroid/graphics/PorterDuffColorFilter;", "spriteAtlas", "Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlas;", "iconBitmapPaint", "Landroid/graphics/Paint;", "minimapBitmapPaint", "tileBitmapPaint", "gridPaint", "linkPaint", "fillPaint", "strokePaint", "titleTextPaint", "Landroid/text/TextPaint;", "bodyTextPaint", "centerTextPaint", "rightTextPaint", "refresh", "", "prewarmCommonIcons", "resolveKeyColor", "colorKey", "resolvePinLineColor", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "getIconDrawable", "resId", "getIconSprite", "Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlas$SpriteEntry;", "getShieldFillSprite", "getShieldStrokeSprite", "releaseSpriteAtlas", "getValueAreaHintWidth", "hint", "hintSizePx", "getIconTintFilter", "tint", "alpha", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintThemePalette {
    public final TextPaint bodyTextPaint;
    float cachedMaxLabelWidth;
    float cachedMinLabelWidth;
    float cachedValueAreaHintSize;
    public final TextPaint centerTextPaint;
    public int colorError;
    public int colorOnError;
    public int colorOnPrimary;
    public int colorOnPrimaryContainer;
    public int colorOnSurface;
    public int colorOnSurfaceVariant;
    public int colorOnTertiary;
    public int colorOutline;
    public int colorOutlineVariant;
    public int colorPrimary;
    public int colorPrimaryContainer;
    public int colorPrimaryInverse;
    public int colorPrimaryVariant;
    public int colorSecondary;
    public int colorSecondaryContainer;
    public int colorSurface;
    public int colorSurfaceContainerHighest;
    public int colorSurfaceVariant;
    public int colorTertiary;
    public final Paint fillPaint;
    public final Paint gridPaint;
    public final Paint iconBitmapPaint;
    final SparseArray<Drawable> iconCache;
    final HashMap<Integer, PorterDuffColorFilter> iconTintFilterCache;
    public final Paint linkPaint;
    public final Paint minimapBitmapPaint;
    final HashMap<Integer, Integer> pinColorTable;
    public final TextPaint rightTextPaint;
    public int selectedPinAdd;
    public int selectedPinMul;
    final IconSpriteAtlas spriteAtlas;
    public final Paint strokePaint;
    public int themeVersion;
    public final Paint tileBitmapPaint;
    public final TextPaint titleTextPaint;
    public String valueAreaMaxLabel;
    public String valueAreaMinLabel;

    public BlueprintThemePalette(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorSurface = -1;
        this.colorSurfaceVariant = -3355444;
        this.colorSecondaryContainer = -3355444;
        this.colorPrimary = -16776961;
        this.colorPrimaryVariant = -16776961;
        this.colorOnPrimary = -1;
        this.colorOnSurface = ViewCompat.MEASURED_STATE_MASK;
        this.colorOnSurfaceVariant = -12303292;
        this.colorPrimaryInverse = -7829368;
        this.colorSecondary = -7829368;
        this.colorOutline = -7829368;
        this.colorOutlineVariant = -7829368;
        this.colorSurfaceContainerHighest = -3355444;
        this.colorPrimaryContainer = -3355444;
        this.colorOnPrimaryContainer = ViewCompat.MEASURED_STATE_MASK;
        this.colorError = SupportMenu.CATEGORY_MASK;
        this.colorOnError = -1;
        this.colorTertiary = -256;
        this.colorOnTertiary = ViewCompat.MEASURED_STATE_MASK;
        this.selectedPinMul = -1;
        this.selectedPinAdd = -14540254;
        this.valueAreaMinLabel = "最小";
        this.valueAreaMaxLabel = "最大";
        this.cachedValueAreaHintSize = -1.0f;
        this.pinColorTable = new HashMap<>(64);
        this.iconCache = new SparseArray<>(48);
        this.iconTintFilterCache = new HashMap<>(32);
        this.spriteAtlas = new IconSpriteAtlas();
        this.iconBitmapPaint = new Paint(3);
        this.minimapBitmapPaint = new Paint(2);
        this.tileBitmapPaint = new Paint(2);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        this.gridPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.linkPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.fillPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.STROKE);
        this.strokePaint = paint4;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(Typeface.DEFAULT);
        this.titleTextPaint = textPaint;
        this.bodyTextPaint = new TextPaint(1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTextAlign(Paint.Align.CENTER);
        this.centerTextPaint = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        textPaint3.setTextAlign(Paint.Align.RIGHT);
        this.rightTextPaint = textPaint3;
        refresh(context);
    }

    public final void refresh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.themeVersion++;
        this.colorSurface = DisplayUtil.getAttrColor(context, R.attr.colorSurface);
        this.colorSurfaceVariant = DisplayUtil.getAttrColor(context, R.attr.colorSurfaceVariant);
        this.colorSecondaryContainer = DisplayUtil.getAttrColor(context, R.attr.colorSecondaryContainer);
        this.colorPrimary = DisplayUtil.getAttrColor(context, androidx.appcompat.R.attr.colorPrimary);
        this.colorPrimaryVariant = DisplayUtil.getAttrColor(context, R.attr.colorPrimaryVariant);
        this.colorOnPrimary = DisplayUtil.getAttrColor(context, R.attr.colorOnPrimary);
        this.colorOnSurface = DisplayUtil.getAttrColor(context, R.attr.colorOnSurface);
        this.colorOnSurfaceVariant = DisplayUtil.getAttrColor(context, R.attr.colorOnSurfaceVariant);
        this.colorPrimaryInverse = DisplayUtil.getAttrColor(context, R.attr.colorPrimaryInverse);
        this.colorSecondary = DisplayUtil.getAttrColor(context, R.attr.colorSecondary);
        this.colorOutlineVariant = DisplayUtil.getAttrColor(context, R.attr.colorOutlineVariant);
        int attrColor = DisplayUtil.getAttrColor(context, R.attr.colorOutline);
        if (attrColor == 0) {
            attrColor = this.colorOutlineVariant;
        }
        this.colorOutline = attrColor;
        int attrColor2 = DisplayUtil.getAttrColor(context, R.attr.colorSurfaceContainerHighest);
        if (attrColor2 == 0) {
            attrColor2 = this.colorSurfaceVariant;
        }
        this.colorSurfaceContainerHighest = attrColor2;
        int attrColor3 = DisplayUtil.getAttrColor(context, R.attr.colorPrimaryContainer);
        if (attrColor3 == 0) {
            attrColor3 = this.colorSecondaryContainer;
        }
        this.colorPrimaryContainer = attrColor3;
        int attrColor4 = DisplayUtil.getAttrColor(context, R.attr.colorOnPrimaryContainer);
        if (attrColor4 == 0) {
            attrColor4 = this.colorOnSurface;
        }
        this.colorOnPrimaryContainer = attrColor4;
        this.colorError = DisplayUtil.getAttrColor(context, androidx.appcompat.R.attr.colorError);
        this.colorOnError = DisplayUtil.getAttrColor(context, R.attr.colorOnError);
        this.colorTertiary = DisplayUtil.getAttrColor(context, R.attr.colorTertiary);
        this.colorOnTertiary = DisplayUtil.getAttrColor(context, R.attr.colorOnTertiary);
        this.selectedPinMul = context.getColor(top.bogey.touch_tool.R.color.SelectedPinMul);
        this.selectedPinAdd = context.getColor(top.bogey.touch_tool.R.color.SelectedPinAdd);
        this.valueAreaMinLabel = context.getString(top.bogey.touch_tool.R.string.pin_value_area_min);
        this.valueAreaMaxLabel = context.getString(top.bogey.touch_tool.R.string.pin_value_area_max);
        this.cachedValueAreaHintSize = -1.0f;
        this.gridPaint.setColor(this.colorPrimaryVariant);
        this.gridPaint.setAlpha(50);
        this.pinColorTable.clear();
        PinType[] pinTypeArrValues = PinType.values();
        PinSubType[] pinSubTypeArrValues = PinSubType.values();
        int length = pinTypeArrValues.length;
        for (int i = 0; i < length; i++) {
            int length2 = pinSubTypeArrValues.length;
            for (int i2 = 0; i2 < length2; i2++) {
                PinInfo pinInfo = PinInfo.getPinInfo(pinTypeArrValues[i], pinSubTypeArrValues[i2]);
                if (pinInfo != null) {
                    this.pinColorTable.put(Integer.valueOf(PinColorKeyUtil.INSTANCE.pack(pinTypeArrValues[i], pinSubTypeArrValues[i2])), Integer.valueOf(pinInfo.getColor(context)));
                }
            }
        }
        this.iconCache.clear();
        this.iconTintFilterCache.clear();
        prewarmCommonIcons(context);
    }

    final void prewarmCommonIcons(Context context) {
        int[] iArr = {top.bogey.touch_tool.R.drawable.icon_edit, top.bogey.touch_tool.R.drawable.icon_visibility, top.bogey.touch_tool.R.drawable.icon_visibility_off, top.bogey.touch_tool.R.drawable.icon_symptoms, top.bogey.touch_tool.R.drawable.icon_my_location, top.bogey.touch_tool.R.drawable.icon_play_arrow, top.bogey.touch_tool.R.drawable.icon_lock, top.bogey.touch_tool.R.drawable.icon_lock_open, top.bogey.touch_tool.R.drawable.icon_content_copy, top.bogey.touch_tool.R.drawable.icon_copy, top.bogey.touch_tool.R.drawable.icon_content_paste, top.bogey.touch_tool.R.drawable.icon_delete, top.bogey.touch_tool.R.drawable.icon_settings, top.bogey.touch_tool.R.drawable.icon_add, top.bogey.touch_tool.R.drawable.icon_remove, top.bogey.touch_tool.R.drawable.icon_graph_2, top.bogey.touch_tool.R.drawable.icon_drag_pan, top.bogey.touch_tool.R.drawable.icon_line_curve, top.bogey.touch_tool.R.drawable.icon_area, top.bogey.touch_tool.R.drawable.icon_palette, top.bogey.touch_tool.R.drawable.icon_image, top.bogey.touch_tool.R.drawable.icon_gesture, top.bogey.touch_tool.R.drawable.icon_apps, top.bogey.touch_tool.R.drawable.icon_star, top.bogey.touch_tool.R.drawable.icon_keyboard_arrow_down, top.bogey.touch_tool.R.drawable.icon_data_array, top.bogey.touch_tool.R.drawable.icon_output, top.bogey.touch_tool.R.drawable.icon_tag, top.bogey.touch_tool.R.drawable.icon_link, top.bogey.touch_tool.R.drawable.icon_widgets};
        for (int i = 0; i < 30; i++) {
            getIconSprite(context, iArr[i]);
        }
        getShieldFillSprite();
        getShieldStrokeSprite();
    }

    public final int resolveKeyColor(int colorKey) {
        Integer num;
        if (colorKey == -1 || (num = this.pinColorTable.get(Integer.valueOf(colorKey))) == null) {
            return -7829368;
        }
        return num.intValue();
    }

    public final int resolvePinLineColor(PinNode pinNode) {
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        if (pinNode.pinColorKey == -1) {
            return -7829368;
        }
        if (pinNode.secondaryColorKey != -1) {
            return DisplayUtil.blendColor(resolveKeyColor(pinNode.pinColorKey), resolveKeyColor(pinNode.secondaryColorKey), 0.7f);
        }
        return resolveKeyColor(pinNode.pinColorKey);
    }

    public final Drawable getIconDrawable(Context context, int resId) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (resId == 0) {
            return null;
        }
        Drawable drawable = this.iconCache.get(resId);
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = AppCompatResources.getDrawable(context, resId);
        Drawable drawableMutate = drawable2 != null ? drawable2.mutate() : null;
        if (drawableMutate != null) {
            this.iconCache.put(resId, drawableMutate);
        }
        return drawableMutate;
    }

    public final IconSpriteAtlas.SpriteEntry getIconSprite(Context context, int resId) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.spriteAtlas.getOrRasterizeDrawable(resId, new BlueprintThemePalette$$ExternalSyntheticLambda0(this, context, resId));
    }

    public final IconSpriteAtlas.SpriteEntry getShieldFillSprite() {
        return this.spriteAtlas.getOrRasterizeShield(false);
    }

    public final IconSpriteAtlas.SpriteEntry getShieldStrokeSprite() {
        return this.spriteAtlas.getOrRasterizeShield(true);
    }

    public final void releaseSpriteAtlas() {
        this.spriteAtlas.release();
    }

    public final float getValueAreaHintWidth(String hint, float hintSizePx) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (this.cachedValueAreaHintSize != hintSizePx) {
            this.cachedValueAreaHintSize = hintSizePx;
            this.centerTextPaint.setTextSize(hintSizePx);
            this.cachedMinLabelWidth = this.centerTextPaint.measureText(this.valueAreaMinLabel);
            this.cachedMaxLabelWidth = this.centerTextPaint.measureText(this.valueAreaMaxLabel);
        }
        if (Intrinsics.areEqual(hint, this.valueAreaMinLabel)) {
            return this.cachedMinLabelWidth;
        }
        if (Intrinsics.areEqual(hint, this.valueAreaMaxLabel)) {
            return this.cachedMaxLabelWidth;
        }
        this.centerTextPaint.setTextSize(hintSizePx);
        return this.centerTextPaint.measureText(hint);
    }

    public final PorterDuffColorFilter getIconTintFilter(int tint, int alpha) {
        int iCoerceIn = (tint & 16777215) | (RangesKt.coerceIn(alpha, 0, 255) << 24);
        PorterDuffColorFilter porterDuffColorFilter = this.iconTintFilterCache.get(Integer.valueOf(iCoerceIn));
        if (porterDuffColorFilter != null) {
            return porterDuffColorFilter;
        }
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(iCoerceIn, PorterDuff.Mode.SRC_IN);
        this.iconTintFilterCache.put(Integer.valueOf(iCoerceIn), porterDuffColorFilter2);
        return porterDuffColorFilter2;
    }
}
