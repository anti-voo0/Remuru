package androidx.compose.animation;

import kotlin.Metadata;

/* JADX INFO: compiled from: SplineBasedDecay.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010\"\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010¨\u0006\u0018"}, d2 = {"", "splinePositions", "splineTimes", "", "nbSamples", "", "b", "([F[FI)V", "T", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/animation/core/g0;", "c", "(Landroidx/compose/ui/unit/e;)Landroidx/compose/animation/core/g0;", "", "a", "F", "Inflection", "StartTension", "EndTension", "d", "P1", "e", "P2", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f7620a = 0.35f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f7621b = 0.5f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f7622c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f7623d = 0.175f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f7624e = 0.35000002f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(float[] fArr, float[] fArr2, int i10) {
        float fA;
        float f10;
        float f11;
        float f12;
        float f13;
        float fA2;
        float f14;
        float f15;
        float f16;
        float f17 = 0.0f;
        int i11 = 0;
        float f18 = 0.0f;
        while (true) {
            float f19 = 1.0f;
            if (i11 >= i10) {
                fArr2[i10] = 1.0f;
                fArr[i10] = 1.0f;
                return;
            }
            float f20 = i11 / i10;
            float f21 = 1.0f;
            while (true) {
                fA = r2.a(f21, f17, 2.0f, f17);
                f10 = f19 - fA;
                f11 = fA * 3.0f * f10;
                f12 = fA * fA * fA;
                float fA3 = s2.a(fA, f7624e, f10 * f7623d, f11) + f12;
                f13 = f19;
                if (Math.abs(fA3 - f20) < 1.0E-5d) {
                    break;
                }
                if (fA3 > f20) {
                    f21 = fA;
                } else {
                    f17 = fA;
                }
                f19 = f13;
            }
            float f22 = 0.5f;
            fArr[i11] = (((f10 * 0.5f) + fA) * f11) + f12;
            float f23 = f13;
            while (true) {
                fA2 = r2.a(f23, f18, 2.0f, f18);
                f14 = f13 - fA2;
                f15 = fA2 * 3.0f * f14;
                f16 = fA2 * fA2 * fA2;
                float fA4 = s2.a(f14, f22, fA2, f15) + f16;
                float f24 = f20;
                if (Math.abs(fA4 - f20) >= 1.0E-5d) {
                    if (fA4 > f24) {
                        f23 = fA2;
                    } else {
                        f18 = fA2;
                    }
                    f20 = f24;
                    f22 = 0.5f;
                }
            }
            fArr2[i11] = (((fA2 * f7624e) + (f14 * f7623d)) * f15) + f16;
            i11++;
        }
    }

    @qd.l
    public static final <T> androidx.compose.animation.core.g0<T> c(@qd.l androidx.compose.ui.unit.e eVar) {
        return androidx.compose.animation.core.i0.e(new u2(eVar));
    }
}