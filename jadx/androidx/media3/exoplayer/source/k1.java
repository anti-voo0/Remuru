package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Looper;
import androidx.media3.common.o4;
import androidx.media3.common.z0;
import androidx.media3.datasource.o;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.e1;
import androidx.media3.exoplayer.source.j1;
import androidx.media3.exoplayer.source.k1;
import androidx.media3.exoplayer.source.s0;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ProgressiveMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class k1 extends androidx.media3.exoplayer.source.a implements j1.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f53314y = 1048576;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final o.a f53315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e1.a f53316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.r f53317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.m f53318k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f53319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f53320m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f53321n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    private final androidx.media3.common.m0 f53322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private final com.google.common.base.s0<androidx.media3.exoplayer.util.c> f53323p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f53324q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f53325r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f53326s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f53327t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f53328u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.datasource.m1 f53329v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private androidx.media3.common.z0 f53330w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    private c f53331x;

    /* JADX INFO: compiled from: ProgressiveMediaSource.java */
    class a extends a0 {
        a(o4 o4Var) {
            super(o4Var);
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            super.n(i10, bVar, z10);
            bVar.f48504f = true;
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.d x(int i10, o4.d dVar, long j10) {
            super.x(i10, dVar, j10);
            dVar.f48530k = true;
            return dVar;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaSource.java */
    public static final class b implements b1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o.a f53333c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e1.a f53334d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.media3.exoplayer.drm.t f53335e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.m f53336f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f53337g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.annotation.q0
        private com.google.common.base.s0<androidx.media3.exoplayer.util.c> f53338h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f53339i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.common.m0 f53340j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f53341k;

        public b(o.a aVar) {
            this(aVar, new androidx.media3.extractor.n());
        }

        public static /* synthetic */ e1 j(androidx.media3.extractor.x xVar, j4 j4Var) {
            return new androidx.media3.exoplayer.source.c(xVar);
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public /* bridge */ /* synthetic */ s0.a d(androidx.media3.exoplayer.drm.t tVar) {
            p(tVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        public int[] e() {
            return new int[]{4};
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public /* bridge */ /* synthetic */ s0.a f(androidx.media3.exoplayer.upstream.m mVar) {
            q(mVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public s0.a i(com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
            this.f53338h = s0Var;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public k1 h(androidx.media3.common.z0 z0Var) {
            z0Var.f49337b.getClass();
            return new k1(z0Var, this.f53333c, this.f53334d, this.f53335e.a(z0Var), this.f53336f, this.f53337g, this.f53341k, this.f53339i, this.f53340j, this.f53338h, null);
        }

        @y5.a
        b m(int i10, androidx.media3.common.m0 m0Var) {
            this.f53339i = i10;
            m0Var.getClass();
            this.f53340j = m0Var;
            return this;
        }

        @y5.a
        public b n(int i10) {
            this.f53337g = i10;
            return this;
        }

        @y5.a
        public <T extends Executor> b o(final com.google.common.base.s0<T> s0Var, final androidx.media3.common.util.r<T> rVar) {
            this.f53338h = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.m1
                @Override // com.google.common.base.s0
                public final Object get() {
                    return androidx.media3.exoplayer.util.c.Q3((Executor) s0Var.get(), rVar);
                }
            };
            return this;
        }

        @y5.a
        public b p(androidx.media3.exoplayer.drm.t tVar) {
            com.google.common.base.j0.F(tVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            this.f53335e = tVar;
            return this;
        }

        @y5.a
        public b q(androidx.media3.exoplayer.upstream.m mVar) {
            com.google.common.base.j0.F(mVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            this.f53336f = mVar;
            return this;
        }

        @y5.a
        public b r(boolean z10) {
            this.f53341k = z10;
            return this;
        }

        public b(o.a aVar, final androidx.media3.extractor.x xVar) {
            this(aVar, new e1.a() { // from class: androidx.media3.exoplayer.source.l1
                @Override // androidx.media3.exoplayer.source.e1.a
                public final e1 a(j4 j4Var) {
                    return k1.b.j(xVar, j4Var);
                }
            });
        }

        public b(o.a aVar, e1.a aVar2) {
            this(aVar, aVar2, new androidx.media3.exoplayer.drm.j(), new androidx.media3.exoplayer.upstream.l(-1), 1048576);
        }

        public b(o.a aVar, e1.a aVar2, androidx.media3.exoplayer.drm.t tVar, androidx.media3.exoplayer.upstream.m mVar, int i10) {
            this.f53333c = aVar;
            this.f53334d = aVar2;
            this.f53335e = tVar;
            this.f53336f = mVar;
            this.f53337g = i10;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaSource.java */
    public interface c {
        void a(s0 s0Var, androidx.media3.extractor.s0 s0Var2);
    }

    /* synthetic */ k1(androidx.media3.common.z0 z0Var, o.a aVar, e1.a aVar2, androidx.media3.exoplayer.drm.r rVar, androidx.media3.exoplayer.upstream.m mVar, int i10, boolean z10, int i11, androidx.media3.common.m0 m0Var, com.google.common.base.s0 s0Var, a aVar3) {
        this(z0Var, aVar, aVar2, rVar, mVar, i10, z10, i11, m0Var, s0Var);
    }

    private z0.h w0() {
        z0.h hVar = b().f49337b;
        hVar.getClass();
        return hVar;
    }

    private void x0() {
        o4 u1Var = new u1(this.f53325r, this.f53326s, false, this.f53327t, (Object) null, b());
        if (this.f53324q) {
            u1Var = new a(u1Var);
        }
        p0(u1Var);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        androidx.media3.datasource.o oVarA = this.f53315h.a();
        androidx.media3.datasource.m1 m1Var = this.f53329v;
        if (m1Var != null) {
            oVarA.k(m1Var);
        }
        z0.h hVarW0 = w0();
        Uri uri = hVarW0.f49438a;
        e1 e1VarA = this.f53316i.a(f0());
        androidx.media3.exoplayer.drm.r rVar = this.f53317j;
        q.a aVarU = U(bVar);
        androidx.media3.exoplayer.upstream.m mVar = this.f53318k;
        a1.a aVarA0 = a0(bVar);
        String str = hVarW0.f49443f;
        int i10 = this.f53319l;
        boolean z10 = this.f53320m;
        int i11 = this.f53321n;
        androidx.media3.common.m0 m0Var = this.f53322o;
        long jN1 = androidx.media3.common.util.r1.N1(hVarW0.f49447j);
        com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var = this.f53323p;
        return new j1(uri, oVarA, e1VarA, rVar, aVarU, mVar, aVarA0, this, bVar2, str, i10, z10, i11, m0Var, jN1, s0Var != null ? s0Var.get() : null);
    }

    @Override // androidx.media3.exoplayer.source.j1.d
    public void J(long j10, androidx.media3.extractor.s0 s0Var, boolean z10) {
        if (this.f53328u && s0Var.g()) {
            return;
        }
        this.f53328u = !s0Var.g();
        if (j10 == -9223372036854775807L) {
            j10 = this.f53325r;
        }
        boolean zD = s0Var.d();
        if (!this.f53324q && this.f53325r == j10 && this.f53326s == zD && this.f53327t == z10) {
            return;
        }
        this.f53325r = j10;
        this.f53326s = zD;
        this.f53327t = z10;
        this.f53324q = false;
        x0();
        c cVar = this.f53331x;
        if (cVar != null) {
            cVar.a(this, s0Var);
        }
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized void M(androidx.media3.common.z0 z0Var) {
        this.f53330w = z0Var;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public boolean R(androidx.media3.common.z0 z0Var) {
        z0.h hVarW0 = w0();
        z0.h hVar = z0Var.f49337b;
        return hVar != null && hVar.f49438a.equals(hVarW0.f49438a) && hVar.f49447j == hVarW0.f49447j && Objects.equals(hVar.f49443f, hVarW0.f49443f);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized androidx.media3.common.z0 b() {
        return this.f53330w;
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        this.f53329v = m1Var;
        androidx.media3.exoplayer.drm.r rVar = this.f53317j;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        rVar.b(looperMyLooper, f0());
        this.f53317j.prepare();
        x0();
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void q0() {
        this.f53317j.release();
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        ((j1) r0Var).j0();
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void v() {
    }

    public void v0() {
        this.f53331x = null;
    }

    public void y0(c cVar) {
        this.f53331x = cVar;
    }

    private k1(androidx.media3.common.z0 z0Var, o.a aVar, e1.a aVar2, androidx.media3.exoplayer.drm.r rVar, androidx.media3.exoplayer.upstream.m mVar, int i10, boolean z10, int i11, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, @androidx.annotation.q0 com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
        this.f53330w = z0Var;
        this.f53315h = aVar;
        this.f53316i = aVar2;
        this.f53317j = rVar;
        this.f53318k = mVar;
        this.f53319l = i10;
        this.f53320m = z10;
        this.f53322o = m0Var;
        this.f53321n = i11;
        this.f53324q = true;
        this.f53325r = -9223372036854775807L;
        this.f53323p = s0Var;
    }
}