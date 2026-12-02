package top.bogey.touch_tool.ui.blueprint.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkRouter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/LinkRouter;", "", "<init>", "()V", "rawX", "", "rawY", "fusedX", "fusedY", "route", "", "gridSize", "", "x1", "y1", "x2", "y2", "vertical", "", "outCoords", "keepCorners", "rawCount", "computeBounds", "", "coords", "pointCount", "pad", "outBounds", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "Companion", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class LinkRouter {
    public static final int CORNER_GRID_COUNT = 2;
    static final float FUSION_THRESHOLD = 5.0f;
    public static final int MAX_POINTS = 16;
    final float[] rawX = new float[16];
    final float[] rawY = new float[16];
    final float[] fusedX = new float[16];
    final float[] fusedY = new float[16];

    public final int route(float gridSize, float x1, float y1, float x2, float y2, boolean vertical, float[] outCoords) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        boolean z;
        int i2;
        boolean z2;
        Intrinsics.checkNotNullParameter(outCoords, "outCoords");
        float fAbs = Math.abs(x1 - x2);
        float fAbs2 = Math.abs(y1 - y2);
        float f6 = 2 * gridSize;
        if (fAbs <= f6 && fAbs2 <= f6) {
            outCoords[0] = x1;
            outCoords[1] = y1;
            outCoords[2] = x2;
            outCoords[3] = y2;
            return 2;
        }
        float[] fArr = this.rawX;
        fArr[0] = x1;
        float[] fArr2 = this.rawY;
        fArr2[0] = y1;
        if (vertical) {
            f3 = x2;
            f2 = y2 - f6;
            f4 = y1 + f6;
            f = x1;
        } else {
            f = x1 + f6;
            f2 = y2;
            f3 = x2 - f6;
            f4 = y1;
        }
        fArr[1] = f;
        fArr2[1] = f4;
        boolean z3 = f < f3;
        boolean z4 = f4 < f2;
        float f7 = z3 ? 1.0f : -1.0f;
        float f8 = z4 ? 1.0f : -1.0f;
        float fRint = ((float) Math.rint(Math.abs(f3 - f) * 100.0f)) / 100.0f;
        float f9 = f4;
        float fRint2 = ((float) Math.rint(Math.abs(f2 - f4) * 100.0f)) / 100.0f;
        boolean z5 = fRint > fRint2;
        float fAbs3 = Math.abs(fRint - fRint2) * 0.5f;
        float f10 = 4 * gridSize;
        if (vertical) {
            if (z4 || fRint >= f10 || fRint2 <= f10) {
                i2 = 2;
                z2 = true;
            } else {
                float fMin = Math.min(f3, f) - f10;
                float[] fArr3 = this.rawX;
                fArr3[2] = fMin;
                float[] fArr4 = this.rawY;
                fArr4[2] = f9;
                fArr3[3] = fMin;
                fArr4[3] = f2;
                i2 = 4;
                z2 = false;
            }
            if (z2) {
                if (z5) {
                    if (z4) {
                        float[] fArr5 = this.rawX;
                        fArr5[i2] = f;
                        float[] fArr6 = this.rawY;
                        float f11 = fRint2 * 0.5f;
                        fArr6[i2] = f9 + f11;
                        int i3 = i2 + 1;
                        fArr5[i3] = f3;
                        fArr6[i3] = f2 - f11;
                    } else {
                        float[] fArr7 = this.rawX;
                        float f12 = fAbs3 * f7;
                        fArr7[i2] = f + f12;
                        float[] fArr8 = this.rawY;
                        fArr8[i2] = f9;
                        int i4 = i2 + 1;
                        fArr7[i4] = f3 - f12;
                        fArr8[i4] = f2;
                    }
                } else if (z4) {
                    float[] fArr9 = this.rawX;
                    fArr9[i2] = f;
                    float[] fArr10 = this.rawY;
                    fArr10[i2] = f9 + fAbs3;
                    int i5 = i2 + 1;
                    fArr9[i5] = f3;
                    fArr10[i5] = f2 - fAbs3;
                } else {
                    float[] fArr11 = this.rawX;
                    float f13 = fRint * f7 * 0.5f;
                    fArr11[i2] = f + f13;
                    float[] fArr12 = this.rawY;
                    fArr12[i2] = f9;
                    int i6 = i2 + 1;
                    fArr11[i6] = f3 - f13;
                    fArr12[i6] = f2;
                }
                i2 += 2;
            }
        } else {
            if (z3 || fRint2 >= f10 || fRint <= f10) {
                f5 = f9;
                i = 2;
                z = true;
            } else {
                f5 = f9;
                float fMax = Math.max(f2, f5) + (6 * gridSize);
                float[] fArr13 = this.rawX;
                fArr13[2] = f;
                float[] fArr14 = this.rawY;
                fArr14[2] = fMax;
                fArr13[3] = f3;
                fArr14[3] = fMax;
                i = 4;
                z = false;
            }
            if (z) {
                if (z5) {
                    if (z3) {
                        float[] fArr15 = this.rawX;
                        fArr15[i] = f + fAbs3;
                        float[] fArr16 = this.rawY;
                        fArr16[i] = f5;
                        int i7 = i + 1;
                        fArr15[i7] = f3 - fAbs3;
                        fArr16[i7] = f2;
                    } else {
                        float[] fArr17 = this.rawX;
                        fArr17[i] = f;
                        float[] fArr18 = this.rawY;
                        float f14 = fRint2 * f8 * 0.5f;
                        fArr18[i] = f5 + f14;
                        int i8 = i + 1;
                        fArr17[i8] = f3;
                        fArr18[i8] = f2 - f14;
                    }
                } else if (z3) {
                    float[] fArr19 = this.rawX;
                    float f15 = fRint * 0.5f;
                    fArr19[i] = f + f15;
                    float[] fArr20 = this.rawY;
                    fArr20[i] = f5;
                    int i9 = i + 1;
                    fArr19[i9] = f3 - f15;
                    fArr20[i9] = f2;
                } else {
                    float[] fArr21 = this.rawX;
                    fArr21[i] = f;
                    float[] fArr22 = this.rawY;
                    float f16 = fAbs3 * f8;
                    fArr22[i] = f5 + f16;
                    int i10 = i + 1;
                    fArr21[i10] = f3;
                    fArr22[i10] = f2 - f16;
                }
                i2 = i + 2;
            } else {
                i2 = i;
            }
        }
        float[] fArr23 = this.rawX;
        fArr23[i2] = f3;
        float[] fArr24 = this.rawY;
        fArr24[i2] = f2;
        int i11 = i2 + 1;
        fArr23[i11] = x2;
        fArr24[i11] = y2;
        return keepCorners(i2 + 2, outCoords);
    }

    final int keepCorners(int rawCount, float[] outCoords) {
        int i = 0;
        if (rawCount <= 2) {
            while (i < rawCount) {
                int i2 = i * 2;
                outCoords[i2] = this.rawX[i];
                outCoords[i2 + 1] = this.rawY[i];
                i++;
            }
            return rawCount;
        }
        float f = this.rawX[0];
        float f2 = this.rawY[0];
        int i3 = 0;
        int i4 = 1;
        for (int i5 = 1; i5 < rawCount; i5++) {
            float f3 = this.rawX[i5];
            float f4 = this.rawY[i5];
            float f5 = i4;
            float f6 = f / f5;
            float f7 = f2 / f5;
            float f8 = f3 - f6;
            float f9 = f4 - f7;
            if (((float) Math.sqrt((f8 * f8) + (f9 * f9))) <= FUSION_THRESHOLD) {
                f += f3;
                f2 += f4;
                i4++;
            } else {
                this.fusedX[i3] = f6;
                this.fusedY[i3] = f7;
                i3++;
                i4 = 1;
                f = f3;
                f2 = f4;
            }
        }
        float[] fArr = this.fusedX;
        float f10 = i4;
        fArr[i3] = f / f10;
        float[] fArr2 = this.fusedY;
        fArr2[i3] = f2 / f10;
        int i6 = i3 + 1;
        if (i6 <= 2) {
            while (i < i6) {
                int i7 = i * 2;
                outCoords[i7] = this.fusedX[i];
                outCoords[i7 + 1] = this.fusedY[i];
                i++;
            }
            return i6;
        }
        outCoords[0] = fArr[0];
        outCoords[1] = fArr2[0];
        int i8 = 1;
        int i9 = 1;
        while (i8 < i3) {
            float[] fArr3 = this.fusedX;
            int i10 = i8 - 1;
            float f11 = fArr3[i10];
            float[] fArr4 = this.fusedY;
            float f12 = fArr4[i10];
            float f13 = fArr3[i8];
            float f14 = fArr4[i8];
            i8++;
            if (Math.abs(((f13 - f11) * (fArr4[i8] - f12)) - ((f14 - f12) * (fArr3[i8] - f11))) > 0.001f) {
                int i11 = i9 * 2;
                outCoords[i11] = f13;
                outCoords[i11 + 1] = f14;
                i9++;
            }
        }
        int i12 = i9 * 2;
        outCoords[i12] = this.fusedX[i3];
        outCoords[i12 + 1] = this.fusedY[i3];
        return i9 + 1;
    }

    public final void computeBounds(float[] coords, int pointCount, float pad, BoxF outBounds) {
        Intrinsics.checkNotNullParameter(coords, "coords");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        if (pointCount <= 0) {
            outBounds.setEmpty();
            return;
        }
        float f = coords[0];
        float f2 = coords[1];
        float f3 = f2;
        float f4 = f;
        for (int i = 1; i < pointCount; i++) {
            int i2 = i * 2;
            float f5 = coords[i2];
            float f6 = coords[i2 + 1];
            if (f5 < f) {
                f = f5;
            }
            if (f5 > f4) {
                f4 = f5;
            }
            if (f6 < f2) {
                f2 = f6;
            }
            if (f6 > f3) {
                f3 = f6;
            }
        }
        outBounds.set(f - pad, f2 - pad, f4 + pad, f3 + pad);
    }
}
