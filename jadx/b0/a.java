package b0;

import androidx.annotation.q0;
import androidx.compose.animation.r2;
import androidx.compose.material3.bb;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Cam.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0001\u000eBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b\u0005\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006\""}, d2 = {"Lb0/a;", "", "", "hue", "chroma", "j", "m", "s", "jstar", "astar", "bstar", "<init>", "(FFFFFFFF)V", "other", "a", "(Lb0/a;)F", "", "l", "()I", "Lb0/d;", "frame", "k", "(Lb0/d;)I", "F", "e", "()F", "b", "d", "c", "f", "h", "i", "g", "(F)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    public static final C0675a f66041i = new C0675a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f66042j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f66043k = 0.2f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f66044l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f66045m = 0.4f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f66046n = 0.01f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f66047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f66048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f66049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f66050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f66051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f66052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f66053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f66054h;

    /* JADX INFO: renamed from: b0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cam.android.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0017\u0010\u000fJ%\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001d¨\u0006!"}, d2 = {"Lb0/a$a;", "", "<init>", "()V", "", "argb", "Lb0/d;", "frame", "Lb0/a;", "c", "(ILb0/d;)Lb0/a;", "", "j", "h", "d", "(FFF)Lb0/a;", "e", "(FFFLb0/d;)Lb0/a;", "hue", "chroma", "lstar", "g", "(FFFLb0/d;)I", "a", "f", "(FFF)I", "b", "(I)Lb0/a;", "DL_MAX", "F", "DE_MAX", "CHROMA_SEARCH_ENDPOINT", "LIGHTNESS_SEARCH_ENDPOINT", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0675a {
        private C0675a() {
        }

        @q0
        private final a a(float f10, float f11, float f12) {
            float f13 = 100.0f;
            float f14 = 1000.0f;
            float f15 = 0.0f;
            a aVar = null;
            float f16 = 1000.0f;
            while (Math.abs(f15 - f13) > 0.009999999776482582d) {
                float f17 = ((f13 - f15) / 2) + f15;
                int iL = d(f17, f11, f10).l();
                float fL = b.f66055a.l(iL);
                float fAbs = (float) Math.abs(f12 - fL);
                if (fAbs < 0.2f) {
                    a aVarB = b(iL);
                    float fA = aVarB.a(d(aVarB.f(), aVarB.d(), f10));
                    if (fA <= 1.0f) {
                        aVar = aVarB;
                        f14 = fAbs;
                        f16 = fA;
                    }
                }
                if (f14 == 0.0f && f16 == 0.0f) {
                    return aVar;
                }
                if (fL < f12) {
                    f15 = f17;
                } else {
                    f13 = f17;
                }
            }
            return aVar;
        }

        private final a c(int i10, d dVar) {
            b bVar = b.f66055a;
            float[] fArrO = bVar.o(i10);
            float[][] fArrI = bVar.i();
            float f10 = fArrO[0];
            float[] fArr = fArrI[0];
            float f11 = fArr[0] * f10;
            float f12 = fArrO[1];
            float f13 = (fArr[1] * f12) + f11;
            float f14 = fArrO[2];
            float f15 = (fArr[2] * f14) + f13;
            float[] fArr2 = fArrI[1];
            float f16 = (fArr2[2] * f14) + (fArr2[1] * f12) + (fArr2[0] * f10);
            float[] fArr3 = fArrI[2];
            float f17 = (f14 * fArr3[2]) + (f12 * fArr3[1]) + (f10 * fArr3[0]);
            float f18 = dVar.j()[0] * f15;
            float f19 = dVar.j()[1] * f16;
            float f20 = dVar.j()[2] * f17;
            double d10 = 0.42f;
            float fPow = (float) Math.pow((Math.abs(f18) * dVar.d()) / 100.0f, d10);
            float fPow2 = (float) Math.pow((Math.abs(f19) * dVar.d()) / 100.0f, d10);
            float fPow3 = (float) Math.pow((Math.abs(f20) * dVar.d()) / 100.0f, d10);
            float fSignum = ((Math.signum(f18) * 400.0f) * fPow) / (fPow + 27.13f);
            float fSignum2 = ((Math.signum(f19) * 400.0f) * fPow2) / (fPow2 + 27.13f);
            float fSignum3 = ((Math.signum(f20) * 400.0f) * fPow3) / (fPow3 + 27.13f);
            float f21 = ((((-12.0f) * fSignum2) + (fSignum * 11.0f)) + fSignum3) / 11.0f;
            float fA = bb.a(fSignum3, 2.0f, fSignum + fSignum2, 9.0f);
            float f22 = fSignum2 * 20.0f;
            float f23 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f22)) / 20.0f;
            float f24 = (((fSignum * 40.0f) + f22) + fSignum3) / 20.0f;
            float fAtan2 = (((float) Math.atan2(fA, f21)) * 180.0f) / 3.1415927f;
            if (fAtan2 < 0.0f) {
                fAtan2 += 360.0f;
            } else if (fAtan2 >= 360.0f) {
                fAtan2 -= 360.0f;
            }
            float f25 = fAtan2;
            float f26 = (f25 * 3.1415927f) / 180.0f;
            float fPow4 = ((float) Math.pow((dVar.g() * f24) / dVar.b(), dVar.k() * dVar.c())) * 100.0f;
            float fPow5 = ((float) Math.pow(((dVar.i() * (dVar.h() * (((((float) Math.cos((((((double) f25) < 20.14d ? 360 + f25 : f25) * 3.1415927f) / 180.0f) + 2.0f)) + 3.8f) * 0.25f) * 3846.1538f))) * ((float) Math.sqrt((fA * fA) + (f21 * f21)))) / (f23 + 0.305f), 0.9f)) * ((float) Math.pow(1.64f - ((float) Math.pow(0.29f, dVar.f())), 0.73f)) * ((float) Math.sqrt(fPow4 / 100.0f));
            float fE = dVar.e() * fPow5;
            float fSqrt = ((float) Math.sqrt((dVar.c() * r0) / (dVar.b() + 4.0f))) * 50.0f;
            float f27 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
            float fLog = ((float) Math.log((0.0228f * fE) + 1.0f)) * 43.85965f;
            double d11 = f26;
            return new a(f25, fPow5, fPow4, fE, fSqrt, f27, fLog * ((float) Math.cos(d11)), fLog * ((float) Math.sin(d11)));
        }

        private final a d(float f10, float f11, float f12) {
            d.f66062k.getClass();
            return e(f10, f11, f12, d.f66064m);
        }

        private final a e(float f10, float f11, float f12, d dVar) {
            float fE = dVar.e() * f11;
            float fSqrt = ((float) Math.sqrt((dVar.c() * (f11 / ((float) Math.sqrt(((double) f10) / 100.0d)))) / (dVar.b() + 4.0f))) * 50.0f;
            float f13 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
            float fLog = ((float) Math.log((((double) fE) * 0.0228d) + 1.0d)) * 43.85965f;
            double d10 = (3.1415927f * f12) / 180.0f;
            return new a(f12, f11, f10, fE, fSqrt, f13, fLog * ((float) Math.cos(d10)), fLog * ((float) Math.sin(d10)));
        }

        private final int g(float f10, float f11, float f12, d dVar) {
            d.f66062k.getClass();
            if (Intrinsics.g(dVar, d.f66064m)) {
                return h.f66075a.q(f10, f11, f12);
            }
            if (f11 < 1.0d || Math.round(f12) <= 0.0d || Math.round(f12) >= 100.0d) {
                return b.f66055a.j(f12);
            }
            float fMin = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
            a aVar = null;
            boolean z10 = true;
            float f13 = 0.0f;
            float fA = f11;
            while (Math.abs(f13 - f11) >= 0.4000000059604645d) {
                a aVarA = a(fMin, fA, f12);
                if (!z10) {
                    if (aVarA == null) {
                        f11 = fA;
                    } else {
                        f13 = fA;
                        aVar = aVarA;
                    }
                    fA = r2.a(f11, f13, 2.0f, f13);
                } else {
                    if (aVarA != null) {
                        return aVarA.k(dVar);
                    }
                    fA = r2.a(f11, f13, 2.0f, f13);
                    z10 = false;
                }
            }
            return aVar == null ? b.f66055a.j(f12) : aVar.k(dVar);
        }

        @l
        public final a b(int i10) {
            d.f66062k.getClass();
            return c(i10, d.f66064m);
        }

        public final int f(float f10, float f11, float f12) {
            d.f66062k.getClass();
            return g(f10, f11, f12, d.f66064m);
        }

        public C0675a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.f66047a = f10;
        this.f66048b = f11;
        this.f66049c = f12;
        this.f66050d = f13;
        this.f66051e = f14;
        this.f66052f = f15;
        this.f66053g = f16;
        this.f66054h = f17;
    }

    public final float a(@l a aVar) {
        float f10 = this.f66052f - aVar.f66052f;
        float f11 = this.f66053g - aVar.f66053g;
        float f12 = this.f66054h - aVar.f66054h;
        return (float) (Math.pow(Math.sqrt((f12 * f12) + (f11 * f11) + (f10 * f10)), 0.63d) * 1.41d);
    }

    public final float b() {
        return this.f66053g;
    }

    public final float c() {
        return this.f66054h;
    }

    public final float d() {
        return this.f66048b;
    }

    public final float e() {
        return this.f66047a;
    }

    public final float f() {
        return this.f66049c;
    }

    public final float g() {
        return this.f66052f;
    }

    public final float h() {
        return this.f66050d;
    }

    public final float i() {
        return this.f66051e;
    }

    public final void j(float f10) {
        this.f66052f = f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int k(@l d dVar) {
        float fSqrt;
        float f10 = this.f66048b;
        if (f10 == 0.0f) {
            fSqrt = 0.0f;
        } else {
            if (this.f66049c != 0.0f) {
                fSqrt = f10 / ((float) Math.sqrt(r2 / 100.0f));
            }
        }
        float fPow = fSqrt / ((float) Math.pow(1.64f - ((float) Math.pow((float) Math.pow(0.29f, dVar.f()), 0.73f)), 1.1111112f));
        float f11 = (this.f66047a * 3.1415927f) / 180.0f;
        float fCos = (((float) Math.cos(2.0f + f11)) + 3.8f) * 0.25f;
        float fB = dVar.b() * ((float) Math.pow(this.f66049c / 100.0f, (1.0f / dVar.c()) / dVar.k()));
        float fI = dVar.i() * dVar.h() * fCos * 3846.1538f;
        float fG = fB / dVar.g();
        double d10 = f11;
        float fSin = (float) Math.sin(d10);
        float fCos2 = (float) Math.cos(d10);
        float f12 = (((0.305f + fG) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (fI * 23.0f)));
        float f13 = fCos2 * f12;
        float f14 = f12 * fSin;
        float f15 = fG * 460.0f;
        float f16 = ((288.0f * f14) + ((451.0f * f13) + f15)) / 1403.0f;
        float fA = bb.a(f14, 261.0f, f15 - (891.0f * f13), 1403.0f);
        float fA2 = bb.a(f14, 6300.0f, f15 - (f13 * 220.0f), 1403.0f);
        double d11 = 2.3809524f;
        float fD = (100.0f / dVar.d()) * Math.signum(f16) * ((float) Math.pow(Math.max(0.0f, (Math.abs(f16) * 27.13f) / (400.0f - Math.abs(f16))), d11));
        float fD2 = (100.0f / dVar.d()) * Math.signum(fA) * ((float) Math.pow(Math.max(0.0f, (Math.abs(fA) * 27.13f) / (400.0f - Math.abs(fA))), d11));
        float fD3 = (100.0f / dVar.d()) * Math.signum(fA2) * ((float) Math.pow(Math.max(0.0f, (Math.abs(fA2) * 27.13f) / (400.0f - Math.abs(fA2))), d11));
        float f17 = fD / dVar.j()[0];
        float f18 = fD2 / dVar.j()[1];
        float f19 = fD3 / dVar.j()[2];
        float[][] fArrG = b.f66055a.g();
        float[] fArr = fArrG[0];
        float f20 = (fArr[2] * f19) + (fArr[1] * f18) + (fArr[0] * f17);
        float[] fArr2 = fArrG[1];
        float f21 = (fArr2[2] * f19) + (fArr2[1] * f18) + (fArr2[0] * f17);
        float[] fArr3 = fArrG[2];
        return androidx.core.graphics.h.h(f20, f21, (f19 * fArr3[2]) + (f18 * fArr3[1]) + (f17 * fArr3[0]));
    }

    public final int l() {
        d.f66062k.getClass();
        return k(d.f66064m);
    }
}