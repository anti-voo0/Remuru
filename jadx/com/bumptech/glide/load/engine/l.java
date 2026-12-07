package com.bumptech.glide.load.engine;

import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.core.util.s;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.p;
import com.bumptech.glide.util.pool.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: EngineJob.java */
/* JADX INFO: loaded from: classes3.dex */
class l<R> implements h.b<R>, a.f {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final c f75367y = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f75368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.util.pool.c f75369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p.a f75370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.a<l<?>> f75371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f75372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f75373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.executor.a f75374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.executor.a f75375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.executor.a f75376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.executor.a f75377j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f75378k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.bumptech.glide.load.f f75379l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f75380m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f75381n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f75382o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f75383p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private u<?> f75384q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    com.bumptech.glide.load.a f75385r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f75386s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    GlideException f75387t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f75388u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    p<?> f75389v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private h<R> f75390w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f75391x;

    /* JADX INFO: compiled from: EngineJob.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.request.i f75392a;

        a(com.bumptech.glide.request.i iVar) {
            this.f75392a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f75392a.h()) {
                synchronized (l.this) {
                    try {
                        if (l.this.f75368a.c(this.f75392a)) {
                            l.this.b(this.f75392a);
                        }
                        l.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.request.i f75394a;

        b(com.bumptech.glide.request.i iVar) {
            this.f75394a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f75394a.h()) {
                synchronized (l.this) {
                    try {
                        if (l.this.f75368a.c(this.f75394a)) {
                            l.this.f75389v.b();
                            l.this.g(this.f75394a);
                            l.this.s(this.f75394a);
                        }
                        l.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    @m1
    static class c {
        c() {
        }

        public <R> p<R> a(u<R> uVar, boolean z10, com.bumptech.glide.load.f fVar, p.a aVar) {
            return new p<>(uVar, z10, true, fVar, aVar);
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.request.i f75396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f75397b;

        d(com.bumptech.glide.request.i iVar, Executor executor) {
            this.f75396a = iVar;
            this.f75397b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f75396a.equals(((d) obj).f75396a);
            }
            return false;
        }

        public int hashCode() {
            return this.f75396a.hashCode();
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f75398a;

        e() {
            this(new ArrayList(2));
        }

        private static d f(com.bumptech.glide.request.i iVar) {
            return new d(iVar, com.bumptech.glide.util.e.a());
        }

        void b(com.bumptech.glide.request.i iVar, Executor executor) {
            this.f75398a.add(new d(iVar, executor));
        }

        boolean c(com.bumptech.glide.request.i iVar) {
            return this.f75398a.contains(f(iVar));
        }

        void clear() {
            this.f75398a.clear();
        }

        e e() {
            return new e(new ArrayList(this.f75398a));
        }

        void i(com.bumptech.glide.request.i iVar) {
            this.f75398a.remove(f(iVar));
        }

        boolean isEmpty() {
            return this.f75398a.isEmpty();
        }

        @Override // java.lang.Iterable
        @o0
        public Iterator<d> iterator() {
            return this.f75398a.iterator();
        }

        int size() {
            return this.f75398a.size();
        }

        e(List<d> list) {
            this.f75398a = list;
        }
    }

    l(com.bumptech.glide.load.engine.executor.a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, m mVar, p.a aVar5, s.a<l<?>> aVar6) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, aVar6, f75367y);
    }

    private com.bumptech.glide.load.engine.executor.a j() {
        return this.f75381n ? this.f75376i : this.f75382o ? this.f75377j : this.f75375h;
    }

    private boolean n() {
        return this.f75388u || this.f75386s || this.f75391x;
    }

    private synchronized void r() {
        if (this.f75379l == null) {
            throw new IllegalArgumentException();
        }
        this.f75368a.clear();
        this.f75379l = null;
        this.f75389v = null;
        this.f75384q = null;
        this.f75388u = false;
        this.f75391x = false;
        this.f75386s = false;
        this.f75390w.x(false);
        this.f75390w = null;
        this.f75387t = null;
        this.f75385r = null;
        this.f75371d.b(this);
    }

    synchronized void a(com.bumptech.glide.request.i iVar, Executor executor) {
        try {
            this.f75369b.c();
            this.f75368a.b(iVar, executor);
            if (this.f75386s) {
                k(1);
                executor.execute(new b(iVar));
            } else if (this.f75388u) {
                k(1);
                executor.execute(new a(iVar));
            } else {
                com.bumptech.glide.util.k.a(!this.f75391x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @b0("this")
    void b(com.bumptech.glide.request.i iVar) {
        try {
            iVar.c(this.f75387t);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void c(GlideException glideException) {
        synchronized (this) {
            this.f75387t = glideException;
        }
        o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.h.b
    public void d(u<R> uVar, com.bumptech.glide.load.a aVar) {
        synchronized (this) {
            this.f75384q = uVar;
            this.f75385r = aVar;
        }
        p();
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void e(h<?> hVar) {
        j().execute(hVar);
    }

    @Override // com.bumptech.glide.util.pool.a.f
    @o0
    public com.bumptech.glide.util.pool.c f() {
        return this.f75369b;
    }

    @b0("this")
    void g(com.bumptech.glide.request.i iVar) {
        try {
            iVar.d(this.f75389v, this.f75385r);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    void h() {
        if (n()) {
            return;
        }
        this.f75391x = true;
        this.f75390w.a();
        this.f75373f.b(this, this.f75379l);
    }

    void i() {
        p<?> pVar;
        synchronized (this) {
            try {
                this.f75369b.c();
                com.bumptech.glide.util.k.a(n(), "Not yet complete!");
                int iDecrementAndGet = this.f75378k.decrementAndGet();
                com.bumptech.glide.util.k.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    pVar = this.f75389v;
                    r();
                } else {
                    pVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pVar != null) {
            pVar.f();
        }
    }

    synchronized void k(int i10) {
        p<?> pVar;
        com.bumptech.glide.util.k.a(n(), "Not yet complete!");
        if (this.f75378k.getAndAdd(i10) == 0 && (pVar = this.f75389v) != null) {
            pVar.b();
        }
    }

    @m1
    synchronized l<R> l(com.bumptech.glide.load.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f75379l = fVar;
        this.f75380m = z10;
        this.f75381n = z11;
        this.f75382o = z12;
        this.f75383p = z13;
        return this;
    }

    synchronized boolean m() {
        return this.f75391x;
    }

    void o() {
        synchronized (this) {
            try {
                this.f75369b.c();
                if (this.f75391x) {
                    r();
                    return;
                }
                if (this.f75368a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f75388u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f75388u = true;
                com.bumptech.glide.load.f fVar = this.f75379l;
                e eVarE = this.f75368a.e();
                k(eVarE.size() + 1);
                this.f75373f.a(this, fVar, null);
                for (d dVar : eVarE) {
                    dVar.f75397b.execute(new a(dVar.f75396a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void p() {
        synchronized (this) {
            try {
                this.f75369b.c();
                if (this.f75391x) {
                    this.f75384q.a();
                    r();
                    return;
                }
                if (this.f75368a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f75386s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f75389v = this.f75372e.a(this.f75384q, this.f75380m, this.f75379l, this.f75370c);
                this.f75386s = true;
                e eVarE = this.f75368a.e();
                k(eVarE.size() + 1);
                this.f75373f.a(this, this.f75379l, this.f75389v);
                for (d dVar : eVarE) {
                    dVar.f75397b.execute(new b(dVar.f75396a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean q() {
        return this.f75383p;
    }

    synchronized void s(com.bumptech.glide.request.i iVar) {
        try {
            this.f75369b.c();
            this.f75368a.i(iVar);
            if (this.f75368a.isEmpty()) {
                h();
                if (this.f75386s || this.f75388u) {
                    if (this.f75378k.get() == 0) {
                        r();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(h<R> hVar) {
        try {
            this.f75390w = hVar;
            (hVar.E() ? this.f75374g : j()).execute(hVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @m1
    l(com.bumptech.glide.load.engine.executor.a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, m mVar, p.a aVar5, s.a<l<?>> aVar6, c cVar) {
        this.f75368a = new e();
        this.f75369b = com.bumptech.glide.util.pool.c.a();
        this.f75378k = new AtomicInteger();
        this.f75374g = aVar;
        this.f75375h = aVar2;
        this.f75376i = aVar3;
        this.f75377j = aVar4;
        this.f75373f = mVar;
        this.f75370c = aVar5;
        this.f75371d = aVar6;
        this.f75372e = cVar;
    }
}