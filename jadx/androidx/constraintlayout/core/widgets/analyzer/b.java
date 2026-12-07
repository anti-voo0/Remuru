package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: BasicMeasure.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f39831d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f39832e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f39833f = 30;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f39834g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f39835h = 1073741824;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f39836i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f39837j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f39838k = -2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f39839l = -3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<androidx.constraintlayout.core.widgets.e> f39840a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f39841b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.f f39842c;

    /* JADX INFO: compiled from: BasicMeasure.java */
    public static class a {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static int f39843k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static int f39844l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static int f39845m = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e.b f39846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e.b f39847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39849d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f39850e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f39851f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f39852g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f39853h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f39854i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f39855j;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicMeasure.java */
    public interface InterfaceC0316b {
        void b();

        void c(androidx.constraintlayout.core.widgets.e eVar, a aVar);
    }

    public b(androidx.constraintlayout.core.widgets.f fVar) {
        this.f39842c = fVar;
    }

    private boolean a(InterfaceC0316b interfaceC0316b, androidx.constraintlayout.core.widgets.e eVar, int i10) {
        this.f39841b.f39846a = eVar.H();
        this.f39841b.f39847b = eVar.j0();
        this.f39841b.f39848c = eVar.m0();
        this.f39841b.f39849d = eVar.D();
        a aVar = this.f39841b;
        aVar.f39854i = false;
        aVar.f39855j = i10;
        e.b bVar = aVar.f39846a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar == bVar2;
        boolean z11 = aVar.f39847b == bVar2;
        boolean z12 = z10 && eVar.f40006f0 > 0.0f;
        boolean z13 = z11 && eVar.f40006f0 > 0.0f;
        if (z12 && eVar.f40043y[0] == 4) {
            aVar.f39846a = e.b.FIXED;
        }
        if (z13 && eVar.f40043y[1] == 4) {
            aVar.f39847b = e.b.FIXED;
        }
        interfaceC0316b.c(eVar, aVar);
        eVar.d2(this.f39841b.f39850e);
        eVar.z1(this.f39841b.f39851f);
        eVar.y1(this.f39841b.f39853h);
        eVar.h1(this.f39841b.f39852g);
        a aVar2 = this.f39841b;
        aVar2.f39855j = a.f39843k;
        return aVar2.f39854i;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0098 A[PHI: r10
      0x0098: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0062, B:34:0x0068, B:36:0x006c, B:54:0x0095, B:52:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ac A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b(androidx.constraintlayout.core.widgets.f fVar) {
        l lVar;
        n nVar;
        int size = fVar.B1.size();
        boolean zT2 = fVar.T2(64);
        InterfaceC0316b interfaceC0316bH2 = fVar.H2();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.constraintlayout.core.widgets.e eVar = fVar.B1.get(i10);
            if (!(eVar instanceof androidx.constraintlayout.core.widgets.h) && !(eVar instanceof androidx.constraintlayout.core.widgets.a) && !eVar.E0() && (!zT2 || (lVar = eVar.f40003e) == null || (nVar = eVar.f40005f) == null || !lVar.f39927e.f39878j || !nVar.f39927e.f39878j)) {
                e.b bVarZ = eVar.z(0);
                boolean z10 = true;
                e.b bVarZ2 = eVar.z(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                boolean z11 = bVarZ == bVar && eVar.f40039w != 1 && bVarZ2 == bVar && eVar.f40041x != 1;
                if (z11 || !fVar.T2(1) || (eVar instanceof androidx.constraintlayout.core.widgets.n)) {
                    z10 = z11;
                    if (z10) {
                        a(interfaceC0316bH2, eVar, a.f39843k);
                        androidx.constraintlayout.core.f fVar2 = fVar.H1;
                        if (fVar2 != null) {
                            fVar2.f38794c++;
                        }
                    }
                } else {
                    if (bVarZ == bVar && eVar.f40039w == 0 && bVarZ2 != bVar && !eVar.B0()) {
                        z11 = true;
                    }
                    if (bVarZ2 == bVar && eVar.f40041x == 0 && bVarZ != bVar && !eVar.B0()) {
                        z11 = true;
                    }
                    if ((bVarZ != bVar && bVarZ2 != bVar) || eVar.f40006f0 <= 0.0f) {
                    }
                    if (z10) {
                    }
                }
            }
        }
        interfaceC0316bH2.b();
    }

    private void c(androidx.constraintlayout.core.widgets.f fVar, String str, int i10, int i11, int i12) {
        long jNanoTime = fVar.H1 != null ? System.nanoTime() : 0L;
        int iQ = fVar.Q();
        int iP = fVar.P();
        fVar.Q1(0);
        fVar.P1(0);
        fVar.d2(i11);
        fVar.z1(i12);
        fVar.Q1(iQ);
        fVar.P1(iP);
        this.f39842c.Y2(i10);
        this.f39842c.o2();
        if (fVar.H1 != null) {
            long jNanoTime2 = System.nanoTime();
            androidx.constraintlayout.core.f fVar2 = fVar.H1;
            fVar2.R++;
            fVar2.f38793b = (jNanoTime2 - jNanoTime) + fVar2.f38793b;
        }
    }

    public long d(androidx.constraintlayout.core.widgets.f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        long j10;
        boolean zE2;
        int i19;
        int i20;
        int i21;
        long j11;
        boolean z10;
        long j12;
        int i22;
        int i23;
        boolean z11;
        androidx.constraintlayout.core.f fVar2;
        b bVar = this;
        androidx.constraintlayout.core.widgets.f fVar3 = fVar;
        InterfaceC0316b interfaceC0316bH2 = fVar3.H2();
        int size = fVar3.B1.size();
        int iM0 = fVar3.m0();
        int iD = fVar3.D();
        boolean zB = androidx.constraintlayout.core.widgets.k.b(i10, 128);
        boolean z12 = zB || androidx.constraintlayout.core.widgets.k.b(i10, 64);
        if (z12) {
            for (int i24 = 0; i24 < size; i24++) {
                androidx.constraintlayout.core.widgets.e eVar = fVar3.B1.get(i24);
                e.b bVarH = eVar.H();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                boolean z13 = (bVarH == bVar2) && (eVar.j0() == bVar2) && eVar.A() > 0.0f;
                if ((eVar.B0() && z13) || ((eVar.D0() && z13) || (eVar instanceof androidx.constraintlayout.core.widgets.n) || eVar.B0() || eVar.D0())) {
                    z12 = false;
                    break;
                }
            }
        }
        if (z12 && (fVar2 = androidx.constraintlayout.core.e.C) != null) {
            fVar2.f38796e++;
        }
        boolean z14 = z12 & ((i13 == 1073741824 && i15 == 1073741824) || zB);
        int i25 = 2;
        if (z14) {
            j10 = 1;
            int iMin = Math.min(fVar3.O(), i14);
            int iMin2 = Math.min(fVar3.N(), i16);
            if (i13 == 1073741824 && fVar3.m0() != iMin) {
                fVar3.d2(iMin);
                fVar3.M2();
            }
            if (i15 == 1073741824 && fVar3.D() != iMin2) {
                fVar3.z1(iMin2);
                fVar3.M2();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zE2 = fVar3.C2(zB);
                i19 = 2;
            } else {
                boolean zD2 = fVar3.D2(zB);
                if (i13 == 1073741824) {
                    zD2 &= fVar3.E2(zB, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i15 == 1073741824) {
                    zE2 = fVar3.E2(zB, 1) & zD2;
                    i19++;
                } else {
                    zE2 = zD2;
                }
            }
            if (zE2) {
                fVar3.j2(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            j10 = 1;
            zE2 = false;
            i19 = 0;
        }
        if (!zE2 || i19 != 2) {
            int iI2 = fVar3.I2();
            if (size > 0) {
                b(fVar);
            }
            jNanoTime = fVar3.H1 != null ? System.nanoTime() : 0L;
            e(fVar);
            int size2 = bVar.f39840a.size();
            if (size > 0) {
                bVar.c(fVar3, "First pass", 0, iM0, iD);
                i20 = iM0;
                i21 = iD;
            } else {
                i20 = iM0;
                i21 = iD;
            }
            if (size2 > 0) {
                e.b bVarH2 = fVar3.H();
                e.b bVar3 = e.b.WRAP_CONTENT;
                boolean z15 = bVarH2 == bVar3;
                boolean z16 = fVar3.j0() == bVar3;
                int iMax = Math.max(fVar3.m0(), bVar.f39842c.Q());
                int iMax2 = Math.max(fVar3.D(), bVar.f39842c.P());
                int i26 = 0;
                boolean zZ2 = false;
                while (i26 < size2) {
                    androidx.constraintlayout.core.widgets.e eVar2 = bVar.f39840a.get(i26);
                    boolean z17 = z14;
                    if (eVar2 instanceof androidx.constraintlayout.core.widgets.n) {
                        int iM02 = eVar2.m0();
                        j12 = jNanoTime;
                        int iD2 = eVar2.D();
                        boolean zA = zZ2 | bVar.a(interfaceC0316bH2, eVar2, a.f39844l);
                        androidx.constraintlayout.core.f fVar4 = fVar3.H1;
                        i22 = i20;
                        i23 = i21;
                        if (fVar4 != null) {
                            fVar4.f38795d += j10;
                        }
                        int iM03 = eVar2.m0();
                        int iD3 = eVar2.D();
                        if (iM03 != iM02) {
                            eVar2.d2(iM03);
                            if (z15 && eVar2.X() > iMax) {
                                iMax = Math.max(iMax, eVar2.r(d.a.RIGHT).g() + eVar2.X());
                            }
                            z11 = true;
                        } else {
                            z11 = zA;
                        }
                        if (iD3 != iD2) {
                            eVar2.z1(iD3);
                            if (z16 && eVar2.v() > iMax2) {
                                iMax2 = Math.max(iMax2, eVar2.r(d.a.BOTTOM).g() + eVar2.v());
                            }
                            z11 = true;
                        }
                        zZ2 = z11 | ((androidx.constraintlayout.core.widgets.n) eVar2).z2();
                    } else {
                        j12 = jNanoTime;
                        i22 = i20;
                        i23 = i21;
                    }
                    i26++;
                    i20 = i22;
                    i21 = i23;
                    z14 = z17;
                    jNanoTime = j12;
                    i25 = 2;
                }
                boolean z18 = z14;
                j11 = jNanoTime;
                int i27 = i20;
                int i28 = i21;
                int i29 = i25;
                int i30 = 0;
                while (true) {
                    if (i30 >= i29) {
                        break;
                    }
                    int i31 = 0;
                    while (i31 < size2) {
                        androidx.constraintlayout.core.widgets.e eVar3 = bVar.f39840a.get(i31);
                        if ((!(eVar3 instanceof androidx.constraintlayout.core.widgets.i) || (eVar3 instanceof androidx.constraintlayout.core.widgets.n)) && !(eVar3 instanceof androidx.constraintlayout.core.widgets.h) && eVar3.l0() != 8 && ((!z18 || !eVar3.f40003e.f39927e.f39878j || !eVar3.f40005f.f39927e.f39878j) && !(eVar3 instanceof androidx.constraintlayout.core.widgets.n))) {
                            int iM04 = eVar3.m0();
                            int iD4 = eVar3.D();
                            int iT = eVar3.t();
                            int i32 = a.f39844l;
                            if (i30 == 1) {
                                i32 = a.f39845m;
                            }
                            boolean zA2 = zZ2 | bVar.a(interfaceC0316bH2, eVar3, i32);
                            androidx.constraintlayout.core.f fVar5 = fVar3.H1;
                            if (fVar5 != null) {
                                fVar5.f38795d += j10;
                            }
                            int iM05 = eVar3.m0();
                            int iD5 = eVar3.D();
                            if (iM05 != iM04) {
                                eVar3.d2(iM05);
                                if (z15 && eVar3.X() > iMax) {
                                    iMax = Math.max(iMax, eVar3.r(d.a.RIGHT).g() + eVar3.X());
                                }
                                z10 = true;
                            } else {
                                z10 = zA2;
                            }
                            if (iD5 != iD4) {
                                eVar3.z1(iD5);
                                if (z16 && eVar3.v() > iMax2) {
                                    iMax2 = Math.max(iMax2, eVar3.r(d.a.BOTTOM).g() + eVar3.v());
                                }
                                z10 = true;
                            }
                            zZ2 = (!eVar3.q0() || iT == eVar3.t()) ? z10 : true;
                        }
                        i31++;
                        bVar = this;
                        fVar3 = fVar;
                    }
                    if (!zZ2) {
                        fVar3 = fVar;
                        break;
                    }
                    i30++;
                    c(fVar, "intermediate pass", i30, i27, i28);
                    bVar = this;
                    fVar3 = fVar;
                    i29 = 2;
                    zZ2 = false;
                }
            } else {
                j11 = jNanoTime;
            }
            fVar3.W2(iI2);
            jNanoTime = j11;
        }
        return fVar3.H1 != null ? System.nanoTime() - jNanoTime : jNanoTime;
    }

    public void e(androidx.constraintlayout.core.widgets.f fVar) {
        this.f39840a.clear();
        int size = fVar.B1.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.constraintlayout.core.widgets.e eVar = fVar.B1.get(i10);
            e.b bVarH = eVar.H();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (bVarH == bVar || eVar.j0() == bVar) {
                this.f39840a.add(eVar);
            }
        }
        fVar.M2();
    }
}