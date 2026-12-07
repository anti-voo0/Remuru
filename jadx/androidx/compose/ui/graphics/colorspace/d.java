package androidx.compose.ui.graphics.colorspace;

import androidx.collection.a2;
import androidx.compose.material3.bb;
import androidx.compose.ui.graphics.colorspace.b;
import androidx.compose.ui.graphics.colorspace.l;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ColorSpace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\r\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0017\u0010\u0016\u001aO\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aO\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001c\u0010\u001b\u001a?\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0016\u001a?\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0016\u001a!\u0010\u0014\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\u0014\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\"H\u0000¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010)\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0000¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010+\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0000¢\u0006\u0004\b+\u0010*\u001a0\u00100\u001a\u00020,2\u0006\u0010'\u001a\u00020\"2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,H\u0080\b¢\u0006\u0004\b0\u00101\u001a0\u00102\u001a\u00020,2\u0006\u0010'\u001a\u00020\"2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,H\u0080\b¢\u0006\u0004\b2\u00101\u001a0\u00103\u001a\u00020,2\u0006\u0010'\u001a\u00020\"2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,H\u0080\b¢\u0006\u0004\b3\u00101\u001a\u001f\u00104\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0000¢\u0006\u0004\b4\u0010*\u001a'\u0010\u0019\u001a\u00020\"2\u0006\u00105\u001a\u00020\"2\u0006\u00106\u001a\u00020\"2\u0006\u00107\u001a\u00020\"H\u0000¢\u0006\u0004\b\u0019\u00108¨\u00069"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/c;", "source", "destination", "Landroidx/compose/ui/graphics/colorspace/r;", "intent", "Landroidx/compose/ui/graphics/colorspace/l;", "l", "(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)Landroidx/compose/ui/graphics/colorspace/l;", "j", "Landroidx/compose/ui/graphics/colorspace/o0;", "whitePoint", "Landroidx/compose/ui/graphics/colorspace/a;", "adaptation", "d", "(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/a;)Landroidx/compose/ui/graphics/colorspace/c;", "", "x", "a", "b", "c", "g", "t", "(DDDDDD)D", "v", "e", "f", "u", "(DDDDDDDD)D", "w", "Landroidx/compose/ui/graphics/colorspace/m0;", "", "(Landroidx/compose/ui/graphics/colorspace/m0;Landroidx/compose/ui/graphics/colorspace/m0;)Z", "h", "(Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/o0;)Z", "", "i", "([F[F)Z", "m", "([F)[F", "lhs", "rhs", "n", "([F[F)[F", "p", "", "r0", "r1", "r2", "q", "([FFFF)F", "r", "s", "o", "matrix", "srcWhitePoint", "dstWhitePoint", "([F[F[F)[F", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n+ 2 Connector.kt\nandroidx/compose/ui/graphics/colorspace/ConnectorKt\n+ 3 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,717:1\n326#2:718\n728#3:719\n1#4:720\n*S KotlinDebug\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n*L\n401#1:718\n401#1:719\n401#1:720\n*E\n"})
public final class d {
    public static final double a(double d10, double d11, double d12, double d13, double d14, double d15) {
        return Math.copySign(t(d10 < 0.0d ? -d10 : d10, d11, d12, d13, d14, d15), d10);
    }

    public static final double b(double d10, double d11, double d12, double d13, double d14, double d15) {
        return Math.copySign(v(d10 < 0.0d ? -d10 : d10, d11, d12, d13, d14, d15), d10);
    }

    @JvmOverloads
    @qd.l
    public static final c c(@qd.l c cVar, @qd.l o0 o0Var) {
        return e(cVar, o0Var, null, 2, null);
    }

    @JvmOverloads
    @qd.l
    public static final c d(@qd.l c cVar, @qd.l o0 o0Var, @qd.l a aVar) {
        long jG = cVar.g();
        b.f32240b.getClass();
        if (b.h(jG, b.c())) {
            j0 j0Var = (j0) cVar;
            if (!h(j0Var.a0(), o0Var)) {
                return new j0(j0Var, n(f(aVar.d(), j0Var.a0().g(), o0Var.g()), j0Var.Z()), o0Var);
            }
        }
        return cVar;
    }

    public static c e(c cVar, o0 o0Var, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            a.f32233b.getClass();
            aVar = a.a();
        }
        return d(cVar, o0Var, aVar);
    }

    @qd.l
    public static final float[] f(@qd.l float[] fArr, @qd.l float[] fArr2, @qd.l float[] fArr3) {
        float[] fArrP = p(fArr, fArr2);
        float[] fArrP2 = p(fArr, fArr3);
        return n(m(fArr), o(new float[]{fArrP2[0] / fArrP[0], fArrP2[1] / fArrP[1], fArrP2[2] / fArrP[2]}, fArr));
    }

    public static final boolean g(@qd.l m0 m0Var, @qd.m m0 m0Var2) {
        return m0Var2 != null && Math.abs(m0Var.j() - m0Var2.j()) < 0.001d && Math.abs(m0Var.k() - m0Var2.k()) < 0.001d && Math.abs(m0Var.l() - m0Var2.l()) < 0.001d && Math.abs(m0Var.m() - m0Var2.m()) < 0.002d && Math.abs(m0Var.n() - m0Var2.n()) < 0.001d && Math.abs(m0Var.o() - m0Var2.o()) < 0.001d && Math.abs(m0Var.p() - m0Var2.p()) < 0.001d;
    }

    public static final boolean h(@qd.l o0 o0Var, @qd.l o0 o0Var2) {
        if (o0Var == o0Var2) {
            return true;
        }
        return Math.abs(o0Var.e() - o0Var2.e()) < 0.001f && Math.abs(o0Var.f() - o0Var2.f()) < 0.001f;
    }

    public static final boolean i(@qd.l float[] fArr, @qd.l float[] fArr2) {
        if (fArr == fArr2) {
            return true;
        }
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (Float.compare(fArr[i10], fArr2[i10]) != 0 && Math.abs(fArr[i10] - fArr2[i10]) > 0.001f) {
                return false;
            }
        }
        return true;
    }

    @qd.l
    public static final l j(@qd.l c cVar, @qd.l c cVar2, int i10) {
        int iD = cVar.d();
        int iD2 = cVar2.d();
        if ((iD | iD2) < 0) {
            return l(cVar, cVar2, i10);
        }
        a2<l> a2VarB = m.b();
        int i11 = iD | (iD2 << 6) | (i10 << 12);
        Object objN = a2VarB.n(i11);
        if (objN == null) {
            objN = l(cVar, cVar2, i10);
            a2VarB.j0(i11, objN);
        }
        return (l) objN;
    }

    public static l k(c cVar, c cVar2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cVar2 = k.f32281a.K();
        }
        if ((i11 & 2) != 0) {
            r.f32358b.getClass();
            i10 = r.f32359c;
        }
        return j(cVar, cVar2, i10);
    }

    private static final l l(c cVar, c cVar2, int i10) {
        if (cVar == cVar2) {
            return l.f32307g.c(cVar);
        }
        long jG = cVar.g();
        b.a aVar = b.f32240b;
        aVar.getClass();
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (b.h(jG, b.c())) {
            long jG2 = cVar2.g();
            aVar.getClass();
            if (b.h(jG2, b.c())) {
                return new l.b((j0) cVar, (j0) cVar2, i10, defaultConstructorMarker);
            }
        }
        return new l(cVar, cVar2, i10, defaultConstructorMarker);
    }

    @qd.l
    public static final float[] m(@qd.l float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[3];
        float f12 = fArr[6];
        float f13 = fArr[1];
        float f14 = fArr[4];
        float f15 = fArr[7];
        float f16 = fArr[2];
        float f17 = fArr[5];
        float f18 = fArr[8];
        float f19 = (f14 * f18) - (f15 * f17);
        float f20 = (f15 * f16) - (f13 * f18);
        float f21 = (f13 * f17) - (f14 * f16);
        float f22 = (f12 * f21) + (f11 * f20) + (f10 * f19);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f19 / f22;
        fArr2[1] = f20 / f22;
        fArr2[2] = f21 / f22;
        fArr2[3] = bb.a(f11, f18, f12 * f17, f22);
        fArr2[4] = bb.a(f12, f16, f18 * f10, f22);
        fArr2[5] = bb.a(f10, f17, f16 * f11, f22);
        fArr2[6] = bb.a(f12, f14, f11 * f15, f22);
        fArr2[7] = bb.a(f10, f15, f12 * f13, f22);
        fArr2[8] = bb.a(f11, f13, f10 * f14, f22);
        return fArr2;
    }

    @qd.l
    public static final float[] n(@qd.l float[] fArr, @qd.l float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f10 = fArr[0] * fArr2[0];
        float f11 = fArr[3];
        float f12 = fArr2[1];
        float f13 = fArr[6];
        float f14 = fArr2[2];
        fArr3[0] = (f13 * f14) + (f11 * f12) + f10;
        float f15 = fArr[1];
        float f16 = fArr2[0];
        float f17 = fArr[4];
        float f18 = fArr[7];
        float f19 = f18 * f14;
        fArr3[1] = f19 + (f12 * f17) + (f15 * f16);
        float f20 = fArr[2] * f16;
        float f21 = fArr[5];
        float f22 = (fArr2[1] * f21) + f20;
        float f23 = fArr[8];
        fArr3[2] = (f14 * f23) + f22;
        float f24 = fArr[0];
        float f25 = fArr2[3] * f24;
        float f26 = fArr2[4];
        float f27 = (f11 * f26) + f25;
        float f28 = fArr2[5];
        fArr3[3] = (f13 * f28) + f27;
        float f29 = fArr[1];
        float f30 = fArr2[3];
        float f31 = f17 * f26;
        fArr3[4] = (f18 * f28) + f31 + (f29 * f30);
        float f32 = fArr[2];
        float f33 = f28 * f23;
        fArr3[5] = f33 + (f21 * fArr2[4]) + (f30 * f32);
        float f34 = f24 * fArr2[6];
        float f35 = fArr[3];
        float f36 = fArr2[7];
        float f37 = (f35 * f36) + f34;
        float f38 = fArr2[8];
        fArr3[6] = (f13 * f38) + f37;
        float f39 = fArr2[6];
        float f40 = f18 * f38;
        fArr3[7] = f40 + (fArr[4] * f36) + (f29 * f39);
        float f41 = f23 * f38;
        fArr3[8] = f41 + (fArr[5] * fArr2[7]) + (f32 * f39);
        return fArr3;
    }

    @qd.l
    public static final float[] o(@qd.l float[] fArr, @qd.l float[] fArr2) {
        float f10 = fArr[0];
        float f11 = fArr2[0] * f10;
        float f12 = fArr[1];
        float f13 = fArr2[1] * f12;
        float f14 = fArr[2];
        return new float[]{f11, f13, fArr2[2] * f14, fArr2[3] * f10, fArr2[4] * f12, fArr2[5] * f14, f10 * fArr2[6], f12 * fArr2[7], f14 * fArr2[8]};
    }

    @qd.l
    public static final float[] p(@qd.l float[] fArr, @qd.l float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f10 = fArr2[0];
        float f11 = fArr2[1];
        float f12 = fArr2[2];
        fArr2[0] = (fArr[6] * f12) + (fArr[3] * f11) + (fArr[0] * f10);
        fArr2[1] = (fArr[7] * f12) + (fArr[4] * f11) + (fArr[1] * f10);
        fArr2[2] = (fArr[8] * f12) + (fArr[5] * f11) + (fArr[2] * f10);
        return fArr2;
    }

    public static final float q(@qd.l float[] fArr, float f10, float f11, float f12) {
        return (fArr[6] * f12) + (fArr[3] * f11) + (fArr[0] * f10);
    }

    public static final float r(@qd.l float[] fArr, float f10, float f11, float f12) {
        return (fArr[7] * f12) + (fArr[4] * f11) + (fArr[1] * f10);
    }

    public static final float s(@qd.l float[] fArr, float f10, float f11, float f12) {
        return (fArr[8] * f12) + (fArr[5] * f11) + (fArr[2] * f10);
    }

    public static final double t(double d10, double d11, double d12, double d13, double d14, double d15) {
        return d10 >= d14 * d13 ? (Math.pow(d10, 1.0d / d15) - d12) / d11 : d10 / d13;
    }

    public static final double u(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        return d10 >= d14 * d13 ? (Math.pow(d10 - d15, 1.0d / d17) - d12) / d11 : (d10 - d16) / d13;
    }

    public static final double v(double d10, double d11, double d12, double d13, double d14, double d15) {
        return d10 >= d14 ? Math.pow((d11 * d10) + d12, d15) : d13 * d10;
    }

    public static final double w(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        return d10 >= d14 ? Math.pow((d11 * d10) + d12, d17) + d15 : (d13 * d10) + d16;
    }
}