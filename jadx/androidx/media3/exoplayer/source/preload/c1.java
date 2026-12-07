package androidx.media3.exoplayer.source.preload;

import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.o4;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.source.f2;
import androidx.media3.exoplayer.source.g2;
import androidx.media3.exoplayer.source.preload.c1;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.upstream.f;
import androidx.media3.exoplayer.v3;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: PreloadMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class c1 extends g2 {
    private static final String D = "PreloadMediaSource";
    private static final long E = 100;
    private static final int F = 10;
    private static final long G = 100;

    @androidx.annotation.q0
    private Pair<w0, s0.b> A;
    private boolean B;
    private boolean C;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final d f53496m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final androidx.media3.exoplayer.trackselection.e0 f53497n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.d f53498o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i5[] f53499p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final v3 f53500q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f53501r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final androidx.media3.common.util.x f53502s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final androidx.media3.common.util.x f53503t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f53504u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f53505v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f53506w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f53507x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.q0
    private o4 f53508y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.q0
    private Pair<w0, c> f53509z;

    /* JADX INFO: compiled from: PreloadMediaSource.java */
    public static final class b implements s0.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final s0.a f53510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Looper f53511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final v3 f53512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final androidx.media3.exoplayer.trackselection.e0 f53513f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final androidx.media3.exoplayer.upstream.d f53514g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final i5[] f53515h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final d f53516i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private androidx.media3.common.util.k f53517j = androidx.media3.common.util.k.f48919a;

        public b(s0.a aVar, d dVar, androidx.media3.exoplayer.trackselection.e0 e0Var, androidx.media3.exoplayer.upstream.d dVar2, i5[] i5VarArr, v3 v3Var, Looper looper) {
            this.f53510c = aVar;
            this.f53516i = dVar;
            this.f53513f = e0Var;
            this.f53514g = dVar2;
            this.f53515h = (i5[]) Arrays.copyOf(i5VarArr, i5VarArr.length);
            this.f53512e = v3Var;
            this.f53511d = looper;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public s0.a d(androidx.media3.exoplayer.drm.t tVar) {
            this.f53510c.d(tVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        public int[] e() {
            return this.f53510c.e();
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public s0.a f(androidx.media3.exoplayer.upstream.m mVar) {
            this.f53510c.f(mVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public s0.a g(f.c cVar) {
            this.f53510c.g(cVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public c1 h(androidx.media3.common.z0 z0Var) {
            return new c1(this.f53510c.h(z0Var), this.f53516i, this.f53513f, this.f53514g, this.f53515h, this.f53512e, this.f53511d, this.f53517j);
        }

        public c1 k(androidx.media3.exoplayer.source.s0 s0Var) {
            return new c1(s0Var, this.f53516i, this.f53513f, this.f53514g, this.f53515h, this.f53512e, this.f53511d, this.f53517j);
        }

        @y5.a
        public b l(androidx.media3.common.util.k kVar) {
            this.f53517j = kVar;
            return this;
        }

        @y5.a
        public b m(f.c cVar) {
            this.f53510c.g(cVar);
            return this;
        }

        @y5.a
        public b n(androidx.media3.exoplayer.drm.t tVar) {
            this.f53510c.d(tVar);
            return this;
        }

        @y5.a
        public b o(androidx.media3.exoplayer.upstream.m mVar) {
            this.f53510c.f(mVar);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PreloadMediaSource.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s0.b f53518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Long f53519b;

        public c(s0.b bVar, long j10) {
            this.f53518a = bVar;
            this.f53519b = Long.valueOf(j10);
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return c1.n1(this.f53518a, cVar.f53518a) && this.f53519b.equals(cVar.f53519b);
        }

        public int hashCode() {
            int iHashCode = (this.f53518a.f53722a.hashCode() + 527) * 31;
            s0.b bVar = this.f53518a;
            return this.f53519b.intValue() + ((((((iHashCode + bVar.f53723b) * 31) + bVar.f53724c) * 31) + bVar.f53726e) * 31);
        }
    }

    /* JADX INFO: compiled from: PreloadMediaSource.java */
    public interface d {
        default void a(c1 c1Var) {
        }

        boolean b(c1 c1Var);

        default boolean c(c1 c1Var) {
            return false;
        }

        void d(PreloadException preloadException, c1 c1Var);

        void e(c1 c1Var);

        boolean f(c1 c1Var, long j10);

        boolean g(c1 c1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PreloadMediaSource.java */
    class e implements r0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f53520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f53521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f53522c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private Runnable f53523d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f53524e;

        public e(long j10) {
            this.f53520a = j10;
        }

        public static void a(e eVar, androidx.media3.exoplayer.source.r0 r0Var) {
            if (c1.this.f53509z == null || c1.g1(c1.this)) {
                return;
            }
            w0 w0Var = (w0) r0Var;
            if (eVar.f53521b) {
                long jD = r0Var.d();
                if (jD == Long.MIN_VALUE) {
                    eVar.g();
                    return;
                } else if (!c1.this.f53496m.f(c1.this, jD - eVar.f53520a)) {
                    c1.this.r1();
                    return;
                }
            }
            Pair pair = c1.this.f53509z;
            pair.getClass();
            c cVar = (c) pair.second;
            eVar.f53522c = -1;
            eVar.e(w0Var, cVar.f53518a);
        }

        public static void c(e eVar, androidx.media3.exoplayer.source.r0 r0Var) {
            androidx.media3.exoplayer.trackselection.f0 f0VarK;
            if (c1.this.f53509z == null || c1.g1(c1.this)) {
                return;
            }
            w0 w0Var = (w0) r0Var;
            f2 f2VarP = w0Var.f53690a.p();
            Pair pair = c1.this.f53509z;
            pair.getClass();
            s0.b bVar = ((c) pair.second).f53518a;
            try {
                androidx.media3.exoplayer.trackselection.e0 e0Var = c1.this.f53497n;
                i5[] i5VarArr = c1.this.f53499p;
                o4 o4Var = c1.this.f53508y;
                o4Var.getClass();
                f0VarK = e0Var.k(i5VarArr, f2VarP, bVar, o4Var);
            } catch (ExoPlaybackException e10) {
                androidx.media3.common.util.c0.e("PreloadMediaSource", "Failed to select tracks", e10);
                f0VarK = null;
            }
            if (f0VarK == null) {
                c1.this.r1();
                return;
            }
            w0Var.r(f0VarK.f53931c, eVar.f53520a);
            if (!c1.this.f53496m.b(c1.this)) {
                c1.this.r1();
                return;
            }
            v3 v3Var = c1.this.f53500q;
            j4 j4VarF0 = c1.this.f0();
            o4 o4Var2 = c1.this.f53508y;
            o4Var2.getClass();
            v3Var.p(eVar.d(j4VarF0, o4Var2, bVar, r0Var.d()), f2VarP, f0VarK.f53931c);
            eVar.f53522c = -1;
            eVar.e(w0Var, bVar);
        }

        private v3.a d(j4 j4Var, o4 o4Var, s0.b bVar, long j10) {
            return new v3.a(j4Var, o4Var, bVar, 0L, j10, 1.0f, false, false, -9223372036854775807L, -9223372036854775807L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(final androidx.media3.exoplayer.source.r0 r0Var, final s0.b bVar) {
            if (c1.this.f53509z == null || c1.this.f53509z.first != r0Var) {
                return;
            }
            if (this.f53523d != null) {
                c1.this.f53502s.i(this.f53523d);
                this.f53523d = null;
            }
            j4 j4VarF0 = c1.this.f0();
            o4 o4Var = c1.this.f53508y;
            o4Var.getClass();
            if (c1.this.f53500q.h(d(j4VarF0, o4Var, bVar, this.f53521b ? r0Var.d() : 0L))) {
                this.f53522c = -1;
                w3.b bVar2 = new w3.b();
                bVar2.f(this.f53520a);
                r0Var.f(bVar2.d());
                if (this.f53521b && r0Var.d() == Long.MIN_VALUE) {
                    g();
                    return;
                }
                return;
            }
            int i10 = this.f53522c;
            if (i10 != -1 && i10 < 10) {
                this.f53522c = i10 + 1;
            } else if (c1.this.f53496m.c(c1.this)) {
                this.f53522c = 0;
            } else {
                this.f53522c = -1;
            }
            this.f53523d = new Runnable() { // from class: androidx.media3.exoplayer.source.preload.d1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53531a.e(r0Var, bVar);
                }
            };
            c1.this.f53502s.m(this.f53523d, 100L);
        }

        private void g() {
            if (!this.f53524e) {
                c1.this.f53496m.a(c1.this);
                this.f53524e = true;
            }
            c1.this.r1();
        }

        @Override // androidx.media3.exoplayer.source.r1.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void m(final androidx.media3.exoplayer.source.r0 r0Var) {
            c1.this.f53502s.l(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.f1
                @Override // java.lang.Runnable
                public final void run() {
                    c1.e.a(this.f53542a, r0Var);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.r0.a
        public void h(final androidx.media3.exoplayer.source.r0 r0Var) {
            this.f53521b = true;
            c1.this.f53502s.l(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.e1
                @Override // java.lang.Runnable
                public final void run() {
                    c1.e.c(this.f53538a, r0Var);
                }
            });
        }
    }

    public static /* synthetic */ void R0(c1 c1Var) {
        if (c1Var.f53504u) {
            c1Var.f53500q.r(j4.f50579d);
        }
        c1Var.f53506w = true;
        c1Var.f53504u = false;
        c1Var.f53507x = -9223372036854775807L;
        c1Var.B = false;
        Pair<w0, c> pair = c1Var.f53509z;
        if (pair != null) {
            c1Var.f53215k.r(((w0) pair.first).f53690a);
            c1Var.f53509z = null;
        }
        c1Var.q0();
        c1Var.f53502s.f(null);
        c1Var.f53503t.f(null);
    }

    public static /* synthetic */ void S0(c1 c1Var) {
        Pair<w0, c> pair = c1Var.f53509z;
        if (pair != null) {
            c1Var.f53215k.r(((w0) pair.first).f53690a);
            c1Var.f53509z = null;
        }
    }

    public static void U0(c1 c1Var, long j10) {
        c1Var.B = false;
        if (c1Var.l0()) {
            c1Var.o1();
            return;
        }
        c1Var.f53504u = true;
        c1Var.f53507x = j10;
        j4 j4Var = j4.f50579d;
        c1Var.r0(j4Var);
        c1Var.f53500q.f(j4Var);
        c1Var.o0(c1Var.f53498o.g());
        c1Var.i1();
    }

    public static void V0(c1 c1Var, o4 o4Var) {
        if (c1Var.l0() || c1Var.B) {
            return;
        }
        c1Var.B = true;
        if (!c1Var.f53496m.g(c1Var)) {
            c1Var.r1();
        } else {
            Pair pairS = o4Var.s(new o4.d(), new o4.b(), 0, c1Var.f53507x);
            c1Var.D(new s0.b(pairS.first), c1Var.f53501r, ((Long) pairS.second).longValue()).o(c1Var.new e(((Long) pairS.second).longValue()), ((Long) pairS.second).longValue());
        }
    }

    static boolean g1(c1 c1Var) {
        return c1Var.l0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1() {
        try {
            v();
            Pair<w0, c> pair = this.f53509z;
            if (pair != null) {
                w0 w0Var = (w0) pair.first;
                if (w0Var.f53691b) {
                    w0Var.m();
                } else {
                    w0Var.u();
                }
            }
            this.f53502s.m(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.z0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53706a.i1();
                }
            }, 100L);
        } catch (IOException e10) {
            this.f53496m.d(new PreloadException(b(), null, e10), this);
            r1();
        }
    }

    private boolean l1() {
        return l0();
    }

    private void m1() {
        androidx.media3.exoplayer.upstream.b bVar = this.f53501r;
        if (bVar instanceof androidx.media3.exoplayer.upstream.q) {
            ((androidx.media3.exoplayer.upstream.q) bVar).e(f0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean n1(s0.b bVar, s0.b bVar2) {
        return bVar.f53722a.equals(bVar2.f53722a) && bVar.f53723b == bVar2.f53723b && bVar.f53724c == bVar2.f53724c && bVar.f53726e == bVar2.f53726e;
    }

    private void o1() {
        this.f53496m.e(this);
        r1();
        this.C = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r1() {
        this.f53502s.f(null);
    }

    @Override // androidx.media3.exoplayer.source.g2
    protected s0.b G0(s0.b bVar) {
        Pair<w0, s0.b> pair = this.A;
        if (pair == null) {
            return bVar;
        }
        pair.getClass();
        if (!n1(bVar, (s0.b) pair.second)) {
            return bVar;
        }
        Pair<w0, s0.b> pair2 = this.A;
        pair2.getClass();
        return (s0.b) pair2.second;
    }

    @Override // androidx.media3.exoplayer.source.g2
    protected void M0(final o4 o4Var) {
        this.f53508y = o4Var;
        p0(o4Var);
        this.f53502s.l(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.b1
            @Override // java.lang.Runnable
            public final void run() {
                c1.V0(this.f53493a, o4Var);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.g2
    protected void P0() {
        com.google.common.base.j0.g0(Looper.myLooper() == this.f53502s.k());
        if (l0() && !this.C) {
            o1();
        }
        m1();
        o4 o4Var = this.f53508y;
        if (o4Var != null) {
            M0(o4Var);
        } else {
            if (this.f53505v) {
                return;
            }
            this.f53505v = true;
            O0();
        }
    }

    public void j1() {
        r1.b2(this.f53502s, new Runnable() { // from class: androidx.media3.exoplayer.source.preload.y0
            @Override // java.lang.Runnable
            public final void run() {
                c1.S0(this.f53704a);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public w0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        c cVar = new c(bVar, j10);
        Pair<w0, c> pair = this.f53509z;
        if (pair != null && cVar.equals(pair.second)) {
            Pair<w0, c> pair2 = this.f53509z;
            pair2.getClass();
            w0 w0Var = (w0) pair2.first;
            if (l0()) {
                this.f53509z = null;
                this.A = new Pair<>(w0Var, bVar);
            }
            return w0Var;
        }
        Pair<w0, c> pair3 = this.f53509z;
        if (pair3 != null) {
            androidx.media3.exoplayer.source.s0 s0Var = this.f53215k;
            pair3.getClass();
            s0Var.r(((w0) pair3.first).f53690a);
            this.f53509z = null;
        }
        w0 w0Var2 = new w0(this.f53215k.D(bVar, bVar2, j10));
        if (!l0()) {
            this.f53509z = new Pair<>(w0Var2, cVar);
        }
        return w0Var2;
    }

    public void p1(final long j10) {
        this.f53502s.l(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.a1
            @Override // java.lang.Runnable
            public final void run() {
                c1.U0(this.f53487a, j10);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void q0() {
        if (l0()) {
            return;
        }
        this.C = false;
        if (this.f53504u && !this.f53506w) {
            r0(j4.f50579d);
            m1();
        } else {
            this.f53508y = null;
            this.f53505v = false;
            super.q0();
        }
    }

    public void q1() {
        this.f53503t.l(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.x0
            @Override // java.lang.Runnable
            public final void run() {
                c1.R0(this.f53702a);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r(androidx.media3.exoplayer.source.r0 r0Var) {
        w0 w0Var = (w0) r0Var;
        Pair<w0, c> pair = this.f53509z;
        if (pair != null) {
            pair.getClass();
            if (w0Var == pair.first) {
                this.f53509z = null;
            } else {
                Pair<w0, s0.b> pair2 = this.A;
                if (pair2 != null) {
                    pair2.getClass();
                    if (w0Var == pair2.first) {
                        this.A = null;
                    }
                }
            }
        }
        this.f53215k.r(w0Var.f53690a);
    }

    private c1(androidx.media3.exoplayer.source.s0 s0Var, d dVar, androidx.media3.exoplayer.trackselection.e0 e0Var, androidx.media3.exoplayer.upstream.d dVar2, i5[] i5VarArr, v3 v3Var, Looper looper, androidx.media3.common.util.k kVar) {
        super(s0Var);
        this.f53496m = dVar;
        this.f53497n = e0Var;
        this.f53498o = dVar2;
        this.f53499p = i5VarArr;
        this.f53500q = v3Var;
        this.f53501r = v3Var.u(j4.f50579d);
        this.f53502s = kVar.c(looper, null);
        this.f53503t = kVar.c(looper, null);
        this.f53507x = -9223372036854775807L;
    }
}