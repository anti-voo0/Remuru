package androidx.media3.extractor.flv;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.n0;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import androidx.media3.extractor.x;
import java.io.IOException;
import xc.m;

/* JADX INFO: compiled from: FlvExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c implements s {
    private static final int A = 8;
    private static final int B = 9;
    private static final int C = 18;
    private static final int D = 4607062;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final x f55418t = new b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f55419u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f55420v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f55421w = 3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f55422x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f55423y = 9;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f55424z = 11;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u f55430i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f55432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f55433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f55434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f55435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f55436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f55437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f55438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f55439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f55440s;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0 f55425d = new s0(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s0 f55426e = new s0(9);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s0 f55427f = new s0(11);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s0 f55428g = new s0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f55429h = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f55431j = 1;

    public static /* synthetic */ s[] g() {
        return new s[]{new c()};
    }

    @m({"extractorOutput"})
    private void h() {
        if (this.f55438q) {
            return;
        }
        this.f55430i.t(new s0.b(-9223372036854775807L));
        this.f55438q = true;
    }

    private long i() {
        if (this.f55432k) {
            return this.f55433l + this.f55437p;
        }
        if (this.f55429h.e() == -9223372036854775807L) {
            return 0L;
        }
        return this.f55437p;
    }

    private androidx.media3.common.util.s0 j(t tVar) throws IOException {
        if (this.f55436o > this.f55428g.b()) {
            androidx.media3.common.util.s0 s0Var = this.f55428g;
            s0Var.h0(new byte[Math.max(s0Var.b() * 2, this.f55436o)], 0);
        } else {
            this.f55428g.j0(0);
        }
        this.f55428g.i0(this.f55436o);
        tVar.readFully(this.f55428g.f(), 0, this.f55436o);
        return this.f55428g;
    }

    @m({"extractorOutput"})
    private boolean k(t tVar) throws IOException {
        if (!tVar.e(this.f55426e.f(), 0, 9, true)) {
            return false;
        }
        this.f55426e.j0(0);
        this.f55426e.l0(4);
        int iU = this.f55426e.U();
        boolean z10 = (iU & 4) != 0;
        boolean z11 = (iU & 1) != 0;
        if (z10 && this.f55439r == null) {
            this.f55439r = new a(this.f55430i.b(8, 1));
        }
        if (z11 && this.f55440s == null) {
            this.f55440s = new e(this.f55430i.b(9, 2));
        }
        this.f55430i.o();
        this.f55434m = this.f55426e.B() - 5;
        this.f55431j = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    @m({"extractorOutput"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean l(t tVar) throws IOException {
        boolean zA;
        boolean z10;
        long jI = i();
        int i10 = this.f55435n;
        if (i10 == 8 && this.f55439r != null) {
            h();
            zA = this.f55439r.a(j(tVar), jI);
        } else if (i10 == 9 && this.f55440s != null) {
            h();
            zA = this.f55440s.a(j(tVar), jI);
        } else {
            if (i10 != 18 || this.f55438q) {
                tVar.r(this.f55436o);
                zA = false;
                z10 = false;
                if (!this.f55432k && zA) {
                    this.f55432k = true;
                    this.f55433l = this.f55429h.e() != -9223372036854775807L ? -this.f55437p : 0L;
                }
                this.f55434m = 4;
                this.f55431j = 2;
                return z10;
            }
            zA = this.f55429h.a(j(tVar), jI);
            long jE = this.f55429h.e();
            if (jE != -9223372036854775807L) {
                this.f55430i.t(new n0(this.f55429h.f(), this.f55429h.g(), jE));
                this.f55438q = true;
            }
        }
        z10 = true;
        if (!this.f55432k) {
            this.f55432k = true;
            this.f55433l = this.f55429h.e() != -9223372036854775807L ? -this.f55437p : 0L;
        }
        this.f55434m = 4;
        this.f55431j = 2;
        return z10;
    }

    private boolean m(t tVar) throws IOException {
        if (!tVar.e(this.f55427f.f(), 0, 11, true)) {
            return false;
        }
        this.f55427f.j0(0);
        this.f55435n = this.f55427f.U();
        this.f55436o = this.f55427f.X();
        this.f55437p = this.f55427f.X();
        this.f55437p = (((long) (this.f55427f.U() << 24)) | this.f55437p) * 1000;
        this.f55427f.l0(3);
        this.f55431j = 4;
        return true;
    }

    private void n(t tVar) throws IOException {
        tVar.r(this.f55434m);
        this.f55434m = 0;
        this.f55431j = 3;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        if (j10 == 0) {
            this.f55431j = 1;
            this.f55432k = false;
        } else {
            this.f55431j = 3;
        }
        this.f55434m = 0;
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        this.f55430i.getClass();
        while (true) {
            int i10 = this.f55431j;
            if (i10 != 1) {
                if (i10 == 2) {
                    n(tVar);
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    if (l(tVar)) {
                        return 0;
                    }
                } else if (!m(tVar)) {
                    return -1;
                }
            } else if (!k(tVar)) {
                return -1;
            }
        }
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        tVar.j(this.f55425d.f(), 0, 3);
        this.f55425d.j0(0);
        if (this.f55425d.X() != D) {
            return false;
        }
        tVar.j(this.f55425d.f(), 0, 2);
        this.f55425d.j0(0);
        if ((this.f55425d.c0() & 250) != 0) {
            return false;
        }
        tVar.j(this.f55425d.f(), 0, 4);
        this.f55425d.j0(0);
        int iB = this.f55425d.B();
        tVar.o();
        tVar.q(iB);
        tVar.j(this.f55425d.f(), 0, 4);
        this.f55425d.j0(0);
        return this.f55425d.B() == 0;
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55430i = uVar;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }
}