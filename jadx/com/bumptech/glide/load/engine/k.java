package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.s;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.p;
import com.bumptech.glide.util.pool.a;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Engine.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements m, j.a, p.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f75340j = 150;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f75342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f75343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.cache.j f75344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f75345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x f75346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f75347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f75348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a f75349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f75339i = "Engine";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final boolean f75341k = Log.isLoggable("Engine", 2);

    /* JADX INFO: compiled from: Engine.java */
    @m1
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.e f75350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s.a<h<?>> f75351b = com.bumptech.glide.util.pool.a.e(150, new C0793a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f75352c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Engine.java */
        class C0793a implements a.d<h<?>> {
            C0793a() {
            }

            @Override // com.bumptech.glide.util.pool.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h<?> create() {
                a aVar = a.this;
                return new h<>(aVar.f75350a, aVar.f75351b);
            }
        }

        a(h.e eVar) {
            this.f75350a = eVar;
        }

        <R> h<R> a(com.bumptech.glide.d dVar, Object obj, n nVar, com.bumptech.glide.load.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z10, boolean z11, boolean z12, com.bumptech.glide.load.i iVar, h.b<R> bVar) {
            h hVar2 = (h) this.f75351b.a();
            com.bumptech.glide.util.k.e(hVar2, "Argument must not be null");
            int i12 = this.f75352c;
            this.f75352c = i12 + 1;
            return hVar2.n(dVar, obj, nVar, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, z12, iVar, bVar, i12);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    @m1
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.load.engine.executor.a f75354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.load.engine.executor.a f75355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.bumptech.glide.load.engine.executor.a f75356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.bumptech.glide.load.engine.executor.a f75357d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final m f75358e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final p.a f75359f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final s.a<l<?>> f75360g = com.bumptech.glide.util.pool.a.e(150, new a());

        /* JADX INFO: compiled from: Engine.java */
        class a implements a.d<l<?>> {
            a() {
            }

            @Override // com.bumptech.glide.util.pool.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l<?> create() {
                b bVar = b.this;
                return new l<>(bVar.f75354a, bVar.f75355b, bVar.f75356c, bVar.f75357d, bVar.f75358e, bVar.f75359f, bVar.f75360g);
            }
        }

        b(com.bumptech.glide.load.engine.executor.a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, m mVar, p.a aVar5) {
            this.f75354a = aVar;
            this.f75355b = aVar2;
            this.f75356c = aVar3;
            this.f75357d = aVar4;
            this.f75358e = mVar;
            this.f75359f = aVar5;
        }

        <R> l<R> a(com.bumptech.glide.load.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            l lVar = (l) this.f75360g.a();
            com.bumptech.glide.util.k.e(lVar, "Argument must not be null");
            return lVar.l(fVar, z10, z11, z12, z13);
        }

        @m1
        void b() {
            com.bumptech.glide.util.e.c(this.f75354a);
            com.bumptech.glide.util.e.c(this.f75355b);
            com.bumptech.glide.util.e.c(this.f75356c);
            com.bumptech.glide.util.e.c(this.f75357d);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    private static class c implements h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0787a f75362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile com.bumptech.glide.load.engine.cache.a f75363b;

        c(a.InterfaceC0787a interfaceC0787a) {
            this.f75362a = interfaceC0787a;
        }

        @Override // com.bumptech.glide.load.engine.h.e
        public com.bumptech.glide.load.engine.cache.a a() {
            if (this.f75363b == null) {
                synchronized (this) {
                    try {
                        if (this.f75363b == null) {
                            this.f75363b = this.f75362a.build();
                        }
                        if (this.f75363b == null) {
                            this.f75363b = new com.bumptech.glide.load.engine.cache.b();
                        }
                    } finally {
                    }
                }
            }
            return this.f75363b;
        }

        @m1
        synchronized void b() {
            if (this.f75363b == null) {
                return;
            }
            this.f75363b.clear();
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l<?> f75364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.request.i f75365b;

        d(com.bumptech.glide.request.i iVar, l<?> lVar) {
            this.f75365b = iVar;
            this.f75364a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.f75364a.s(this.f75365b);
            }
        }
    }

    public k(com.bumptech.glide.load.engine.cache.j jVar, a.InterfaceC0787a interfaceC0787a, com.bumptech.glide.load.engine.executor.a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, boolean z10) {
        this(jVar, interfaceC0787a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z10);
    }

    private p<?> f(com.bumptech.glide.load.f fVar) {
        u<?> uVarG = this.f75344c.g(fVar);
        if (uVarG == null) {
            return null;
        }
        return uVarG instanceof p ? (p) uVarG : new p<>(uVarG, true, true, fVar, this);
    }

    @q0
    private p<?> h(com.bumptech.glide.load.f fVar) {
        p<?> pVarE = this.f75349h.e(fVar);
        if (pVarE != null) {
            pVarE.b();
        }
        return pVarE;
    }

    private p<?> i(com.bumptech.glide.load.f fVar) {
        p<?> pVarF = f(fVar);
        if (pVarF != null) {
            pVarF.b();
            this.f75349h.a(fVar, pVarF);
        }
        return pVarF;
    }

    @q0
    private p<?> j(n nVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        p<?> pVarH = h(nVar);
        if (pVarH != null) {
            if (f75341k) {
                k("Loaded resource from active resources", j10, nVar);
            }
            return pVarH;
        }
        p<?> pVarI = i(nVar);
        if (pVarI == null) {
            return null;
        }
        if (f75341k) {
            k("Loaded resource from cache", j10, nVar);
        }
        return pVarI;
    }

    private static void k(String str, long j10, com.bumptech.glide.load.f fVar) {
        com.bumptech.glide.util.g.a(j10);
        Objects.toString(fVar);
    }

    private <R> d n(com.bumptech.glide.d dVar, Object obj, com.bumptech.glide.load.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z10, boolean z11, com.bumptech.glide.load.i iVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar2, Executor executor, n nVar, long j10) {
        l<?> lVarA = this.f75342a.a(nVar, z15);
        if (lVarA != null) {
            lVarA.a(iVar2, executor);
            if (f75341k) {
                k("Added to existing load", j10, nVar);
            }
            return new d(iVar2, lVarA);
        }
        l<R> lVarA2 = this.f75345d.a(nVar, z12, z13, z14, z15);
        h<R> hVarA = this.f75348g.a(dVar, obj, nVar, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, z15, iVar, lVarA2);
        this.f75342a.d(nVar, lVarA2);
        lVarA2.a(iVar2, executor);
        lVarA2.t(hVarA);
        if (f75341k) {
            k("Started new load", j10, nVar);
        }
        return new d(iVar2, lVarA2);
    }

    @Override // com.bumptech.glide.load.engine.m
    public synchronized void a(l<?> lVar, com.bumptech.glide.load.f fVar, p<?> pVar) {
        if (pVar != null) {
            try {
                if (pVar.e()) {
                    this.f75349h.a(fVar, pVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f75342a.e(fVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.m
    public synchronized void b(l<?> lVar, com.bumptech.glide.load.f fVar) {
        this.f75342a.e(fVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.p.a
    public void c(com.bumptech.glide.load.f fVar, p<?> pVar) {
        this.f75349h.d(fVar);
        if (pVar.e()) {
            this.f75344c.f(fVar, pVar);
        } else {
            this.f75346e.a(pVar, false);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.j.a
    public void d(@o0 u<?> uVar) {
        this.f75346e.a(uVar, true);
    }

    public void e() {
        this.f75347f.a().clear();
    }

    public <R> d g(com.bumptech.glide.d dVar, Object obj, com.bumptech.glide.load.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z10, boolean z11, com.bumptech.glide.load.i iVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar2, Executor executor) {
        long jB = f75341k ? com.bumptech.glide.util.g.b() : 0L;
        n nVarA = this.f75343b.a(obj, fVar, i10, i11, map, cls, cls2, iVar);
        synchronized (this) {
            try {
                p<?> pVarJ = j(nVarA, z12, jB);
                if (pVarJ == null) {
                    return n(dVar, obj, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, iVar, z12, z13, z14, z15, iVar2, executor, nVarA, jB);
                }
                iVar2.d(pVarJ, com.bumptech.glide.load.a.MEMORY_CACHE);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(u<?> uVar) {
        if (!(uVar instanceof p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((p) uVar).f();
    }

    @m1
    public void m() {
        this.f75345d.b();
        this.f75347f.b();
        this.f75349h.h();
    }

    @m1
    k(com.bumptech.glide.load.engine.cache.j jVar, a.InterfaceC0787a interfaceC0787a, com.bumptech.glide.load.engine.executor.a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, r rVar, o oVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, x xVar, boolean z10) {
        this.f75344c = jVar;
        c cVar = new c(interfaceC0787a);
        this.f75347f = cVar;
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z10) : aVar5;
        this.f75349h = aVar7;
        aVar7.g(this);
        this.f75343b = oVar == null ? new o() : oVar;
        this.f75342a = rVar == null ? new r() : rVar;
        this.f75345d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f75348g = aVar6 == null ? new a(cVar) : aVar6;
        this.f75346e = xVar == null ? new x() : xVar;
        jVar.h(this);
    }
}