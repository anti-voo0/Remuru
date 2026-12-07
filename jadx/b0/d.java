package b0;

import androidx.annotation.m1;
import androidx.compose.animation.s2;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;

/* JADX INFO: compiled from: Frame.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0015\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0010BY\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028G¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028G¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028G¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0007\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8G¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\f\u001a\u00020\u00028G¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Lb0/d;", "", "", "n", "aw", "nbb", "ncb", "c", "nc", "", "rgbD", "fl", "flRoot", "z", "<init>", "(FFFFFF[FFFF)V", "a", "F", "f", "()F", "b", "g", "d", "i", "e", "h", "[F", "j", "()[F", "k", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
public final class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    public static final a f66062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f66063l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @l
    private static final d f66064m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f66065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f66066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f66067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f66068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f66069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f66070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final float[] f66071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f66072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f66073i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f66074j;

    /* JADX INFO: compiled from: Frame.android.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lb0/d$a;", "", "<init>", "()V", "", "whitepoint", "", "adaptingLuminance", "backgroundLstar", "surround", "", "discountingIlluminant", "Lb0/d;", "b", "([FFFFZ)Lb0/d;", "Default", "Lb0/d;", "a", "()Lb0/d;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final d a() {
            return d.f66064m;
        }

        @l
        public final d b(@l float[] fArr, float f10, float f11, float f12, boolean z10) {
            b bVar = b.f66055a;
            float[][] fArrI = bVar.i();
            float f13 = fArr[0];
            float[] fArr2 = fArrI[0];
            float f14 = fArr2[0] * f13;
            float f15 = fArr[1];
            float f16 = (fArr2[1] * f15) + f14;
            float f17 = fArr[2];
            float f18 = (fArr2[2] * f17) + f16;
            float[] fArr3 = fArrI[1];
            float f19 = (fArr3[2] * f17) + (fArr3[1] * f15) + (fArr3[0] * f13);
            float[] fArr4 = fArrI[2];
            float f20 = (f17 * fArr4[2]) + (f15 * fArr4[1]) + (f13 * fArr4[0]);
            float f21 = (f12 / 10.0f) + 0.8f;
            float fB = ((double) f21) >= 0.9d ? e.b(0.59f, 0.69f, (f21 - 0.9f) * 10.0f) : e.b(0.525f, 0.59f, (f21 - 0.8f) * 10.0f);
            float fA = z10 ? 1.0f : c.a((float) Math.exp(((-f10) - 42.0f) / 92.0f), 0.2777778f, 1.0f, f21);
            double d10 = fA;
            if (d10 > 1.0d) {
                fA = 1.0f;
            } else if (d10 < 0.0d) {
                fA = 0.0f;
            }
            float[] fArr5 = {(((100.0f / f18) * fA) + 1.0f) - fA, (((100.0f / f19) * fA) + 1.0f) - fA, (((100.0f / f20) * fA) + 1.0f) - fA};
            float f22 = 1.0f / ((5.0f * f10) + 1.0f);
            float f23 = f22 * f22 * f22 * f22;
            float f24 = 1.0f - f23;
            float fCbrt = (0.1f * f24 * f24 * ((float) Math.cbrt(((double) f10) * 5.0d))) + (f23 * f10);
            float fQ = ((float) bVar.q(f11)) / fArr[1];
            double d11 = fQ;
            float fSqrt = ((float) Math.sqrt(d11)) + 1.48f;
            float fPow = 0.725f / ((float) Math.pow(d11, 0.2f));
            double d12 = 0.42f;
            float[] fArr6 = {(float) Math.pow(((fArr5[0] * fCbrt) * f18) / 100.0f, d12), (float) Math.pow(((fArr5[1] * fCbrt) * f19) / 100.0f, d12), (float) Math.pow(((fArr5[2] * fCbrt) * f20) / 100.0f, d12)};
            float f25 = fArr6[0];
            float f26 = (f25 * 400.0f) / (f25 + 27.13f);
            float f27 = fArr6[1];
            float f28 = (f27 * 400.0f) / (f27 + 27.13f);
            float f29 = fArr6[2];
            float[] fArr7 = {f26, f28, (400.0f * f29) / (f29 + 27.13f)};
            return new d(fQ, s2.a(fArr7[2], 0.05f, (fArr7[0] * 2.0f) + fArr7[1], fPow), fPow, fPow, fB, f21, fArr5, fCbrt, (float) Math.pow(fCbrt, 0.25f), fSqrt, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        a aVar = new a();
        f66062k = aVar;
        b bVar = b.f66055a;
        f66064m = aVar.b(bVar.h(), (float) ((bVar.q(50.0d) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);
    }

    public /* synthetic */ d(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14, f15, fArr, f16, f17, f18);
    }

    @m1
    public final float b() {
        return this.f66066b;
    }

    public final float c() {
        return this.f66069e;
    }

    public final float d() {
        return this.f66072h;
    }

    @m1
    public final float e() {
        return this.f66073i;
    }

    @m1
    public final float f() {
        return this.f66065a;
    }

    @m1
    public final float g() {
        return this.f66067c;
    }

    public final float h() {
        return this.f66070f;
    }

    public final float i() {
        return this.f66068d;
    }

    @l
    @m1
    public final float[] j() {
        return this.f66071g;
    }

    public final float k() {
        return this.f66074j;
    }

    private d(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.f66065a = f10;
        this.f66066b = f11;
        this.f66067c = f12;
        this.f66068d = f13;
        this.f66069e = f14;
        this.f66070f = f15;
        this.f66071g = fArr;
        this.f66072h = f16;
        this.f66073i = f17;
        this.f66074j = f18;
    }
}