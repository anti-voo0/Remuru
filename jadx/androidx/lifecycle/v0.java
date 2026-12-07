package androidx.lifecycle;

import androidx.arch.core.internal.b;
import androidx.lifecycle.d0;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LiveData.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v0<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f46969k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Object f46970l = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f46971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.arch.core.internal.b<c1<? super T>, v0<T>.d> f46972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f46973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f46974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f46975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f46976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f46977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f46978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f46979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f46980j;

    /* JADX INFO: compiled from: LiveData.java */
    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (v0.this.f46971a) {
                obj = v0.this.f46976f;
                v0.this.f46976f = v0.f46970l;
            }
            v0.this.r(obj);
        }
    }

    /* JADX INFO: compiled from: LiveData.java */
    private class b extends v0<T>.d {
        b(c1<? super T> c1Var) {
            super(c1Var);
        }

        @Override // androidx.lifecycle.v0.d
        boolean d() {
            return true;
        }
    }

    /* JADX INFO: compiled from: LiveData.java */
    class c extends v0<T>.d implements j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final o0 f46983e;

        c(o0 o0Var, c1<? super T> c1Var) {
            super(c1Var);
            this.f46983e = o0Var;
        }

        @Override // androidx.lifecycle.v0.d
        void b() {
            this.f46983e.getLifecycle().g(this);
        }

        @Override // androidx.lifecycle.v0.d
        boolean c(o0 o0Var) {
            return this.f46983e == o0Var;
        }

        @Override // androidx.lifecycle.v0.d
        boolean d() {
            return this.f46983e.getLifecycle().d().c(d0.b.STARTED);
        }

        @Override // androidx.lifecycle.j0
        public void k(o0 o0Var, d0.a aVar) {
            d0.b bVarD = this.f46983e.getLifecycle().d();
            if (bVarD == d0.b.DESTROYED) {
                v0.this.p(this.f46985a);
                return;
            }
            d0.b bVar = null;
            while (bVar != bVarD) {
                a(d());
                bVar = bVarD;
                bVarD = this.f46983e.getLifecycle().d();
            }
        }
    }

    /* JADX INFO: compiled from: LiveData.java */
    private abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c1<? super T> f46985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f46986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f46987c = -1;

        d(c1<? super T> c1Var) {
            this.f46985a = c1Var;
        }

        void a(boolean z10) {
            if (z10 == this.f46986b) {
                return;
            }
            this.f46986b = z10;
            v0.this.c(z10 ? 1 : -1);
            if (this.f46986b) {
                v0.this.e(this);
            }
        }

        void b() {
        }

        boolean c(o0 o0Var) {
            return false;
        }

        abstract boolean d();
    }

    public v0(T t10) {
        this.f46971a = new Object();
        this.f46972b = new androidx.arch.core.internal.b<>();
        this.f46973c = 0;
        this.f46976f = f46970l;
        this.f46980j = new a();
        this.f46975e = t10;
        this.f46977g = 0;
    }

    static void b(String str) {
        if (!androidx.arch.core.executor.c.h().c()) {
            throw new IllegalStateException(android.support.v4.media.d.a("Cannot invoke ", str, " on a background thread"));
        }
    }

    private void d(v0<T>.d dVar) {
        if (dVar.f46986b) {
            if (!dVar.d()) {
                dVar.a(false);
                return;
            }
            int i10 = dVar.f46987c;
            int i11 = this.f46977g;
            if (i10 >= i11) {
                return;
            }
            dVar.f46987c = i11;
            dVar.f46985a.onChanged((Object) this.f46975e);
        }
    }

    @androidx.annotation.l0
    void c(int i10) {
        int i11 = this.f46973c;
        this.f46973c = i10 + i11;
        if (this.f46974d) {
            return;
        }
        this.f46974d = true;
        while (true) {
            try {
                int i12 = this.f46973c;
                if (i11 == i12) {
                    this.f46974d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    m();
                } else if (z11) {
                    n();
                }
                i11 = i12;
            } catch (Throwable th) {
                this.f46974d = false;
                throw th;
            }
        }
    }

    void e(v0<T>.d dVar) {
        if (this.f46978h) {
            this.f46979i = true;
            return;
        }
        this.f46978h = true;
        do {
            this.f46979i = false;
            if (dVar != null) {
                d(dVar);
                dVar = null;
            } else {
                b.d dVarE = this.f46972b.e();
                while (dVarE.hasNext()) {
                    d((d) dVarE.next().getValue());
                    if (this.f46979i) {
                        break;
                    }
                }
            }
        } while (this.f46979i);
        this.f46978h = false;
    }

    public T f() {
        T t10 = (T) this.f46975e;
        if (t10 != f46970l) {
            return t10;
        }
        return null;
    }

    int g() {
        return this.f46977g;
    }

    public boolean h() {
        return this.f46973c > 0;
    }

    public boolean i() {
        return this.f46972b.size() > 0;
    }

    public boolean j() {
        return this.f46975e != f46970l;
    }

    @androidx.annotation.l0
    public void k(o0 o0Var, c1<? super T> c1Var) {
        b("observe");
        if (o0Var.getLifecycle().d() == d0.b.DESTROYED) {
            return;
        }
        c cVar = new c(o0Var, c1Var);
        d dVar = (d) this.f46972b.j(c1Var, cVar);
        if (dVar != null && !dVar.c(o0Var)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        o0Var.getLifecycle().c(cVar);
    }

    @androidx.annotation.l0
    public void l(c1<? super T> c1Var) {
        b("observeForever");
        b bVar = new b(c1Var);
        d dVar = (d) this.f46972b.j(c1Var, bVar);
        if (dVar instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        bVar.a(true);
    }

    protected void m() {
    }

    protected void n() {
    }

    protected void o(T t10) {
        boolean z10;
        synchronized (this.f46971a) {
            z10 = this.f46976f == f46970l;
            this.f46976f = t10;
        }
        if (z10) {
            androidx.arch.core.executor.c.h().d(this.f46980j);
        }
    }

    @androidx.annotation.l0
    public void p(c1<? super T> c1Var) {
        b("removeObserver");
        d dVar = (d) this.f46972b.l(c1Var);
        if (dVar == null) {
            return;
        }
        dVar.b();
        dVar.a(false);
    }

    @androidx.annotation.l0
    public void q(o0 o0Var) {
        b("removeObservers");
        Iterator it = this.f46972b.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((d) entry.getValue()).c(o0Var)) {
                p((c1) entry.getKey());
            }
        }
    }

    @androidx.annotation.l0
    protected void r(T t10) {
        b("setValue");
        this.f46977g++;
        this.f46975e = t10;
        e(null);
    }

    public v0() {
        this.f46971a = new Object();
        this.f46972b = new androidx.arch.core.internal.b<>();
        this.f46973c = 0;
        Object obj = f46970l;
        this.f46976f = obj;
        this.f46980j = new a();
        this.f46975e = obj;
        this.f46977g = -1;
    }
}