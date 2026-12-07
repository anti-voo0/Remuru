package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Direct.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f39882a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f39883b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b.a f39884c = new b.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f39885d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f39886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f39887f;

    private static boolean a(int i10, androidx.constraintlayout.core.widgets.e eVar) {
        e.b bVar;
        e.b bVar2;
        e.b bVarH = eVar.H();
        e.b bVarJ0 = eVar.j0();
        androidx.constraintlayout.core.widgets.f fVar = eVar.U() != null ? (androidx.constraintlayout.core.widgets.f) eVar.U() : null;
        if (fVar != null) {
            fVar.H();
            e.b bVar3 = e.b.FIXED;
        }
        if (fVar != null) {
            fVar.j0();
            e.b bVar4 = e.b.FIXED;
        }
        e.b bVar5 = e.b.FIXED;
        boolean z10 = bVarH == bVar5 || eVar.G0() || bVarH == e.b.WRAP_CONTENT || (bVarH == (bVar2 = e.b.MATCH_CONSTRAINT) && eVar.f40039w == 0 && eVar.f40006f0 == 0.0f && eVar.r0(0)) || (bVarH == bVar2 && eVar.f40039w == 1 && eVar.u0(0, eVar.m0()));
        boolean z11 = bVarJ0 == bVar5 || eVar.H0() || bVarJ0 == e.b.WRAP_CONTENT || (bVarJ0 == (bVar = e.b.MATCH_CONSTRAINT) && eVar.f40041x == 0 && eVar.f40006f0 == 0.0f && eVar.r0(1)) || (bVarJ0 == bVar && eVar.f40041x == 1 && eVar.u0(1, eVar.D()));
        return (eVar.f40006f0 > 0.0f && (z10 || z11)) || (z10 && z11);
    }

    private static void b(int i10, androidx.constraintlayout.core.widgets.e eVar, b.InterfaceC0316b interfaceC0316b, boolean z10) {
        androidx.constraintlayout.core.widgets.d dVar;
        androidx.constraintlayout.core.widgets.d dVar2;
        boolean z11;
        androidx.constraintlayout.core.widgets.d dVar3;
        androidx.constraintlayout.core.widgets.d dVar4;
        if (eVar.z0()) {
            return;
        }
        boolean z12 = true;
        f39886e++;
        if (!(eVar instanceof androidx.constraintlayout.core.widgets.f) && eVar.F0()) {
            int i11 = i10 + 1;
            if (a(i11, eVar)) {
                androidx.constraintlayout.core.widgets.f.S2(i11, eVar, interfaceC0316b, new b.a(), b.a.f39843k);
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR = eVar.r(d.a.LEFT);
        androidx.constraintlayout.core.widgets.d dVarR2 = eVar.r(d.a.RIGHT);
        int iF = dVarR.f();
        int iF2 = dVarR2.f();
        if (dVarR.e() != null && dVarR.o()) {
            Iterator<androidx.constraintlayout.core.widgets.d> it = dVarR.e().iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.widgets.d next = it.next();
                androidx.constraintlayout.core.widgets.e eVar2 = next.f39963d;
                int i12 = i10 + 1;
                boolean zA = a(i12, eVar2);
                if (eVar2.F0() && zA) {
                    z11 = z12;
                    androidx.constraintlayout.core.widgets.f.S2(i12, eVar2, interfaceC0316b, new b.a(), b.a.f39843k);
                } else {
                    z11 = z12;
                }
                boolean z13 = ((next == eVar2.Q && (dVar4 = eVar2.S.f39965f) != null && dVar4.o()) || (next == eVar2.S && (dVar3 = eVar2.Q.f39965f) != null && dVar3.o())) ? z11 : false;
                e.b bVarH = eVar2.H();
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarH != bVar || zA) {
                    if (!eVar2.F0()) {
                        androidx.constraintlayout.core.widgets.d dVar5 = eVar2.Q;
                        if (next == dVar5 && eVar2.S.f39965f == null) {
                            int iG = dVar5.g() + iF;
                            eVar2.r1(iG, eVar2.m0() + iG);
                            b(i12, eVar2, interfaceC0316b, z10);
                        } else {
                            androidx.constraintlayout.core.widgets.d dVar6 = eVar2.S;
                            if (next == dVar6 && dVar5.f39965f == null) {
                                int iG2 = iF - dVar6.g();
                                eVar2.r1(iG2 - eVar2.m0(), iG2);
                                b(i12, eVar2, interfaceC0316b, z10);
                            } else if (z13 && !eVar2.B0()) {
                                f(i12, interfaceC0316b, eVar2, z10);
                            }
                        }
                    }
                } else if (eVar2.H() == bVar && eVar2.A >= 0 && eVar2.f40045z >= 0 && ((eVar2.l0() == 8 || (eVar2.f40039w == 0 && eVar2.A() == 0.0f)) && !eVar2.B0() && !eVar2.E0() && z13 && !eVar2.B0())) {
                    g(i12, eVar, interfaceC0316b, eVar2, z10);
                }
                z12 = z11;
            }
        }
        boolean z14 = z12;
        if (eVar instanceof androidx.constraintlayout.core.widgets.h) {
            return;
        }
        if (dVarR2.e() != null && dVarR2.o()) {
            Iterator<androidx.constraintlayout.core.widgets.d> it2 = dVarR2.e().iterator();
            while (it2.hasNext()) {
                androidx.constraintlayout.core.widgets.d next2 = it2.next();
                androidx.constraintlayout.core.widgets.e eVar3 = next2.f39963d;
                int i13 = i10 + 1;
                boolean zA2 = a(i13, eVar3);
                if (eVar3.F0() && zA2) {
                    androidx.constraintlayout.core.widgets.f.S2(i13, eVar3, interfaceC0316b, new b.a(), b.a.f39843k);
                }
                boolean z15 = ((next2 == eVar3.Q && (dVar2 = eVar3.S.f39965f) != null && dVar2.o()) || (next2 == eVar3.S && (dVar = eVar3.Q.f39965f) != null && dVar.o())) ? z14 : false;
                e.b bVarH2 = eVar3.H();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVarH2 != bVar2 || zA2) {
                    if (!eVar3.F0()) {
                        androidx.constraintlayout.core.widgets.d dVar7 = eVar3.Q;
                        if (next2 == dVar7 && eVar3.S.f39965f == null) {
                            int iG3 = dVar7.g() + iF2;
                            eVar3.r1(iG3, eVar3.m0() + iG3);
                            b(i13, eVar3, interfaceC0316b, z10);
                        } else {
                            androidx.constraintlayout.core.widgets.d dVar8 = eVar3.S;
                            if (next2 == dVar8 && dVar7.f39965f == null) {
                                int iG4 = iF2 - dVar8.g();
                                eVar3.r1(iG4 - eVar3.m0(), iG4);
                                b(i13, eVar3, interfaceC0316b, z10);
                            } else if (z15 && !eVar3.B0()) {
                                f(i13, interfaceC0316b, eVar3, z10);
                            }
                        }
                    }
                } else if (eVar3.H() == bVar2 && eVar3.A >= 0 && eVar3.f40045z >= 0 && (eVar3.l0() == 8 || (eVar3.f40039w == 0 && eVar3.A() == 0.0f))) {
                    if (!eVar3.B0() && !eVar3.E0() && z15 && !eVar3.B0()) {
                        g(i13, eVar, interfaceC0316b, eVar3, z10);
                    }
                }
            }
        }
        eVar.N0();
    }

    public static String c(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        sb2.append("+-(" + i10 + ") ");
        return sb2.toString();
    }

    private static void d(int i10, androidx.constraintlayout.core.widgets.a aVar, b.InterfaceC0316b interfaceC0316b, int i11, boolean z10) {
        if (aVar.n2()) {
            if (i11 == 0) {
                b(i10 + 1, aVar, interfaceC0316b, z10);
            } else {
                k(i10 + 1, aVar, interfaceC0316b);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0151  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean e(androidx.constraintlayout.core.widgets.f fVar, androidx.constraintlayout.core.e eVar, int i10, int i11, androidx.constraintlayout.core.widgets.c cVar, boolean z10, boolean z11, boolean z12) {
        int i12;
        int iD;
        boolean z13;
        androidx.constraintlayout.core.e eVar2;
        androidx.constraintlayout.core.widgets.e eVar3;
        androidx.constraintlayout.core.widgets.e eVar4;
        if (z12) {
            return false;
        }
        if (i10 == 0) {
            if (!fVar.G0()) {
                return false;
            }
        } else if (!fVar.H0()) {
            return false;
        }
        boolean zP2 = fVar.P2();
        androidx.constraintlayout.core.widgets.e eVarC = cVar.c();
        androidx.constraintlayout.core.widgets.e eVarG = cVar.g();
        androidx.constraintlayout.core.widgets.e eVarE = cVar.e();
        androidx.constraintlayout.core.widgets.e eVarI = cVar.i();
        androidx.constraintlayout.core.widgets.e eVarF = cVar.f();
        androidx.constraintlayout.core.widgets.d dVar = eVarC.Y[i11];
        int i13 = i11 + 1;
        androidx.constraintlayout.core.widgets.d dVar2 = eVarG.Y[i13];
        androidx.constraintlayout.core.widgets.d dVar3 = dVar.f39965f;
        if (dVar3 == null || dVar2.f39965f == null || !dVar3.o() || !dVar2.f39965f.o() || eVarE == null || eVarI == null) {
            return false;
        }
        int iG = eVarE.Y[i11].g() + dVar.f39965f.f();
        int iF = dVar2.f39965f.f() - eVarI.Y[i13].g();
        int i14 = iF - iG;
        if (i14 <= 0) {
            return false;
        }
        b.a aVar = new b.a();
        androidx.constraintlayout.core.widgets.e eVar5 = eVarC;
        boolean z14 = false;
        int i15 = 0;
        int i16 = 0;
        int iG2 = 0;
        while (true) {
            androidx.constraintlayout.core.widgets.e eVar6 = null;
            if (z14) {
                androidx.constraintlayout.core.widgets.e eVar7 = eVarC;
                androidx.constraintlayout.core.widgets.e eVar8 = eVarF;
                if (i15 == 0 || i15 != i16 || i14 < iG2) {
                    return false;
                }
                int i17 = i14 - iG2;
                if (!z10) {
                    if (z11 && i15 > 2) {
                        i12 = 1;
                        i17 = (i17 / i15) - 1;
                    }
                    if (i15 != i12) {
                        int iE = (int) ((i17 * (i10 == 0 ? eVar8.E() : eVar8.g0())) + iG + 0.5f);
                        if (i10 == 0) {
                            eVarE.r1(iE, eVarE.m0() + iE);
                        } else {
                            eVarE.u1(iE, eVarE.D() + iE);
                        }
                        b(1, eVarE, fVar.H2(), zP2);
                        return true;
                    }
                    if (!z10) {
                        if (!z11) {
                            return true;
                        }
                        if (i15 != 2) {
                            return false;
                        }
                        if (i10 == 0) {
                            eVarE.r1(iG, eVarE.m0() + iG);
                            eVarI.r1(iF - eVarI.m0(), iF);
                            b(1, eVarE, fVar.H2(), zP2);
                            b(1, eVarI, fVar.H2(), zP2);
                            return true;
                        }
                        eVarE.u1(iG, eVarE.D() + iG);
                        eVarI.u1(iF - eVarI.D(), iF);
                        k(1, eVarE, fVar.H2());
                        k(1, eVarI, fVar.H2());
                        return true;
                    }
                    int iG3 = iG + i17;
                    androidx.constraintlayout.core.widgets.e eVar9 = eVar7;
                    boolean z15 = false;
                    ?? r62 = i12;
                    while (!z15) {
                        if (eVar9.l0() == 8) {
                            if (i10 == 0) {
                                eVar9.r1(iG3, iG3);
                                b(r62, eVar9, fVar.H2(), zP2);
                            } else {
                                eVar9.u1(iG3, iG3);
                                k(r62, eVar9, fVar.H2());
                            }
                            eVar2 = eVar;
                            z13 = false;
                        } else {
                            int iG4 = eVar9.Y[i11].g() + iG3;
                            if (i10 == 0) {
                                eVar9.r1(iG4, eVar9.m0() + iG4);
                                b(1, eVar9, fVar.H2(), zP2);
                                iD = eVar9.m0();
                            } else {
                                eVar9.u1(iG4, eVar9.D() + iG4);
                                k(1, eVar9, fVar.H2());
                                iD = eVar9.D();
                            }
                            iG3 = eVar9.Y[i13].g() + iD + iG4 + i17;
                            z13 = false;
                            eVar2 = eVar;
                        }
                        eVar9.g(eVar2, z13);
                        androidx.constraintlayout.core.widgets.d dVar4 = eVar9.Y[i13].f39965f;
                        if (dVar4 != null) {
                            eVar3 = dVar4.f39963d;
                            androidx.constraintlayout.core.widgets.d dVar5 = eVar3.Y[i11].f39965f;
                            if (dVar5 == null || dVar5.f39963d != eVar9) {
                                eVar3 = null;
                            }
                        }
                        if (eVar3 != null) {
                            eVar9 = eVar3;
                        } else {
                            z15 = true;
                        }
                        r62 = 1;
                    }
                    return r62;
                }
                i17 /= i15 + 1;
                i12 = 1;
                if (i15 != i12) {
                }
            } else {
                if (!a(1, eVar5)) {
                    return false;
                }
                androidx.constraintlayout.core.widgets.e eVar10 = eVarC;
                if (eVar5.f39998b0[i10] == e.b.MATCH_CONSTRAINT) {
                    return false;
                }
                if (eVar5.F0()) {
                    eVar4 = eVarF;
                    androidx.constraintlayout.core.widgets.f.S2(1, eVar5, fVar.H2(), aVar, b.a.f39843k);
                } else {
                    eVar4 = eVarF;
                }
                iG2 = eVar5.Y[i13].g() + (i10 == 0 ? eVar5.m0() : eVar5.D()) + eVar5.Y[i11].g() + iG2;
                i16++;
                if (eVar5.l0() != 8) {
                    i15++;
                }
                androidx.constraintlayout.core.widgets.d dVar6 = eVar5.Y[i13].f39965f;
                if (dVar6 != null) {
                    androidx.constraintlayout.core.widgets.e eVar11 = dVar6.f39963d;
                    androidx.constraintlayout.core.widgets.d dVar7 = eVar11.Y[i11].f39965f;
                    if (dVar7 != null && dVar7.f39963d == eVar5) {
                        eVar6 = eVar11;
                    }
                }
                if (eVar6 != null) {
                    eVar5 = eVar6;
                } else {
                    z14 = true;
                }
                eVarC = eVar10;
                eVarF = eVar4;
            }
        }
    }

    private static void f(int i10, b.InterfaceC0316b interfaceC0316b, androidx.constraintlayout.core.widgets.e eVar, boolean z10) {
        float fE = eVar.E();
        int iF = eVar.Q.f39965f.f();
        int iF2 = eVar.S.f39965f.f();
        int iG = eVar.Q.g() + iF;
        int iG2 = iF2 - eVar.S.g();
        if (iF == iF2) {
            fE = 0.5f;
        } else {
            iF = iG;
            iF2 = iG2;
        }
        int iM0 = eVar.m0();
        int i11 = (iF2 - iF) - iM0;
        if (iF > iF2) {
            i11 = (iF - iF2) - iM0;
        }
        int i12 = ((int) (i11 > 0 ? (fE * i11) + 0.5f : fE * i11)) + iF;
        int i13 = i12 + iM0;
        if (iF > iF2) {
            i13 = i12 - iM0;
        }
        eVar.r1(i12, i13);
        b(i10 + 1, eVar, interfaceC0316b, z10);
    }

    private static void g(int i10, androidx.constraintlayout.core.widgets.e eVar, b.InterfaceC0316b interfaceC0316b, androidx.constraintlayout.core.widgets.e eVar2, boolean z10) {
        float fE = eVar2.E();
        int iG = eVar2.Q.g() + eVar2.Q.f39965f.f();
        int iF = eVar2.S.f39965f.f() - eVar2.S.g();
        if (iF >= iG) {
            int iM0 = eVar2.m0();
            if (eVar2.l0() != 8) {
                int i11 = eVar2.f40039w;
                if (i11 == 2) {
                    iM0 = (int) (eVar2.E() * 0.5f * (eVar instanceof androidx.constraintlayout.core.widgets.f ? eVar.m0() : eVar.U().m0()));
                } else if (i11 == 0) {
                    iM0 = iF - iG;
                }
                iM0 = Math.max(eVar2.f40045z, iM0);
                int i12 = eVar2.A;
                if (i12 > 0) {
                    iM0 = Math.min(i12, iM0);
                }
            }
            int i13 = iG + ((int) ((fE * ((iF - iG) - iM0)) + 0.5f));
            eVar2.r1(i13, iM0 + i13);
            b(i10 + 1, eVar2, interfaceC0316b, z10);
        }
    }

    private static void h(int i10, b.InterfaceC0316b interfaceC0316b, androidx.constraintlayout.core.widgets.e eVar) {
        float fG0 = eVar.g0();
        int iF = eVar.R.f39965f.f();
        int iF2 = eVar.T.f39965f.f();
        int iG = eVar.R.g() + iF;
        int iG2 = iF2 - eVar.T.g();
        if (iF == iF2) {
            fG0 = 0.5f;
        } else {
            iF = iG;
            iF2 = iG2;
        }
        int iD = eVar.D();
        int i11 = (iF2 - iF) - iD;
        if (iF > iF2) {
            i11 = (iF - iF2) - iD;
        }
        int i12 = (int) (i11 > 0 ? (fG0 * i11) + 0.5f : fG0 * i11);
        int i13 = iF + i12;
        int i14 = i13 + iD;
        if (iF > iF2) {
            i13 = iF - i12;
            i14 = i13 - iD;
        }
        eVar.u1(i13, i14);
        k(i10 + 1, eVar, interfaceC0316b);
    }

    private static void i(int i10, androidx.constraintlayout.core.widgets.e eVar, b.InterfaceC0316b interfaceC0316b, androidx.constraintlayout.core.widgets.e eVar2) {
        float fG0 = eVar2.g0();
        int iG = eVar2.R.g() + eVar2.R.f39965f.f();
        int iF = eVar2.T.f39965f.f() - eVar2.T.g();
        if (iF >= iG) {
            int iD = eVar2.D();
            if (eVar2.l0() != 8) {
                int i11 = eVar2.f40041x;
                if (i11 == 2) {
                    iD = (int) (fG0 * 0.5f * (eVar instanceof androidx.constraintlayout.core.widgets.f ? eVar.D() : eVar.U().D()));
                } else if (i11 == 0) {
                    iD = iF - iG;
                }
                iD = Math.max(eVar2.C, iD);
                int i12 = eVar2.D;
                if (i12 > 0) {
                    iD = Math.min(i12, iD);
                }
            }
            int i13 = iG + ((int) ((fG0 * ((iF - iG) - iD)) + 0.5f));
            eVar2.u1(i13, iD + i13);
            k(i10 + 1, eVar2, interfaceC0316b);
        }
    }

    public static void j(androidx.constraintlayout.core.widgets.f fVar, b.InterfaceC0316b interfaceC0316b) {
        e.b bVarH = fVar.H();
        e.b bVarJ0 = fVar.j0();
        f39886e = 0;
        f39887f = 0;
        fVar.V0();
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = fVar.m2();
        int size = arrayListM2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayListM2.get(i10).V0();
        }
        boolean zP2 = fVar.P2();
        if (bVarH == e.b.FIXED) {
            fVar.r1(0, fVar.m0());
        } else {
            fVar.s1(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.constraintlayout.core.widgets.e eVar = arrayListM2.get(i11);
            if (eVar instanceof androidx.constraintlayout.core.widgets.h) {
                androidx.constraintlayout.core.widgets.h hVar = (androidx.constraintlayout.core.widgets.h) eVar;
                if (hVar.o2() == 1) {
                    if (hVar.p2() != -1) {
                        hVar.x2(hVar.p2());
                    } else if (hVar.r2() != -1 && fVar.G0()) {
                        hVar.x2(fVar.m0() - hVar.r2());
                    } else if (fVar.G0()) {
                        hVar.x2((int) ((hVar.s2() * fVar.m0()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((eVar instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) eVar).s2() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                androidx.constraintlayout.core.widgets.e eVar2 = arrayListM2.get(i12);
                if (eVar2 instanceof androidx.constraintlayout.core.widgets.h) {
                    androidx.constraintlayout.core.widgets.h hVar2 = (androidx.constraintlayout.core.widgets.h) eVar2;
                    if (hVar2.o2() == 1) {
                        b(0, hVar2, interfaceC0316b, zP2);
                    }
                }
            }
        }
        b(0, fVar, interfaceC0316b, zP2);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                androidx.constraintlayout.core.widgets.e eVar3 = arrayListM2.get(i13);
                if (eVar3 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) eVar3;
                    if (aVar.s2() == 0) {
                        d(0, aVar, interfaceC0316b, 0, zP2);
                    }
                }
            }
        }
        if (bVarJ0 == e.b.FIXED) {
            fVar.u1(0, fVar.D());
        } else {
            fVar.t1(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            androidx.constraintlayout.core.widgets.e eVar4 = arrayListM2.get(i14);
            if (eVar4 instanceof androidx.constraintlayout.core.widgets.h) {
                androidx.constraintlayout.core.widgets.h hVar3 = (androidx.constraintlayout.core.widgets.h) eVar4;
                if (hVar3.o2() == 0) {
                    if (hVar3.p2() != -1) {
                        hVar3.x2(hVar3.p2());
                    } else if (hVar3.r2() != -1 && fVar.H0()) {
                        hVar3.x2(fVar.D() - hVar3.r2());
                    } else if (fVar.H0()) {
                        hVar3.x2((int) ((hVar3.s2() * fVar.D()) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((eVar4 instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) eVar4).s2() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                androidx.constraintlayout.core.widgets.e eVar5 = arrayListM2.get(i15);
                if (eVar5 instanceof androidx.constraintlayout.core.widgets.h) {
                    androidx.constraintlayout.core.widgets.h hVar4 = (androidx.constraintlayout.core.widgets.h) eVar5;
                    if (hVar4.o2() == 0) {
                        k(1, hVar4, interfaceC0316b);
                    }
                }
            }
        }
        k(0, fVar, interfaceC0316b);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                androidx.constraintlayout.core.widgets.e eVar6 = arrayListM2.get(i16);
                if (eVar6 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) eVar6;
                    if (aVar2.s2() == 1) {
                        d(0, aVar2, interfaceC0316b, 1, zP2);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            androidx.constraintlayout.core.widgets.e eVar7 = arrayListM2.get(i17);
            if (eVar7.F0() && a(0, eVar7)) {
                androidx.constraintlayout.core.widgets.f.S2(0, eVar7, interfaceC0316b, f39884c, b.a.f39843k);
                if (!(eVar7 instanceof androidx.constraintlayout.core.widgets.h)) {
                    b(0, eVar7, interfaceC0316b, zP2);
                    k(0, eVar7, interfaceC0316b);
                } else if (((androidx.constraintlayout.core.widgets.h) eVar7).o2() == 0) {
                    k(0, eVar7, interfaceC0316b);
                } else {
                    b(0, eVar7, interfaceC0316b, zP2);
                }
            }
        }
    }

    private static void k(int i10, androidx.constraintlayout.core.widgets.e eVar, b.InterfaceC0316b interfaceC0316b) {
        androidx.constraintlayout.core.widgets.d dVar;
        androidx.constraintlayout.core.widgets.d dVar2;
        androidx.constraintlayout.core.widgets.d dVar3;
        androidx.constraintlayout.core.widgets.d dVar4;
        if (eVar.L0()) {
            return;
        }
        boolean z10 = true;
        f39887f++;
        if (!(eVar instanceof androidx.constraintlayout.core.widgets.f) && eVar.F0()) {
            int i11 = i10 + 1;
            if (a(i11, eVar)) {
                androidx.constraintlayout.core.widgets.f.S2(i11, eVar, interfaceC0316b, new b.a(), b.a.f39843k);
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR = eVar.r(d.a.TOP);
        androidx.constraintlayout.core.widgets.d dVarR2 = eVar.r(d.a.BOTTOM);
        int iF = dVarR.f();
        int iF2 = dVarR2.f();
        if (dVarR.e() != null && dVarR.o()) {
            Iterator<androidx.constraintlayout.core.widgets.d> it = dVarR.e().iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.widgets.d next = it.next();
                androidx.constraintlayout.core.widgets.e eVar2 = next.f39963d;
                int i12 = i10 + 1;
                boolean zA = a(i12, eVar2);
                if (eVar2.F0() && zA) {
                    androidx.constraintlayout.core.widgets.f.S2(i12, eVar2, interfaceC0316b, new b.a(), b.a.f39843k);
                }
                boolean z11 = ((next == eVar2.R && (dVar4 = eVar2.T.f39965f) != null && dVar4.o()) || (next == eVar2.T && (dVar3 = eVar2.R.f39965f) != null && dVar3.o())) ? z10 : false;
                e.b bVarJ0 = eVar2.j0();
                boolean z12 = z10;
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarJ0 != bVar || zA) {
                    if (!eVar2.F0()) {
                        androidx.constraintlayout.core.widgets.d dVar5 = eVar2.R;
                        if (next == dVar5 && eVar2.T.f39965f == null) {
                            int iG = dVar5.g() + iF;
                            eVar2.u1(iG, eVar2.D() + iG);
                            k(i12, eVar2, interfaceC0316b);
                        } else {
                            androidx.constraintlayout.core.widgets.d dVar6 = eVar2.T;
                            if (next == dVar6 && dVar5.f39965f == null) {
                                int iG2 = iF - dVar6.g();
                                eVar2.u1(iG2 - eVar2.D(), iG2);
                                k(i12, eVar2, interfaceC0316b);
                            } else if (z11 && !eVar2.D0()) {
                                h(i12, interfaceC0316b, eVar2);
                            }
                        }
                    }
                } else if (eVar2.j0() == bVar && eVar2.D >= 0 && eVar2.C >= 0 && ((eVar2.l0() == 8 || (eVar2.f40041x == 0 && eVar2.A() == 0.0f)) && !eVar2.D0() && !eVar2.E0() && z11 && !eVar2.D0())) {
                    i(i12, eVar, interfaceC0316b, eVar2);
                }
                z10 = z12;
            }
        }
        boolean z13 = z10;
        if (eVar instanceof androidx.constraintlayout.core.widgets.h) {
            return;
        }
        if (dVarR2.e() != null && dVarR2.o()) {
            Iterator<androidx.constraintlayout.core.widgets.d> it2 = dVarR2.e().iterator();
            while (it2.hasNext()) {
                androidx.constraintlayout.core.widgets.d next2 = it2.next();
                androidx.constraintlayout.core.widgets.e eVar3 = next2.f39963d;
                int i13 = i10 + 1;
                boolean zA2 = a(i13, eVar3);
                if (eVar3.F0() && zA2) {
                    androidx.constraintlayout.core.widgets.f.S2(i13, eVar3, interfaceC0316b, new b.a(), b.a.f39843k);
                }
                boolean z14 = ((next2 == eVar3.R && (dVar2 = eVar3.T.f39965f) != null && dVar2.o()) || (next2 == eVar3.T && (dVar = eVar3.R.f39965f) != null && dVar.o())) ? z13 : false;
                e.b bVarJ02 = eVar3.j0();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVarJ02 != bVar2 || zA2) {
                    if (!eVar3.F0()) {
                        androidx.constraintlayout.core.widgets.d dVar7 = eVar3.R;
                        if (next2 == dVar7 && eVar3.T.f39965f == null) {
                            int iG3 = dVar7.g() + iF2;
                            eVar3.u1(iG3, eVar3.D() + iG3);
                            k(i13, eVar3, interfaceC0316b);
                        } else {
                            androidx.constraintlayout.core.widgets.d dVar8 = eVar3.T;
                            if (next2 == dVar8 && dVar7.f39965f == null) {
                                int iG4 = iF2 - dVar8.g();
                                eVar3.u1(iG4 - eVar3.D(), iG4);
                                k(i13, eVar3, interfaceC0316b);
                            } else if (z14 && !eVar3.D0()) {
                                h(i13, interfaceC0316b, eVar3);
                            }
                        }
                    }
                } else if (eVar3.j0() == bVar2 && eVar3.D >= 0 && eVar3.C >= 0 && (eVar3.l0() == 8 || (eVar3.f40041x == 0 && eVar3.A() == 0.0f))) {
                    if (!eVar3.D0() && !eVar3.E0() && z14 && !eVar3.D0()) {
                        i(i13, eVar, interfaceC0316b, eVar3);
                    }
                }
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR3 = eVar.r(d.a.BASELINE);
        if (dVarR3.e() != null && dVarR3.o()) {
            int iF3 = dVarR3.f();
            for (androidx.constraintlayout.core.widgets.d dVar9 : dVarR3.e()) {
                androidx.constraintlayout.core.widgets.e eVar4 = dVar9.f39963d;
                int i14 = i10 + 1;
                boolean zA3 = a(i14, eVar4);
                if (eVar4.F0() && zA3) {
                    androidx.constraintlayout.core.widgets.f.S2(i14, eVar4, interfaceC0316b, new b.a(), b.a.f39843k);
                }
                if (eVar4.j0() != e.b.MATCH_CONSTRAINT || zA3) {
                    if (!eVar4.F0() && dVar9 == eVar4.U) {
                        eVar4.p1(dVar9.g() + iF3);
                        k(i14, eVar4, interfaceC0316b);
                    }
                }
            }
        }
        eVar.O0();
    }
}