package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintGeometry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0000J\u0006\u0010\u001c\u001a\u00020\u0016J\u0016\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003J\u0016\u0010 \u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003J\u0006\u0010!\u001a\u00020\u0016J&\u0010\"\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003J\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0000J\u0016\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003J\u000e\u0010&\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0000J&\u0010&\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014¨\u0006'"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "", "left", "", "top", "right", "bottom", "<init>", "(FFFF)V", "width", "getWidth", "()F", "height", "getHeight", "centerX", "getCenterX", "centerY", "getCenterY", "isEmpty", "", "()Z", "set", "", "l", "t", "r", "b", "other", "setEmpty", "offset", "dx", "dy", "inset", "sort", "union", "contains", "x", "y", "intersects", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BoxF {
    public float bottom;
    public float left;
    public float right;
    public float top;

    public BoxF() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public BoxF(float f, float f2, float f3, float f4) {
        this.left = f;
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
    }

    public /* synthetic */ BoxF(float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4);
    }

    public final float getWidth() {
        return this.right - this.left;
    }

    public final float getHeight() {
        return this.bottom - this.top;
    }

    public final float getCenterX() {
        return (this.left + this.right) * 0.5f;
    }

    public final float getCenterY() {
        return (this.top + this.bottom) * 0.5f;
    }

    public final boolean isEmpty() {
        return this.left >= this.right || this.top >= this.bottom;
    }

    public final void set(float l, float t, float r, float b) {
        this.left = l;
        this.top = t;
        this.right = r;
        this.bottom = b;
    }

    public final void set(BoxF other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.left = other.left;
        this.top = other.top;
        this.right = other.right;
        this.bottom = other.bottom;
    }

    public final void setEmpty() {
        this.left = 0.0f;
        this.top = 0.0f;
        this.right = 0.0f;
        this.bottom = 0.0f;
    }

    public final void offset(float dx, float dy) {
        this.left += dx;
        this.top += dy;
        this.right += dx;
        this.bottom += dy;
    }

    public final void inset(float dx, float dy) {
        this.left += dx;
        this.top += dy;
        this.right -= dx;
        this.bottom -= dy;
    }

    public final void sort() {
        float f = this.left;
        float f2 = this.right;
        if (f > f2) {
            this.left = f2;
            this.right = f;
        }
        float f3 = this.top;
        float f4 = this.bottom;
        if (f3 > f4) {
            this.top = f4;
            this.bottom = f3;
        }
    }

    public final void union(float l, float t, float r, float b) {
        if (l >= r || t >= b) {
            return;
        }
        if (isEmpty()) {
            set(l, t, r, b);
            return;
        }
        if (l < this.left) {
            this.left = l;
        }
        if (t < this.top) {
            this.top = t;
        }
        if (r > this.right) {
            this.right = r;
        }
        if (b > this.bottom) {
            this.bottom = b;
        }
    }

    public final void union(BoxF other) {
        Intrinsics.checkNotNullParameter(other, "other");
        union(other.left, other.top, other.right, other.bottom);
    }

    public final boolean contains(float x, float y) {
        float f = this.left;
        float f2 = this.right;
        if (f < f2) {
            float f3 = this.top;
            float f4 = this.bottom;
            if (f3 < f4 && x >= f && x <= f2 && y >= f3 && y <= f4) {
                return true;
            }
        }
        return false;
    }

    public final boolean intersects(BoxF other) {
        Intrinsics.checkNotNullParameter(other, "other");
        float f = this.left;
        float f2 = this.right;
        if (f < f2) {
            float f3 = this.top;
            float f4 = this.bottom;
            if (f3 < f4) {
                float f5 = other.left;
                float f6 = other.right;
                if (f5 < f6) {
                    float f7 = other.top;
                    float f8 = other.bottom;
                    if (f7 < f8 && f < f6 && f5 < f2 && f3 < f8 && f7 < f4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean intersects(float l, float t, float r, float b) {
        float f = this.left;
        float f2 = this.right;
        if (f < f2) {
            float f3 = this.top;
            float f4 = this.bottom;
            if (f3 < f4 && l < r && t < b && f < r && l < f2 && f3 < b && t < f4) {
                return true;
            }
        }
        return false;
    }
}
