package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;

/* JADX INFO: compiled from: MediaPeriodHolder.java */
/* JADX INFO: loaded from: classes3.dex */
final class d4 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f51303r = "MediaPeriodHolder";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r0 f51304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f51305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.q1[] f51306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f51307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f51308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f51309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f51310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e4 f51311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f51312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean[] f51313j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final i5[] f51314k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final androidx.media3.exoplayer.trackselection.e0 f51315l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v4 f51316m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    private d4 f51317n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private androidx.media3.exoplayer.source.f2 f51318o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private androidx.media3.exoplayer.trackselection.f0 f51319p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f51320q;

    /* JADX INFO: compiled from: MediaPeriodHolder.java */
    interface a {
        d4 a(e4 e4Var, long j10);
    }

    public d4(i5[] i5VarArr, long j10, androidx.media3.exoplayer.trackselection.e0 e0Var, androidx.media3.exoplayer.upstream.b bVar, v4 v4Var, e4 e4Var, androidx.media3.exoplayer.trackselection.f0 f0Var, long j11) {
        this.f51314k = i5VarArr;
        this.f51320q = j10;
        this.f51315l = e0Var;
        this.f51316m = v4Var;
        s0.b bVar2 = e4Var.f51822a;
        this.f51305b = bVar2.f53722a;
        this.f51311h = e4Var;
        this.f51307d = j11;
        this.f51318o = androidx.media3.exoplayer.source.f2.f53197e;
        this.f51319p = f0Var;
        this.f51306c = new androidx.media3.exoplayer.source.q1[i5VarArr.length];
        this.f51313j = new boolean[i5VarArr.length];
        this.f51304a = f(bVar2, v4Var, bVar, e4Var.f51823b, e4Var.f51826e, e4Var.f51828g);
    }

    private void c(androidx.media3.exoplayer.source.q1[] q1VarArr) {
        int i10 = 0;
        while (true) {
            i5[] i5VarArr = this.f51314k;
            if (i10 >= i5VarArr.length) {
                return;
            }
            if (i5VarArr[i10].h() == -2 && this.f51319p.c(i10)) {
                q1VarArr[i10] = new androidx.media3.exoplayer.source.u();
            }
            i10++;
        }
    }

    private static androidx.media3.exoplayer.source.r0 f(s0.b bVar, v4 v4Var, androidx.media3.exoplayer.upstream.b bVar2, long j10, long j11, boolean z10) {
        androidx.media3.exoplayer.source.r0 r0VarI = v4Var.i(bVar, bVar2, j10);
        return j11 != -9223372036854775807L ? new androidx.media3.exoplayer.source.d(r0VarI, !z10, 0L, j11, false) : r0VarI;
    }

    private void g() {
        if (!u()) {
            return;
        }
        int i10 = 0;
        while (true) {
            androidx.media3.exoplayer.trackselection.f0 f0Var = this.f51319p;
            if (i10 >= f0Var.f53929a) {
                return;
            }
            boolean zC = f0Var.c(i10);
            androidx.media3.exoplayer.trackselection.v vVar = this.f51319p.f53931c[i10];
            if (zC && vVar != null) {
                vVar.e();
            }
            i10++;
        }
    }

    private void h(androidx.media3.exoplayer.source.q1[] q1VarArr) {
        int i10 = 0;
        while (true) {
            i5[] i5VarArr = this.f51314k;
            if (i10 >= i5VarArr.length) {
                return;
            }
            if (i5VarArr[i10].h() == -2) {
                q1VarArr[i10] = null;
            }
            i10++;
        }
    }

    private void i() {
        if (!u()) {
            return;
        }
        int i10 = 0;
        while (true) {
            androidx.media3.exoplayer.trackselection.f0 f0Var = this.f51319p;
            if (i10 >= f0Var.f53929a) {
                return;
            }
            boolean zC = f0Var.c(i10);
            androidx.media3.exoplayer.trackselection.v vVar = this.f51319p.f53931c[i10];
            if (zC && vVar != null) {
                vVar.k();
            }
            i10++;
        }
    }

    private boolean u() {
        return this.f51317n == null;
    }

    private static void y(v4 v4Var, androidx.media3.exoplayer.source.r0 r0Var) {
        try {
            if (r0Var instanceof androidx.media3.exoplayer.source.d) {
                v4Var.B(((androidx.media3.exoplayer.source.d) r0Var).f53131a);
            } else {
                v4Var.B(r0Var);
            }
        } catch (RuntimeException e10) {
            androidx.media3.common.util.c0.e("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public void A(@androidx.annotation.q0 d4 d4Var) {
        if (d4Var == this.f51317n) {
            return;
        }
        g();
        this.f51317n = d4Var;
        i();
    }

    public void B(long j10) {
        this.f51320q = j10;
    }

    public long C(long j10) {
        return j10 - this.f51320q;
    }

    public long D(long j10) {
        return j10 + this.f51320q;
    }

    public void E() {
        androidx.media3.exoplayer.source.r0 r0Var = this.f51304a;
        if (r0Var instanceof androidx.media3.exoplayer.source.d) {
            long j10 = this.f51311h.f51826e;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((androidx.media3.exoplayer.source.d) r0Var).B(0L, j10);
        }
    }

    public long a(androidx.media3.exoplayer.trackselection.f0 f0Var, long j10, boolean z10) {
        return b(f0Var, j10, z10, new boolean[this.f51314k.length]);
    }

    public long b(androidx.media3.exoplayer.trackselection.f0 f0Var, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= f0Var.f53929a) {
                break;
            }
            boolean[] zArr2 = this.f51313j;
            if (z10 || !f0Var.b(this.f51319p, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        h(this.f51306c);
        g();
        this.f51319p = f0Var;
        i();
        long jS = this.f51304a.s(f0Var.f53931c, this.f51313j, this.f51306c, zArr, j10);
        c(this.f51306c);
        this.f51310g = false;
        int i11 = 0;
        while (true) {
            androidx.media3.exoplayer.source.q1[] q1VarArr = this.f51306c;
            if (i11 >= q1VarArr.length) {
                return jS;
            }
            if (q1VarArr[i11] != null) {
                com.google.common.base.j0.g0(f0Var.c(i11));
                if (this.f51314k[i11].h() != -2) {
                    this.f51310g = true;
                }
            } else {
                com.google.common.base.j0.g0(f0Var.f53931c[i11] == null);
            }
            i11++;
        }
    }

    public boolean d(e4 e4Var) {
        if (!g4.e(this.f51311h.f51827f, e4Var.f51827f)) {
            return false;
        }
        e4 e4Var2 = this.f51311h;
        return e4Var2.f51823b == e4Var.f51823b && e4Var2.f51822a.equals(e4Var.f51822a);
    }

    public void e(w3 w3Var) {
        com.google.common.base.j0.g0(u());
        this.f51304a.f(w3Var);
    }

    public long j() {
        if (!this.f51309f) {
            return this.f51311h.f51823b;
        }
        long jD = this.f51310g ? this.f51304a.d() : Long.MIN_VALUE;
        return jD == Long.MIN_VALUE ? this.f51311h.f51827f : jD;
    }

    @androidx.annotation.q0
    public d4 k() {
        return this.f51317n;
    }

    public long l() {
        if (this.f51309f) {
            return this.f51304a.g();
        }
        return 0L;
    }

    public long m() {
        return this.f51320q;
    }

    public long n() {
        return this.f51311h.f51823b + this.f51320q;
    }

    public androidx.media3.exoplayer.source.f2 o() {
        return this.f51318o;
    }

    public androidx.media3.exoplayer.trackselection.f0 p() {
        return this.f51319p;
    }

    public void q(float f10, androidx.media3.common.o4 o4Var, boolean z10) throws ExoPlaybackException {
        this.f51309f = true;
        this.f51318o = this.f51304a.p();
        androidx.media3.exoplayer.trackselection.f0 f0VarZ = z(f10, o4Var, z10);
        e4 e4Var = this.f51311h;
        long jMax = e4Var.f51823b;
        long j10 = e4Var.f51827f;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jA = a(f0VarZ, jMax, false);
        long j11 = this.f51320q;
        e4 e4Var2 = this.f51311h;
        this.f51320q = (e4Var2.f51823b - jA) + j11;
        this.f51311h = e4Var2.b(jA, e4Var2.f51824c);
    }

    public boolean r() {
        try {
            if (this.f51309f) {
                for (androidx.media3.exoplayer.source.q1 q1Var : this.f51306c) {
                    if (q1Var != null) {
                        q1Var.b();
                    }
                }
            } else {
                this.f51304a.u();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean s() {
        if (this.f51309f) {
            return !this.f51310g || this.f51304a.d() == Long.MIN_VALUE;
        }
        return false;
    }

    public boolean t() {
        if (this.f51309f) {
            return s() || j() - this.f51311h.f51823b >= this.f51307d;
        }
        return false;
    }

    public void v(r0.a aVar, long j10) {
        this.f51308e = true;
        this.f51304a.v(aVar, j10);
    }

    public void w(long j10) {
        com.google.common.base.j0.g0(u());
        if (this.f51309f) {
            this.f51304a.e(j10 - this.f51320q);
        }
    }

    public void x() {
        g();
        y(this.f51316m, this.f51304a);
    }

    public androidx.media3.exoplayer.trackselection.f0 z(float f10, androidx.media3.common.o4 o4Var, boolean z10) throws ExoPlaybackException {
        androidx.media3.exoplayer.trackselection.f0 f0VarK = this.f51315l.k(this.f51314k, this.f51318o, this.f51311h.f51822a, o4Var);
        for (int i10 = 0; i10 < f0VarK.f53929a; i10++) {
            if (f0VarK.c(i10)) {
                if (f0VarK.f53931c[i10] == null && this.f51314k[i10].h() != -2) {
                    z = false;
                }
                com.google.common.base.j0.g0(z);
            } else {
                com.google.common.base.j0.g0(f0VarK.f53931c[i10] == null);
            }
        }
        for (androidx.media3.exoplayer.trackselection.v vVar : f0VarK.f53931c) {
            if (vVar != null) {
                vVar.s(f10);
                vVar.u(z10);
            }
        }
        return f0VarK;
    }
}