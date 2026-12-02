package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintGeometry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0000J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003J\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/Vec2;", "", "x", "", "y", "<init>", "(FF)V", "set", "", "nx", "ny", "other", "offset", "dx", "dy", "distanceSquaredTo", "ox", "oy", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class Vec2 {
    public float x;
    public float y;

    public Vec2() {
        this(0.0f, 0.0f, 3, null);
    }

    public Vec2(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public /* synthetic */ Vec2(float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2);
    }

    public final void set(float nx, float ny) {
        this.x = nx;
        this.y = ny;
    }

    public final void set(Vec2 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.x = other.x;
        this.y = other.y;
    }

    public final void offset(float dx, float dy) {
        this.x += dx;
        this.y += dy;
    }

    public final float distanceSquaredTo(float ox, float oy) {
        float f = this.x - ox;
        float f2 = this.y - oy;
        return (f * f) + (f2 * f2);
    }
}
