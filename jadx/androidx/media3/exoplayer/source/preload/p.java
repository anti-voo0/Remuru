package androidx.media3.exoplayer.source.preload;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.m1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.a;
import androidx.media3.datasource.o;
import androidx.media3.datasource.w;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.d5;
import androidx.media3.exoplayer.j;
import androidx.media3.exoplayer.j5;
import androidx.media3.exoplayer.m5;
import androidx.media3.exoplayer.source.preload.c1;
import androidx.media3.exoplayer.source.preload.g1;
import androidx.media3.exoplayer.source.preload.l;
import androidx.media3.exoplayer.source.preload.l0;
import androidx.media3.exoplayer.source.preload.p;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.trackselection.e0;
import androidx.media3.exoplayer.v3;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DefaultPreloadManager.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class p extends l<Integer, g> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final j5 f53631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final androidx.media3.exoplayer.trackselection.e0 f53632m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final d5 f53633n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c1.b f53634o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private final HandlerThread f53635p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private final l0.c f53636q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final androidx.media3.common.util.x f53637r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f53638s;

    /* JADX INFO: compiled from: DefaultPreloadManager.java */
    public static final class b extends l.a<Integer, g> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Context f53639d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        private o.a f53640e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d5 f53641f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e0.a f53642g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.google.common.base.s0<androidx.media3.exoplayer.upstream.d> f53643h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private com.google.common.base.s0<m5> f53644i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private com.google.common.base.s0<v3> f53645j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @androidx.annotation.q0
        private Cache f53646k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Executor f53647l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private androidx.media3.common.util.k f53648m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f53649n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f53650o;

        /* JADX INFO: compiled from: DefaultPreloadManager.java */
        class a implements h0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ s0.a f53651a;

            a(s0.a aVar) {
                this.f53651a = aVar;
            }

            @Override // androidx.media3.exoplayer.source.preload.h0
            @y5.a
            public h0 a(@androidx.annotation.q0 o.a aVar) {
                return this;
            }

            @Override // androidx.media3.exoplayer.source.preload.h0
            @y5.a
            public h0 b(@androidx.annotation.q0 Cache cache) {
                return this;
            }

            @Override // com.google.common.base.s0
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public s0.a get() {
                return this.f53651a;
            }
        }

        public b(final Context context, h1<Integer, g> h1Var) {
            super(new h(), h1Var, new c(context));
            this.f53639d = context;
            this.f53641f = new d5(null);
            this.f53642g = new t();
            this.f53643h = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.preload.u
                @Override // com.google.common.base.s0
                public final Object get() {
                    return androidx.media3.exoplayer.upstream.k.o(context);
                }
            };
            this.f53644i = com.google.common.base.t0.b(new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.preload.v
                @Override // com.google.common.base.s0
                public final Object get() {
                    return new androidx.media3.exoplayer.m(context);
                }
            });
            this.f53645j = com.google.common.base.t0.b(new androidx.media3.exoplayer.e1());
            this.f53647l = new androidx.media3.exoplayer.dash.offline.b();
            this.f53648m = androidx.media3.common.util.k.f48919a;
        }

        public static /* synthetic */ androidx.media3.exoplayer.upstream.d c(androidx.media3.exoplayer.upstream.d dVar) {
            return dVar;
        }

        public static /* synthetic */ v3 d(v3 v3Var) {
            return v3Var;
        }

        public static /* synthetic */ m5 e(Context context) {
            return new androidx.media3.exoplayer.m(context);
        }

        public static /* synthetic */ m5 f(m5 m5Var) {
            return m5Var;
        }

        @y5.a
        public b A(h0 h0Var) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o) ? false : true);
            this.f53574c = h0Var.b(this.f53646k).a(this.f53640e);
            return this;
        }

        @y5.a
        public b B(Looper looper) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o || looper == Looper.getMainLooper()) ? false : true);
            this.f53641f = new d5(looper);
            return this;
        }

        @y5.a
        public b C(final m5 m5Var) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o) ? false : true);
            this.f53644i = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.preload.r
                @Override // com.google.common.base.s0
                public final Object get() {
                    return m5Var;
                }
            };
            return this;
        }

        @y5.a
        public b D(e0.a aVar) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o) ? false : true);
            this.f53642g = aVar;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.preload.l.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public p a() {
            com.google.common.base.j0.g0(!this.f53649n);
            this.f53649n = true;
            return new p(this);
        }

        public ExoPlayer r() {
            return s(new ExoPlayer.b(this.f53639d));
        }

        public ExoPlayer s(ExoPlayer.b bVar) {
            this.f53650o = true;
            bVar.N(this.f53574c.get());
            bVar.E(this.f53643h.get());
            bVar.V(this.f53644i.get());
            bVar.K(this.f53645j.get());
            bVar.R(this.f53641f);
            bVar.h0(this.f53642g.a(this.f53639d));
            return bVar.w();
        }

        @y5.a
        public b t(final androidx.media3.exoplayer.upstream.d dVar) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o) ? false : true);
            this.f53643h = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.preload.s
                @Override // com.google.common.base.s0
                public final Object get() {
                    return dVar;
                }
            };
            return this;
        }

        @y5.a
        public b u(@androidx.annotation.q0 Cache cache) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o) ? false : true);
            this.f53646k = cache;
            this.f53574c.b(cache);
            return this;
        }

        @y5.a
        public b v(Executor executor) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o) ? false : true);
            this.f53647l = executor;
            return this;
        }

        @m1
        @y5.a
        public b w(androidx.media3.common.util.k kVar) {
            this.f53648m = kVar;
            return this;
        }

        @y5.a
        public b x(o.a aVar) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o) ? false : true);
            this.f53640e = aVar;
            this.f53574c.a(aVar);
            return this;
        }

        @y5.a
        public b y(final v3 v3Var) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o) ? false : true);
            this.f53645j = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.preload.q
                @Override // com.google.common.base.s0
                public final Object get() {
                    return v3Var;
                }
            };
            return this;
        }

        @Deprecated
        @y5.a
        public b z(s0.a aVar) {
            com.google.common.base.j0.g0((this.f53649n || this.f53650o) ? false : true);
            this.f53574c = new a(aVar);
            return this;
        }
    }

    /* JADX INFO: compiled from: DefaultPreloadManager.java */
    private static class c implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f53653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.base.s0<androidx.media3.exoplayer.source.o> f53654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private Cache f53655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private o.a f53656d;

        public static /* synthetic */ androidx.media3.exoplayer.source.o c(Context context) {
            return new androidx.media3.exoplayer.source.o(context);
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public s0.a get() {
            androidx.media3.exoplayer.source.o oVar = this.f53654b.get();
            o.a aVar = this.f53656d;
            if (aVar == null) {
                aVar = new w.a(this.f53653a);
            }
            Cache cache = this.f53655c;
            if (cache == null) {
                oVar.w(aVar);
                return oVar;
            }
            a.d dVar = new a.d();
            dVar.p(aVar);
            dVar.j(cache);
            dVar.m(null);
            oVar.w(dVar);
            return oVar;
        }

        @Override // androidx.media3.exoplayer.source.preload.h0
        @y5.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public c b(@androidx.annotation.q0 Cache cache) {
            this.f53655c = cache;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.preload.h0
        @y5.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public c a(@androidx.annotation.q0 o.a aVar) {
            this.f53656d = aVar;
            return this;
        }

        private c(final Context context) {
            this.f53653a = context;
            this.f53654b = com.google.common.base.t0.b(new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.preload.w
                @Override // com.google.common.base.s0
                public final Object get() {
                    return new androidx.media3.exoplayer.source.o(context);
                }
            });
        }
    }

    /* JADX INFO: compiled from: DefaultPreloadManager.java */
    private final class d implements l0.d {
        private d() {
        }

        @Override // androidx.media3.exoplayer.source.preload.l0.d
        public void a(androidx.media3.common.z0 z0Var, long j10, long j11, float f10) {
            final g gVarV;
            if (f10 == 100.0f && (gVarV = p.this.v(z0Var)) != null && gVarV.c()) {
                p.this.B(z0Var, new com.google.common.base.k0() { // from class: androidx.media3.exoplayer.source.preload.y
                    @Override // com.google.common.base.k0
                    public final boolean apply(Object obj) {
                        return ((p.g) obj).equals(gVarV);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.preload.l0.d
        public void b(androidx.media3.common.z0 z0Var, IOException iOException) {
            final g gVarV = p.this.v(z0Var);
            if (gVarV == null || !gVarV.c()) {
                return;
            }
            p.this.D(new PreloadException(z0Var, null, iOException), z0Var, new com.google.common.base.k0() { // from class: androidx.media3.exoplayer.source.preload.x
                @Override // com.google.common.base.k0
                public final boolean apply(Object obj) {
                    return ((p.g) obj).equals(gVarV);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.preload.l0.d
        public void c(androidx.media3.common.z0 z0Var, IOException iOException) {
            final g gVarV = p.this.v(z0Var);
            if (gVarV == null || !gVarV.c()) {
                return;
            }
            p.this.D(new PreloadException(z0Var, null, iOException), z0Var, new com.google.common.base.k0() { // from class: androidx.media3.exoplayer.source.preload.z
                @Override // com.google.common.base.k0
                public final boolean apply(Object obj) {
                    return ((p.g) obj).equals(gVarV);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.preload.l0.d
        public void d(androidx.media3.common.z0 z0Var, androidx.media3.common.z0 z0Var2) {
            g gVarV = p.this.v(z0Var);
            if (gVarV == null || !gVarV.c()) {
                return;
            }
            p.this.F(z0Var, p.this.f53634o.h(z0Var2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultPreloadManager.java */
    final class e implements c1.d {
        private e() {
        }

        public static /* synthetic */ boolean h(g gVar) {
            return gVar.f53669a > 1;
        }

        public static /* synthetic */ boolean l(long j10, g gVar) {
            if (gVar.f53669a != 2) {
                return false;
            }
            long j11 = gVar.f53671c;
            return j11 != -9223372036854775807L && j11 > r1.Q2(j10);
        }

        public static /* synthetic */ boolean n(g gVar) {
            return gVar.f53669a > 0;
        }

        private boolean o(c1 c1Var, com.google.common.base.k0<g> k0Var) {
            final g gVarW = p.this.w(c1Var);
            if (gVarW == null || !gVarW.d()) {
                return false;
            }
            if (k0Var.apply(gVarW)) {
                return true;
            }
            p.this.C(c1Var, new com.google.common.base.k0() { // from class: androidx.media3.exoplayer.source.preload.g0
                @Override // com.google.common.base.k0
                public final boolean apply(Object obj) {
                    return ((p.g) obj).equals(gVarW);
                }
            });
            return false;
        }

        @Override // androidx.media3.exoplayer.source.preload.c1.d
        public void a(c1 c1Var) {
            final g gVarW = p.this.w(c1Var);
            if (gVarW == null || !gVarW.d()) {
                return;
            }
            p.this.C(c1Var, new com.google.common.base.k0() { // from class: androidx.media3.exoplayer.source.preload.f0
                @Override // com.google.common.base.k0
                public final boolean apply(Object obj) {
                    return ((p.g) obj).equals(gVarW);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.preload.c1.d
        public boolean b(c1 c1Var) {
            return o(c1Var, new c0());
        }

        @Override // androidx.media3.exoplayer.source.preload.c1.d
        public boolean c(c1 c1Var) {
            l<Integer, g>.b bVarT = p.this.t();
            if (bVarT == null) {
                return false;
            }
            ((c1) bVarT.b()).j1();
            p.this.H();
            return true;
        }

        @Override // androidx.media3.exoplayer.source.preload.c1.d
        public void d(PreloadException preloadException, c1 c1Var) {
            final g gVarW = p.this.w(c1Var);
            if (gVarW == null || !gVarW.d()) {
                return;
            }
            p.this.E(preloadException, c1Var, new com.google.common.base.k0() { // from class: androidx.media3.exoplayer.source.preload.e0
                @Override // com.google.common.base.k0
                public final boolean apply(Object obj) {
                    return ((p.g) obj).equals(gVarW);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.preload.c1.d
        public void e(c1 c1Var) {
            final g gVarW = p.this.w(c1Var);
            if (gVarW == null || !gVarW.d()) {
                return;
            }
            p.this.G(c1Var, new com.google.common.base.k0() { // from class: androidx.media3.exoplayer.source.preload.b0
                @Override // com.google.common.base.k0
                public final boolean apply(Object obj) {
                    return ((p.g) obj).equals(gVarW);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.preload.c1.d
        public boolean f(c1 c1Var, final long j10) {
            return o(c1Var, new com.google.common.base.k0() { // from class: androidx.media3.exoplayer.source.preload.d0
                @Override // com.google.common.base.k0
                public final boolean apply(Object obj) {
                    return p.e.l(j10, (p.g) obj);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.preload.c1.d
        public boolean g(c1 c1Var) {
            return o(c1Var, new a0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultPreloadManager.java */
    final class f extends l<Integer, g>.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        public l0 f53659f;

        public f(androidx.media3.common.z0 z0Var, c1 c1Var, Integer num) {
            super(z0Var, num, c1Var);
        }

        @Override // androidx.media3.exoplayer.source.preload.l.b
        public synchronized void e(androidx.media3.exoplayer.source.s0 s0Var) {
            b().q1();
            super.e(s0Var);
        }

        @Override // androidx.media3.exoplayer.source.preload.l.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public synchronized c1 b() {
            return (c1) super.b();
        }
    }

    /* JADX INFO: compiled from: DefaultPreloadManager.java */
    public static final class g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f53661d = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f53662e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f53663f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f53664g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f53665h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final g f53666i = new g(Integer.MIN_VALUE, -9223372036854775807L, 0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final g f53667j = new g(0, -9223372036854775807L, 0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final g f53668k = new g(1, -9223372036854775807L, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f53669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f53670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f53671c;

        /* JADX INFO: compiled from: DefaultPreloadManager.java */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private g(int i10, long j10, long j11) {
            boolean z10 = true;
            com.google.common.base.j0.d(j10 == -9223372036854775807L || j10 >= 0);
            if (j11 != -9223372036854775807L && j11 < 0) {
                z10 = false;
            }
            com.google.common.base.j0.d(z10);
            this.f53669a = i10;
            this.f53670b = j10;
            this.f53671c = j11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c() {
            return this.f53669a == -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d() {
            int i10 = this.f53669a;
            return i10 == 0 || i10 == 1 || i10 == 2;
        }

        public static g e(long j10) {
            return new g(-1, -9223372036854775807L, j10);
        }

        public static g f(long j10, long j11) {
            return new g(-1, j10, j11);
        }

        public static g g(long j10) {
            return new g(2, -9223372036854775807L, j10);
        }

        public static g h(long j10, long j11) {
            return new g(2, j10, j11);
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && g.class == obj.getClass()) {
                g gVar = (g) obj;
                if (this.f53669a == gVar.f53669a && this.f53670b == gVar.f53670b && this.f53671c == gVar.f53671c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f53669a) * 31) + ((int) this.f53670b)) * 31) + ((int) this.f53671c);
        }
    }

    /* JADX INFO: compiled from: DefaultPreloadManager.java */
    private static final class h implements g1<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f53672a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private g1.a f53673b;

        @Override // androidx.media3.exoplayer.source.preload.g1
        public void T0(@androidx.annotation.q0 g1.a aVar) {
            this.f53673b = aVar;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            return Integer.compare(Math.abs(num.intValue() - this.f53672a), Math.abs(num2.intValue() - this.f53672a));
        }

        public void d(int i10) {
            if (i10 != this.f53672a) {
                this.f53672a = i10;
                g1.a aVar = this.f53673b;
                if (aVar != null) {
                    aVar.a();
                }
            }
        }
    }

    public static /* synthetic */ boolean V(g gVar) {
        return gVar.f53669a == Integer.MIN_VALUE;
    }

    public static /* synthetic */ void W() {
    }

    public static /* synthetic */ void X(p pVar) {
        pVar.f53631l.release();
        pVar.f53632m.j();
        pVar.f53633n.b();
    }

    private static /* synthetic */ void a0() {
    }

    private void b0(c1 c1Var, g gVar) {
        int i10 = gVar.f53669a;
        if (i10 == Integer.MIN_VALUE || i10 == -1 || i10 == 0) {
            c1Var.j1();
        }
    }

    private void d0() {
        HandlerThread handlerThread = this.f53635p;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    private void e0() {
        this.f53637r.l(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.m
            @Override // java.lang.Runnable
            public final void run() {
                p.X(this.f53624a);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.preload.l
    protected void K() {
        this.f53638s = true;
        e0();
        d0();
    }

    @Override // androidx.media3.exoplayer.source.preload.l
    protected void L(l<Integer, g>.b bVar) {
        if (this.f53638s) {
            return;
        }
        bVar.d();
        com.google.common.base.j0.d(bVar instanceof f);
        f fVar = (f) bVar;
        fVar.b().q1();
        l0 l0Var = fVar.f53659f;
        if (l0Var != null) {
            l0Var.l(true);
            fVar.f53659f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.preload.l
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public l<Integer, g>.b q(androidx.media3.common.z0 z0Var, @androidx.annotation.q0 androidx.media3.exoplayer.source.s0 s0Var, Integer num) {
        return new f(z0Var, s0Var != null ? this.f53634o.k(s0Var) : this.f53634o.h(z0Var), num);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.preload.l
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void I(l<Integer, g>.b bVar, g gVar) {
        if (this.f53638s) {
            return;
        }
        com.google.common.base.j0.d(bVar instanceof f);
        f fVar = (f) bVar;
        c1 c1VarB = fVar.b();
        b0(c1VarB, gVar);
        if (gVar.equals(g.f53666i)) {
            G(c1VarB, new n());
            return;
        }
        if (gVar.f53669a != -1) {
            c1VarB.p1(r1.N1(gVar.f53670b));
            return;
        }
        if (fVar.f53659f == null) {
            l0.c cVar = this.f53636q;
            com.google.common.base.j0.F(cVar, "DefaultPreloadManager wasn't configured with a Cache");
            fVar.f53659f = cVar.a(bVar.f53575a);
        }
        l0 l0Var = fVar.f53659f;
        l0Var.getClass();
        l0Var.k(gVar.f53670b, gVar.f53671c);
    }

    public void f0(int i10) {
        ((h) this.f53562b).d(i10);
    }

    private p(b bVar) {
        super(new h(), bVar.f53572a, bVar.f53574c.get());
        androidx.media3.exoplayer.j jVarA = new j.b((m5) bVar.f53644i.get()).a();
        this.f53631l = jVarA;
        d5 d5Var = bVar.f53641f;
        this.f53633n = d5Var;
        androidx.media3.exoplayer.trackselection.e0 e0VarA = bVar.f53642g.a(bVar.f53639d);
        this.f53632m = e0VarA;
        androidx.media3.exoplayer.upstream.d dVar = (androidx.media3.exoplayer.upstream.d) bVar.f53643h.get();
        e0VarA.e(new o(), dVar);
        Looper looperA = d5Var.a();
        c1.b bVar2 = new c1.b(bVar.f53574c.get(), new e(), e0VarA, dVar, jVarA.a(), (v3) bVar.f53645j.get(), looperA);
        bVar2.l(bVar.f53648m);
        this.f53634o = bVar2;
        Cache cache = bVar.f53646k;
        if (cache != null) {
            HandlerThread handlerThread = new HandlerThread("DefaultPreloadManager:PreCacheHelper");
            this.f53635p = handlerThread;
            handlerThread.start();
            l0.c cVar = new l0.c(bVar.f53639d, cache, bVar.f53640e != null ? bVar.f53640e : new w.a(bVar.f53639d), handlerThread.getLooper());
            cVar.b(bVar.f53647l);
            cVar.c(new d());
            this.f53636q = cVar;
        } else {
            this.f53635p = null;
            this.f53636q = null;
        }
        this.f53637r = bVar.f53648m.c(looperA, null);
    }
}