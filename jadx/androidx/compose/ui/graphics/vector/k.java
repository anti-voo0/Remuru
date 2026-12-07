package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.vector.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PathParser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0014\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a_\u0010\r\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0013\u001a_\u0010\f\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u001a\u001a\u0014\u0010\u001b\u001a\u00020\u0007*\u00020\u0007H\u0082\b¢\u0006\u0004\b\u001b\u0010\u001c\"\u001a\u0010!\u001a\u00020\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"", "Landroidx/compose/ui/graphics/vector/h;", "Landroidx/compose/ui/graphics/d4;", "target", "d", "(Ljava/util/List;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;", "p", "", "x0", "y0", "x1", "y1", "a", "b", "theta", "", "isMoreThanHalf", "isPositiveArc", "", "(Landroidx/compose/ui/graphics/d4;DDDDDDDZZ)V", "cx", "cy", "e1x", "e1y", "start", "sweep", "(Landroidx/compose/ui/graphics/d4;DDDDDDDDD)V", "f", "(D)D", "", "[F", "c", "()[F", "EmptyArray", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,573:1\n572#1:579\n35#2,5:574\n*S KotlinDebug\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n*L\n432#1:579\n234#1:574,5\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final float[] f33269a = new float[0];

    private static final void a(d4 d4Var, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18) {
        double d19 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d18 * d19) / 3.141592653589793d));
        double dCos = Math.cos(d16);
        double dSin = Math.sin(d16);
        double dCos2 = Math.cos(d17);
        double dSin2 = Math.sin(d17);
        double d20 = d12;
        double d21 = -d20;
        double d22 = d21 * dCos;
        double d23 = d13 * dSin;
        double d24 = (d22 * dSin2) - (d23 * dCos2);
        double d25 = d21 * dSin;
        double d26 = d13 * dCos;
        double d27 = (dCos2 * d26) + (dSin2 * d25);
        double d28 = d18 / ((double) iCeil);
        double d29 = d27;
        double d30 = d24;
        int i10 = 0;
        double d31 = d14;
        double d32 = d15;
        double d33 = d17;
        while (i10 < iCeil) {
            double d34 = d33 + d28;
            double dSin3 = Math.sin(d34);
            double dCos3 = Math.cos(d34);
            double d35 = dCos;
            double dA = b0.g.a(d20, d35, dCos3, d10) - (d23 * dSin3);
            double d36 = dSin;
            double dA2 = (d26 * dSin3) + b0.g.a(d12, d36, dCos3, d11);
            double d37 = (d22 * dSin3) - (d23 * dCos3);
            double d38 = (dCos3 * d26) + (dSin3 * d25);
            double d39 = d34 - d33;
            int i11 = i10;
            double dTan = Math.tan(d39 / ((double) 2));
            double dSqrt = ((Math.sqrt(b0.g.a(dTan, 3.0d, dTan, d19)) - ((double) 1)) * Math.sin(d39)) / ((double) 3);
            d4Var.T((float) ((d30 * dSqrt) + d31), (float) ((d29 * dSqrt) + d32), (float) (dA - (dSqrt * d37)), (float) (dA2 - (dSqrt * d38)), (float) dA, (float) dA2);
            i10 = i11 + 1;
            d20 = d12;
            d28 = d28;
            d31 = dA;
            d32 = dA2;
            d33 = d34;
            d29 = d38;
            dSin = d36;
            d30 = d37;
            dCos = d35;
        }
    }

    private static final void b(d4 d4Var, double d10, double d11, double d12, double d13, double d14, double d15, double d16, boolean z10, boolean z11) {
        double d17;
        double d18;
        double d19 = (d16 / ((double) org.objectweb.asm.w.f117711o3)) * 3.141592653589793d;
        double dCos = Math.cos(d19);
        double dSin = Math.sin(d19);
        double d20 = ((d11 * dSin) + (d10 * dCos)) / d14;
        double d21 = ((d11 * dCos) + ((-d10) * dSin)) / d15;
        double d22 = ((d13 * dSin) + (d12 * dCos)) / d14;
        double d23 = ((d13 * dCos) + ((-d12) * dSin)) / d15;
        double d24 = d20 - d22;
        double d25 = d21 - d23;
        double d26 = 2;
        double d27 = (d20 + d22) / d26;
        double d28 = (d21 + d23) / d26;
        double d29 = (d25 * d25) + (d24 * d24);
        if (d29 == 0.0d) {
            return;
        }
        double d30 = (1.0d / d29) - 0.25d;
        if (d30 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d29) / 1.99999d);
            b(d4Var, d10, d11, d12, d13, d14 * dSqrt, d15 * dSqrt, d16, z10, z11);
            return;
        }
        double dSqrt2 = Math.sqrt(d30);
        double d31 = d24 * dSqrt2;
        double d32 = dSqrt2 * d25;
        if (z10 == z11) {
            d17 = d27 - d32;
            d18 = d28 + d31;
        } else {
            d17 = d27 + d32;
            d18 = d28 - d31;
        }
        double dAtan2 = Math.atan2(d21 - d18, d20 - d17);
        double dAtan22 = Math.atan2(d23 - d18, d22 - d17) - dAtan2;
        if (z11 != (dAtan22 >= 0.0d)) {
            dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d33 = d17 * d14;
        double d34 = d18 * d15;
        a(d4Var, (d33 * dCos) - (d34 * dSin), (d34 * dCos) + (d33 * dSin), d14, d15, d10, d11, d19, dAtan2, dAtan22);
    }

    @qd.l
    public static final float[] c() {
        return f33269a;
    }

    @qd.l
    public static final d4 d(@qd.l List<? extends h> list, @qd.l d4 d4Var) {
        int i10;
        float f10;
        int i11;
        h hVar;
        float f11;
        float f12;
        float fI;
        float fK;
        float fJ;
        float fL;
        float fL2;
        float f13;
        float f14;
        float fI2;
        float fK2;
        float fJ2;
        float fL3;
        float fP;
        float f15;
        float f16;
        float fG;
        float fH;
        List<? extends h> list2 = list;
        d4 d4Var2 = d4Var;
        int iY = d4Var2.y();
        d4Var2.rewind();
        d4Var2.N(iY);
        h hVar2 = list2.isEmpty() ? h.b.f33170d : list2.get(0);
        int size = list2.size();
        float f17 = 0.0f;
        int i12 = 0;
        float fL4 = 0.0f;
        float fM = 0.0f;
        float fG2 = 0.0f;
        float fH2 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        while (i12 < size) {
            h hVar3 = list2.get(i12);
            if (hVar3 instanceof h.b) {
                d4Var2.close();
                i10 = size;
                f10 = f17;
                i11 = i12;
                hVar = hVar3;
                fL4 = f18;
                fG2 = fL4;
                fM = f19;
            } else {
                if (hVar3 instanceof h.n) {
                    h.n nVar = (h.n) hVar3;
                    fG = nVar.g() + fG2;
                    fH = nVar.h() + fH2;
                    d4Var2.e(nVar.g(), nVar.h());
                } else if (hVar3 instanceof h.f) {
                    h.f fVar = (h.f) hVar3;
                    fG = fVar.g();
                    fH = fVar.h();
                    d4Var2.E(fVar.g(), fVar.h());
                } else {
                    if (hVar3 instanceof h.m) {
                        h.m mVar = (h.m) hVar3;
                        d4Var2.W(mVar.g(), mVar.h());
                        fJ = mVar.g() + fG2;
                        fL2 = mVar.h();
                    } else {
                        if (hVar3 instanceof h.e) {
                            h.e eVar = (h.e) hVar3;
                            d4Var2.I(eVar.g(), eVar.h());
                            fJ = eVar.g();
                            fL = eVar.h();
                        } else {
                            if (hVar3 instanceof h.l) {
                                h.l lVar = (h.l) hVar3;
                                d4Var2.W(lVar.f(), f17);
                                f16 = lVar.f() + fG2;
                            } else if (hVar3 instanceof h.d) {
                                h.d dVar = (h.d) hVar3;
                                d4Var2.I(dVar.f(), fH2);
                                f16 = dVar.f();
                            } else {
                                if (hVar3 instanceof h.r) {
                                    h.r rVar = (h.r) hVar3;
                                    d4Var2.W(f17, rVar.f());
                                    f15 = rVar.f() + fH2;
                                } else if (hVar3 instanceof h.s) {
                                    h.s sVar = (h.s) hVar3;
                                    d4Var2.I(fG2, sVar.f());
                                    f15 = sVar.f();
                                } else {
                                    if (hVar3 instanceof h.k) {
                                        h.k kVar = (h.k) hVar3;
                                        d4Var2.f(kVar.k(), kVar.n(), kVar.l(), kVar.o(), kVar.m(), kVar.p());
                                        fI2 = kVar.l() + fG2;
                                        fK2 = kVar.o() + fH2;
                                        fJ2 = kVar.m() + fG2;
                                        fL3 = kVar.p();
                                    } else if (hVar3 instanceof h.c) {
                                        h.c cVar = (h.c) hVar3;
                                        d4Var.T(cVar.k(), cVar.n(), cVar.l(), cVar.o(), cVar.m(), cVar.p());
                                        fI2 = cVar.l();
                                        fK2 = cVar.o();
                                        fJ2 = cVar.m();
                                        fP = cVar.p();
                                        fG2 = fJ2;
                                        fH2 = fP;
                                        i10 = size;
                                        f10 = f17;
                                        i11 = i12;
                                        hVar = hVar3;
                                        fL4 = fI2;
                                        fM = fK2;
                                        i12 = i11 + 1;
                                        d4Var2 = d4Var;
                                        hVar2 = hVar;
                                        f17 = f10;
                                        size = i10;
                                        list2 = list;
                                    } else if (hVar3 instanceof h.p) {
                                        if (hVar2.a()) {
                                            float f20 = fG2 - fL4;
                                            f14 = fH2 - fM;
                                            f13 = f20;
                                        } else {
                                            f13 = f17;
                                            f14 = f13;
                                        }
                                        h.p pVar = (h.p) hVar3;
                                        d4Var.f(f13, f14, pVar.i(), pVar.k(), pVar.j(), pVar.l());
                                        fI2 = pVar.i() + fG2;
                                        fK2 = pVar.k() + fH2;
                                        fJ2 = pVar.j() + fG2;
                                        fL3 = pVar.l();
                                    } else {
                                        if (hVar3 instanceof h.C0240h) {
                                            if (hVar2.a()) {
                                                float f21 = 2;
                                                fG2 = (fG2 * f21) - fL4;
                                                fH2 = (f21 * fH2) - fM;
                                            }
                                            h.C0240h c0240h = (h.C0240h) hVar3;
                                            d4Var.T(fG2, fH2, c0240h.i(), c0240h.k(), c0240h.j(), c0240h.l());
                                            fI = c0240h.i();
                                            fK = c0240h.k();
                                            float fJ3 = c0240h.j();
                                            float fL5 = c0240h.l();
                                            fG2 = fJ3;
                                            fH2 = fL5;
                                        } else if (hVar3 instanceof h.o) {
                                            h.o oVar = (h.o) hVar3;
                                            d4Var.p(oVar.i(), oVar.k(), oVar.j(), oVar.l());
                                            fL4 = oVar.i() + fG2;
                                            fM = oVar.k() + fH2;
                                            fJ = oVar.j() + fG2;
                                            fL2 = oVar.l();
                                        } else if (hVar3 instanceof h.g) {
                                            h.g gVar = (h.g) hVar3;
                                            d4Var.O(gVar.i(), gVar.k(), gVar.j(), gVar.l());
                                            fL4 = gVar.i();
                                            fM = gVar.k();
                                            fJ = gVar.j();
                                            fL = gVar.l();
                                        } else if (hVar3 instanceof h.q) {
                                            if (hVar2.b()) {
                                                f11 = fG2 - fL4;
                                                f12 = fH2 - fM;
                                            } else {
                                                f11 = f17;
                                                f12 = f11;
                                            }
                                            h.q qVar = (h.q) hVar3;
                                            d4Var.p(f11, f12, qVar.g(), qVar.h());
                                            fI = f11 + fG2;
                                            fK = f12 + fH2;
                                            float fG3 = qVar.g() + fG2;
                                            fH2 = qVar.h() + fH2;
                                            fG2 = fG3;
                                        } else if (hVar3 instanceof h.i) {
                                            if (hVar2.b()) {
                                                float f22 = 2;
                                                fG2 = (fG2 * f22) - fL4;
                                                fH2 = (f22 * fH2) - fM;
                                            }
                                            h.i iVar = (h.i) hVar3;
                                            d4Var.O(fG2, fH2, iVar.g(), iVar.h());
                                            float f23 = fG2;
                                            fG2 = iVar.g();
                                            fL4 = f23;
                                            i10 = size;
                                            f10 = f17;
                                            i11 = i12;
                                            fM = fH2;
                                            hVar = hVar3;
                                            fH2 = iVar.h();
                                            i12 = i11 + 1;
                                            d4Var2 = d4Var;
                                            hVar2 = hVar;
                                            f17 = f10;
                                            size = i10;
                                            list2 = list;
                                        } else if (hVar3 instanceof h.j) {
                                            h.j jVar = (h.j) hVar3;
                                            float fL6 = jVar.l() + fG2;
                                            float fM2 = jVar.m() + fH2;
                                            hVar = hVar3;
                                            i10 = size;
                                            i11 = i12;
                                            f10 = f17;
                                            b(d4Var, fG2, fH2, fL6, fM2, jVar.n(), jVar.p(), jVar.o(), jVar.q(), jVar.r());
                                            fL4 = fL6;
                                            fG2 = fL4;
                                            fM = fM2;
                                        } else {
                                            i10 = size;
                                            f10 = f17;
                                            i11 = i12;
                                            hVar = hVar3;
                                            if (!(hVar instanceof h.a)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            h.a aVar = (h.a) hVar;
                                            b(d4Var, fG2, fH2, aVar.l(), aVar.m(), aVar.n(), aVar.p(), aVar.o(), aVar.q(), aVar.r());
                                            fL4 = aVar.l();
                                            fG2 = fL4;
                                            fM = aVar.m();
                                        }
                                        i10 = size;
                                        f10 = f17;
                                        i11 = i12;
                                        hVar = hVar3;
                                        fM = fK;
                                        fL4 = fI;
                                        i12 = i11 + 1;
                                        d4Var2 = d4Var;
                                        hVar2 = hVar;
                                        f17 = f10;
                                        size = i10;
                                        list2 = list;
                                    }
                                    fP = fL3 + fH2;
                                    fG2 = fJ2;
                                    fH2 = fP;
                                    i10 = size;
                                    f10 = f17;
                                    i11 = i12;
                                    hVar = hVar3;
                                    fL4 = fI2;
                                    fM = fK2;
                                    i12 = i11 + 1;
                                    d4Var2 = d4Var;
                                    hVar2 = hVar;
                                    f17 = f10;
                                    size = i10;
                                    list2 = list;
                                }
                                fH2 = f15;
                                i10 = size;
                                f10 = f17;
                                i11 = i12;
                                hVar = hVar3;
                                i12 = i11 + 1;
                                d4Var2 = d4Var;
                                hVar2 = hVar;
                                f17 = f10;
                                size = i10;
                                list2 = list;
                            }
                            fG2 = f16;
                            i10 = size;
                            f10 = f17;
                            i11 = i12;
                            hVar = hVar3;
                            i12 = i11 + 1;
                            d4Var2 = d4Var;
                            hVar2 = hVar;
                            f17 = f10;
                            size = i10;
                            list2 = list;
                        }
                        fH2 = fL;
                        fG2 = fJ;
                        i10 = size;
                        f10 = f17;
                        i11 = i12;
                        hVar = hVar3;
                        i12 = i11 + 1;
                        d4Var2 = d4Var;
                        hVar2 = hVar;
                        f17 = f10;
                        size = i10;
                        list2 = list;
                    }
                    fL = fL2 + fH2;
                    fH2 = fL;
                    fG2 = fJ;
                    i10 = size;
                    f10 = f17;
                    i11 = i12;
                    hVar = hVar3;
                    i12 = i11 + 1;
                    d4Var2 = d4Var;
                    hVar2 = hVar;
                    f17 = f10;
                    size = i10;
                    list2 = list;
                }
                fG2 = fG;
                f18 = fG2;
                fH2 = fH;
                f19 = fH2;
                i10 = size;
                f10 = f17;
                i11 = i12;
                hVar = hVar3;
                i12 = i11 + 1;
                d4Var2 = d4Var;
                hVar2 = hVar;
                f17 = f10;
                size = i10;
                list2 = list;
            }
            fH2 = fM;
            i12 = i11 + 1;
            d4Var2 = d4Var;
            hVar2 = hVar;
            f17 = f10;
            size = i10;
            list2 = list;
        }
        return d4Var;
    }

    public static /* synthetic */ d4 e(List list, d4 d4Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d4Var = c1.a();
        }
        d(list, d4Var);
        return d4Var;
    }

    private static final double f(double d10) {
        return (d10 / ((double) org.objectweb.asm.w.f117711o3)) * 3.141592653589793d;
    }
}