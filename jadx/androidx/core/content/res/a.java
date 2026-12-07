package androidx.core.content.res;

import androidx.annotation.c1;
import androidx.annotation.e1;
import androidx.annotation.x;
import androidx.compose.animation.r2;
import androidx.compose.material3.bb;
import c0.i1;
import kotlin.jvm.internal.DoubleCompanionObject;

/* JADX INFO: compiled from: CamColor.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP})
public class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f42803j = 0.2f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f42804k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f42805l = 0.4f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f42806m = 0.01f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f42807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f42808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f42809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f42810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f42811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f42812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f42813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f42814h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f42815i;

    a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f42807a = f10;
        this.f42808b = f11;
        this.f42809c = f12;
        this.f42810d = f13;
        this.f42811e = f14;
        this.f42812f = f15;
        this.f42813g = f16;
        this.f42814h = f17;
        this.f42815i = f18;
    }

    private static a b(@x(from = 0.0d, to = 360.0d) float f10, @x(from = 0.0d, to = DoubleCompanionObject.f108293d, toInclusive = false) float f11, @x(from = 0.0d, to = i1.f67289o) float f12) {
        float f13 = 100.0f;
        float f14 = 1000.0f;
        float f15 = 0.0f;
        a aVar = null;
        float f16 = 1000.0f;
        while (Math.abs(f15 - f13) > 0.01f) {
            float fA = r2.a(f13, f15, 2.0f, f15);
            o oVar = o.f42867k;
            int iS = f(fA, f11, f10, oVar).s(oVar);
            float fB = b.b(iS);
            float fAbs = Math.abs(f12 - fB);
            if (fAbs < 0.2f) {
                a aVarC = c(iS);
                float fA2 = aVarC.a(f(aVarC.f42809c, aVarC.f42808b, f10, oVar));
                if (fA2 <= 1.0f) {
                    f16 = fA2;
                    aVar = aVarC;
                    f14 = fAbs;
                }
            }
            if (f14 == 0.0f && f16 == 0.0f) {
                return aVar;
            }
            if (fB < f12) {
                f15 = fA;
            } else {
                f13 = fA;
            }
        }
        return aVar;
    }

    static a c(@androidx.annotation.l int i10) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        d(i10, o.f42867k, fArr, fArr2);
        return new a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    static void d(@androidx.annotation.l int i10, o oVar, @e1(7) float[] fArr, @e1(3) float[] fArr2) {
        b.f(i10, fArr2);
        float[][] fArr3 = b.f42816a;
        float f10 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f11 = fArr4[0] * f10;
        float f12 = fArr2[1];
        float f13 = (fArr4[1] * f12) + f11;
        float f14 = fArr2[2];
        float f15 = (fArr4[2] * f14) + f13;
        float[] fArr5 = fArr3[1];
        float f16 = (fArr5[2] * f14) + (fArr5[1] * f12) + (fArr5[0] * f10);
        float[] fArr6 = fArr3[2];
        float f17 = (f14 * fArr6[2]) + (f12 * fArr6[1]) + (f10 * fArr6[0]);
        float f18 = oVar.i()[0] * f15;
        float f19 = oVar.i()[1] * f16;
        float f20 = oVar.i()[2] * f17;
        float fPow = (float) Math.pow(((double) (Math.abs(f18) * oVar.c())) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f19) * oVar.c())) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f20) * oVar.c())) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f18) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f19) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f20) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d10 = fSignum3;
        float f21 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d10)) / 11.0f;
        float f22 = ((float) (((double) (fSignum + fSignum2)) - (d10 * 2.0d))) / 9.0f;
        float f23 = fSignum2 * 20.0f;
        float f24 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f23)) / 20.0f;
        float f25 = (((fSignum * 40.0f) + f23) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f22, f21)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f26 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f25 * oVar.f()) / oVar.a(), oVar.b() * oVar.j())) * 100.0f;
        float fA = (oVar.a() + 4.0f) * (4.0f / oVar.b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * oVar.d();
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, oVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? fAtan2 + 360.0f : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * oVar.g()) * oVar.h()) * ((float) Math.sqrt((f22 * f22) + (f21 * f21)))) / (f24 + 0.305f), 0.9d));
        float fD = oVar.d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((r6 * oVar.b()) / (oVar.a() + 4.0f))) * 50.0f;
        float f27 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fD) + 1.0f)) * 43.85965f;
        double d11 = f26;
        float fCos = ((float) Math.cos(d11)) * fLog;
        float fSin = fLog * ((float) Math.sin(d11));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fA;
            fArr[2] = fD;
            fArr[3] = fSqrt2;
            fArr[4] = f27;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    private static a e(@x(from = 0.0d, to = i1.f67289o) float f10, @x(from = 0.0d, to = DoubleCompanionObject.f108293d, toInclusive = false) float f11, @x(from = 0.0d, to = 360.0d) float f12) {
        return f(f10, f11, f12, o.f42867k);
    }

    private static a f(@x(from = 0.0d, to = i1.f67289o) float f10, @x(from = 0.0d, to = DoubleCompanionObject.f108293d, toInclusive = false) float f11, @x(from = 0.0d, to = 360.0d) float f12, o oVar) {
        float fA = (oVar.a() + 4.0f) * (4.0f / oVar.b()) * ((float) Math.sqrt(((double) f10) / 100.0d)) * oVar.d();
        float fD = oVar.d() * f11;
        float fSqrt = ((float) Math.sqrt(((f11 / ((float) Math.sqrt(r4))) * oVar.b()) / (oVar.a() + 4.0f))) * 50.0f;
        float f13 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) fD) * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (3.1415927f * f12) / 180.0f;
        return new a(f12, f11, f10, fA, fD, fSqrt, f13, ((float) Math.cos(d10)) * fLog, fLog * ((float) Math.sin(d10)));
    }

    public static void n(@androidx.annotation.l int i10, @e1(3) float[] fArr) {
        d(i10, o.f42867k, null, fArr);
        fArr[2] = b.b(i10);
    }

    public static int q(@x(from = 0.0d, to = 360.0d) float f10, @x(from = 0.0d, to = DoubleCompanionObject.f108293d, toInclusive = false) float f11, @x(from = 0.0d, to = i1.f67289o) float f12) {
        return r(f10, f11, f12, o.f42867k);
    }

    @androidx.annotation.l
    static int r(@x(from = 0.0d, to = 360.0d) float f10, @x(from = 0.0d, to = DoubleCompanionObject.f108293d, toInclusive = false) float f11, @x(from = 0.0d, to = i1.f67289o) float f12, o oVar) {
        if (f11 < 1.0d || Math.round(f12) <= 0.0d || Math.round(f12) >= 100.0d) {
            return b.a(f12);
        }
        float fMin = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
        a aVar = null;
        boolean z10 = true;
        float f13 = 0.0f;
        float fA = f11;
        while (Math.abs(f13 - f11) >= f42805l) {
            a aVarB = b(fMin, fA, f12);
            if (!z10) {
                if (aVarB == null) {
                    f11 = fA;
                } else {
                    f13 = fA;
                    aVar = aVarB;
                }
                fA = r2.a(f11, f13, 2.0f, f13);
            } else {
                if (aVarB != null) {
                    return aVarB.s(oVar);
                }
                fA = r2.a(f11, f13, 2.0f, f13);
                z10 = false;
            }
        }
        return aVar == null ? b.a(f12) : aVar.s(oVar);
    }

    float a(a aVar) {
        float fL = l() - aVar.l();
        float fG = g() - aVar.g();
        float fH = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((fH * fH) + (fG * fG) + (fL * fL)), 0.63d) * 1.41d);
    }

    @x(from = DoubleCompanionObject.f108294e, fromInclusive = false, to = DoubleCompanionObject.f108293d, toInclusive = false)
    float g() {
        return this.f42814h;
    }

    @x(from = DoubleCompanionObject.f108294e, fromInclusive = false, to = DoubleCompanionObject.f108293d, toInclusive = false)
    float h() {
        return this.f42815i;
    }

    @x(from = 0.0d, to = DoubleCompanionObject.f108293d, toInclusive = false)
    float i() {
        return this.f42808b;
    }

    @x(from = 0.0d, to = 360.0d, toInclusive = false)
    float j() {
        return this.f42807a;
    }

    @x(from = 0.0d, to = i1.f67289o)
    float k() {
        return this.f42809c;
    }

    @x(from = 0.0d, to = i1.f67289o)
    float l() {
        return this.f42813g;
    }

    @x(from = 0.0d, to = DoubleCompanionObject.f108293d, toInclusive = false)
    float m() {
        return this.f42811e;
    }

    @x(from = 0.0d, to = DoubleCompanionObject.f108293d, toInclusive = false)
    float o() {
        return this.f42810d;
    }

    @x(from = 0.0d, to = DoubleCompanionObject.f108293d, toInclusive = false)
    float p() {
        return this.f42812f;
    }

    @androidx.annotation.l
    int s(o oVar) {
        float fPow = (float) Math.pow(((double) ((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(((double) k()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, oVar.e()), 0.73d), 1.1111111111111112d);
        double dJ = (j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dJ) + 3.8d)) * 0.25f;
        float fA = oVar.a() * ((float) Math.pow(((double) k()) / 100.0d, (1.0d / ((double) oVar.b())) / ((double) oVar.j())));
        float fG = fCos * 3846.1538f * oVar.g() * oVar.h();
        float f10 = fA / oVar.f();
        float fSin = (float) Math.sin(dJ);
        float fCos2 = (float) Math.cos(dJ);
        float f11 = (((0.305f + f10) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (fG * 23.0f)));
        float f12 = fCos2 * f11;
        float f13 = f11 * fSin;
        float f14 = f10 * 460.0f;
        float fA2 = bb.a(f13, 261.0f, f14 - (891.0f * f12), 1403.0f);
        float fA3 = bb.a(f13, 6300.0f, f14 - (f12 * 220.0f), 1403.0f);
        float fC = (100.0f / oVar.c()) * Math.signum(((288.0f * f13) + ((451.0f * f12) + f14)) / 1403.0f) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(r1)) * 27.13d) / (400.0d - ((double) Math.abs(r1)))), 2.380952380952381d));
        float fC2 = (100.0f / oVar.c()) * Math.signum(fA2) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(fA2)) * 27.13d) / (400.0d - ((double) Math.abs(fA2)))), 2.380952380952381d));
        float fC3 = (100.0f / oVar.c()) * Math.signum(fA3) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(fA3)) * 27.13d) / (400.0d - ((double) Math.abs(fA3)))), 2.380952380952381d));
        float f15 = fC / oVar.i()[0];
        float f16 = fC2 / oVar.i()[1];
        float f17 = fC3 / oVar.i()[2];
        float[][] fArr = b.f42817b;
        float[] fArr2 = fArr[0];
        float f18 = (fArr2[2] * f17) + (fArr2[1] * f16) + (fArr2[0] * f15);
        float[] fArr3 = fArr[1];
        float f19 = (fArr3[2] * f17) + (fArr3[1] * f16) + (fArr3[0] * f15);
        float[] fArr4 = fArr[2];
        return androidx.core.graphics.h.h(f18, f19, (f17 * fArr4[2]) + (f16 * fArr4[1]) + (f15 * fArr4[0]));
    }

    @androidx.annotation.l
    int t() {
        return s(o.f42867k);
    }
}