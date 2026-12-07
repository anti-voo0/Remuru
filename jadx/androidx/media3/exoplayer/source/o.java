package androidx.media3.exoplayer.source;

import android.content.Context;
import androidx.media3.common.m0;
import androidx.media3.common.z0;
import androidx.media3.datasource.o;
import androidx.media3.datasource.w;
import androidx.media3.exoplayer.source.ClippingMediaSource;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.source.ads.a;
import androidx.media3.exoplayer.source.k1;
import androidx.media3.exoplayer.source.o;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.source.w1;
import androidx.media3.exoplayer.source.x;
import androidx.media3.exoplayer.upstream.f;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.text.q;
import com.google.common.collect.k6;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements b1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f53423s = "DMediaSourceFactory";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f53424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o.a f53425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q.a f53426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private s0.a f53427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private v f53428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private a.b f53429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.common.c f53430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.upstream.m f53431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f53432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f53433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f53434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f53435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f53436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f53437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f53438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f53439r;

    /* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
    @androidx.media3.common.util.h1
    @Deprecated
    public interface a extends a.b {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.media3.extractor.x f53440a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private o.a f53443d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private q.a f53445f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f53447h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.q0
        private f.c f53448i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.exoplayer.drm.t f53449j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.exoplayer.upstream.m f53450k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @androidx.annotation.q0
        private com.google.common.base.s0<androidx.media3.exoplayer.util.c> f53451l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Integer, com.google.common.base.s0<s0.a>> f53441b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<Integer, s0.a> f53442c = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f53444e = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f53446g = 3;

        public b(androidx.media3.extractor.x xVar, q.a aVar) {
            this.f53440a = xVar;
            this.f53445f = aVar;
        }

        public static /* synthetic */ s0.a c(b bVar, o.a aVar) {
            bVar.getClass();
            k1.b bVar2 = new k1.b(aVar, bVar.f53440a);
            bVar2.r(bVar.f53447h);
            return bVar2;
        }

        static void f(b bVar, boolean z10) {
            bVar.f53447h = z10;
        }

        private void h() {
            l(0);
            l(1);
            l(2);
            l(3);
            l(4);
        }

        private com.google.common.base.s0<s0.a> k(int i10) throws ClassNotFoundException {
            com.google.common.base.s0<s0.a> s0Var;
            com.google.common.base.s0<s0.a> s0Var2;
            com.google.common.base.s0<s0.a> s0Var3 = this.f53441b.get(Integer.valueOf(i10));
            if (s0Var3 != null) {
                return s0Var3;
            }
            final o.a aVar = this.f53443d;
            aVar.getClass();
            if (i10 == 0) {
                final Class<? extends U> clsAsSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(s0.a.class);
                s0Var = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.p
                    @Override // com.google.common.base.s0
                    public final Object get() {
                        return o.s(clsAsSubclass, aVar);
                    }
                };
            } else if (i10 == 1) {
                final Class<? extends U> clsAsSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(s0.a.class);
                s0Var = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.q
                    @Override // com.google.common.base.s0
                    public final Object get() {
                        return o.s(clsAsSubclass2, aVar);
                    }
                };
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        final Class<? extends U> clsAsSubclass3 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(s0.a.class);
                        s0Var2 = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.s
                            @Override // com.google.common.base.s0
                            public final Object get() {
                                return o.r(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i10 != 4) {
                            throw new IllegalArgumentException(android.support.v4.media.a.a("Unrecognized contentType: ", i10));
                        }
                        s0Var2 = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.t
                            @Override // com.google.common.base.s0
                            public final Object get() {
                                return o.b.c(this.f53731a, aVar);
                            }
                        };
                    }
                    this.f53441b.put(Integer.valueOf(i10), s0Var2);
                    return s0Var2;
                }
                final Class<? extends U> clsAsSubclass4 = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(s0.a.class);
                s0Var = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.r
                    @Override // com.google.common.base.s0
                    public final Object get() {
                        return o.s(clsAsSubclass4, aVar);
                    }
                };
            }
            s0Var2 = s0Var;
            this.f53441b.put(Integer.valueOf(i10), s0Var2);
            return s0Var2;
        }

        @androidx.annotation.q0
        @y5.a
        private com.google.common.base.s0<s0.a> l(int i10) {
            try {
                return k(i10);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r(int i10) {
            androidx.media3.extractor.x xVar = this.f53440a;
            if (xVar instanceof androidx.media3.extractor.n) {
                ((androidx.media3.extractor.n) xVar).t(i10);
            }
        }

        private void u(boolean z10) {
            this.f53447h = z10;
        }

        public s0.a i(int i10) throws ClassNotFoundException {
            s0.a aVar = this.f53442c.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            s0.a aVar2 = k(i10).get();
            f.c cVar = this.f53448i;
            if (cVar != null) {
                aVar2.g(cVar);
            }
            androidx.media3.exoplayer.drm.t tVar = this.f53449j;
            if (tVar != null) {
                aVar2.d(tVar);
            }
            androidx.media3.exoplayer.upstream.m mVar = this.f53450k;
            if (mVar != null) {
                aVar2.f(mVar);
            }
            com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var = this.f53451l;
            if (s0Var != null) {
                aVar2.i(s0Var);
            }
            aVar2.a(this.f53445f);
            aVar2.c(this.f53444e);
            aVar2.b(this.f53446g);
            this.f53442c.put(Integer.valueOf(i10), aVar2);
            return aVar2;
        }

        public int[] j() {
            h();
            return com.google.common.primitives.l.E(this.f53441b.keySet());
        }

        public void m(f.c cVar) {
            this.f53448i = cVar;
            Iterator<s0.a> it = this.f53442c.values().iterator();
            while (it.hasNext()) {
                it.next().g(cVar);
            }
        }

        public void n(int i10) {
            this.f53446g = i10;
            this.f53440a.b(i10);
        }

        public void o(o.a aVar) {
            if (aVar != this.f53443d) {
                this.f53443d = aVar;
                this.f53441b.clear();
                this.f53442c.clear();
            }
        }

        public void p(com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
            this.f53451l = s0Var;
            Iterator<s0.a> it = this.f53442c.values().iterator();
            while (it.hasNext()) {
                it.next().i(s0Var);
            }
        }

        public void q(androidx.media3.exoplayer.drm.t tVar) {
            this.f53449j = tVar;
            Iterator<s0.a> it = this.f53442c.values().iterator();
            while (it.hasNext()) {
                it.next().d(tVar);
            }
        }

        public void s(int i10) {
            androidx.media3.extractor.x xVar = this.f53440a;
            if (xVar instanceof androidx.media3.extractor.n) {
                ((androidx.media3.extractor.n) xVar).u(i10);
            }
        }

        public void t(androidx.media3.exoplayer.upstream.m mVar) {
            this.f53450k = mVar;
            Iterator<s0.a> it = this.f53442c.values().iterator();
            while (it.hasNext()) {
                it.next().f(mVar);
            }
        }

        public void v(boolean z10) {
            this.f53444e = z10;
            this.f53440a.c(z10);
            Iterator<s0.a> it = this.f53442c.values().iterator();
            while (it.hasNext()) {
                it.next().c(z10);
            }
        }

        public void w(q.a aVar) {
            this.f53445f = aVar;
            this.f53440a.a(aVar);
            Iterator<s0.a> it = this.f53442c.values().iterator();
            while (it.hasNext()) {
                it.next().a(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
    static final class c implements androidx.media3.extractor.s {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.media3.common.m0 f53452d;

        public c(androidx.media3.common.m0 m0Var) {
            this.f53452d = m0Var;
        }

        @Override // androidx.media3.extractor.s
        public void a(long j10, long j11) {
        }

        @Override // androidx.media3.extractor.s
        public int d(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
            return tVar.c(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // androidx.media3.extractor.s
        public boolean e(androidx.media3.extractor.t tVar) {
            return true;
        }

        @Override // androidx.media3.extractor.s
        public void f(androidx.media3.extractor.u uVar) {
            androidx.media3.extractor.a1 a1VarB = uVar.b(0, 3);
            uVar.t(new s0.b(-9223372036854775807L));
            uVar.o();
            m0.b bVarB = this.f53452d.b();
            bVarB.A0("text/x-unknown");
            bVarB.V(this.f53452d.f48328p);
            a1VarB.e(bVarB.Q());
        }

        @Override // androidx.media3.extractor.s
        public void release() {
        }
    }

    public o(Context context) {
        this(new w.a(context));
    }

    public static /* synthetic */ androidx.media3.extractor.s[] j(o oVar, androidx.media3.common.m0 m0Var) {
        return new androidx.media3.extractor.s[]{oVar.f53426e.a(m0Var) ? new androidx.media3.extractor.text.m(oVar.f53426e.c(m0Var), null) : new c(m0Var)};
    }

    private static s0 p(androidx.media3.common.z0 z0Var, s0 s0Var, boolean z10) {
        z0.d dVar = z0Var.f49341f;
        if (dVar.f49373b == 0 && dVar.f49375d == Long.MIN_VALUE && !dVar.f49377f) {
            return s0Var;
        }
        ClippingMediaSource.b bVar = new ClippingMediaSource.b(s0Var);
        bVar.r(z0Var.f49341f.f49373b);
        bVar.o(z0Var.f49341f.f49375d);
        bVar.m(!z0Var.f49341f.f49378g);
        bVar.j(z0Var.f49341f.f49376e);
        bVar.p(z0Var.f49341f.f49377f);
        bVar.k(z0Var.f49341f.f49379h);
        bVar.l(z10);
        return bVar.i();
    }

    private s0 q(androidx.media3.common.z0 z0Var, s0 s0Var) {
        z0Var.f49337b.getClass();
        z0.b bVar = z0Var.f49337b.f49441d;
        if (bVar == null) {
            return s0Var;
        }
        a.b bVar2 = this.f53429h;
        androidx.media3.common.c cVar = this.f53430i;
        if (bVar2 == null || cVar == null) {
            androidx.media3.common.util.c0.n("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return s0Var;
        }
        androidx.media3.exoplayer.source.ads.a aVarA = bVar2.a(bVar);
        if (aVarA == null) {
            androidx.media3.common.util.c0.n("DMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
            return s0Var;
        }
        androidx.media3.datasource.v vVar = new androidx.media3.datasource.v(bVar.f49345a);
        Object objO = bVar.f49346b;
        if (objO == null) {
            objO = k6.O(z0Var.f49336a, z0Var.f49337b.f49438a, bVar.f49345a);
        }
        return new AdsMediaSource(s0Var, vVar, objO, this, aVarA, cVar, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static s0.a r(Class<? extends s0.a> cls) {
        try {
            return cls.getConstructor(null).newInstance(null);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static s0.a s(Class<? extends s0.a> cls, o.a aVar) {
        try {
            return cls.getConstructor(o.a.class).newInstance(aVar);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o A(long j10) {
        this.f53434m = j10;
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o B(float f10) {
        this.f53436o = f10;
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o C(long j10) {
        this.f53433l = j10;
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o D(float f10) {
        this.f53435n = f10;
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o E(long j10) {
        this.f53432k = j10;
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o F(androidx.media3.exoplayer.upstream.m mVar) {
        com.google.common.base.j0.F(mVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f53431j = mVar;
        this.f53424c.t(mVar);
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o G(boolean z10) {
        this.f53438q = z10;
        b.f(this.f53424c, z10);
        return this;
    }

    @y5.a
    public o H(a.b bVar, androidx.media3.common.c cVar) {
        bVar.getClass();
        this.f53429h = bVar;
        cVar.getClass();
        this.f53430i = cVar;
        return this;
    }

    @y5.a
    public o I(@androidx.annotation.q0 s0.a aVar) {
        this.f53427f = aVar;
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o J(q.a aVar) {
        aVar.getClass();
        this.f53426e = aVar;
        this.f53424c.w(aVar);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    @androidx.media3.common.util.h1
    @y5.a
    public /* bridge */ /* synthetic */ s0.a a(q.a aVar) {
        J(aVar);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    @androidx.media3.common.util.h1
    @y5.a
    public s0.a b(int i10) {
        this.f53424c.n(i10);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    @androidx.media3.common.util.h1
    @Deprecated
    @y5.a
    public /* bridge */ /* synthetic */ s0.a c(boolean z10) {
        n(z10);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    @androidx.media3.common.util.h1
    @y5.a
    public /* bridge */ /* synthetic */ s0.a d(androidx.media3.exoplayer.drm.t tVar) {
        x(tVar);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    @androidx.media3.common.util.h1
    public int[] e() {
        return this.f53424c.j();
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    @androidx.media3.common.util.h1
    @y5.a
    public /* bridge */ /* synthetic */ s0.a f(androidx.media3.exoplayer.upstream.m mVar) {
        F(mVar);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    @androidx.media3.common.util.h1
    @y5.a
    public /* bridge */ /* synthetic */ s0.a g(f.c cVar) {
        v(cVar);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.source.s0.a
    @androidx.media3.common.util.h1
    public s0 h(androidx.media3.common.z0 z0Var) {
        z0Var.f49337b.getClass();
        String scheme = z0Var.f49337b.f49438a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            s0.a aVar = this.f53427f;
            aVar.getClass();
            return aVar.h(z0Var);
        }
        if (Objects.equals(z0Var.f49337b.f49439b, "application/x-image-uri")) {
            long jN1 = androidx.media3.common.util.r1.N1(z0Var.f49337b.f49447j);
            v vVar = this.f53428g;
            vVar.getClass();
            return new x.b(jN1, vVar).h(z0Var);
        }
        z0.h hVar = z0Var.f49337b;
        int iI1 = androidx.media3.common.util.r1.i1(hVar.f49438a, hVar.f49439b);
        if (z0Var.f49337b.f49447j != -9223372036854775807L) {
            this.f53424c.s(1);
            this.f53424c.r(1);
        }
        try {
            s0.a aVarI = this.f53424c.i(iI1);
            z0.g.a aVarA = z0Var.f49339d.a();
            if (z0Var.f49339d.f49420a == -9223372036854775807L) {
                aVarA.k(this.f53432k);
            }
            if (z0Var.f49339d.f49423d == -3.4028235E38f) {
                aVarA.j(this.f53435n);
            }
            if (z0Var.f49339d.f49424e == -3.4028235E38f) {
                aVarA.h(this.f53436o);
            }
            if (z0Var.f49339d.f49421b == -9223372036854775807L) {
                aVarA.i(this.f53433l);
            }
            if (z0Var.f49339d.f49422c == -9223372036854775807L) {
                aVarA.g(this.f53434m);
            }
            z0.g gVarF = aVarA.f();
            if (!gVarF.equals(z0Var.f49339d)) {
                z0.c cVarA = z0Var.a();
                cVarA.y(gVarF);
                z0Var = cVarA.a();
            }
            s0 s0VarH = aVarI.h(z0Var);
            k6 k6Var = z0Var.f49337b.f49444g;
            if (!k6Var.isEmpty()) {
                s0[] s0VarArr = new s0[k6Var.size() + 1];
                s0VarArr[0] = s0VarH;
                for (int i10 = 0; i10 < k6Var.size(); i10++) {
                    if (this.f53437p) {
                        m0.b bVar = new m0.b();
                        bVar.A0(((z0.k) k6Var.get(i10)).f49466b);
                        bVar.o0(((z0.k) k6Var.get(i10)).f49467c);
                        bVar.C0(((z0.k) k6Var.get(i10)).f49468d);
                        bVar.y0(((z0.k) k6Var.get(i10)).f49469e);
                        bVar.m0(((z0.k) k6Var.get(i10)).f49470f);
                        bVar.k0(((z0.k) k6Var.get(i10)).f49471g);
                        final androidx.media3.common.m0 m0VarQ = bVar.Q();
                        k1.b bVar2 = new k1.b(this.f53425d, new androidx.media3.extractor.x() { // from class: androidx.media3.exoplayer.source.n
                            @Override // androidx.media3.extractor.x
                            public final androidx.media3.extractor.s[] e() {
                                return o.j(this.f53409b, m0VarQ);
                            }
                        });
                        if (this.f53426e.a(m0VarQ)) {
                            m0.b bVarB = m0VarQ.b();
                            bVarB.A0("application/x-media3-cues");
                            bVarB.V(m0VarQ.f48328p);
                            bVarB.Z(this.f53426e.b(m0VarQ));
                            m0VarQ = bVarB.Q();
                        }
                        bVar2.m(0, m0VarQ);
                        bVar2.r(this.f53438q);
                        androidx.media3.exoplayer.upstream.m mVar = this.f53431j;
                        if (mVar != null) {
                            bVar2.q(mVar);
                        }
                        s0VarArr[i10 + 1] = bVar2.h(androidx.media3.common.z0.e(((z0.k) k6Var.get(i10)).f49465a.toString()));
                    } else {
                        w1.b bVar3 = new w1.b(this.f53425d);
                        androidx.media3.exoplayer.upstream.m mVar2 = this.f53431j;
                        if (mVar2 != null) {
                            bVar3.d(mVar2);
                        }
                        s0VarArr[i10 + 1] = bVar3.b((z0.k) k6Var.get(i10), -9223372036854775807L);
                    }
                }
                s0VarH = new MergingMediaSource(false, false, s0VarArr);
            }
            return q(z0Var, p(z0Var, s0VarH, this.f53439r));
        } catch (ClassNotFoundException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    @androidx.media3.common.util.h1
    @y5.a
    public s0.a i(com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
        this.f53424c.p(s0Var);
        return this;
    }

    @y5.a
    public o m() {
        this.f53429h = null;
        this.f53430i = null;
        return this;
    }

    @androidx.media3.common.util.h1
    @Deprecated
    @y5.a
    public o n(boolean z10) {
        this.f53437p = z10;
        this.f53424c.v(z10);
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o o(int i10) {
        this.f53424c.n(i10);
        return this;
    }

    @androidx.media3.common.util.h1
    @Deprecated
    @y5.a
    public o t(@androidx.annotation.q0 androidx.media3.common.c cVar) {
        this.f53430i = cVar;
        return this;
    }

    @androidx.media3.common.util.h1
    @Deprecated
    @y5.a
    public o u(@androidx.annotation.q0 a.b bVar) {
        this.f53429h = bVar;
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o v(f.c cVar) {
        b bVar = this.f53424c;
        cVar.getClass();
        bVar.m(cVar);
        return this;
    }

    @y5.a
    public o w(o.a aVar) {
        this.f53425d = aVar;
        this.f53424c.o(aVar);
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o x(androidx.media3.exoplayer.drm.t tVar) {
        b bVar = this.f53424c;
        com.google.common.base.j0.F(tVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        bVar.q(tVar);
        return this;
    }

    @androidx.media3.common.util.u
    @y5.a
    public o y(boolean z10) {
        this.f53439r = z10;
        return this;
    }

    @androidx.media3.common.util.h1
    @y5.a
    public o z(@androidx.annotation.q0 v vVar) {
        this.f53428g = vVar;
        return this;
    }

    @androidx.media3.common.util.h1
    public o(Context context, androidx.media3.extractor.x xVar) {
        this(new w.a(context), xVar);
    }

    @androidx.media3.common.util.h1
    public o(o.a aVar) {
        this(aVar, new androidx.media3.extractor.n());
    }

    @androidx.media3.common.util.h1
    public o(o.a aVar, androidx.media3.extractor.x xVar) {
        this(aVar, xVar, new androidx.media3.extractor.text.g());
    }

    @androidx.media3.common.util.h1
    public o(o.a aVar, androidx.media3.extractor.x xVar, q.a aVar2) {
        this.f53425d = aVar;
        this.f53426e = aVar2;
        b bVar = new b(xVar, aVar2);
        this.f53424c = bVar;
        bVar.o(aVar);
        this.f53432k = -9223372036854775807L;
        this.f53433l = -9223372036854775807L;
        this.f53434m = -9223372036854775807L;
        this.f53435n = -3.4028235E38f;
        this.f53436o = -3.4028235E38f;
        this.f53437p = true;
    }
}