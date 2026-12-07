package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: RendererHolder.java */
/* JADX INFO: loaded from: classes3.dex */
class l5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f52123g = "RendererHolder";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f52124h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f52125i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f52126j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f52127k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f52128l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f52129m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f52130n = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h5 f52131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f52132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final h5 f52133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52134d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f52135e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f52136f = false;

    public l5(h5 h5Var, @androidx.annotation.q0 h5 h5Var2, int i10) {
        this.f52131a = h5Var;
        this.f52132b = i10;
        this.f52133c = h5Var2;
    }

    private boolean A() {
        return this.f52134d == 3;
    }

    private void C(h5 h5Var, androidx.media3.exoplayer.source.q1 q1Var, i iVar, long j10, boolean z10) throws ExoPlaybackException {
        if (z(h5Var)) {
            if (q1Var != h5Var.g()) {
                d(h5Var, iVar);
            } else if (z10) {
                h5Var.v(j10, true);
            }
        }
    }

    private void E(boolean z10) {
        if (z10) {
            if (this.f52135e) {
                this.f52131a.reset();
                this.f52135e = false;
                return;
            }
            return;
        }
        if (this.f52136f) {
            h5 h5Var = this.f52133c;
            h5Var.getClass();
            h5Var.reset();
            this.f52136f = false;
        }
    }

    private int K(@androidx.annotation.q0 h5 h5Var, d4 d4Var, androidx.media3.exoplayer.trackselection.f0 f0Var, i iVar) throws ExoPlaybackException {
        if (h5Var != null && h5Var.getState() != 0 && ((h5Var != this.f52131a || !w()) && (h5Var != this.f52133c || !A()))) {
            androidx.media3.exoplayer.source.q1 q1VarG = h5Var.g();
            androidx.media3.exoplayer.source.q1[] q1VarArr = d4Var.f51306c;
            int i10 = this.f52132b;
            boolean z10 = q1VarG != q1VarArr[i10];
            boolean zC = f0Var.c(i10);
            if (!zC || z10) {
                if (!h5Var.s()) {
                    androidx.media3.common.m0[] m0VarArrI = i(f0Var.f53931c[this.f52132b]);
                    androidx.media3.exoplayer.source.q1 q1Var = d4Var.f51306c[this.f52132b];
                    q1Var.getClass();
                    h5Var.p(m0VarArrI, q1Var, d4Var.n(), d4Var.m(), d4Var.f51311h.f51822a);
                    return 3;
                }
                if (!h5Var.b()) {
                    return 0;
                }
                d(h5Var, iVar);
                if (!zC || u()) {
                    E(h5Var == this.f52131a);
                    return 1;
                }
            }
        }
        return 1;
    }

    private void P(h5 h5Var, long j10) {
        h5Var.G();
        if (h5Var instanceof androidx.media3.exoplayer.text.i) {
            ((androidx.media3.exoplayer.text.i) h5Var).L0(j10);
        }
    }

    private void b0(boolean z10) throws ExoPlaybackException {
        if (z10) {
            h5 h5Var = this.f52133c;
            h5Var.getClass();
            h5Var.o(17, this.f52131a);
        } else {
            h5 h5Var2 = this.f52131a;
            h5 h5Var3 = this.f52133c;
            h5Var3.getClass();
            h5Var2.o(17, h5Var3);
        }
    }

    private void d(h5 h5Var, i iVar) {
        com.google.common.base.j0.g0(this.f52131a == h5Var || this.f52133c == h5Var);
        if (z(h5Var)) {
            iVar.a(h5Var);
            g(h5Var);
            h5Var.e();
        }
    }

    private void g(h5 h5Var) {
        if (h5Var.getState() == 2) {
            h5Var.stop();
        }
    }

    private static androidx.media3.common.m0[] i(@androidx.annotation.q0 androidx.media3.exoplayer.trackselection.v vVar) {
        int length = vVar != null ? vVar.length() : 0;
        androidx.media3.common.m0[] m0VarArr = new androidx.media3.common.m0[length];
        for (int i10 = 0; i10 < length; i10++) {
            vVar.getClass();
            m0VarArr[i10] = vVar.q(i10);
        }
        return m0VarArr;
    }

    @androidx.annotation.q0
    private h5 l(@androidx.annotation.q0 d4 d4Var) {
        if (d4Var != null && d4Var.f51306c[this.f52132b] != null) {
            if (this.f52131a.g() == d4Var.f51306c[this.f52132b]) {
                return this.f52131a;
            }
            h5 h5Var = this.f52133c;
            if (h5Var != null && h5Var.g() == d4Var.f51306c[this.f52132b]) {
                return this.f52133c;
            }
        }
        return null;
    }

    private boolean p(d4 d4Var, @androidx.annotation.q0 h5 h5Var) {
        if (h5Var == null) {
            return true;
        }
        androidx.media3.exoplayer.source.q1 q1Var = d4Var.f51306c[this.f52132b];
        if (h5Var.g() == null || (h5Var.g() == q1Var && (q1Var == null || h5Var.i() || q(h5Var, d4Var)))) {
            return true;
        }
        d4 d4VarK = d4Var.k();
        return d4VarK != null && d4VarK.f51306c[this.f52132b] == h5Var.g();
    }

    private boolean q(h5 h5Var, d4 d4Var) {
        d4 d4VarK = d4Var.k();
        if (d4Var.f51311h.f51829h && d4VarK != null && d4VarK.f51309f) {
            return (h5Var instanceof androidx.media3.exoplayer.text.i) || (h5Var instanceof androidx.media3.exoplayer.metadata.c) || h5Var.y() >= d4VarK.n();
        }
        return false;
    }

    private boolean w() {
        int i10 = this.f52134d;
        return i10 == 2 || i10 == 4;
    }

    private static boolean z(h5 h5Var) {
        return h5Var.getState() != 0;
    }

    public void B(androidx.media3.exoplayer.source.q1 q1Var, i iVar, long j10, boolean z10) throws ExoPlaybackException {
        C(this.f52131a, q1Var, iVar, j10, z10);
        h5 h5Var = this.f52133c;
        if (h5Var != null) {
            C(h5Var, q1Var, iVar, j10, z10);
        }
    }

    public void D() throws ExoPlaybackException {
        int i10 = this.f52134d;
        if (i10 == 3 || i10 == 4) {
            b0(i10 == 4);
            this.f52134d = this.f52134d != 4 ? 1 : 0;
        } else if (i10 == 2) {
            this.f52134d = 0;
        }
    }

    public void F(androidx.media3.exoplayer.trackselection.f0 f0Var, androidx.media3.exoplayer.trackselection.f0 f0Var2, long j10) {
        h5 h5Var;
        int i10;
        boolean zC = f0Var.c(this.f52132b);
        boolean zC2 = f0Var2.c(this.f52132b);
        if (this.f52133c == null || (i10 = this.f52134d) == 3 || (i10 == 0 && z(this.f52131a))) {
            h5Var = this.f52131a;
        } else {
            h5Var = this.f52133c;
            h5Var.getClass();
        }
        if (!zC || h5Var.s()) {
            return;
        }
        boolean z10 = m() == -2;
        k5[] k5VarArr = f0Var.f53930b;
        int i11 = this.f52132b;
        k5 k5Var = k5VarArr[i11];
        k5 k5Var2 = f0Var2.f53930b[i11];
        if (!zC2 || !Objects.equals(k5Var2, k5Var) || z10 || u()) {
            P(h5Var, j10);
        }
    }

    public void G(d4 d4Var) throws IOException {
        h5 h5VarL = l(d4Var);
        h5VarL.getClass();
        h5VarL.K();
    }

    public void H() {
        this.f52131a.release();
        this.f52135e = false;
        h5 h5Var = this.f52133c;
        if (h5Var != null) {
            h5Var.release();
            this.f52136f = false;
        }
    }

    public void I(long j10, long j11) throws ExoPlaybackException {
        if (z(this.f52131a)) {
            this.f52131a.f(j10, j11);
        }
        h5 h5Var = this.f52133c;
        if (h5Var == null || !z(h5Var)) {
            return;
        }
        this.f52133c.f(j10, j11);
    }

    public int J(d4 d4Var, androidx.media3.exoplayer.trackselection.f0 f0Var, i iVar) throws ExoPlaybackException {
        int iK = K(this.f52131a, d4Var, f0Var, iVar);
        return iK == 1 ? K(this.f52133c, d4Var, f0Var, iVar) : iK;
    }

    public void L() {
        if (!z(this.f52131a)) {
            E(true);
        }
        h5 h5Var = this.f52133c;
        if (h5Var == null || z(h5Var)) {
            return;
        }
        E(false);
    }

    public void M(d4 d4Var, long j10, boolean z10) throws ExoPlaybackException {
        h5 h5VarL = l(d4Var);
        if (h5VarL != null) {
            h5VarL.v(j10, z10);
        }
    }

    public void N(long j10) {
        int i10;
        if (z(this.f52131a) && (i10 = this.f52134d) != 4 && i10 != 2) {
            P(this.f52131a, j10);
        }
        h5 h5Var = this.f52133c;
        if (h5Var == null || !z(h5Var) || this.f52134d == 3) {
            return;
        }
        P(this.f52133c, j10);
    }

    public void O(d4 d4Var, long j10) {
        h5 h5VarL = l(d4Var);
        h5VarL.getClass();
        P(h5VarL, j10);
    }

    public void Q(androidx.media3.exoplayer.image.d dVar) throws ExoPlaybackException {
        if (m() != 4) {
            return;
        }
        this.f52131a.o(23, dVar);
        h5 h5Var = this.f52133c;
        if (h5Var != null) {
            h5Var.o(23, dVar);
        }
    }

    public void R(float f10, float f11) throws ExoPlaybackException {
        this.f52131a.R(f10, f11);
        h5 h5Var = this.f52133c;
        if (h5Var != null) {
            h5Var.R(f10, f11);
        }
    }

    public void S(@androidx.annotation.q0 n5 n5Var) throws ExoPlaybackException {
        this.f52131a.o(18, n5Var);
        h5 h5Var = this.f52133c;
        if (h5Var != null) {
            h5Var.o(18, n5Var);
        }
    }

    public void T(androidx.media3.common.o4 o4Var) {
        this.f52131a.O(o4Var);
        h5 h5Var = this.f52133c;
        if (h5Var != null) {
            h5Var.O(o4Var);
        }
    }

    public void U(androidx.media3.exoplayer.video.u uVar) throws ExoPlaybackException {
        if (m() != 2) {
            return;
        }
        this.f52131a.o(7, uVar);
        h5 h5Var = this.f52133c;
        if (h5Var != null) {
            h5Var.o(7, uVar);
        }
    }

    public void V(@androidx.annotation.q0 Object obj) throws ExoPlaybackException {
        if (m() != 2) {
            return;
        }
        int i10 = this.f52134d;
        if (i10 != 4 && i10 != 1) {
            this.f52131a.o(1, obj);
            return;
        }
        h5 h5Var = this.f52133c;
        h5Var.getClass();
        h5Var.o(1, obj);
    }

    public void W(float f10) throws ExoPlaybackException {
        if (m() != 1) {
            return;
        }
        this.f52131a.o(2, Float.valueOf(f10));
        h5 h5Var = this.f52133c;
        if (h5Var != null) {
            h5Var.o(2, Float.valueOf(f10));
        }
    }

    public void X() throws ExoPlaybackException {
        if (this.f52131a.getState() == 1 && this.f52134d != 4) {
            this.f52131a.start();
            return;
        }
        h5 h5Var = this.f52133c;
        if (h5Var == null || h5Var.getState() != 1 || this.f52134d == 3) {
            return;
        }
        this.f52133c.start();
    }

    public void Y() {
        int i10;
        com.google.common.base.j0.g0(!u());
        if (z(this.f52131a)) {
            i10 = 3;
        } else {
            h5 h5Var = this.f52133c;
            i10 = (h5Var == null || h5Var.getState() == 0) ? 2 : 4;
        }
        this.f52134d = i10;
    }

    public void Z() {
        if (z(this.f52131a)) {
            g(this.f52131a);
        }
        h5 h5Var = this.f52133c;
        if (h5Var == null || !z(h5Var)) {
            return;
        }
        g(this.f52133c);
    }

    public boolean a(d4 d4Var) {
        h5 h5VarL = l(d4Var);
        return h5VarL == null || h5VarL.i() || h5VarL.isReady() || h5VarL.b();
    }

    public boolean a0(d4 d4Var, long j10) {
        h5 h5VarL = l(d4Var);
        return h5VarL != null && h5VarL.L(j10);
    }

    public void b(i iVar) throws ExoPlaybackException {
        d(this.f52131a, iVar);
        h5 h5Var = this.f52133c;
        if (h5Var != null) {
            boolean z10 = z(h5Var) && this.f52134d != 3;
            d(this.f52133c, iVar);
            E(false);
            if (z10) {
                b0(true);
            }
        }
        this.f52134d = 0;
    }

    public void c(i iVar) {
        h5 h5Var;
        if (u()) {
            int i10 = this.f52134d;
            boolean z10 = i10 == 4 || i10 == 2;
            int i11 = i10 != 4 ? 0 : 1;
            try {
                if (z10) {
                    h5Var = this.f52131a;
                } else {
                    h5Var = this.f52133c;
                    h5Var.getClass();
                }
                d(h5Var, iVar);
            } catch (RuntimeException e10) {
                androidx.media3.common.util.c0.e("RendererHolder", "Disable prewarming failed.", e10);
            }
            try {
                E(z10);
            } catch (RuntimeException e11) {
                androidx.media3.common.util.c0.e("RendererHolder", "Reset prewarming failed.", e11);
            }
            this.f52134d = i11;
        }
    }

    public void e(k5 k5Var, androidx.media3.exoplayer.trackselection.v vVar, androidx.media3.exoplayer.source.q1 q1Var, long j10, boolean z10, boolean z11, long j11, long j12, s0.b bVar, i iVar) throws ExoPlaybackException {
        androidx.media3.common.m0[] m0VarArrI = i(vVar);
        int i10 = this.f52134d;
        if (i10 == 0 || i10 == 2 || i10 == 4) {
            this.f52135e = true;
            this.f52131a.k(k5Var, m0VarArrI, q1Var, j10, z10, z11, j11, j12, bVar);
            iVar.b(this.f52131a);
        } else {
            this.f52136f = true;
            h5 h5Var = this.f52133c;
            h5Var.getClass();
            h5Var.k(k5Var, m0VarArrI, q1Var, j10, z10, z11, j11, j12, bVar);
            iVar.b(this.f52133c);
        }
    }

    public void f() {
        if (z(this.f52131a)) {
            this.f52131a.F();
            return;
        }
        h5 h5Var = this.f52133c;
        if (h5Var == null || !z(h5Var)) {
            return;
        }
        this.f52133c.F();
    }

    public int h() {
        boolean z10 = z(this.f52131a);
        h5 h5Var = this.f52133c;
        return (z10 ? 1 : 0) + ((h5Var == null || !z(h5Var)) ? 0 : 1);
    }

    public long j(long j10, long j11) {
        long jN = z(this.f52131a) ? this.f52131a.N(j10, j11) : Long.MAX_VALUE;
        h5 h5Var = this.f52133c;
        return (h5Var == null || !z(h5Var)) ? jN : Math.min(jN, this.f52133c.N(j10, j11));
    }

    public long k(@androidx.annotation.q0 d4 d4Var) {
        h5 h5VarL = l(d4Var);
        Objects.requireNonNull(h5VarL);
        return h5VarL.y();
    }

    public int m() {
        return this.f52131a.h();
    }

    public void n(int i10, @androidx.annotation.q0 Object obj, d4 d4Var) throws ExoPlaybackException {
        h5 h5VarL = l(d4Var);
        h5VarL.getClass();
        h5VarL.o(i10, obj);
    }

    public boolean o(d4 d4Var) {
        return p(d4Var, this.f52131a) && p(d4Var, this.f52133c);
    }

    public boolean r(d4 d4Var) {
        h5 h5VarL = l(d4Var);
        h5VarL.getClass();
        return h5VarL.i();
    }

    public boolean s() {
        return this.f52133c != null;
    }

    public boolean t() {
        boolean zB = z(this.f52131a) ? this.f52131a.b() : true;
        h5 h5Var = this.f52133c;
        return (h5Var == null || !z(h5Var)) ? zB : zB & this.f52133c.b();
    }

    public boolean u() {
        return w() || A();
    }

    public boolean v(d4 d4Var) {
        return (w() && l(d4Var) == this.f52131a) || (A() && l(d4Var) == this.f52133c);
    }

    public boolean x(@androidx.annotation.q0 d4 d4Var) {
        return l(d4Var) != null;
    }

    public boolean y() {
        int i10 = this.f52134d;
        if (i10 == 0 || i10 == 2 || i10 == 4) {
            return z(this.f52131a);
        }
        h5 h5Var = this.f52133c;
        h5Var.getClass();
        return h5Var.getState() != 0;
    }
}