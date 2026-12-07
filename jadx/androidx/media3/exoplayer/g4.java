package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.o4;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.d4;
import androidx.media3.exoplayer.source.s0;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MediaPeriodQueue.java */
/* JADX INFO: loaded from: classes3.dex */
final class g4 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final long f51941s = 1000000000000L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f51942t = 100;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f51943u = 5000000;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f51944v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f51945w = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.exoplayer.analytics.a f51948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.common.util.x f51949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d4.a f51950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f51951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f51952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f51953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ExoPlayer.c f51954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private d4 f51955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private d4 f51956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private d4 f51957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private d4 f51958m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    private d4 f51959n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f51960o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private Object f51961p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f51962q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o4.b f51946a = new o4.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o4.d f51947b = new o4.d();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<d4> f51963r = new ArrayList();

    public g4(androidx.media3.exoplayer.analytics.a aVar, androidx.media3.common.util.x xVar, d4.a aVar2, ExoPlayer.c cVar) {
        this.f51948c = aVar;
        this.f51949d = xVar;
        this.f51950e = aVar2;
        this.f51954i = cVar;
    }

    private boolean A(Object obj, androidx.media3.common.o4 o4Var) {
        int i10 = o4Var.o(obj, this.f51946a).f48505g.f47792b;
        o4.b bVar = this.f51946a;
        int i11 = bVar.f48505g.f47795e;
        if (i10 <= 0 || !bVar.v(i11)) {
            return false;
        }
        return i10 > 1 || this.f51946a.h(i11) != Long.MIN_VALUE;
    }

    private boolean C(s0.b bVar) {
        return !bVar.c() && bVar.f53726e == -1;
    }

    private boolean D(androidx.media3.common.o4 o4Var, s0.b bVar, boolean z10) {
        int i10 = o4Var.i(bVar.f53722a);
        return !o4Var.x(o4Var.n(i10, this.f51946a, false).f48501c, this.f51947b, 0L).f48528i && o4Var.A(i10, this.f51946a, this.f51947b, this.f51952g, this.f51953h) && z10;
    }

    private boolean E(androidx.media3.common.o4 o4Var, s0.b bVar) {
        if (C(bVar)) {
            return o4Var.x(o4Var.o(bVar.f53722a, this.f51946a).f48501c, this.f51947b, 0L).f48534o == o4Var.i(bVar.f53722a);
        }
        return false;
    }

    private static boolean H(o4.b bVar) {
        int i10 = bVar.f48505g.f47792b;
        if (i10 != 0 && ((i10 != 1 || !bVar.u(0)) && bVar.v(bVar.f48505g.f47795e))) {
            long jL = 0;
            if (bVar.g(0L) == -1) {
                if (bVar.f48502d == 0) {
                    return true;
                }
                int i11 = i10 - (bVar.u(i10 + (-1)) ? 2 : 1);
                for (int i12 = 0; i12 <= i11; i12++) {
                    jL += bVar.l(i12);
                }
                if (bVar.f48502d <= jL) {
                    return true;
                }
            }
        }
        return false;
    }

    private void J() {
        final k6.a aVarS = k6.s();
        for (d4 d4VarK = this.f51955j; d4VarK != null; d4VarK = d4VarK.k()) {
            aVarS.j(d4VarK.f51311h.f51822a);
        }
        d4 d4Var = this.f51956k;
        final s0.b bVar = d4Var == null ? null : d4Var.f51311h.f51822a;
        this.f51949d.l(new Runnable() { // from class: androidx.media3.exoplayer.f4
            @Override // java.lang.Runnable
            public final void run() {
                this.f51879a.f51948c.E(aVarS.e(), bVar);
            }
        });
    }

    private void L(List<d4> list) {
        for (int i10 = 0; i10 < this.f51963r.size(); i10++) {
            this.f51963r.get(i10).x();
        }
        this.f51963r = list;
        this.f51959n = null;
        I();
    }

    @androidx.annotation.q0
    private d4 O(e4 e4Var) {
        for (int i10 = 0; i10 < this.f51963r.size(); i10++) {
            if (this.f51963r.get(i10).d(e4Var)) {
                return this.f51963r.remove(i10);
            }
        }
        return null;
    }

    private static s0.b Q(androidx.media3.common.o4 o4Var, Object obj, long j10, long j11, o4.d dVar, o4.b bVar) {
        o4Var.o(obj, bVar);
        o4Var.w(bVar.f48501c, dVar);
        for (int i10 = o4Var.i(obj); H(bVar) && i10 <= dVar.f48534o; i10++) {
            o4Var.n(i10, bVar, true);
            obj = bVar.f48500b;
            obj.getClass();
        }
        o4Var.o(obj, bVar);
        int iG = bVar.g(j10);
        return iG == -1 ? new s0.b(obj, j11, bVar.f(j10)) : new s0.b(obj, iG, bVar.o(iG), j11);
    }

    private long S(androidx.media3.common.o4 o4Var, Object obj) {
        int i10;
        int i11 = o4Var.o(obj, this.f51946a).f48501c;
        Object obj2 = this.f51961p;
        if (obj2 != null && (i10 = o4Var.i(obj2)) != -1 && o4Var.n(i10, this.f51946a, false).f48501c == i11) {
            return this.f51962q;
        }
        for (d4 d4VarK = this.f51955j; d4VarK != null; d4VarK = d4VarK.k()) {
            if (d4VarK.f51305b.equals(obj)) {
                return d4VarK.f51311h.f51822a.f53725d;
            }
        }
        for (d4 d4VarK2 = this.f51955j; d4VarK2 != null; d4VarK2 = d4VarK2.k()) {
            int i12 = o4Var.i(d4VarK2.f51305b);
            if (i12 != -1 && o4Var.n(i12, this.f51946a, false).f48501c == i11) {
                return d4VarK2.f51311h.f51822a.f53725d;
            }
        }
        long jT = T(obj);
        if (jT != -1) {
            return jT;
        }
        long j10 = this.f51951f;
        this.f51951f = 1 + j10;
        if (this.f51955j == null) {
            this.f51961p = obj;
            this.f51962q = j10;
        }
        return j10;
    }

    private long T(Object obj) {
        for (int i10 = 0; i10 < this.f51963r.size(); i10++) {
            d4 d4Var = this.f51963r.get(i10);
            if (d4Var.f51305b.equals(obj)) {
                return d4Var.f51311h.f51822a.f53725d;
            }
        }
        return -1L;
    }

    private static boolean V(androidx.media3.common.o4 o4Var, int i10, long j10, o4.d dVar) {
        if (j10 != -9223372036854775807L) {
            return false;
        }
        o4Var.w(i10, dVar);
        return dVar.f48528i && !dVar.f48530k;
    }

    private int W(androidx.media3.common.o4 o4Var) {
        androidx.media3.common.o4 o4Var2;
        d4 d4VarK = this.f51955j;
        if (d4VarK == null) {
            return 0;
        }
        int i10 = o4Var.i(d4VarK.f51305b);
        while (true) {
            o4Var2 = o4Var;
            i10 = o4Var2.k(i10, this.f51946a, this.f51947b, this.f51952g, this.f51953h);
            while (true) {
                d4VarK.getClass();
                if (d4VarK.k() == null || d4VarK.f51311h.f51830i) {
                    break;
                }
                d4VarK = d4VarK.k();
            }
            d4 d4VarK2 = d4VarK.k();
            if (i10 == -1 || d4VarK2 == null || o4Var2.i(d4VarK2.f51305b) != i10) {
                break;
            }
            d4VarK = d4VarK2;
            o4Var = o4Var2;
        }
        int iN = N(d4VarK);
        d4VarK.f51311h = z(o4Var2, d4VarK.f51311h);
        return iN;
    }

    static boolean e(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    private boolean f(e4 e4Var, e4 e4Var2) {
        if (!e4Var.f51822a.equals(e4Var2.f51822a)) {
            return false;
        }
        long j10 = e4Var.f51823b;
        long j11 = e4Var2.f51823b;
        if (j10 == j11) {
            return true;
        }
        long j12 = e4Var.f51824c;
        if (j12 != -9223372036854775807L) {
            long j13 = e4Var2.f51824c;
            if (j13 != -9223372036854775807L) {
                if (Math.abs((j11 - j13) - (j10 - j12)) < 5000000) {
                    return true;
                }
            }
        }
        return false;
    }

    @androidx.annotation.q0
    private Pair<Object, Long> i(androidx.media3.common.o4 o4Var, Object obj, long j10) {
        int iL = o4Var.l(o4Var.o(obj, this.f51946a).f48501c, this.f51952g, this.f51953h);
        if (iL != -1) {
            return o4Var.t(this.f51947b, this.f51946a, iL, -9223372036854775807L, j10);
        }
        return null;
    }

    @androidx.annotation.q0
    private e4 j(c5 c5Var) {
        return o(c5Var.f51278a, c5Var.f51279b, c5Var.f51280c, c5Var.f51296s, -9223372036854775807L);
    }

    @androidx.annotation.q0
    private e4 k(androidx.media3.common.o4 o4Var, d4 d4Var, long j10) {
        Object obj;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        e4 e4Var = d4Var.f51311h;
        int iK = o4Var.k(o4Var.i(e4Var.f51822a.f53722a), this.f51946a, this.f51947b, this.f51952g, this.f51953h);
        if (iK == -1) {
            return null;
        }
        int i10 = o4Var.n(iK, this.f51946a, true).f48501c;
        Object obj2 = this.f51946a.f48500b;
        obj2.getClass();
        long j17 = e4Var.f51822a.f53725d;
        if (o4Var.x(i10, this.f51947b, 0L).f48533n == iK) {
            o4.b bVar = this.f51946a;
            long jMax = V(o4Var, bVar.f48501c, bVar.f48502d, this.f51947b) ? Math.max(0L, j10) : -9223372036854775807L;
            Pair pairT = o4Var.t(this.f51947b, this.f51946a, i10, -9223372036854775807L, jMax);
            if (pairT == null) {
                return null;
            }
            Object obj3 = pairT.first;
            long jLongValue = ((Long) pairT.second).longValue();
            d4 d4VarK = d4Var.k();
            if (d4VarK == null || !d4VarK.f51305b.equals(obj3)) {
                long jT = T(obj3);
                if (jT == -1) {
                    jT = this.f51951f;
                    this.f51951f = 1 + jT;
                }
                j17 = jT;
            } else {
                j17 = d4VarK.f51311h.f51822a.f53725d;
            }
            obj = obj3;
            j11 = jLongValue;
            j12 = -9223372036854775807L;
            j13 = jMax;
        } else {
            obj = obj2;
            j11 = 0;
            j12 = 0;
            j13 = -9223372036854775807L;
        }
        s0.b bVarQ = Q(o4Var, obj, j11, j17, this.f51947b, this.f51946a);
        if (j12 == -9223372036854775807L || e4Var.f51825d == -9223372036854775807L) {
            j14 = j11;
            j15 = j13;
            j16 = j12;
        } else {
            boolean zA = A(e4Var.f51822a.f53722a, o4Var);
            if (bVarQ.c() && zA) {
                j14 = j11;
                j16 = e4Var.f51825d;
                j15 = j13;
            } else {
                if (zA) {
                    j11 = e4Var.f51825d;
                }
                j14 = j11;
                j15 = j13;
                j16 = j12;
            }
        }
        return o(o4Var, bVarQ, j16, j14, j15);
    }

    @androidx.annotation.q0
    private e4 l(androidx.media3.common.o4 o4Var, d4 d4Var, long j10) {
        e4 e4Var = d4Var.f51311h;
        long jM = (d4Var.m() + e4Var.f51827f) - j10;
        return e4Var.f51830i ? k(o4Var, d4Var, jM) : m(o4Var, d4Var, jM);
    }

    @androidx.annotation.q0
    private e4 m(androidx.media3.common.o4 o4Var, d4 d4Var, long j10) {
        androidx.media3.common.o4 o4Var2;
        long j11;
        e4 e4Var = d4Var.f51311h;
        s0.b bVar = e4Var.f51822a;
        o4Var.o(bVar.f53722a, this.f51946a);
        boolean z10 = e4Var.f51829h;
        if (!bVar.c()) {
            int i10 = bVar.f53726e;
            if (i10 != -1 && this.f51946a.u(i10)) {
                return k(o4Var, d4Var, j10);
            }
            int iO = this.f51946a.o(bVar.f53726e);
            boolean z11 = this.f51946a.v(bVar.f53726e) && this.f51946a.j(bVar.f53726e, iO) == 3;
            if (iO == this.f51946a.c(bVar.f53726e) || z11) {
                return q(o4Var, bVar.f53722a, s(o4Var, bVar.f53722a, bVar.f53726e), -9223372036854775807L, e4Var.f51827f, bVar.f53725d, false);
            }
            return p(o4Var, bVar.f53722a, bVar.f53726e, iO, e4Var.f51827f, bVar.f53725d, z10);
        }
        int i11 = bVar.f53723b;
        int iC = this.f51946a.c(i11);
        if (iC == -1) {
            return null;
        }
        int iP = this.f51946a.p(i11, bVar.f53724c);
        if (iP < iC) {
            return p(o4Var, bVar.f53722a, i11, iP, e4Var.f51825d, bVar.f53725d, z10);
        }
        long jLongValue = e4Var.f51825d;
        if (jLongValue == -9223372036854775807L) {
            o4.b bVar2 = this.f51946a;
            long jMax = V(o4Var, bVar2.f48501c, bVar2.f48502d, this.f51947b) ? Math.max(0L, j10) : -9223372036854775807L;
            o4.d dVar = this.f51947b;
            o4.b bVar3 = this.f51946a;
            o4Var2 = o4Var;
            Pair pairT = o4Var2.t(dVar, bVar3, bVar3.f48501c, -9223372036854775807L, jMax);
            if (pairT == null) {
                return null;
            }
            jLongValue = ((Long) pairT.second).longValue();
            j11 = jMax;
        } else {
            o4Var2 = o4Var;
            j11 = -9223372036854775807L;
        }
        return q(o4Var2, bVar.f53722a, Math.max(s(o4Var2, bVar.f53722a, bVar.f53723b), jLongValue), j11, e4Var.f51825d, bVar.f53725d, z10);
    }

    private e4 o(androidx.media3.common.o4 o4Var, s0.b bVar, long j10, long j11, long j12) {
        o4Var.o(bVar.f53722a, this.f51946a);
        return bVar.c() ? p(o4Var, bVar.f53722a, bVar.f53723b, bVar.f53724c, j10, bVar.f53725d, false) : q(o4Var, bVar.f53722a, j11, j12, j10, bVar.f53725d, false);
    }

    private e4 p(androidx.media3.common.o4 o4Var, Object obj, int i10, int i11, long j10, long j11, boolean z10) {
        s0.b bVar = new s0.b(obj, i10, i11, j11);
        long jD = o4Var.o(obj, this.f51946a).d(i10, i11);
        long jMax = i11 == this.f51946a.o(i10) ? this.f51946a.f48505g.f47793c : 0L;
        boolean zV = this.f51946a.v(i10);
        if (jD != -9223372036854775807L && jMax >= jD) {
            jMax = Math.max(0L, jD - 1);
        }
        return new e4(bVar, jMax, -9223372036854775807L, j10, -9223372036854775807L, jD, z10, zV, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private e4 q(androidx.media3.common.o4 o4Var, Object obj, long j10, long j11, long j12, long j13, boolean z10) {
        boolean z11;
        long j14;
        long jH;
        long j15;
        long jMax = j10;
        o4Var.o(obj, this.f51946a);
        int iF = this.f51946a.f(jMax);
        int i10 = 1;
        if (iF == -1) {
            o4.b bVar = this.f51946a;
            androidx.media3.common.b bVar2 = bVar.f48505g;
            z11 = bVar2.f47792b > 0 && bVar.v(bVar2.f47795e);
        } else if (this.f51946a.v(iF)) {
            long jH2 = this.f51946a.h(iF);
            o4.b bVar3 = this.f51946a;
            if (jH2 == bVar3.f48502d && bVar3.t(iF)) {
                z11 = true;
                iF = -1;
            }
        }
        s0.b bVar4 = new s0.b(obj, j13, iF);
        boolean zC = C(bVar4);
        boolean zE = E(o4Var, bVar4);
        boolean zD = D(o4Var, bVar4, zC);
        boolean z12 = (iF == -1 || !this.f51946a.v(iF) || this.f51946a.u(iF)) ? false : true;
        boolean z13 = iF != -1 && this.f51946a.u(iF) && this.f51946a.v(iF);
        if (iF != -1 && !z13) {
            jH = this.f51946a.h(iF);
        } else {
            if (!z11) {
                j14 = -9223372036854775807L;
                j15 = (j14 != -9223372036854775807L || j14 == Long.MIN_VALUE) ? this.f51946a.f48502d : j14;
                if (j15 != -9223372036854775807L && jMax >= j15) {
                    if (!zD && z11) {
                        i10 = 0;
                    }
                    jMax = Math.max(0L, j15 - ((long) i10));
                }
                return new e4(bVar4, jMax, j11, j12, j14, j15, z10, z12, zC, zE, zD);
            }
            jH = this.f51946a.f48502d;
        }
        j14 = jH;
        if (j14 != -9223372036854775807L) {
        }
        if (j15 != -9223372036854775807L) {
            if (!zD) {
                i10 = 0;
            }
            jMax = Math.max(0L, j15 - ((long) i10));
        }
        return new e4(bVar4, jMax, j11, j12, j14, j15, z10, z12, zC, zE, zD);
    }

    private e4 r(androidx.media3.common.o4 o4Var, Object obj, long j10, long j11) {
        s0.b bVarQ = Q(o4Var, obj, j10, j11, this.f51947b, this.f51946a);
        return bVarQ.c() ? p(o4Var, bVarQ.f53722a, bVarQ.f53723b, bVarQ.f53724c, j10, bVarQ.f53725d, false) : q(o4Var, bVarQ.f53722a, j10, -9223372036854775807L, -9223372036854775807L, bVarQ.f53725d, false);
    }

    private long s(androidx.media3.common.o4 o4Var, Object obj, int i10) {
        o4Var.o(obj, this.f51946a);
        long jH = this.f51946a.h(i10);
        return jH == Long.MIN_VALUE ? this.f51946a.f48502d : this.f51946a.l(i10) + jH;
    }

    public void B(androidx.media3.common.o4 o4Var) {
        d4 d4Var;
        if (this.f51954i.f50302a == -9223372036854775807L || (d4Var = this.f51958m) == null) {
            M();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair<Object, Long> pairI = i(o4Var, d4Var.f51311h.f51822a.f53722a, 0L);
        if (pairI != null && !o4Var.x(o4Var.o(pairI.first, this.f51946a).f48501c, this.f51947b, 0L).j()) {
            long jT = T(pairI.first);
            if (jT == -1) {
                jT = this.f51951f;
                this.f51951f = 1 + jT;
            }
            e4 e4VarR = r(o4Var, pairI.first, ((Long) pairI.second).longValue(), jT);
            d4 d4VarO = O(e4VarR);
            if (d4VarO == null) {
                d4VarO = this.f51950e.a(e4VarR, (d4Var.m() + d4Var.f51311h.f51827f) - e4VarR.f51823b);
            }
            arrayList.add(d4VarO);
        }
        L(arrayList);
    }

    public boolean F(androidx.media3.exoplayer.source.r0 r0Var) {
        d4 d4Var = this.f51958m;
        return d4Var != null && d4Var.f51304a == r0Var;
    }

    public boolean G(androidx.media3.exoplayer.source.r0 r0Var) {
        d4 d4Var = this.f51959n;
        return d4Var != null && d4Var.f51304a == r0Var;
    }

    public void I() {
        d4 d4Var = this.f51959n;
        if (d4Var == null || d4Var.t()) {
            this.f51959n = null;
            for (int i10 = 0; i10 < this.f51963r.size(); i10++) {
                d4 d4Var2 = this.f51963r.get(i10);
                if (!d4Var2.t()) {
                    this.f51959n = d4Var2;
                    return;
                }
            }
        }
    }

    public void K(long j10) {
        d4 d4Var = this.f51958m;
        if (d4Var != null) {
            d4Var.w(j10);
        }
    }

    public void M() {
        if (this.f51963r.isEmpty()) {
            return;
        }
        L(new ArrayList());
    }

    public int N(d4 d4Var) {
        d4Var.getClass();
        int i10 = 0;
        if (d4Var.equals(this.f51958m)) {
            return 0;
        }
        this.f51958m = d4Var;
        while (d4Var.k() != null) {
            d4Var = d4Var.k();
            d4Var.getClass();
            if (d4Var == this.f51956k) {
                d4 d4Var2 = this.f51955j;
                this.f51956k = d4Var2;
                this.f51957l = d4Var2;
                i10 = 3;
            }
            if (d4Var == this.f51957l) {
                this.f51957l = this.f51956k;
                i10 |= 2;
            }
            d4Var.x();
            this.f51960o--;
        }
        d4 d4Var3 = this.f51958m;
        d4Var3.getClass();
        d4Var3.A(null);
        J();
        return i10;
    }

    public s0.b P(androidx.media3.common.o4 o4Var, Object obj, long j10) {
        return Q(o4Var, obj, j10, S(o4Var, obj), this.f51947b, this.f51946a);
    }

    public s0.b R(androidx.media3.common.o4 o4Var, Object obj, long j10) {
        long jS = S(o4Var, obj);
        o4Var.o(obj, this.f51946a);
        o4Var.w(this.f51946a.f48501c, this.f51947b);
        boolean z10 = false;
        for (int i10 = o4Var.i(obj); i10 >= this.f51947b.f48533n; i10--) {
            o4Var.n(i10, this.f51946a, true);
            o4.b bVar = this.f51946a;
            boolean z11 = bVar.f48505g.f47792b > 0;
            z10 |= z11;
            if (bVar.g(bVar.f48502d) != -1) {
                obj = this.f51946a.f48500b;
                obj.getClass();
            }
            if (z10 && (!z11 || this.f51946a.f48502d != 0)) {
                break;
            }
        }
        return Q(o4Var, obj, j10, jS, this.f51947b, this.f51946a);
    }

    public boolean U() {
        d4 d4Var = this.f51958m;
        if (d4Var != null) {
            return !d4Var.f51311h.f51832k && d4Var.s() && this.f51958m.f51311h.f51827f != -9223372036854775807L && this.f51960o < 100;
        }
        return true;
    }

    public void X(androidx.media3.common.o4 o4Var, ExoPlayer.c cVar) {
        this.f51954i = cVar;
        B(o4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Y(androidx.media3.common.o4 o4Var, long j10, long j11, long j12) {
        e4 e4VarB;
        boolean z10;
        d4 d4VarK = this.f51955j;
        d4 d4Var = null;
        while (d4VarK != null) {
            e4 e4Var = d4VarK.f51311h;
            if (d4Var == null) {
                e4VarB = z(o4Var, e4Var);
            } else {
                e4 e4VarL = l(o4Var, d4Var, j10);
                if (e4VarL == null || !f(e4Var, e4VarL)) {
                    return N(d4Var);
                }
                long j13 = e4Var.f51823b;
                e4VarB = j13 != e4VarL.f51823b ? e4VarL.b(j13, e4Var.f51824c) : e4VarL;
            }
            d4VarK.f51311h = e4VarB.a(e4Var.f51825d);
            if (e4Var.f51827f != e4VarB.f51827f) {
                d4VarK.E();
                long j14 = e4VarB.f51827f;
                long jD = j14 == -9223372036854775807L ? Long.MAX_VALUE : d4VarK.D(j14);
                boolean z11 = d4VarK == this.f51956k && !d4VarK.f51311h.f51829h && (j11 == Long.MIN_VALUE || j11 >= jD);
                boolean z12 = d4VarK == this.f51957l && (j12 == Long.MIN_VALUE || j12 >= jD);
                int iN = N(d4VarK);
                if (iN != 0) {
                    return iN;
                }
                long j15 = e4Var.f51827f;
                if (j15 == -9223372036854775807L && e4Var.f51826e == Long.MIN_VALUE) {
                    long j16 = e4VarB.f51826e;
                    if (j16 != -9223372036854775807L && j16 != Long.MIN_VALUE) {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
                int i10 = (!z11 || (j15 == -9223372036854775807L && !z10)) ? 0 : 1;
                return z12 ? i10 | 2 : i10;
            }
            d4Var = d4VarK;
            d4VarK = d4VarK.k();
        }
        return 0;
    }

    public int Z(androidx.media3.common.o4 o4Var, int i10) {
        this.f51952g = i10;
        return W(o4Var);
    }

    public int a0(androidx.media3.common.o4 o4Var, boolean z10) {
        this.f51953h = z10;
        return W(o4Var);
    }

    @androidx.annotation.q0
    public d4 b() {
        d4 d4Var = this.f51955j;
        if (d4Var == null) {
            return null;
        }
        if (d4Var == this.f51956k) {
            this.f51956k = d4Var.k();
        }
        d4 d4Var2 = this.f51955j;
        if (d4Var2 == this.f51957l) {
            this.f51957l = d4Var2.k();
        }
        this.f51955j.x();
        int i10 = this.f51960o - 1;
        this.f51960o = i10;
        if (i10 == 0) {
            this.f51958m = null;
            d4 d4Var3 = this.f51955j;
            this.f51961p = d4Var3.f51305b;
            this.f51962q = d4Var3.f51311h.f51822a.f53725d;
        }
        this.f51955j = this.f51955j.k();
        J();
        return this.f51955j;
    }

    public d4 c() {
        d4 d4Var = this.f51957l;
        d4Var.getClass();
        this.f51957l = d4Var.k();
        J();
        d4 d4Var2 = this.f51957l;
        d4Var2.getClass();
        return d4Var2;
    }

    public d4 d() {
        d4 d4Var = this.f51957l;
        d4 d4Var2 = this.f51956k;
        if (d4Var == d4Var2) {
            d4Var2.getClass();
            this.f51957l = d4Var2.k();
        }
        d4 d4Var3 = this.f51956k;
        d4Var3.getClass();
        this.f51956k = d4Var3.k();
        J();
        d4 d4Var4 = this.f51956k;
        d4Var4.getClass();
        return d4Var4;
    }

    public void g() {
        if (this.f51960o == 0) {
            return;
        }
        d4 d4VarK = this.f51955j;
        d4VarK.getClass();
        this.f51961p = d4VarK.f51305b;
        this.f51962q = d4VarK.f51311h.f51822a.f53725d;
        while (d4VarK != null) {
            d4VarK.x();
            d4VarK = d4VarK.k();
        }
        this.f51955j = null;
        this.f51958m = null;
        this.f51956k = null;
        this.f51957l = null;
        this.f51960o = 0;
        J();
    }

    public d4 h(e4 e4Var) {
        d4 d4Var = this.f51958m;
        long jM = d4Var == null ? f51941s : (d4Var.m() + this.f51958m.f51311h.f51827f) - e4Var.f51823b;
        d4 d4VarO = O(e4Var);
        if (d4VarO == null) {
            d4VarO = this.f51950e.a(e4Var, jM);
        } else {
            d4VarO.f51311h = e4Var;
            d4VarO.B(jM);
        }
        d4 d4Var2 = this.f51958m;
        if (d4Var2 != null) {
            d4Var2.A(d4VarO);
        } else {
            this.f51955j = d4VarO;
            this.f51956k = d4VarO;
            this.f51957l = d4VarO;
        }
        this.f51961p = null;
        this.f51958m = d4VarO;
        this.f51960o++;
        J();
        return d4VarO;
    }

    @androidx.annotation.q0
    public d4 n() {
        return this.f51958m;
    }

    @androidx.annotation.q0
    public e4 t(long j10, c5 c5Var) {
        d4 d4Var = this.f51958m;
        return d4Var == null ? j(c5Var) : l(c5Var.f51278a, d4Var, j10);
    }

    @androidx.annotation.q0
    public d4 u() {
        return this.f51955j;
    }

    @androidx.annotation.q0
    public d4 v(androidx.media3.exoplayer.source.r0 r0Var) {
        for (int i10 = 0; i10 < this.f51963r.size(); i10++) {
            d4 d4Var = this.f51963r.get(i10);
            if (d4Var.f51304a == r0Var) {
                return d4Var;
            }
        }
        return null;
    }

    @androidx.annotation.q0
    public d4 w() {
        return this.f51959n;
    }

    @androidx.annotation.q0
    public d4 x() {
        return this.f51957l;
    }

    @androidx.annotation.q0
    public d4 y() {
        return this.f51956k;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e4 z(androidx.media3.common.o4 o4Var, e4 e4Var) {
        long jD;
        long j10;
        boolean zV;
        int i10;
        s0.b bVar = e4Var.f51822a;
        boolean zC = C(bVar);
        boolean zE = E(o4Var, bVar);
        boolean zD = D(o4Var, bVar, zC);
        o4Var.o(e4Var.f51822a.f53722a, this.f51946a);
        long jH = (bVar.c() || (i10 = bVar.f53726e) == -1) ? -9223372036854775807L : this.f51946a.h(i10);
        if (bVar.c()) {
            jD = this.f51946a.d(bVar.f53723b, bVar.f53724c);
        } else {
            if (jH != -9223372036854775807L && jH != Long.MIN_VALUE) {
                j10 = jH;
                if (bVar.c()) {
                    int i11 = bVar.f53726e;
                    zV = i11 != -1 && this.f51946a.v(i11);
                } else {
                    zV = this.f51946a.v(bVar.f53723b);
                }
                return new e4(bVar, e4Var.f51823b, e4Var.f51824c, e4Var.f51825d, jH, j10, e4Var.f51828g, zV, zC, zE, zD);
            }
            jD = this.f51946a.f48502d;
        }
        j10 = jD;
        if (bVar.c()) {
        }
        return new e4(bVar, e4Var.f51823b, e4Var.f51824c, e4Var.f51825d, jH, j10, e4Var.f51828g, zV, zC, zE, zD);
    }
}