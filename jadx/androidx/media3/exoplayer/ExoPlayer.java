package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Looper;
import androidx.annotation.c1;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import androidx.media3.exoplayer.e5;
import androidx.media3.exoplayer.g;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.source.s0;
import java.util.List;
import org.apache.log4j.Priority;

/* JADX INFO: loaded from: classes3.dex */
public interface ExoPlayer extends androidx.media3.common.m1 {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final long f50270a1 = 500;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final long f50271b1 = 2000;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f50272c1 = 600000;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f50273d1 = 60000;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f50274e1 = 600000;

    @androidx.media3.common.util.h1
    public interface a {
        default void E(boolean z10) {
        }

        default void F(boolean z10) {
        }
    }

    public static final class b {

        @androidx.media3.common.util.h1
        public static final long S = 500;

        @androidx.media3.common.util.h1
        public static final long T = 2000;

        @androidx.media3.common.util.h1
        public static final int U = 600000;

        @androidx.media3.common.util.h1
        public static final int V;

        @androidx.media3.common.util.h1
        public static final int W = 60000;

        @androidx.media3.common.util.h1
        public static final int X = 600000;

        @androidx.media3.common.util.u
        public static boolean Y;
        long A;
        long B;
        u3 C;
        long D;
        long E;
        int F;
        int G;
        int H;
        int I;
        boolean J;
        boolean K;

        @androidx.annotation.q0
        d5 L;
        boolean M;
        boolean N;
        String O;
        boolean P;
        h6 Q;
        boolean R;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f50275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.media3.common.util.k f50276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f50277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.google.common.base.s0<m5> f50278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        com.google.common.base.s0<s0.a> f50279e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.base.s0<androidx.media3.exoplayer.trackselection.e0> f50280f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.base.s0<v3> f50281g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        com.google.common.base.s0<androidx.media3.exoplayer.upstream.d> f50282h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        com.google.common.base.t<androidx.media3.common.util.k, androidx.media3.exoplayer.analytics.a> f50283i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.annotation.q0
        AudioOutputProvider f50284j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Looper f50285k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f50286l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @androidx.annotation.q0
        PriorityTaskManager f50287m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        androidx.media3.common.h f50288n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f50289o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f50290p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f50291q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f50292r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f50293s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f50294t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f50295u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f50296v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f50297w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        o5 f50298x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        n5 f50299y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        long f50300z;

        static {
            V = androidx.media3.common.util.r1.v1() ? Priority.WARN_INT : 10000;
            Y = true;
        }

        public b(final Context context) {
            this(context, (com.google.common.base.s0<m5>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.p0
                @Override // com.google.common.base.s0
                public final Object get() {
                    return ExoPlayer.b.b(context);
                }
            }, (com.google.common.base.s0<s0.a>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.q0
                @Override // com.google.common.base.s0
                public final Object get() {
                    return ExoPlayer.b.e(context);
                }
            });
        }

        public static /* synthetic */ m5 a(m5 m5Var) {
            return m5Var;
        }

        public static /* synthetic */ m5 b(Context context) {
            return new m(context);
        }

        public static /* synthetic */ s0.a c(s0.a aVar) {
            return aVar;
        }

        public static /* synthetic */ s0.a d(Context context) {
            return new androidx.media3.exoplayer.source.o(context, new androidx.media3.extractor.n());
        }

        public static /* synthetic */ s0.a e(Context context) {
            return new androidx.media3.exoplayer.source.o(context, new androidx.media3.extractor.n());
        }

        public static /* synthetic */ m5 f(m5 m5Var) {
            return m5Var;
        }

        public static /* synthetic */ v3 g(v3 v3Var) {
            return v3Var;
        }

        public static /* synthetic */ s0.a h(s0.a aVar) {
            return aVar;
        }

        public static /* synthetic */ androidx.media3.exoplayer.upstream.d i(androidx.media3.exoplayer.upstream.d dVar) {
            return dVar;
        }

        public static /* synthetic */ s0.a j(s0.a aVar) {
            return aVar;
        }

        public static /* synthetic */ m5 k(Context context) {
            return new m(context);
        }

        public static /* synthetic */ androidx.media3.exoplayer.trackselection.e0 m(androidx.media3.exoplayer.trackselection.e0 e0Var) {
            return e0Var;
        }

        public static /* synthetic */ m5 n(m5 m5Var) {
            return m5Var;
        }

        public static /* synthetic */ androidx.media3.exoplayer.analytics.a o(androidx.media3.exoplayer.analytics.a aVar, androidx.media3.common.util.k kVar) {
            return aVar;
        }

        public static /* synthetic */ s0.a p(s0.a aVar) {
            return aVar;
        }

        public static /* synthetic */ m5 q(m5 m5Var) {
            return m5Var;
        }

        public static /* synthetic */ androidx.media3.exoplayer.analytics.a r(androidx.media3.exoplayer.analytics.a aVar, androidx.media3.common.util.k kVar) {
            return aVar;
        }

        public static /* synthetic */ androidx.media3.exoplayer.trackselection.e0 s(androidx.media3.exoplayer.trackselection.e0 e0Var) {
            return e0Var;
        }

        public static /* synthetic */ androidx.media3.exoplayer.upstream.d t(androidx.media3.exoplayer.upstream.d dVar) {
            return dVar;
        }

        public static /* synthetic */ androidx.media3.exoplayer.trackselection.e0 u(Context context) {
            return new androidx.media3.exoplayer.trackselection.o(context);
        }

        public static /* synthetic */ v3 v(v3 v3Var) {
            return v3Var;
        }

        @androidx.media3.common.util.h1
        @androidx.media3.common.util.u
        @y5.a
        public b A(long j10) {
            com.google.common.base.j0.g0(!this.M);
            this.f50277c = j10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b B(final androidx.media3.exoplayer.analytics.a aVar) {
            com.google.common.base.j0.g0(!this.M);
            aVar.getClass();
            this.f50283i = new com.google.common.base.t() { // from class: androidx.media3.exoplayer.o0
                @Override // com.google.common.base.t
                public final Object apply(Object obj) {
                    androidx.media3.exoplayer.analytics.a aVar2 = aVar;
                    ExoPlayer.b.r(aVar2, (androidx.media3.common.util.k) obj);
                    return aVar2;
                }
            };
            return this;
        }

        @y5.a
        public b C(androidx.media3.common.h hVar, boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            hVar.getClass();
            this.f50288n = hVar;
            this.f50289o = z10;
            return this;
        }

        @y5.a
        public b D(AudioOutputProvider audioOutputProvider) {
            com.google.common.base.j0.g0(!this.M);
            audioOutputProvider.getClass();
            this.f50284j = audioOutputProvider;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b E(final androidx.media3.exoplayer.upstream.d dVar) {
            com.google.common.base.j0.g0(!this.M);
            dVar.getClass();
            this.f50282h = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.y0
                @Override // com.google.common.base.s0
                public final Object get() {
                    androidx.media3.exoplayer.upstream.d dVar2 = dVar;
                    ExoPlayer.b.t(dVar2);
                    return dVar2;
                }
            };
            return this;
        }

        @androidx.media3.common.util.h1
        @androidx.annotation.m1
        @y5.a
        public b F(androidx.media3.common.util.k kVar) {
            com.google.common.base.j0.g0(!this.M);
            this.f50276b = kVar;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b G(long j10) {
            com.google.common.base.j0.g0(!this.M);
            this.E = j10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b H(boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            this.f50294t = z10;
            return this;
        }

        @y5.a
        public b I(boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            this.f50292r = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b J(u3 u3Var) {
            com.google.common.base.j0.g0(!this.M);
            u3Var.getClass();
            this.C = u3Var;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b K(final v3 v3Var) {
            com.google.common.base.j0.g0(!this.M);
            v3Var.getClass();
            this.f50281g = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.n0
                @Override // com.google.common.base.s0
                public final Object get() {
                    v3 v3Var2 = v3Var;
                    ExoPlayer.b.g(v3Var2);
                    return v3Var2;
                }
            };
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b L(Looper looper) {
            com.google.common.base.j0.g0(!this.M);
            looper.getClass();
            this.f50285k = looper;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b M(@androidx.annotation.g0(from = 0) long j10) {
            com.google.common.base.j0.d(j10 >= 0);
            com.google.common.base.j0.g0(!this.M);
            this.B = j10;
            return this;
        }

        @y5.a
        public b N(final s0.a aVar) {
            com.google.common.base.j0.g0(!this.M);
            aVar.getClass();
            this.f50279e = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.k1
                @Override // com.google.common.base.s0
                public final Object get() {
                    s0.a aVar2 = aVar;
                    ExoPlayer.b.h(aVar2);
                    return aVar2;
                }
            };
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b O(String str) {
            com.google.common.base.j0.g0(!this.M);
            com.google.common.base.j0.d(!str.equals(androidx.media3.exoplayer.analytics.j4.f50579d.f50580a));
            this.O = str;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b P(boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            this.J = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b Q(Looper looper) {
            com.google.common.base.j0.g0((this.M || looper == Looper.getMainLooper()) ? false : true);
            this.L = new d5(looper);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @y5.a
        public b R(d5 d5Var) {
            com.google.common.base.j0.g0(!this.M);
            this.L = d5Var;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b S(int i10) {
            com.google.common.base.j0.g0(!this.M);
            this.f50286l = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b T(@androidx.annotation.q0 PriorityTaskManager priorityTaskManager) {
            com.google.common.base.j0.g0(!this.M);
            this.f50287m = priorityTaskManager;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b U(long j10) {
            com.google.common.base.j0.g0(!this.M);
            this.D = j10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b V(final m5 m5Var) {
            com.google.common.base.j0.g0(!this.M);
            m5Var.getClass();
            this.f50278d = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.r0
                @Override // com.google.common.base.s0
                public final Object get() {
                    m5 m5Var2 = m5Var;
                    ExoPlayer.b.a(m5Var2);
                    return m5Var2;
                }
            };
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b W(n5 n5Var) {
            com.google.common.base.j0.g0(!this.M);
            n5Var.getClass();
            this.f50299y = n5Var;
            return this;
        }

        @y5.a
        public b X(@androidx.annotation.g0(from = 1) long j10) {
            com.google.common.base.j0.d(j10 > 0);
            com.google.common.base.j0.g0(!this.M);
            this.f50300z = j10;
            return this;
        }

        @y5.a
        public b Y(@androidx.annotation.g0(from = 1) long j10) {
            com.google.common.base.j0.d(j10 > 0);
            com.google.common.base.j0.g0(!this.M);
            this.A = j10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b Z(o5 o5Var) {
            com.google.common.base.j0.g0(!this.M);
            o5Var.getClass();
            this.f50298x = o5Var;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b a0(boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            this.f50293s = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b b0(int i10) {
            com.google.common.base.j0.g0(!this.M);
            com.google.common.base.j0.d(i10 > 0);
            this.F = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b c0(int i10) {
            com.google.common.base.j0.g0(!this.M);
            com.google.common.base.j0.d(i10 > 0);
            this.G = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b d0(int i10) {
            com.google.common.base.j0.g0(!this.M);
            com.google.common.base.j0.d(i10 > 0);
            this.H = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b e0(int i10) {
            com.google.common.base.j0.g0(!this.M);
            com.google.common.base.j0.d(i10 > 0);
            this.I = i10;
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.m1
        @y5.a
        public b f0(h6 h6Var) {
            com.google.common.base.j0.g0(!this.M);
            this.Q = h6Var;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b g0(boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            this.N = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b h0(final androidx.media3.exoplayer.trackselection.e0 e0Var) {
            com.google.common.base.j0.g0(!this.M);
            e0Var.getClass();
            this.f50280f = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.j1
                @Override // com.google.common.base.s0
                public final Object get() {
                    androidx.media3.exoplayer.trackselection.e0 e0Var2 = e0Var;
                    ExoPlayer.b.m(e0Var2);
                    return e0Var2;
                }
            };
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b i0(boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            this.f50297w = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b j0(boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            this.K = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b k0(int i10) {
            com.google.common.base.j0.g0(!this.M);
            this.f50296v = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b l0(int i10) {
            com.google.common.base.j0.g0(!this.M);
            this.f50295u = i10;
            return this;
        }

        @y5.a
        public b m0(int i10) {
            com.google.common.base.j0.g0(!this.M);
            this.f50290p = i10;
            this.f50291q = true;
            return this;
        }

        public ExoPlayer w() {
            com.google.common.base.j0.g0(!this.M);
            this.M = true;
            return new v2(this, null);
        }

        p5 x() {
            com.google.common.base.j0.g0(!this.M);
            this.M = true;
            return new p5(this);
        }

        @androidx.media3.common.util.u
        @y5.a
        public b y(boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            this.R = z10;
            return this;
        }

        @androidx.media3.common.util.u
        @y5.a
        public b z(boolean z10) {
            com.google.common.base.j0.g0(!this.M);
            this.P = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        public b(final Context context, final m5 m5Var) {
            this(context, (com.google.common.base.s0<m5>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.u0
                @Override // com.google.common.base.s0
                public final Object get() {
                    m5 m5Var2 = m5Var;
                    ExoPlayer.b.q(m5Var2);
                    return m5Var2;
                }
            }, (com.google.common.base.s0<s0.a>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.v0
                @Override // com.google.common.base.s0
                public final Object get() {
                    return ExoPlayer.b.d(context);
                }
            });
            m5Var.getClass();
        }

        @androidx.media3.common.util.h1
        public b(final Context context, final s0.a aVar) {
            this(context, (com.google.common.base.s0<m5>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.h1
                @Override // com.google.common.base.s0
                public final Object get() {
                    return ExoPlayer.b.k(context);
                }
            }, (com.google.common.base.s0<s0.a>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.i1
                @Override // com.google.common.base.s0
                public final Object get() {
                    s0.a aVar2 = aVar;
                    ExoPlayer.b.c(aVar2);
                    return aVar2;
                }
            });
            aVar.getClass();
        }

        @androidx.media3.common.util.h1
        public b(Context context, final m5 m5Var, final s0.a aVar) {
            this(context, (com.google.common.base.s0<m5>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.s0
                @Override // com.google.common.base.s0
                public final Object get() {
                    m5 m5Var2 = m5Var;
                    ExoPlayer.b.f(m5Var2);
                    return m5Var2;
                }
            }, (com.google.common.base.s0<s0.a>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.t0
                @Override // com.google.common.base.s0
                public final Object get() {
                    s0.a aVar2 = aVar;
                    ExoPlayer.b.j(aVar2);
                    return aVar2;
                }
            });
            m5Var.getClass();
            aVar.getClass();
        }

        @androidx.media3.common.util.h1
        public b(Context context, final m5 m5Var, final s0.a aVar, final androidx.media3.exoplayer.trackselection.e0 e0Var, final v3 v3Var, final androidx.media3.exoplayer.upstream.d dVar, final androidx.media3.exoplayer.analytics.a aVar2) {
            this(context, (com.google.common.base.s0<m5>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.w0
                @Override // com.google.common.base.s0
                public final Object get() {
                    m5 m5Var2 = m5Var;
                    ExoPlayer.b.n(m5Var2);
                    return m5Var2;
                }
            }, (com.google.common.base.s0<s0.a>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.x0
                @Override // com.google.common.base.s0
                public final Object get() {
                    s0.a aVar3 = aVar;
                    ExoPlayer.b.p(aVar3);
                    return aVar3;
                }
            }, (com.google.common.base.s0<androidx.media3.exoplayer.trackselection.e0>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.z0
                @Override // com.google.common.base.s0
                public final Object get() {
                    androidx.media3.exoplayer.trackselection.e0 e0Var2 = e0Var;
                    ExoPlayer.b.s(e0Var2);
                    return e0Var2;
                }
            }, (com.google.common.base.s0<v3>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.a1
                @Override // com.google.common.base.s0
                public final Object get() {
                    v3 v3Var2 = v3Var;
                    ExoPlayer.b.v(v3Var2);
                    return v3Var2;
                }
            }, (com.google.common.base.s0<androidx.media3.exoplayer.upstream.d>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.b1
                @Override // com.google.common.base.s0
                public final Object get() {
                    androidx.media3.exoplayer.upstream.d dVar2 = dVar;
                    ExoPlayer.b.i(dVar2);
                    return dVar2;
                }
            }, (com.google.common.base.t<androidx.media3.common.util.k, androidx.media3.exoplayer.analytics.a>) new com.google.common.base.t() { // from class: androidx.media3.exoplayer.c1
                @Override // com.google.common.base.t
                public final Object apply(Object obj) {
                    androidx.media3.exoplayer.analytics.a aVar3 = aVar2;
                    ExoPlayer.b.o(aVar3, (androidx.media3.common.util.k) obj);
                    return aVar3;
                }
            });
            m5Var.getClass();
            aVar.getClass();
            e0Var.getClass();
            dVar.getClass();
            aVar2.getClass();
        }

        private b(final Context context, com.google.common.base.s0<m5> s0Var, com.google.common.base.s0<s0.a> s0Var2) {
            this(context, s0Var, s0Var2, (com.google.common.base.s0<androidx.media3.exoplayer.trackselection.e0>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.d1
                @Override // com.google.common.base.s0
                public final Object get() {
                    return ExoPlayer.b.u(context);
                }
            }, new e1(), (com.google.common.base.s0<androidx.media3.exoplayer.upstream.d>) new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.f1
                @Override // com.google.common.base.s0
                public final Object get() {
                    return androidx.media3.exoplayer.upstream.k.o(context);
                }
            }, new g1());
        }

        private b(Context context, com.google.common.base.s0<m5> s0Var, com.google.common.base.s0<s0.a> s0Var2, com.google.common.base.s0<androidx.media3.exoplayer.trackselection.e0> s0Var3, com.google.common.base.s0<v3> s0Var4, com.google.common.base.s0<androidx.media3.exoplayer.upstream.d> s0Var5, com.google.common.base.t<androidx.media3.common.util.k, androidx.media3.exoplayer.analytics.a> tVar) {
            context.getClass();
            this.f50275a = context;
            this.f50278d = s0Var;
            this.f50279e = s0Var2;
            this.f50280f = s0Var3;
            this.f50281g = s0Var4;
            this.f50282h = s0Var5;
            this.f50283i = tVar;
            this.f50285k = androidx.media3.common.util.r1.s0();
            this.f50288n = androidx.media3.common.h.f48100i;
            this.f50290p = 0;
            this.f50295u = 1;
            this.f50296v = 0;
            this.f50297w = true;
            this.f50298x = o5.f52412g;
            this.f50300z = 5000L;
            this.A = 15000L;
            this.B = 3000L;
            this.f50299y = n5.f52381j;
            this.C = new g.b().a();
            this.f50276b = androidx.media3.common.util.k.f48919a;
            this.D = 500L;
            this.E = 2000L;
            this.F = 600000;
            boolean z10 = Y;
            this.G = z10 ? V : Integer.MAX_VALUE;
            this.H = z10 ? 60000 : Integer.MAX_VALUE;
            this.I = 600000;
            this.K = true;
            this.O = "";
            this.f50286l = -1000;
            this.Q = new n();
            this.R = true;
        }
    }

    @androidx.media3.common.util.h1
    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f50301b = new c(-9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f50302a;

        public c(long j10) {
            this.f50302a = j10;
        }
    }

    @androidx.media3.common.util.h1
    void A(androidx.media3.exoplayer.c cVar);

    @androidx.media3.common.util.h1
    int A1();

    @androidx.media3.common.util.h1
    void A2(androidx.media3.exoplayer.video.spherical.a aVar);

    @androidx.media3.common.util.h1
    androidx.media3.common.util.k B();

    @androidx.media3.common.util.h1
    void B0(a aVar);

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    androidx.media3.common.m0 B1();

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    androidx.media3.exoplayer.trackselection.e0 C();

    @androidx.media3.common.util.h1
    void C2(androidx.media3.exoplayer.source.s0 s0Var);

    @androidx.media3.common.util.h1
    void D(@androidx.annotation.g0(from = 1) long j10);

    @androidx.media3.common.util.h1
    void D0(List<androidx.media3.exoplayer.source.s0> list);

    @androidx.media3.common.util.h1
    void D1(List<androidx.media3.exoplayer.source.s0> list, boolean z10);

    @androidx.media3.common.util.h1
    @Deprecated
    void E0(androidx.media3.exoplayer.source.s0 s0Var);

    @androidx.media3.common.util.h1
    void F(@androidx.annotation.q0 o5 o5Var);

    @androidx.media3.common.util.h1
    void G(androidx.media3.exoplayer.source.s0 s0Var, boolean z10);

    @androidx.media3.common.util.h1
    void H(a aVar);

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    e I0();

    void I1(boolean z10);

    @androidx.media3.common.util.h1
    void J1(int i10);

    @androidx.media3.common.util.h1
    void K(androidx.media3.exoplayer.source.s0 s0Var, long j10);

    @androidx.media3.common.util.h1
    @Deprecated
    void L0(androidx.media3.exoplayer.source.s0 s0Var, boolean z10, boolean z11);

    @androidx.media3.common.util.h1
    void M0(n5 n5Var);

    @androidx.media3.common.util.h1
    void N(androidx.media3.exoplayer.c cVar);

    @androidx.media3.common.util.h1
    void N0(@androidx.annotation.q0 PriorityTaskManager priorityTaskManager);

    @androidx.media3.common.util.h1
    o5 P0();

    void P1(androidx.media3.exoplayer.analytics.b bVar);

    @androidx.media3.common.util.h1
    n5 Q();

    @androidx.media3.common.util.h1
    androidx.media3.exoplayer.analytics.a R0();

    @androidx.media3.common.util.h1
    @Deprecated
    androidx.media3.exoplayer.trackselection.c0 S1();

    void T(androidx.media3.exoplayer.analytics.b bVar);

    @androidx.media3.common.util.h1
    void T0(androidx.media3.exoplayer.video.spherical.a aVar);

    @androidx.media3.common.util.h1
    int T1(int i10);

    @androidx.media3.common.util.h1
    int U0();

    @androidx.media3.common.util.h1
    boolean U1();

    @androidx.media3.common.util.h1
    boolean V0();

    @androidx.media3.common.util.h1
    void X(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo);

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    e Y0();

    @androidx.media3.common.util.h1
    void Z(@androidx.annotation.g0(from = 0) long j10);

    @androidx.media3.common.util.h1
    void Z0(int i10);

    @androidx.media3.common.util.h1
    void Z1(@androidx.annotation.g0(from = 1) long j10);

    @androidx.media3.common.util.h1
    void c0(boolean z10);

    @androidx.media3.common.util.h1
    void c2(d dVar, List<String> list);

    @androidx.media3.common.util.h1
    void d1(d dVar);

    @Override // androidx.media3.common.m1
    @androidx.annotation.q0
    ExoPlaybackException e();

    @androidx.media3.common.util.h1
    void e0(List<androidx.media3.exoplayer.source.s0> list, int i10, long j10);

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    h5 e2(int i10);

    @androidx.media3.common.util.h1
    @Deprecated
    androidx.media3.exoplayer.source.f2 f0();

    @androidx.media3.common.util.h1
    c f2();

    @androidx.media3.common.util.h1
    void h(androidx.media3.exoplayer.video.u uVar);

    @androidx.media3.common.util.h1
    boolean h0();

    @androidx.media3.common.util.h1
    void i(int i10);

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    androidx.media3.common.m0 i2();

    @androidx.media3.common.util.h1
    boolean isScrubbingModeEnabled();

    @androidx.media3.common.util.h1
    void j(int i10);

    @androidx.media3.common.util.h1
    void j0(d dVar, List<String> list);

    @Override // androidx.media3.common.m1
    void k(int i10, androidx.media3.common.z0 z0Var);

    @androidx.media3.common.util.h1
    void l2(int i10, androidx.media3.exoplayer.source.s0 s0Var);

    @androidx.media3.common.util.h1
    boolean m();

    @androidx.media3.common.util.h1
    void m0();

    @androidx.media3.common.util.h1
    void n(androidx.media3.common.m mVar);

    @androidx.media3.common.util.h1
    void o(int i10);

    @androidx.media3.common.util.h1
    void o1(boolean z10);

    @androidx.media3.common.util.h1
    void o2(androidx.media3.exoplayer.source.s0 s0Var);

    @Override // androidx.media3.common.m1
    void p(int i10, int i11, List<androidx.media3.common.z0> list);

    @androidx.media3.common.util.h1
    void p2(androidx.media3.exoplayer.video.u uVar);

    @androidx.media3.common.util.h1
    void q(List<androidx.media3.common.f0> list);

    @androidx.media3.common.util.h1
    int r0();

    @androidx.media3.common.util.h1
    void r1(c cVar);

    @androidx.media3.common.util.h1
    Looper r2();

    @Override // androidx.media3.common.m1
    void release();

    @androidx.media3.common.util.h1
    void setImageOutput(@androidx.annotation.q0 ImageOutput imageOutput);

    @androidx.media3.common.util.h1
    void setScrubbingModeEnabled(boolean z10);

    @androidx.media3.common.util.h1
    void t(boolean z10);

    @androidx.media3.common.util.h1
    boolean u();

    @androidx.media3.common.util.h1
    void u0(int i10, List<androidx.media3.exoplayer.source.s0> list);

    @androidx.media3.common.util.h1
    void u1(d dVar);

    void u2(int i10);

    @androidx.media3.common.util.h1
    h5 v0(int i10);

    @androidx.media3.common.util.h1
    void v1(List<androidx.media3.exoplayer.source.s0> list);

    @androidx.media3.common.util.h1
    androidx.media3.exoplayer.source.s1 y();

    @androidx.media3.common.util.h1
    e5 y1(e5.b bVar);

    @androidx.media3.common.util.h1
    void z(androidx.media3.exoplayer.source.s1 s1Var);
}