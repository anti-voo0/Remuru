package net.time4j.calendar;

import androidx.compose.foundation.text.u4;
import net.time4j.calendar.j;

/* JADX INFO: compiled from: EastAsianCS.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class h<D extends j<?, D>> implements net.time4j.engine.l<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f113228a = net.time4j.l0.x1(1645, 1, 28).d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f113229b = net.time4j.l0.x1(3000, 1, 27).d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f113230c = net.time4j.l0.x1(-2636, 2, 15).d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final double f113231d = 29.530588861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final double f113232e = 365.242189d;

    h() {
    }

    private long B(long j10) {
        net.time4j.tz.p pVarN = n(j10);
        net.time4j.l0 l0VarC1 = net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC);
        int iL = (l0VarC1.u() <= 11 || l0VarC1.w() <= 15) ? l0VarC1.l() - 1 : l0VarC1.l();
        net.time4j.calendar.astro.b bVar = net.time4j.calendar.astro.b.WINTER_SOLSTICE;
        net.time4j.l0 l0VarI0 = bVar.c(iL).o1(pVarN).i0();
        if (l0VarI0.n(l0VarC1)) {
            l0VarI0 = bVar.c(iL - 1).o1(pVarN).i0();
        }
        return l0VarI0.d();
    }

    private long j(int i10, int i11, l lVar) {
        long jU = u(v(i10, i11) + ((long) ((lVar.getNumber() - 1) * 29)));
        return lVar.equals(f(jU).B0()) ? jU : u(jU + 1);
    }

    private boolean o(long j10, long j11) {
        if (j11 >= j10) {
            return p(j11) || o(j10, t(j11));
        }
        return false;
    }

    private static long r(long j10, long j11) {
        return Math.round((j11 - j10) / f113231d);
    }

    private long t(long j10) {
        return net.time4j.calendar.astro.g.NEW_MOON.d(s(j10)).o1(n(j10)).K0().d();
    }

    private long w(long j10) {
        long jB = B(j10);
        long jB2 = B(370 + jB);
        long jU = u(jB + 1);
        long jU2 = u(jU + 1);
        return (r(jU, t(jB2 + 1)) == 12 && (p(jU) || p(jU2))) ? u(jU2 + 1) : jU2;
    }

    private long x(long j10) {
        long jW = w(j10);
        return j10 >= jW ? jW : w(j10 - 180);
    }

    @Override // net.time4j.engine.l
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final D f(long j10) {
        long jB = B(j10);
        long jB2 = B(370 + jB);
        long jU = u(jB + 1);
        long jT = t(jB2 + 1);
        long jT2 = t(j10 + 1);
        boolean z10 = r(jU, jT) == 12;
        long jR = r(jU, jT2);
        if (z10 && o(jU, jT2)) {
            jR--;
        }
        int iD = net.time4j.base.c.d(jR, 12);
        int i10 = iD != 0 ? iD : 12;
        long jFloor = (long) Math.floor(((j10 - f113230c) / f113232e) + (1.5d - (((double) i10) / 12.0d)));
        int iB = ((int) net.time4j.base.c.b(jFloor - 1, 60)) + 1;
        int iD2 = net.time4j.base.c.d(jFloor, 60);
        int i11 = iD2 != 0 ? iD2 : 60;
        int i12 = (int) ((j10 - jT2) + 1);
        l lVarF = l.f(i10);
        if (z10 && p(jT2) && !o(jU, t(jT2))) {
            lVarF = lVarF.g();
        }
        return (D) i(iB, i11, lVarF, i12, j10);
    }

    @Override // net.time4j.engine.l
    public final long e() {
        return f113229b;
    }

    @Override // net.time4j.engine.l
    public long g() {
        return f113228a;
    }

    abstract D i(int i10, int i11, l lVar, int i12, long j10);

    final int k(int i10, int i11) {
        int[] iArrL = l();
        int i12 = (((i10 - 1) * 60) + i11) - 1;
        int iMax = ((i12 - iArrL[0]) / 3) * 2;
        while (true) {
            if (iMax >= iArrL.length) {
                break;
            }
            int i13 = iArrL[iMax];
            if (i13 < i12) {
                iMax += Math.max(((i12 - i13) / 3) * 2, 2);
            } else if (i13 <= i12) {
                return iArrL[iMax + 1];
            }
        }
        return 0;
    }

    abstract int[] l();

    final int m(long j10) {
        int iFloor = (((int) Math.floor(n0.u(net.time4j.calendar.astro.e.k(s(j10)).e()) / 30.0d)) + 2) % 12;
        if (iFloor == 0) {
            return 12;
        }
        return iFloor;
    }

    abstract net.time4j.tz.p n(long j10);

    final boolean p(long j10) {
        return (((int) Math.floor(n0.u(net.time4j.calendar.astro.e.k(s(j10)).e()) / 30.0d)) + 2) % 12 == (((int) Math.floor(n0.u(net.time4j.calendar.astro.e.k(s(u(j10 + 1))).e()) / 30.0d)) + 2) % 12;
    }

    boolean q(int i10, int i11, l lVar, int i12) {
        if (i10 < 72 || i10 > 94 || i11 < 1 || i11 > 60 || ((i10 == 72 && i11 < 22) || ((i10 == 94 && i11 > 56) || i12 < 1 || i12 > 30 || lVar == null || (lVar.e() && lVar.getNumber() != k(i10, i11))))) {
            return false;
        }
        if (i12 != 30) {
            return true;
        }
        long j10 = j(i10, i11, lVar);
        return u(1 + j10) - j10 == 30;
    }

    net.time4j.d0 s(long j10) {
        return net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC).Q0().b0(n(j10));
    }

    final long u(long j10) {
        return net.time4j.calendar.astro.g.NEW_MOON.c(s(j10)).o1(n(j10)).K0().d();
    }

    final long v(int i10, int i11) {
        return x((long) Math.floor(b0.f.a(u4.a(i10, 1, 60, i11), 0.5d, f113232e, f113230c)));
    }

    final long y(int i10, int i11, l lVar, int i12) {
        if (q(i10, i11, lVar, i12)) {
            return (j(i10, i11, lVar) + ((long) i12)) - 1;
        }
        throw new IllegalArgumentException("Invalid date.");
    }

    @Override // net.time4j.engine.l
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final long a(D d10) {
        return y(d10.t0(), d10.J0().getNumber(), d10.B0(), d10.w());
    }
}