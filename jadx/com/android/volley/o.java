package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: RequestQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f72591l = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f72592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<n<?>> f72593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityBlockingQueue<n<?>> f72594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue<n<?>> f72595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.android.volley.e f72596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f72597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final r f72598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k[] f72599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f f72600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<e> f72601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<c> f72602k;

    /* JADX INFO: compiled from: RequestQueue.java */
    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f72603a;

        a(Object obj) {
            this.f72603a = obj;
        }

        @Override // com.android.volley.o.d
        public boolean a(n<?> nVar) {
            return nVar.getTag() == this.f72603a;
        }
    }

    /* JADX INFO: compiled from: RequestQueue.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
        public static final int N = 0;
        public static final int O = 1;
        public static final int P = 2;
        public static final int Q = 3;
        public static final int R = 4;
        public static final int S = 5;
    }

    /* JADX INFO: compiled from: RequestQueue.java */
    public interface c {
        void a(n<?> nVar, int i10);
    }

    /* JADX INFO: compiled from: RequestQueue.java */
    public interface d {
        boolean a(n<?> nVar);
    }

    /* JADX INFO: compiled from: RequestQueue.java */
    @Deprecated
    public interface e<T> {
        void a(n<T> nVar);
    }

    public o(com.android.volley.e eVar, j jVar, int i10, r rVar) {
        this.f72592a = new AtomicInteger();
        this.f72593b = new HashSet();
        this.f72594c = new PriorityBlockingQueue<>();
        this.f72595d = new PriorityBlockingQueue<>();
        this.f72601j = new ArrayList();
        this.f72602k = new ArrayList();
        this.f72596e = eVar;
        this.f72597f = jVar;
        this.f72599h = new k[i10];
        this.f72598g = rVar;
    }

    public <T> n<T> a(n<T> nVar) {
        nVar.setRequestQueue(this);
        synchronized (this.f72593b) {
            this.f72593b.add(nVar);
        }
        nVar.setSequence(j());
        nVar.addMarker("add-to-queue");
        m(nVar, 0);
        d(nVar);
        return nVar;
    }

    public void b(c cVar) {
        synchronized (this.f72602k) {
            this.f72602k.add(cVar);
        }
    }

    @Deprecated
    public <T> void c(e<T> eVar) {
        synchronized (this.f72601j) {
            this.f72601j.add(eVar);
        }
    }

    <T> void d(n<T> nVar) {
        if (nVar.shouldCache()) {
            this.f72594c.add(nVar);
        } else {
            n(nVar);
        }
    }

    public void e(d dVar) {
        synchronized (this.f72593b) {
            try {
                for (n<?> nVar : this.f72593b) {
                    if (dVar.a(nVar)) {
                        nVar.cancel();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Cannot cancelAll with a null tag");
        }
        e(new a(obj));
    }

    <T> void g(n<T> nVar) {
        synchronized (this.f72593b) {
            this.f72593b.remove(nVar);
        }
        synchronized (this.f72601j) {
            try {
                Iterator<e> it = this.f72601j.iterator();
                while (it.hasNext()) {
                    it.next().a(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m(nVar, 5);
    }

    public com.android.volley.e h() {
        return this.f72596e;
    }

    public r i() {
        return this.f72598g;
    }

    public int j() {
        return this.f72592a.incrementAndGet();
    }

    public void k(c cVar) {
        synchronized (this.f72602k) {
            this.f72602k.remove(cVar);
        }
    }

    @Deprecated
    public <T> void l(e<T> eVar) {
        synchronized (this.f72601j) {
            this.f72601j.remove(eVar);
        }
    }

    void m(n<?> nVar, int i10) {
        synchronized (this.f72602k) {
            try {
                Iterator<c> it = this.f72602k.iterator();
                while (it.hasNext()) {
                    it.next().a(nVar, i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    <T> void n(n<T> nVar) {
        this.f72595d.add(nVar);
    }

    public void o() {
        p();
        f fVar = new f(this.f72594c, this.f72595d, this.f72596e, this.f72598g);
        this.f72600i = fVar;
        fVar.start();
        for (int i10 = 0; i10 < this.f72599h.length; i10++) {
            k kVar = new k(this.f72595d, this.f72597f, this.f72596e, this.f72598g);
            this.f72599h[i10] = kVar;
            kVar.start();
        }
    }

    public void p() {
        f fVar = this.f72600i;
        if (fVar != null) {
            fVar.d();
        }
        for (k kVar : this.f72599h) {
            if (kVar != null) {
                kVar.e();
            }
        }
    }

    public o(com.android.volley.e eVar, j jVar, int i10) {
        this(eVar, jVar, i10, new h(new Handler(Looper.getMainLooper())));
    }

    public o(com.android.volley.e eVar, j jVar) {
        this(eVar, jVar, 4);
    }
}