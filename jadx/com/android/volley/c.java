package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.android.volley.a;
import com.android.volley.b;
import com.android.volley.e;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AsyncRequestQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends o {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f72494w = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private final com.android.volley.a f72495m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.android.volley.b f72496n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ExecutorService f72497o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ScheduledExecutorService f72498p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ExecutorService f72499q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h f72500r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final u f72501s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<n<?>> f72502t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile boolean f72503u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f72504v;

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: com.android.volley.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AsyncRequestQueue.java */
        class C0723a implements a.b {
            C0723a() {
            }

            @Override // com.android.volley.a.b
            public void a() {
                c.this.B();
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f72495m.c(new C0723a());
        }
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    class b implements Runnable {

        /* JADX INFO: compiled from: AsyncRequestQueue.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.B();
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.h().b();
            c.this.f72497o.execute(new a());
        }
    }

    /* JADX INFO: renamed from: com.android.volley.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    class C0724c implements Comparator<Runnable> {
        C0724c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof p)) {
                return runnable2 instanceof p ? -1 : 0;
            }
            if (runnable2 instanceof p) {
                return ((p) runnable).a((p) runnable2);
            }
            return 1;
        }
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    public static class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.android.volley.b f72510b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private com.android.volley.a f72509a = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private com.android.volley.e f72511c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private h f72512d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        private r f72513e = null;

        /* JADX INFO: compiled from: AsyncRequestQueue.java */
        class a extends h {

            /* JADX INFO: renamed from: com.android.volley.c$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AsyncRequestQueue.java */
            class ThreadFactoryC0725a implements ThreadFactory {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ String f72515a;

                ThreadFactoryC0725a(String str) {
                    this.f72515a = str;
                }

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(@o0 Runnable runnable) {
                    Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                    threadNewThread.setName("Volley-" + this.f72515a);
                    return threadNewThread;
                }
            }

            a() {
            }

            private ThreadPoolExecutor d(int i10, String str, BlockingQueue<Runnable> blockingQueue) {
                return new ThreadPoolExecutor(0, i10, 60L, TimeUnit.SECONDS, blockingQueue, new ThreadFactoryC0725a(str));
            }

            private ThreadFactory e(String str) {
                return new ThreadFactoryC0725a(str);
            }

            @Override // com.android.volley.c.h
            public ExecutorService a(BlockingQueue<Runnable> blockingQueue) {
                return d(4, "BlockingExecutor", blockingQueue);
            }

            @Override // com.android.volley.c.h
            public ExecutorService b(BlockingQueue<Runnable> blockingQueue) {
                return d(1, "Non-BlockingExecutor", blockingQueue);
            }

            @Override // com.android.volley.c.h
            public ScheduledExecutorService c() {
                return new ScheduledThreadPoolExecutor(0, new ThreadFactoryC0725a("ScheduledExecutor"));
            }
        }

        public d(com.android.volley.b bVar) {
            if (bVar == null) {
                throw new IllegalArgumentException("Network cannot be null");
            }
            this.f72510b = bVar;
        }

        private h b() {
            return new a();
        }

        public c a() {
            com.android.volley.e eVar = this.f72511c;
            if (eVar == null && this.f72509a == null) {
                throw new IllegalArgumentException("You must set one of the cache objects");
            }
            if (eVar == null) {
                this.f72511c = new l();
            }
            if (this.f72513e == null) {
                this.f72513e = new com.android.volley.h(new Handler(Looper.getMainLooper()));
            }
            if (this.f72512d == null) {
                this.f72512d = new a();
            }
            return new c(this.f72511c, this.f72510b, this.f72509a, this.f72513e, this.f72512d, null);
        }

        public d c(com.android.volley.a aVar) {
            this.f72509a = aVar;
            return this;
        }

        public d d(com.android.volley.e eVar) {
            this.f72511c = eVar;
            return this;
        }

        public d e(h hVar) {
            this.f72512d = hVar;
            return this;
        }

        public d f(r rVar) {
            this.f72513e = rVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    private class e<T> extends p<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e.a f72517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f72518c;

        /* JADX INFO: compiled from: AsyncRequestQueue.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                c.this.n(eVar.f72605a);
            }
        }

        e(n<T> nVar, e.a aVar, long j10) {
            super(nVar);
            this.f72517b = aVar;
            this.f72518c = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f72605a.addMarker("cache-hit");
            n<T> nVar = this.f72605a;
            e.a aVar = this.f72517b;
            q<T> networkResponse = nVar.parseNetworkResponse(new com.android.volley.l(200, aVar.f72536a, false, 0L, aVar.f72543h));
            this.f72605a.addMarker("cache-hit-parsed");
            if (!this.f72517b.d(this.f72518c)) {
                c.this.i().a(this.f72605a, networkResponse);
                return;
            }
            this.f72605a.addMarker("cache-hit-refresh-needed");
            this.f72605a.setCacheEntry(this.f72517b);
            networkResponse.f72609d = true;
            if (c.this.f72501s.c(this.f72605a)) {
                c.this.i().a(this.f72605a, networkResponse);
            } else {
                c.this.i().b(this.f72605a, networkResponse, new a());
            }
        }
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    private class f<T> extends p<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        q<?> f72521b;

        /* JADX INFO: compiled from: AsyncRequestQueue.java */
        class a implements a.b {
            a() {
            }

            @Override // com.android.volley.a.b
            public void a() {
                f fVar = f.this;
                c.this.y(fVar.f72605a, fVar.f72521b, true);
            }
        }

        f(n<T> nVar, q<?> qVar) {
            super(nVar);
            this.f72521b = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f72495m != null) {
                c.this.f72495m.e(this.f72605a.getCacheKey(), this.f72521b.f72607b, new a());
            } else {
                c.this.h().c(this.f72605a.getCacheKey(), this.f72521b.f72607b);
                c.this.y(this.f72605a, this.f72521b, true);
            }
        }
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    private class g<T> extends p<T> {

        /* JADX INFO: compiled from: AsyncRequestQueue.java */
        class a implements a.InterfaceC0721a {
            a() {
            }

            @Override // com.android.volley.a.InterfaceC0721a
            public void a(e.a aVar) {
                g gVar = g.this;
                c.this.A(aVar, gVar.f72605a);
            }
        }

        g(n<T> nVar) {
            super(nVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f72605a.isCanceled()) {
                this.f72605a.finish("cache-discard-canceled");
                return;
            }
            this.f72605a.addMarker("cache-queue-take");
            if (c.this.f72495m != null) {
                c.this.f72495m.b(this.f72605a.getCacheKey(), new a());
            } else {
                c.this.A(c.this.h().get(this.f72605a.getCacheKey()), this.f72605a);
            }
        }
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    public static abstract class h {
        public abstract ExecutorService a(BlockingQueue<Runnable> blockingQueue);

        public abstract ExecutorService b(BlockingQueue<Runnable> blockingQueue);

        public abstract ScheduledExecutorService c();
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    private class i<T> extends p<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        com.android.volley.l f72526b;

        i(n<T> nVar, com.android.volley.l lVar) {
            super(nVar);
            this.f72526b = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            q<T> networkResponse = this.f72605a.parseNetworkResponse(this.f72526b);
            this.f72605a.addMarker("network-parse-complete");
            if (!this.f72605a.shouldCache() || networkResponse.f72607b == null) {
                c.this.y(this.f72605a, networkResponse, false);
            } else if (c.this.f72495m != null) {
                c.this.f72497o.execute(c.this.new f(this.f72605a, networkResponse));
            } else {
                c.this.f72499q.execute(c.this.new f(this.f72605a, networkResponse));
            }
        }
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    private class j<T> extends p<T> {

        /* JADX INFO: compiled from: AsyncRequestQueue.java */
        class a implements b.InterfaceC0722b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f72529a;

            a(long j10) {
                this.f72529a = j10;
            }

            @Override // com.android.volley.b.InterfaceC0722b
            public void a(VolleyError volleyError) {
                volleyError.b(SystemClock.elapsedRealtime() - this.f72529a);
                ExecutorService executorService = c.this.f72499q;
                j jVar = j.this;
                executorService.execute(c.this.new k(jVar.f72605a, volleyError));
            }

            @Override // com.android.volley.b.InterfaceC0722b
            public void b(com.android.volley.l lVar) {
                j.this.f72605a.addMarker("network-http-complete");
                if (lVar.f72577e && j.this.f72605a.hasHadResponseDelivered()) {
                    j.this.f72605a.finish("not-modified");
                    j.this.f72605a.notifyListenerResponseNotUsable();
                } else {
                    ExecutorService executorService = c.this.f72499q;
                    j jVar = j.this;
                    executorService.execute(c.this.new i(jVar.f72605a, lVar));
                }
            }
        }

        j(n<T> nVar) {
            super(nVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f72605a.isCanceled()) {
                this.f72605a.finish("network-discard-cancelled");
                this.f72605a.notifyListenerResponseNotUsable();
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f72605a.addMarker("network-queue-take");
                c.this.f72496n.e(this.f72605a, new a(jElapsedRealtime));
            }
        }
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    private class k<T> extends p<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        VolleyError f72531b;

        k(n<T> nVar, VolleyError volleyError) {
            super(nVar);
            this.f72531b = volleyError;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.i().c(this.f72605a, this.f72605a.parseNetworkError(this.f72531b));
            this.f72605a.notifyListenerResponseNotUsable();
        }
    }

    /* JADX INFO: compiled from: AsyncRequestQueue.java */
    private static class l implements com.android.volley.e {
        private l() {
        }

        @Override // com.android.volley.e
        public void a(String str, boolean z10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.android.volley.e
        public void b() {
            throw new UnsupportedOperationException();
        }

        @Override // com.android.volley.e
        public void c(String str, e.a aVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.android.volley.e
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.android.volley.e
        public e.a get(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.android.volley.e
        public void remove(String str) {
            throw new UnsupportedOperationException();
        }

        l(a aVar) {
        }
    }

    /* synthetic */ c(com.android.volley.e eVar, com.android.volley.b bVar, com.android.volley.a aVar, r rVar, h hVar, a aVar2) {
        this(eVar, bVar, aVar, rVar, hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(e.a aVar, n<?> nVar) {
        if (aVar == null) {
            nVar.addMarker("cache-miss");
            if (this.f72501s.c(nVar)) {
                return;
            }
            n(nVar);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!aVar.b(jCurrentTimeMillis)) {
            this.f72499q.execute(new e(nVar, aVar, jCurrentTimeMillis));
            return;
        }
        nVar.addMarker("cache-hit-expired");
        nVar.setCacheEntry(aVar);
        if (this.f72501s.c(nVar)) {
            return;
        }
        n(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        ArrayList arrayList;
        synchronized (this.f72504v) {
            arrayList = new ArrayList(this.f72502t);
            this.f72502t.clear();
            this.f72503u = true;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            d((n) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(n<?> nVar, q<?> qVar, boolean z10) {
        if (z10) {
            nVar.addMarker("network-cache-written");
        }
        nVar.markDelivered();
        i().a(nVar, qVar);
        nVar.notifyListenerResponseReceived(qVar);
    }

    private static PriorityBlockingQueue<Runnable> z() {
        return new PriorityBlockingQueue<>(11, new C0724c());
    }

    @Override // com.android.volley.o
    <T> void d(n<T> nVar) {
        if (!this.f72503u) {
            synchronized (this.f72504v) {
                try {
                    if (!this.f72503u) {
                        this.f72502t.add(nVar);
                        return;
                    }
                } finally {
                }
            }
        }
        if (!nVar.shouldCache()) {
            n(nVar);
        } else if (this.f72495m != null) {
            this.f72497o.execute(new g(nVar));
        } else {
            this.f72499q.execute(new g(nVar));
        }
    }

    @Override // com.android.volley.o
    <T> void n(n<T> nVar) {
        this.f72497o.execute(new j(nVar));
    }

    @Override // com.android.volley.o
    public void o() {
        p();
        this.f72497o = this.f72500r.b(z());
        this.f72499q = this.f72500r.a(z());
        this.f72498p = this.f72500r.c();
        this.f72496n.f(this.f72499q);
        this.f72496n.g(this.f72497o);
        this.f72496n.h(this.f72498p);
        if (this.f72495m != null) {
            this.f72497o.execute(new a());
        } else {
            this.f72499q.execute(new b());
        }
    }

    @Override // com.android.volley.o
    public void p() {
        ExecutorService executorService = this.f72497o;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f72497o = null;
        }
        ExecutorService executorService2 = this.f72499q;
        if (executorService2 != null) {
            executorService2.shutdownNow();
            this.f72499q = null;
        }
        ScheduledExecutorService scheduledExecutorService = this.f72498p;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.f72498p = null;
        }
    }

    private c(com.android.volley.e eVar, com.android.volley.b bVar, @q0 com.android.volley.a aVar, r rVar, h hVar) {
        super(eVar, bVar, 0, rVar);
        this.f72501s = new u(this);
        this.f72502t = new ArrayList();
        this.f72503u = false;
        this.f72504v = new Object[0];
        this.f72495m = aVar;
        this.f72496n = bVar;
        this.f72500r = hVar;
    }
}