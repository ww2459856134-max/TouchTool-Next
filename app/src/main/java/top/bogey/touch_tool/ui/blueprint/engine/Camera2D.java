package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Camera2D.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 12\u00020\u0001:\u000212B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003J\u000e\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003J\u001e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003J2\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u0003J.\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000eJ.\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000eJ\u001e\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0003R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;", "", "tx", "", "ty", "scale", "<init>", "(FFF)V", "set", "", "nx", "ny", "nScale", "state", "Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D$CameraState;", "screenToWorldX", "sx", "screenToWorldY", "sy", "worldToScreenX", "wx", "worldToScreenY", "wy", "fillViewportWorldRect", "viewW", "viewH", "out", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "panBy", "dxScreen", "dyScreen", "zoomAround", "scaleFactor", "focusX", "focusY", "panDx", "panDy", "computeFitTarget", "", "contentBounds", "paddingPx", "outState", "computeFocusTarget", "cardBounds", "targetScale", "interpolate", "start", "target", "fraction", "Companion", "CameraState", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class Camera2D {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final float DEFAULT_SCALE = 0.75f;
    // 远视角（缩放低于此值）改用 LOD1 简化绘制：小蓝图画文字也看不清，不如换流畅度
    public static final float LOD0_MIN_SCALE = 0.30f;
    public static final float MAX_SCALE = 2.5f;
    public static final float MIN_SCALE = 0.15f;
    public float scale;
    public float tx;
    public float ty;

    public Camera2D() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    public Camera2D(float f, float f2, float f3) {
        this.tx = f;
        this.ty = f2;
        this.scale = f3;
    }

    public /* synthetic */ Camera2D(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.75f : f3);
    }

    /* JADX INFO: compiled from: Camera2D.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D$Companion;", "", "<init>", "()V", "MIN_SCALE", "", "MAX_SCALE", "DEFAULT_SCALE", "LOD0_MIN_SCALE", "resolveLod", "", "scale", "forceLod0", "", "sanitizeSavedScale", "rawScale", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int resolveLod(float scale, boolean forceLod0) {
            return (forceLod0 || scale >= 0.08f) ? 0 : 1;
        }

        Companion() {
        }

        public static /* synthetic */ int resolveLod$default(Companion companion, float f, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.resolveLod(f, z);
        }

        public final float sanitizeSavedScale(float rawScale) {
            if (Math.abs(rawScale) > Float.MAX_VALUE || rawScale <= 0.0f) {
                return 0.75f;
            }
            return RangesKt.coerceIn(rawScale, 0.15f, 2.5f);
        }
    }

    /* JADX INFO: compiled from: Camera2D.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D$CameraState;", "", "tx", "", "ty", "scale", "<init>", "(FFF)V", "set", "", "other", "Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;", "nx", "ny", "nScale", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class CameraState {
        public float scale;
        public float tx;
        public float ty;

        public CameraState() {
            this(0.0f, 0.0f, 0.0f, 7, null);
        }

        public static /* synthetic */ CameraState copy$default(CameraState cameraState, float f, float f2, float f3, int i, Object obj) {
            if ((i & 1) != 0) {
                f = cameraState.tx;
            }
            if ((i & 2) != 0) {
                f2 = cameraState.ty;
            }
            if ((i & 4) != 0) {
                f3 = cameraState.scale;
            }
            return cameraState.copy(f, f2, f3);
        }

        

        

        

        public final CameraState copy(float tx, float ty, float scale) {
            return new CameraState(tx, ty, scale);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CameraState)) {
                return false;
            }
            CameraState cameraState = (CameraState) other;
            return Float.compare(this.tx, cameraState.tx) == 0 && Float.compare(this.ty, cameraState.ty) == 0 && Float.compare(this.scale, cameraState.scale) == 0;
        }

        public int hashCode() {
            return (((Float.hashCode(this.tx) * 31) + Float.hashCode(this.ty)) * 31) + Float.hashCode(this.scale);
        }

        public String toString() {
            return "CameraState(tx=" + this.tx + ", ty=" + this.ty + ", scale=" + this.scale + ")";
        }

        public CameraState(float f, float f2, float f3) {
            this.tx = f;
            this.ty = f2;
            this.scale = f3;
        }

        public /* synthetic */ CameraState(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.75f : f3);
        }

        public final void set(Camera2D other) {
            Intrinsics.checkNotNullParameter(other, "other");
            this.tx = other.tx;
            this.ty = other.ty;
            this.scale = other.scale;
        }

        public final void set(float nx, float ny, float nScale) {
            this.tx = nx;
            this.ty = ny;
            this.scale = nScale;
        }
    }

    public final void set(float nx, float ny, float nScale) {
        this.tx = nx;
        this.ty = ny;
        this.scale = RangesKt.coerceIn(nScale, 0.15f, 2.5f);
    }

    public final void set(CameraState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        set(state.tx, state.ty, state.scale);
    }

    public final float screenToWorldX(float sx) {
        return (sx - this.tx) / this.scale;
    }

    public final float screenToWorldY(float sy) {
        return (sy - this.ty) / this.scale;
    }

    public final float worldToScreenX(float wx) {
        return (wx * this.scale) + this.tx;
    }

    public final float worldToScreenY(float wy) {
        return (wy * this.scale) + this.ty;
    }

    public final void fillViewportWorldRect(float viewW, float viewH, BoxF out) {
        Intrinsics.checkNotNullParameter(out, "out");
        if (viewW <= 0.0f || viewH <= 0.0f || this.scale <= 0.0f) {
            out.setEmpty();
        } else {
            out.set(screenToWorldX(0.0f), screenToWorldY(0.0f), screenToWorldX(viewW), screenToWorldY(viewH));
        }
    }

    public final void panBy(float dxScreen, float dyScreen) {
        this.tx += dxScreen;
        this.ty += dyScreen;
    }

    public final void zoomAround(float scaleFactor, float focusX, float focusY, float panDx, float panDy) {
        this.tx += panDx;
        this.ty += panDy;
        float f = this.scale;
        float fCoerceIn = RangesKt.coerceIn(scaleFactor * f, 0.15f, 2.5f);
        if (f <= 0.0f || fCoerceIn == f) {
            return;
        }
        float f2 = 1.0f - (fCoerceIn / f);
        float f3 = this.tx;
        this.tx = f3 + ((focusX - f3) * f2);
        float f4 = this.ty;
        this.ty = f4 + ((focusY - f4) * f2);
        this.scale = fCoerceIn;
    }

    public final boolean computeFitTarget(BoxF contentBounds, float viewW, float viewH, float paddingPx, CameraState outState) {
        Intrinsics.checkNotNullParameter(contentBounds, "contentBounds");
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (contentBounds.isEmpty() || viewW <= 0.0f || viewH <= 0.0f) {
            return false;
        }
        float f = paddingPx * 2.0f;
        float fMax = Math.max(1.0f, viewW - f);
        float fMax2 = Math.max(1.0f, viewH - f);
        float fCoerceIn = RangesKt.coerceIn(Math.min(fMax / Math.max(1.0f, contentBounds.getWidth()), fMax2 / Math.max(1.0f, contentBounds.getHeight())), 0.15f, 1.0f);
        outState.scale = fCoerceIn;
        outState.tx = (viewW * 0.5f) - (contentBounds.getCenterX() * fCoerceIn);
        outState.ty = (viewH * 0.5f) - (contentBounds.getCenterY() * fCoerceIn);
        return true;
    }

    public final void computeFocusTarget(BoxF cardBounds, float viewW, float viewH, float targetScale, CameraState outState) {
        Intrinsics.checkNotNullParameter(cardBounds, "cardBounds");
        Intrinsics.checkNotNullParameter(outState, "outState");
        float fCoerceIn = RangesKt.coerceIn(targetScale, 0.15f, 2.5f);
        outState.scale = fCoerceIn;
        outState.tx = ((viewW - (cardBounds.getWidth() * fCoerceIn)) * 0.5f) - (cardBounds.left * fCoerceIn);
        outState.ty = ((viewH - (cardBounds.getHeight() * fCoerceIn)) / 3.0f) - (cardBounds.top * fCoerceIn);
    }

    public final void interpolate(CameraState start, CameraState target, float fraction) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(target, "target");
        float fCoerceIn = RangesKt.coerceIn(fraction, 0.0f, 1.0f);
        this.tx = start.tx + ((target.tx - start.tx) * fCoerceIn);
        this.ty = start.ty + ((target.ty - start.ty) * fCoerceIn);
        this.scale = RangesKt.coerceIn(start.scale + ((target.scale - start.scale) * fCoerceIn), 0.15f, 2.5f);
    }
}
