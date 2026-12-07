package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.annotation.c1;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.a0;
import androidx.media3.common.a5;
import androidx.media3.common.b5;
import androidx.media3.common.k4;
import androidx.media3.common.m0;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.b1;
import androidx.media3.common.util.e1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.v0;
import androidx.media3.common.y4;
import androidx.media3.common.z4;
import androidx.media3.exoplayer.k3;
import androidx.media3.exoplayer.video.VideoSink;
import androidx.media3.exoplayer.video.m;
import com.google.common.base.t0;
import com.google.common.collect.k6;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class m implements a5.b {
    public static final long D = 15000;
    private static final int F = 0;
    private static final int G = 1;
    private static final int H = 2;
    private static final int I = 0;
    private boolean A;
    private int B;
    private int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f54773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a5.a f54774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<d> f54775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f54776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final VideoSink f54777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final VideoSink.d f54778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.media3.common.util.k f54779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CopyOnWriteArraySet<e> f54780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f54781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f54782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b1<i> f54783k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.media3.common.m0 f54784l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private y4 f54785m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k6<androidx.media3.common.f0> f54786n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private androidx.media3.common.util.x f54787o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a5 f54788p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private u f54789q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f54790r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f54791s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f54792t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f54793u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private Pair<Surface, v0> f54794v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f54795w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f54796x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f54797y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f54798z;
    private static final String E = "PlaybackVidGraphWrapper";
    private static final Executor J = new androidx.media3.exoplayer.video.c();

    /* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
    class a implements VideoSink.d {
        a() {
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.d
        public void a() {
            a5 a5Var = m.this.f54788p;
            a5Var.getClass();
            a5Var.h(-2L);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.d
        public void b(long j10) {
            a5 a5Var = m.this.f54788p;
            a5Var.getClass();
            a5Var.h(j10);
        }
    }

    /* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f54800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v f54801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a5.a f54802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f54803d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f54805f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f54806g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f54807h = 15000;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private w f54808i = new w(1.0f);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.media3.common.util.k f54804e = androidx.media3.common.util.k.f48919a;

        public b(Context context, v vVar) {
            this.f54800a = context.getApplicationContext();
            this.f54801b = vVar;
        }

        public m h() {
            com.google.common.base.j0.g0(!this.f54805f);
            if (this.f54802c == null) {
                this.f54802c = new g(this.f54806g);
            }
            m mVar = new m(this, null);
            this.f54805f = true;
            return mVar;
        }

        @androidx.media3.common.util.u
        @y5.a
        public b i(long j10) {
            this.f54807h = j10;
            return this;
        }

        @y5.a
        public b j(androidx.media3.common.util.k kVar) {
            this.f54804e = kVar;
            return this;
        }

        @y5.a
        public b k(boolean z10) {
            this.f54803d = z10;
            return this;
        }

        @y5.a
        public b l(boolean z10) {
            this.f54806g = z10;
            return this;
        }

        @y5.a
        b m(w wVar) {
            this.f54808i = wVar;
            return this;
        }

        @y5.a
        public b n(a5.a aVar) {
            this.f54802c = aVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
    private final class c implements VideoSink.c {
        private c() {
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.c
        public void a(b5 b5Var) {
            Iterator it = m.this.f54780h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(b5Var);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.c
        public void b(VideoSink.VideoSinkException videoSinkException) {
            Iterator it = m.this.f54780h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).d(VideoFrameProcessingException.a(videoSinkException));
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.c
        public void j() {
            Iterator it = m.this.f54780h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).j();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.c
        public void onFirstFrameRendered() {
            Iterator it = m.this.f54780h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).onFirstFrameRendered();
            }
        }

        /* synthetic */ c(m mVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
    final class d implements VideoSink, e {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final int f54810s = 2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f54811f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f54812g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.common.m0 f54814i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f54815j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f54816k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f54818m;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f54821p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f54822q;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private k6<androidx.media3.common.f0> f54813h = k6.I();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f54817l = -9223372036854775807L;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private VideoSink.c f54819n = VideoSink.c.f54637a;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Executor f54820o = m.J;

        public d(Context context, int i10) {
            this.f54812g = i10;
            this.f54811f = r1.E0(context);
        }

        public static void E(d dVar, VideoSink.c cVar, VideoFrameProcessingException videoFrameProcessingException) {
            dVar.getClass();
            androidx.media3.common.m0 m0Var = dVar.f54814i;
            m0Var.getClass();
            cVar.b(new VideoSink.VideoSinkException(videoFrameProcessingException, m0Var));
        }

        private void F(androidx.media3.common.m0 m0Var) {
            m0.b bVarB = m0Var.b();
            bVarB.W(m.this.L(m0Var.F));
            androidx.media3.common.m0 m0VarQ = bVarB.Q();
            int i10 = this.f54815j != 1 ? 2 : 1;
            a5 a5Var = m.this.f54788p;
            a5Var.getClass();
            a5Var.l(this.f54812g, i10, m0VarQ, this.f54813h, 0L);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void A() {
            m.this.J();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void B(boolean z10) {
            if (this.f54822q) {
                a5 a5Var = m.this.f54788p;
                a5Var.getClass();
                a5Var.flush();
            }
            this.f54817l = -9223372036854775807L;
            m.this.K(z10);
            this.f54821p = false;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void C(boolean z10) {
            if (m.this.f54776d) {
                m.this.Q(z10);
            }
        }

        @Override // androidx.media3.exoplayer.video.m.e
        public void a(final b5 b5Var) {
            final VideoSink.c cVar = this.f54819n;
            this.f54820o.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.q
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.a(b5Var);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean b() {
            return this.f54822q && m.this.N();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean b0() {
            return this.f54822q;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public Surface c() {
            com.google.common.base.j0.g0(this.f54822q);
            a5 a5Var = m.this.f54788p;
            a5Var.getClass();
            return a5Var.g(this.f54812g);
        }

        @Override // androidx.media3.exoplayer.video.m.e
        public void d(final VideoFrameProcessingException videoFrameProcessingException) {
            final VideoSink.c cVar = this.f54819n;
            this.f54820o.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.n
                @Override // java.lang.Runnable
                public final void run() {
                    m.d.E(this.f54834a, cVar, videoFrameProcessingException);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void e() {
            if (this.f54822q) {
                boolean z10 = this.f54821p;
                long j10 = m.this.f54797y;
                m.this.K(false);
                a5 a5Var = m.this.f54788p;
                a5Var.getClass();
                a5Var.e();
                m.this.f54797y = j10;
                if (z10) {
                    l();
                }
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void f(long j10, long j11) throws VideoSink.VideoSinkException {
            m.this.X(j10 + this.f54816k, j11);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void g() {
            if (!this.f54821p && this.f54822q) {
                a5 a5Var = m.this.f54788p;
                a5Var.getClass();
                a5Var.k(this.f54812g);
                this.f54821p = true;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void h(u uVar) {
            if (this.f54812g == 0) {
                m.this.g0(uVar);
            }
        }

        @Override // androidx.media3.exoplayer.video.m.e
        public void j() {
            final VideoSink.c cVar = this.f54819n;
            Executor executor = this.f54820o;
            Objects.requireNonNull(cVar);
            executor.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.o
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.j();
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.m.e
        public void k() {
            final VideoSink.c cVar = this.f54819n;
            Executor executor = this.f54820o;
            Objects.requireNonNull(cVar);
            executor.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.r
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.k();
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void l() {
            m.this.f54798z = this.f54817l;
            if (m.this.f54797y >= m.this.f54798z) {
                m.this.i0();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean m(androidx.media3.common.m0 m0Var) throws VideoSink.VideoSinkException {
            com.google.common.base.j0.g0(!this.f54822q);
            boolean zU = m.this.U(m0Var, this.f54812g);
            this.f54822q = zU;
            return zU;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void n() {
            if (m.this.f54783k.l() == 0) {
                m.this.I();
                return;
            }
            b1 b1Var = new b1();
            boolean z10 = true;
            while (m.this.f54783k.l() > 0) {
                i iVar = (i) m.this.f54783k.i();
                iVar.getClass();
                if (z10) {
                    int i10 = iVar.f54830b;
                    if (i10 == 0 || i10 == 1) {
                        iVar = new i(iVar.f54829a, 0, iVar.f54831c);
                    } else {
                        m.this.I();
                    }
                    z10 = false;
                }
                b1Var.a(iVar.f54831c, iVar);
            }
            m.this.f54783k = b1Var;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void o(Surface surface, v0 v0Var) {
            m.this.c0(surface, v0Var);
        }

        @Override // androidx.media3.exoplayer.video.m.e
        public void onFirstFrameRendered() {
            final VideoSink.c cVar = this.f54819n;
            Executor executor = this.f54820o;
            Objects.requireNonNull(cVar);
            executor.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.p
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.onFirstFrameRendered();
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void p() {
            if (m.this.f54776d) {
                m.this.k0();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void q(List<androidx.media3.common.f0> list) {
            if (this.f54813h.equals(list)) {
                return;
            }
            this.f54813h = k6.z(list);
            androidx.media3.common.m0 m0Var = this.f54814i;
            if (m0Var != null) {
                F(m0Var);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void r(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
            if (this.f54812g == 0) {
                m.this.d0(f10);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void release() {
            m.this.V();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void s() {
            if (m.this.f54776d) {
                m.this.j0();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void t(int i10) {
            if (this.f54812g == 0) {
                m.this.Y(i10);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean u(Bitmap bitmap, e1 e1Var) {
            com.google.common.base.j0.g0(this.f54822q);
            if (!m.this.h0()) {
                return false;
            }
            h hVar = new h(e1Var, this.f54816k);
            a5 a5Var = m.this.f54788p;
            a5Var.getClass();
            if (!a5Var.m(this.f54812g, bitmap, hVar)) {
                return false;
            }
            long jA = hVar.a();
            com.google.common.base.j0.g0(jA != -9223372036854775807L);
            this.f54817l = jA;
            return true;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void v(VideoSink.c cVar, Executor executor) {
            this.f54819n = cVar;
            this.f54820o = executor;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void w(int i10, androidx.media3.common.m0 m0Var, long j10, int i11, List<androidx.media3.common.f0> list) {
            com.google.common.base.j0.g0(this.f54822q);
            this.f54813h = k6.z(list);
            this.f54815j = i10;
            this.f54814i = m0Var;
            m.this.f54798z = -9223372036854775807L;
            m.this.A = false;
            F(m0Var);
            boolean z10 = this.f54817l == -9223372036854775807L;
            if (m.this.f54776d || (this.f54812g == 0 && z10)) {
                long j11 = z10 ? -4611686018427387904L : this.f54817l + 1;
                m.this.f54783k.a(j11, new i(this.f54816k + j10, i11, j11));
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean x(long j10, VideoSink.d dVar) {
            int i10;
            com.google.common.base.j0.g0(this.f54822q);
            long j11 = j10 + this.f54816k;
            long jC = m.this.f54782j.c(j11);
            if (jC != -9223372036854775807L && m.this.f54781i != -9223372036854775807L && jC < m.this.f54781i && (i10 = this.f54818m) < 2) {
                this.f54818m = i10 + 1;
                dVar.a();
                return true;
            }
            if (m.this.h0()) {
                a5 a5Var = m.this.f54788p;
                a5Var.getClass();
                if (a5Var.p(this.f54812g) < this.f54811f) {
                    a5 a5Var2 = m.this.f54788p;
                    a5Var2.getClass();
                    if (a5Var2.c(this.f54812g)) {
                        this.f54817l = j11;
                        dVar.b(j11 * 1000);
                        this.f54818m = 0;
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void y(long j10) {
            this.f54816k = j10;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean z(boolean z10) {
            return m.this.P(z10 && this.f54822q);
        }
    }

    /* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
    public interface e {
        default void a(b5 b5Var) {
        }

        default void d(VideoFrameProcessingException videoFrameProcessingException) {
        }

        default void i(long j10) {
        }

        default void j() {
        }

        default void k() {
        }

        default void onFirstFrameRendered() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
    static final class f implements z4.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.common.base.s0<Class<?>> f54824b = t0.b(new s());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f54825a;

        public f(boolean z10) {
            this.f54825a = z10;
        }

        public static /* synthetic */ Class b() {
            try {
                return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }

        @Override // androidx.media3.common.z4.b
        public z4 a(Context context, androidx.media3.common.d0 d0Var, androidx.media3.common.a0 a0Var, boolean z10, Executor executor, z4.d dVar) throws VideoFrameProcessingException {
            try {
                Class<?> cls = f54824b.get();
                Object objNewInstance = cls.getConstructor(null).newInstance(null);
                cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(objNewInstance, Boolean.valueOf(this.f54825a));
                Object objInvoke = cls.getMethod("build", null).invoke(objNewInstance, null);
                objInvoke.getClass();
                return ((z4.b) objInvoke).a(context, d0Var, a0Var, z10, executor, dVar);
            } catch (Exception e10) {
                throw new VideoFrameProcessingException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
    private static final class g implements a5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z4.b f54826a;

        public g(boolean z10) {
            this.f54826a = new f(z10);
        }

        @Override // androidx.media3.common.a5.a
        public a5 a(Context context, androidx.media3.common.a0 a0Var, androidx.media3.common.d0 d0Var, a5.b bVar, Executor executor, long j10, boolean z10) {
            try {
                return ((a5.a) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(z4.b.class).newInstance(this.f54826a)).a(context, a0Var, d0Var, bVar, executor, j10, z10);
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }

        @Override // androidx.media3.common.a5.a
        public boolean b() {
            return false;
        }
    }

    /* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
    private static final class h implements e1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e1 f54827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f54828b;

        public h(e1 e1Var, long j10) {
            this.f54827a = e1Var;
            this.f54828b = j10;
        }

        @Override // androidx.media3.common.util.e1
        public long a() {
            long jA = this.f54827a.a();
            if (jA == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return jA + this.f54828b;
        }

        @Override // androidx.media3.common.util.e1
        public e1 b() {
            return new h(this.f54827a.b(), this.f54828b);
        }

        @Override // androidx.media3.common.util.e1
        public boolean hasNext() {
            return this.f54827a.hasNext();
        }

        @Override // androidx.media3.common.util.e1
        public long next() {
            return this.f54827a.next() + this.f54828b;
        }
    }

    /* JADX INFO: compiled from: PlaybackVideoGraphWrapper.java */
    private static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f54829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f54830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f54831c;

        public i(long j10, int i10, long j11) {
            this.f54829a = j10;
            this.f54830b = i10;
            this.f54831c = j11;
        }
    }

    /* synthetic */ m(b bVar, a aVar) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        this.f54777e.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(boolean z10) {
        if (O()) {
            this.f54795w++;
            this.f54777e.B(z10);
            while (this.f54783k.l() > 1) {
                this.f54783k.i();
            }
            if (this.f54783k.l() == 1) {
                i iVar = (i) this.f54783k.i();
                iVar.getClass();
                this.f54792t = iVar.f54829a;
                this.f54793u = iVar.f54830b;
                T();
            }
            this.f54797y = -9223372036854775807L;
            if (z10) {
                this.f54798z = -9223372036854775807L;
                this.A = false;
            }
            androidx.media3.common.util.x xVar = this.f54787o;
            xVar.getClass();
            xVar.l(new Runnable() { // from class: androidx.media3.exoplayer.video.l
                @Override // java.lang.Runnable
                public final void run() {
                    m.b(this.f54769a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.media3.common.a0 L(@androidx.annotation.q0 androidx.media3.common.a0 a0Var) {
        return (a0Var == null || !a0Var.k() || this.f54791s) ? androidx.media3.common.a0.f47578h : a0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N() {
        return this.f54795w == 0 && this.A && this.f54777e.b();
    }

    private boolean O() {
        return this.f54796x == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P(boolean z10) {
        return this.f54777e.z(z10 && this.f54795w == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(boolean z10) {
        this.f54777e.C(z10);
    }

    private static /* synthetic */ void R(Runnable runnable) {
    }

    private void S(@androidx.annotation.q0 Surface surface, int i10, int i11) {
        a5 a5Var = this.f54788p;
        if (a5Var == null) {
            return;
        }
        if (surface != null) {
            a5Var.f(new k4(surface, i10, i11));
            this.f54777e.o(surface, new v0(i10, i11));
        } else {
            a5Var.f(null);
            this.f54777e.A();
        }
    }

    private void T() {
        this.f54777e.w(1, this.f54784l, this.f54792t, this.f54793u, k6.I());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean U(androidx.media3.common.m0 m0Var, int i10) throws VideoSink.VideoSinkException {
        m mVar;
        GlUtil.GlException glException;
        if (i10 == 0) {
            com.google.common.base.j0.g0(this.f54796x == 0);
            androidx.media3.common.a0 a0VarL = L(m0Var.F);
            try {
                try {
                    if (this.f54790r) {
                        a0VarL = androidx.media3.common.a0.f47578h;
                    } else if (a0VarL.f47588c == 7 && Build.VERSION.SDK_INT < 34 && GlUtil.T()) {
                        a0.b bVarA = a0VarL.a();
                        bVarA.e(6);
                        a0VarL = bVarA.a();
                    } else if (GlUtil.U(a0VarL.f47588c) || Build.VERSION.SDK_INT < 29) {
                        int i11 = a0VarL.f47588c;
                        if (i11 == 2 || i11 == 10) {
                            a0VarL = androidx.media3.common.a0.f47578h;
                        }
                    } else {
                        androidx.media3.common.util.c0.n("PlaybackVidGraphWrapper", String.format(Locale.US, "Color transfer %d is not supported. Falling back to OpenGl tone mapping.", Integer.valueOf(a0VarL.f47588c)));
                        a0VarL = androidx.media3.common.a0.f47578h;
                    }
                    androidx.media3.common.a0 a0Var = a0VarL;
                    androidx.media3.common.util.k kVar = this.f54779g;
                    Looper looperMyLooper = Looper.myLooper();
                    looperMyLooper.getClass();
                    a aVar = null;
                    androidx.media3.common.util.x xVarC = kVar.c(looperMyLooper, null);
                    this.f54787o = xVarC;
                    try {
                        mVar = this;
                        try {
                            a5 a5VarA = this.f54774b.a(this.f54773a, a0Var, androidx.media3.common.d0.f47850a, mVar, new k3(xVarC), 0L, false);
                            mVar.f54788p = a5VarA;
                            a5VarA.n(mVar.f54786n);
                            mVar.f54788p.j(mVar.f54785m);
                            mVar.f54788p.b();
                            Pair<Surface, v0> pair = mVar.f54794v;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                v0 v0Var = (v0) pair.second;
                                S(surface, v0Var.c(), v0Var.b());
                            }
                            mVar.f54777e.m(m0Var);
                            VideoSink videoSink = mVar.f54777e;
                            c cVar = new c(this, aVar);
                            androidx.media3.common.util.x xVar = mVar.f54787o;
                            Objects.requireNonNull(xVar);
                            videoSink.v(cVar, new k3(xVar));
                            mVar.f54796x = 1;
                        } catch (VideoFrameProcessingException e10) {
                            e = e10;
                            throw new VideoSink.VideoSinkException(e, m0Var);
                        }
                    } catch (VideoFrameProcessingException e11) {
                        e = e11;
                    }
                } catch (GlUtil.GlException e12) {
                    glException = e12;
                    throw new VideoSink.VideoSinkException(glException, m0Var);
                }
            } catch (GlUtil.GlException e13) {
                glException = e13;
            }
        } else {
            mVar = this;
            if (!O()) {
                return false;
            }
        }
        try {
            a5 a5Var = mVar.f54788p;
            a5Var.getClass();
            a5Var.q(i10);
            mVar.C++;
            return true;
        } catch (VideoFrameProcessingException e14) {
            throw new VideoSink.VideoSinkException(e14, m0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(long j10, long j11) throws VideoSink.VideoSinkException {
        this.f54777e.f(j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(int i10) {
        this.f54777e.t(i10);
    }

    public static /* synthetic */ void a(Runnable runnable) {
    }

    public static /* synthetic */ void b(m mVar) {
        mVar.f54795w--;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(float f10) {
        this.f54782j.e(f10);
        this.f54777e.r(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(u uVar) {
        this.f54789q = uVar;
        this.f54777e.h(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h0() {
        int i10 = this.B;
        return i10 != -1 && i10 == this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0() {
        this.f54777e.l();
        this.A = true;
    }

    public void H(e eVar) {
        this.f54780h.add(eVar);
    }

    public void J() {
        v0 v0Var = v0.f49064c;
        S(null, v0Var.c(), v0Var.b());
        this.f54794v = null;
    }

    public VideoSink M(int i10) {
        if (r1.z(this.f54775c, i10)) {
            return this.f54775c.get(i10);
        }
        d dVar = new d(this.f54773a, i10);
        if (i10 == 0) {
            H(dVar);
        }
        this.f54775c.put(i10, dVar);
        return dVar;
    }

    public void V() {
        if (this.f54796x == 2) {
            return;
        }
        androidx.media3.common.util.x xVar = this.f54787o;
        if (xVar != null) {
            xVar.f(null);
        }
        a5 a5Var = this.f54788p;
        if (a5Var != null) {
            a5Var.release();
        }
        this.f54794v = null;
        this.f54796x = 2;
    }

    public void W(e eVar) {
        this.f54780h.remove(eVar);
    }

    public void Z(List<androidx.media3.common.f0> list) {
        this.f54786n = k6.z(list);
        a5 a5Var = this.f54788p;
        if (a5Var != null) {
            a5Var.n(list);
        }
    }

    public void a0(y4 y4Var) {
        this.f54785m = y4Var;
        a5 a5Var = this.f54788p;
        if (a5Var != null) {
            a5Var.j(y4Var);
        }
    }

    public void b0(boolean z10) {
        this.f54791s = z10;
    }

    public void c0(Surface surface, v0 v0Var) {
        Pair<Surface, v0> pair = this.f54794v;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((v0) this.f54794v.second).equals(v0Var)) {
            return;
        }
        this.f54794v = Pair.create(surface, v0Var);
        S(surface, v0Var.c(), v0Var.b());
    }

    @Override // androidx.media3.common.a5.b
    public void d(VideoFrameProcessingException videoFrameProcessingException) {
        Iterator<e> it = this.f54780h.iterator();
        while (it.hasNext()) {
            it.next().d(videoFrameProcessingException);
        }
    }

    @Override // androidx.media3.common.a5.b
    public void e(float f10) {
        m0.b bVarB = this.f54784l.b();
        bVarB.g0(f10);
        this.f54784l = bVarB.Q();
        T();
    }

    public void e0(boolean z10) {
        this.f54790r = z10;
    }

    @Override // androidx.media3.common.a5.b
    public void f(long j10, boolean z10) {
        if (this.f54795w > 0) {
            return;
        }
        Iterator<e> it = this.f54780h.iterator();
        while (it.hasNext()) {
            it.next().k();
        }
        if (z10) {
            u uVar = this.f54789q;
            if (uVar != null) {
                uVar.j(j10, -9223372036854775807L, this.f54784l, null);
                return;
            }
            return;
        }
        this.f54797y = j10;
        i iVar = (i) this.f54783k.j(j10);
        if (iVar != null) {
            this.f54792t = iVar.f54829a;
            this.f54793u = iVar.f54830b;
            T();
        }
        this.f54777e.x(j10, this.f54778f);
        long j11 = this.f54798z;
        if (j11 == -9223372036854775807L || j10 < j11) {
            return;
        }
        i0();
    }

    public void f0(int i10) {
        if (i10 < this.B) {
            return;
        }
        this.B = i10;
    }

    @Override // androidx.media3.common.a5.b
    public void g(int i10, int i11) {
        m0.b bVarB = this.f54784l.b();
        bVarB.H0(i10);
        bVarB.i0(i11);
        this.f54784l = bVarB.Q();
        T();
    }

    @Override // androidx.media3.common.a5.b
    public void i(long j10) {
        Iterator<e> it = this.f54780h.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public void j0() {
        this.f54777e.s();
    }

    public void k0() {
        this.f54777e.p();
    }

    private m(b bVar) {
        this.f54773a = bVar.f54800a;
        this.f54783k = new b1<>();
        a5.a aVar = bVar.f54802c;
        aVar.getClass();
        this.f54774b = aVar;
        this.f54775c = new SparseArray<>();
        this.f54786n = k6.I();
        this.f54785m = y4.f49196a;
        this.f54776d = bVar.f54803d;
        androidx.media3.common.util.k kVar = bVar.f54804e;
        this.f54779g = kVar;
        this.f54781i = bVar.f54807h != -9223372036854775807L ? -bVar.f54807h : -9223372036854775807L;
        w wVar = bVar.f54808i;
        this.f54782j = wVar;
        this.f54777e = new androidx.media3.exoplayer.video.f(bVar.f54801b, wVar, kVar);
        this.f54778f = new a();
        this.f54780h = new CopyOnWriteArraySet<>();
        this.f54784l = new m0.b().Q();
        this.f54792t = -9223372036854775807L;
        this.f54797y = -9223372036854775807L;
        this.f54798z = -9223372036854775807L;
        this.B = -1;
        this.f54796x = 0;
    }
}