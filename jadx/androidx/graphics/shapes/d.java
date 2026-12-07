package androidx.graphics.shapes;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Cubic.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0016\u0018\u0000 H2\u00020\u0001:\u0001\u001aB\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B9\b\u0010\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007\u0012\n\u0010\t\u001a\u00060\u0006j\u0002`\u0007\u0012\n\u0010\n\u001a\u00060\u0006j\u0002`\u0007\u0012\n\u0010\u000b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u0004\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0012\u001a\u00020\rH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u001c2\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b!\u0010\"J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\rH\u0086\u0002¢\u0006\u0004\b\u0012\u0010#J\u0018\u0010%\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020$H\u0086\u0002¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\rH\u0086\u0002¢\u0006\u0004\b'\u0010#J\u0018\u0010(\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020$H\u0086\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00002\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020$H\u0016¢\u0006\u0004\b3\u00104R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u00105\u001a\u0004\b6\u00107R\u0011\u00109\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b0\u00108R\u0011\u0010;\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b:\u00108R\u0011\u0010=\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b<\u00108R\u0011\u0010?\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b>\u00108R\u0011\u0010A\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b@\u00108R\u0011\u0010C\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bB\u00108R\u0011\u0010E\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bD\u00108R\u0011\u0010G\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bF\u00108\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006I"}, d2 = {"Landroidx/graphics/shapes/d;", "", "", "points", "<init>", "([F)V", "Landroidx/collection/t;", "Landroidx/graphics/shapes/Point;", "anchor0", "control0", "control1", "anchor1", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "value", "", "w", "(F)Z", "t", "p", "(F)J", "x", "()Z", "bounds", "approximate", "", "a", "([FZ)V", "Lkotlin/Pair;", "r", "(F)Lkotlin/Pair;", "q", "()Landroidx/graphics/shapes/d;", "o", "(Landroidx/graphics/shapes/d;)Landroidx/graphics/shapes/d;", "(F)Landroidx/graphics/shapes/d;", "", "u", "(I)Landroidx/graphics/shapes/d;", "d", "e", "", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/graphics/shapes/s;", "f", "v", "(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/d;", "hashCode", "()I", "[F", "n", "()[F", "()F", "anchor0X", "g", "anchor0Y", "j", "control0X", "k", "control0Y", "l", "control1X", "m", "control1Y", "h", "anchor1X", "i", "anchor1Y", "b", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCubic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cubic.kt\nandroidx/graphics/shapes/Cubic\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,448:1\n1#2:449\n*E\n"})
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f46502b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final float[] f46503a;

    /* JADX INFO: compiled from: Cubic.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/graphics/shapes/d$a;", "", "<init>", "()V", "", "x0", "y0", "x1", "y1", "Landroidx/graphics/shapes/d;", "b", "(FFFF)Landroidx/graphics/shapes/d;", "centerX", "centerY", "a", "(FFFFFF)Landroidx/graphics/shapes/d;", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final d a(float f10, float f11, float f12, float f13, float f14, float f15) {
            float f16 = f12 - f10;
            float f17 = f13 - f11;
            long jD = b0.d(f16, f17);
            float f18 = f14 - f10;
            float f19 = f15 - f11;
            long jD2 = b0.d(f18, f19);
            long jP = b0.p(jD);
            long jP2 = b0.p(jD2);
            boolean z10 = r.e(jP, f18, f19) >= 0.0f;
            float f20 = r.f(jD, jD2);
            if (f20 > 0.999f) {
                return b(f12, f13, f14, f15);
            }
            float fSqrt = (((((float) Math.sqrt(2 * r9)) - ((float) Math.sqrt(r5 - (f20 * f20)))) * ((b0.e(f16, f17) * 4.0f) / 3.0f)) / (1 - f20)) * (z10 ? 1.0f : -1.0f);
            return e.a(f12, f13, (r.j(jP) * fSqrt) + f12, (r.k(jP) * fSqrt) + f13, f14 - (r.j(jP2) * fSqrt), f15 - (r.k(jP2) * fSqrt), f14, f15);
        }

        @JvmStatic
        @qd.l
        public final d b(float f10, float f11, float f12, float f13) {
            return e.a(f10, f11, b0.l(f10, f12, 0.33333334f), b0.l(f11, f13, 0.33333334f), b0.l(f10, f12, 0.6666667f), b0.l(f11, f13, 0.6666667f), f12, f13);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void b(d dVar, float[] fArr, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateBounds");
        }
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        dVar.a(fArr, z10);
    }

    @JvmStatic
    @qd.l
    public static final d c(float f10, float f11, float f12, float f13, float f14, float f15) {
        return f46502b.a(f10, f11, f12, f13, f14, f15);
    }

    @JvmStatic
    @qd.l
    public static final d s(float f10, float f11, float f12, float f13) {
        return f46502b.b(f10, f11, f12, f13);
    }

    private final boolean w(float f10) {
        return Math.abs(f10) < 1.0E-4f;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a4 A[PHI: r3 r7
      0x01a4: PHI (r3v21 float) = (r3v18 float), (r3v28 float) binds: [B:86:0x01f7, B:62:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r7v24 float) = (r7v16 float), (r7v26 float) binds: [B:86:0x01f7, B:62:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(@qd.l float[] bounds, boolean z10) {
        float f10;
        char c10;
        char c11;
        float fI;
        float f11;
        float fK;
        Intrinsics.p(bounds, "bounds");
        if (x()) {
            float[] fArr = this.f46503a;
            bounds[0] = fArr[0];
            bounds[1] = fArr[1];
            bounds[2] = fArr[0];
            bounds[3] = fArr[1];
            return;
        }
        float fMin = Math.min(this.f46503a[0], h());
        float fMin2 = Math.min(this.f46503a[1], i());
        float fMax = Math.max(this.f46503a[0], h());
        float fMax2 = Math.max(this.f46503a[1], i());
        if (z10) {
            float[] fArr2 = this.f46503a;
            bounds[0] = Math.min(fMin, Math.min(fArr2[2], fArr2[4]));
            float[] fArr3 = this.f46503a;
            bounds[1] = Math.min(fMin2, Math.min(fArr3[3], fArr3[5]));
            float[] fArr4 = this.f46503a;
            bounds[2] = Math.max(fMax, Math.max(fArr4[2], fArr4[4]));
            float[] fArr5 = this.f46503a;
            bounds[3] = Math.max(fMax2, Math.max(fArr5[3], fArr5[5]));
            return;
        }
        float[] fArr6 = this.f46503a;
        float f12 = 3;
        float fH = h() + (((fArr6[2] * f12) + (-fArr6[0])) - (fArr6[4] * f12));
        float f13 = 2;
        float[] fArr7 = this.f46503a;
        float f14 = fArr7[0];
        float f15 = 4;
        float f16 = fArr7[2];
        float f17 = (fArr7[4] * f13) + ((f13 * f14) - (f15 * f16));
        float f18 = (-f14) + f16;
        if (!w(fH)) {
            float f19 = (f17 * f17) - ((f15 * fH) * f18);
            if (f19 >= 0.0f) {
                float f20 = -f17;
                f10 = fMin2;
                double d10 = f19;
                c10 = 5;
                c11 = 0;
                float f21 = fH * f13;
                float fSqrt = (((float) Math.sqrt(d10)) + f20) / f21;
                if (0.0f <= fSqrt && fSqrt <= 1.0f) {
                    float fJ = r.j(p(fSqrt));
                    if (fJ < fMin) {
                        fMin = fJ;
                    }
                    if (fJ > fMax) {
                        fMax = fJ;
                    }
                }
                float fSqrt2 = (f20 - ((float) Math.sqrt(d10))) / f21;
                if (0.0f <= fSqrt2 && fSqrt2 <= 1.0f) {
                    float fJ2 = r.j(p(fSqrt2));
                    if (fJ2 < fMin) {
                        fMin = fJ2;
                    }
                    if (fJ2 > fMax) {
                        fMax = fJ2;
                    }
                }
            }
            float[] fArr8 = this.f46503a;
            fI = i() + (((fArr8[3] * f12) + (-fArr8[1])) - (f12 * fArr8[c10]));
            float[] fArr9 = this.f46503a;
            float f22 = fArr9[1];
            float f23 = fArr9[3];
            float f24 = (fArr9[c10] * f13) + ((f13 * f22) - (f15 * f23));
            float f25 = (-f22) + f23;
            if (w(fI)) {
                float f26 = (f24 * f24) - ((f15 * fI) * f25);
                if (f26 >= 0.0f) {
                    float f27 = -f24;
                    double d11 = f26;
                    float f28 = f13 * fI;
                    float fSqrt3 = (((float) Math.sqrt(d11)) + f27) / f28;
                    if (0.0f > fSqrt3 || fSqrt3 > 1.0f) {
                        f11 = f10;
                    } else {
                        float fK2 = r.k(p(fSqrt3));
                        f11 = fK2 < f10 ? fK2 : f10;
                        if (fK2 > fMax2) {
                            fMax2 = fK2;
                        }
                    }
                    float fSqrt4 = (f27 - ((float) Math.sqrt(d11))) / f28;
                    if (0.0f <= fSqrt4 && fSqrt4 <= 1.0f) {
                        fK = r.k(p(fSqrt4));
                        if (fK < f11) {
                            f11 = fK;
                        }
                        if (fK > fMax2) {
                        }
                    }
                }
            } else if (f24 == 0.0f) {
                f11 = f10;
            } else {
                float f29 = (f13 * f25) / ((-2) * f24);
                if (0.0f <= f29 && f29 <= 1.0f) {
                    fK = r.k(p(f29));
                    f11 = fK < f10 ? fK : f10;
                    if (fK > fMax2) {
                        fMax2 = fK;
                    }
                }
            }
            bounds[c11] = fMin;
            bounds[1] = f11;
            bounds[2] = fMax;
            bounds[3] = fMax2;
        }
        if (f17 != 0.0f) {
            float f30 = (f18 * f13) / ((-2) * f17);
            if (0.0f <= f30 && f30 <= 1.0f) {
                float fJ3 = r.j(p(f30));
                if (fJ3 < fMin) {
                    fMin = fJ3;
                }
                if (fJ3 > fMax) {
                    fMax = fJ3;
                }
            }
        }
        c11 = 0;
        f10 = fMin2;
        c10 = 5;
        float[] fArr82 = this.f46503a;
        fI = i() + (((fArr82[3] * f12) + (-fArr82[1])) - (f12 * fArr82[c10]));
        float[] fArr92 = this.f46503a;
        float f222 = fArr92[1];
        float f232 = fArr92[3];
        float f242 = (fArr92[c10] * f13) + ((f13 * f222) - (f15 * f232));
        float f252 = (-f222) + f232;
        if (w(fI)) {
        }
        bounds[c11] = fMin;
        bounds[1] = f11;
        bounds[2] = fMax;
        bounds[3] = fMax2;
    }

    @qd.l
    public final d d(float f10) {
        return t(1.0f / f10);
    }

    @qd.l
    public final d e(int i10) {
        return d(i10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return Arrays.equals(this.f46503a, ((d) obj).f46503a);
        }
        return false;
    }

    public final float f() {
        return this.f46503a[0];
    }

    public final float g() {
        return this.f46503a[1];
    }

    public final float h() {
        return this.f46503a[6];
    }

    public int hashCode() {
        return Arrays.hashCode(this.f46503a);
    }

    public final float i() {
        return this.f46503a[7];
    }

    public final float j() {
        return this.f46503a[2];
    }

    public final float k() {
        return this.f46503a[3];
    }

    public final float l() {
        return this.f46503a[4];
    }

    public final float m() {
        return this.f46503a[5];
    }

    @qd.l
    public final float[] n() {
        return this.f46503a;
    }

    @qd.l
    public final d o(@qd.l d o10) {
        Intrinsics.p(o10, "o");
        float[] fArr = new float[8];
        for (int i10 = 0; i10 < 8; i10++) {
            fArr[i10] = this.f46503a[i10] + o10.f46503a[i10];
        }
        return new d(fArr);
    }

    public final long p(float f10) {
        float f11 = 1 - f10;
        float[] fArr = this.f46503a;
        float f12 = f11 * f11 * f11;
        float f13 = 3 * f10;
        float f14 = f13 * f11 * f11;
        float f15 = f13 * f10 * f11;
        float f16 = f10 * f10 * f10;
        float fH = (h() * f16) + (fArr[4] * f15) + (fArr[2] * f14) + (fArr[0] * f12);
        float[] fArr2 = this.f46503a;
        return androidx.collection.t.d(fH, (i() * f16) + (fArr2[5] * f15) + (fArr2[3] * f14) + (fArr2[1] * f12));
    }

    @qd.l
    public final d q() {
        float fH = h();
        float fI = i();
        float[] fArr = this.f46503a;
        return e.a(fH, fI, fArr[4], fArr[5], fArr[2], fArr[3], fArr[0], fArr[1]);
    }

    @qd.l
    public final Pair<d, d> r(float f10) {
        float f11 = 1 - f10;
        long jP = p(f10);
        float[] fArr = this.f46503a;
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = fArr[2];
        float f15 = fArr[3];
        float f16 = f11 * f11;
        float f17 = 2 * f11 * f10;
        float f18 = f10 * f10;
        d dVarA = e.a(f12, f13, (f14 * f10) + (f12 * f11), (f15 * f10) + (f13 * f11), (fArr[4] * f18) + (f14 * f17) + (f12 * f16), (fArr[5] * f18) + (f15 * f17) + (f13 * f16), r.j(jP), r.k(jP));
        float fJ = r.j(jP);
        float fK = r.k(jP);
        float[] fArr2 = this.f46503a;
        float fH = (h() * f18) + (fArr2[4] * f17) + (fArr2[2] * f16);
        float[] fArr3 = this.f46503a;
        return new Pair<>(dVarA, e.a(fJ, fK, fH, (i() * f18) + (fArr3[5] * f17) + (fArr3[3] * f16), (h() * f10) + (this.f46503a[4] * f11), (i() * f10) + (this.f46503a[5] * f11), h(), i()));
    }

    @qd.l
    public final d t(float f10) {
        float[] fArr = new float[8];
        for (int i10 = 0; i10 < 8; i10++) {
            fArr[i10] = this.f46503a[i10] * f10;
        }
        return new d(fArr);
    }

    @qd.l
    public String toString() {
        return "anchor0: (" + this.f46503a[0] + ", " + this.f46503a[1] + ") control0: (" + this.f46503a[2] + ", " + this.f46503a[3] + "), control1: (" + this.f46503a[4] + ", " + this.f46503a[5] + "), anchor1: (" + h() + ", " + i() + ')';
    }

    @qd.l
    public final d u(int i10) {
        return t(i10);
    }

    @qd.l
    public final d v(@qd.l s f10) {
        Intrinsics.p(f10, "f");
        p pVar = new p();
        ArraysKt.H0(this.f46503a, pVar.f46503a, 0, 0, 0, 14, null);
        pVar.z(f10);
        return pVar;
    }

    public final boolean x() {
        return Math.abs(this.f46503a[0] - h()) < 1.0E-4f && Math.abs(this.f46503a[1] - i()) < 1.0E-4f;
    }

    public /* synthetic */ d(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public d(@qd.l float[] points) {
        Intrinsics.p(points, "points");
        this.f46503a = points;
        if (points.length != 8) {
            throw new IllegalArgumentException("Points array size should be 8");
        }
    }

    public /* synthetic */ d(float[] fArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new float[8] : fArr);
    }

    private d(long j10, long j11, long j12, long j13) {
        this(new float[]{r.j(j10), r.k(j10), r.j(j11), r.k(j11), r.j(j12), r.k(j12), r.j(j13), r.k(j13)});
    }
}