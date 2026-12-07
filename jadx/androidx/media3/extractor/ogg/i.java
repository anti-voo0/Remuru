package androidx.media3.extractor.ogg;

import androidx.media3.common.m0;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import java.io.IOException;
import xc.m;

/* JADX INFO: compiled from: StreamReader.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f56417n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f56418o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56419p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f56420q = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a1 f56422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f56423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f56424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f56425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f56426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f56427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f56428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f56429i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f56431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f56432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f56433m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f56421a = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f56430j = new b();

    /* JADX INFO: compiled from: StreamReader.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        m0 f56434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f56435b;

        b() {
        }
    }

    /* JADX INFO: compiled from: StreamReader.java */
    private static final class c implements g {
        private c() {
        }

        @Override // androidx.media3.extractor.ogg.g
        public long a(t tVar) {
            return -1L;
        }

        @Override // androidx.media3.extractor.ogg.g
        public s0 b() {
            return new s0.b(-9223372036854775807L);
        }

        @Override // androidx.media3.extractor.ogg.g
        public void c(long j10) {
        }

        c(a aVar) {
        }
    }

    @xc.d({"trackOutput", "extractorOutput"})
    private void a() {
        this.f56422b.getClass();
        r1.o(this.f56423c);
    }

    @xc.e(expression = {"setupData.format"}, result = true)
    private boolean i(t tVar) throws IOException {
        while (this.f56421a.d(tVar)) {
            this.f56431k = tVar.getPosition() - this.f56426f;
            if (!h(this.f56421a.c(), this.f56426f, this.f56430j)) {
                return true;
            }
            this.f56426f = tVar.getPosition();
        }
        this.f56428h = 3;
        return false;
    }

    @m({"trackOutput"})
    private int j(t tVar) throws IOException {
        if (!i(tVar)) {
            return -1;
        }
        m0 m0Var = this.f56430j.f56434a;
        this.f56429i = m0Var.I;
        if (!this.f56433m) {
            this.f56422b.e(m0Var);
            this.f56433m = true;
        }
        g gVar = this.f56430j.f56435b;
        if (gVar != null) {
            this.f56424d = gVar;
        } else if (tVar.getLength() == -1) {
            this.f56424d = new c();
        } else {
            f fVarB = this.f56421a.b();
            this.f56424d = new androidx.media3.extractor.ogg.a(this, this.f56426f, tVar.getLength(), fVarB.f56410h + fVarB.f56411i, fVarB.f56405c, (fVarB.f56404b & 4) != 0);
        }
        this.f56428h = 2;
        this.f56421a.f();
        return 0;
    }

    @m({"trackOutput", "oggSeeker", "extractorOutput"})
    private int k(t tVar, q0 q0Var) throws IOException {
        long jA = this.f56424d.a(tVar);
        if (jA >= 0) {
            q0Var.f56481a = jA;
            return 1;
        }
        if (jA < -1) {
            e(-(jA + 2));
        }
        if (!this.f56432l) {
            s0 s0VarB = this.f56424d.b();
            s0VarB.getClass();
            this.f56423c.t(s0VarB);
            this.f56422b.c(s0VarB.k());
            this.f56432l = true;
        }
        if (this.f56431k <= 0 && !this.f56421a.d(tVar)) {
            this.f56428h = 3;
            return -1;
        }
        this.f56431k = 0L;
        androidx.media3.common.util.s0 s0VarC = this.f56421a.c();
        long jF = f(s0VarC);
        if (jF >= 0) {
            long j10 = this.f56427g;
            if (j10 + jF >= this.f56425e) {
                long jB = b(j10);
                this.f56422b.b(s0VarC, s0VarC.j());
                this.f56422b.g(jB, 1, s0VarC.j(), 0, null);
                this.f56425e = -1L;
            }
        }
        this.f56427g += jF;
        return 0;
    }

    protected long b(long j10) {
        return (j10 * 1000000) / ((long) this.f56429i);
    }

    protected long c(long j10) {
        return (((long) this.f56429i) * j10) / 1000000;
    }

    void d(u uVar, a1 a1Var) {
        this.f56423c = uVar;
        this.f56422b = a1Var;
        l(true);
    }

    protected void e(long j10) {
        this.f56427g = j10;
    }

    protected abstract long f(androidx.media3.common.util.s0 s0Var);

    final int g(t tVar, q0 q0Var) throws IOException {
        a();
        int i10 = this.f56428h;
        if (i10 == 0) {
            return j(tVar);
        }
        if (i10 == 1) {
            tVar.r((int) this.f56426f);
            this.f56428h = 2;
            return 0;
        }
        if (i10 == 2) {
            return k(tVar, q0Var);
        }
        if (i10 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @xc.e(expression = {"#3.format"}, result = false)
    protected abstract boolean h(androidx.media3.common.util.s0 s0Var, long j10, b bVar) throws IOException;

    protected void l(boolean z10) {
        if (z10) {
            this.f56430j = new b();
            this.f56426f = 0L;
            this.f56428h = 0;
        } else {
            this.f56428h = 1;
        }
        this.f56425e = -1L;
        this.f56427g = 0L;
    }

    final void m(long j10, long j11) {
        this.f56421a.e();
        if (j10 == 0) {
            l(!this.f56432l);
            return;
        }
        if (this.f56428h != 0) {
            this.f56425e = c(j11);
            g gVar = this.f56424d;
            r1.o(gVar);
            gVar.c(this.f56425e);
            this.f56428h = 2;
        }
    }
}