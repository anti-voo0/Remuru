package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableGroupBy.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o1<T, K, V> extends io.reactivex.internal.operators.flowable.a<T, io.reactivex.flowables.b<K, V>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends K> f99830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super T, ? extends V> f99831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f99832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f99833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final qb.o<? super qb.g<Object>, ? extends Map<K, Object>> f99834f;

    /* JADX INFO: compiled from: FlowableGroupBy.java */
    static final class a<K, V> implements qb.g<c<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue<c<K, V>> f99835a;

        a(Queue<c<K, V>> queue) {
            this.f99835a = queue;
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(c<K, V> cVar) {
            this.f99835a.offer(cVar);
        }
    }

    /* JADX INFO: compiled from: FlowableGroupBy.java */
    public static final class b<T, K, V> extends io.reactivex.internal.subscriptions.c<io.reactivex.flowables.b<K, V>> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final long f99836r = -3688291656102519502L;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final Object f99837s = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super io.reactivex.flowables.b<K, V>> f99838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super T, ? extends K> f99839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.o<? super T, ? extends V> f99840d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f99841e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f99842f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Map<Object, c<K, V>> f99843g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final io.reactivex.internal.queue.c<io.reactivex.flowables.b<K, V>> f99844h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final Queue<c<K, V>> f99845i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        org.reactivestreams.w f99846j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final AtomicBoolean f99847k = new AtomicBoolean();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final AtomicLong f99848l = new AtomicLong();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final AtomicInteger f99849m = new AtomicInteger(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Throwable f99850n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        volatile boolean f99851o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f99852p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f99853q;

        public b(org.reactivestreams.v<? super io.reactivex.flowables.b<K, V>> vVar, qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, int i10, boolean z10, Map<Object, c<K, V>> map, Queue<c<K, V>> queue) {
            this.f99838b = vVar;
            this.f99839c = oVar;
            this.f99840d = oVar2;
            this.f99841e = i10;
            this.f99842f = z10;
            this.f99843g = map;
            this.f99845i = queue;
            this.f99844h = new io.reactivex.internal.queue.c<>(i10);
        }

        private void h() {
            if (this.f99845i != null) {
                int i10 = 0;
                while (true) {
                    c<K, V> cVarPoll = this.f99845i.poll();
                    if (cVarPoll == null) {
                        break;
                    }
                    cVarPoll.onComplete();
                    i10++;
                }
                if (i10 != 0) {
                    this.f99849m.addAndGet(-i10);
                }
            }
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f99853q) {
                k();
            } else {
                l();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99847k.compareAndSet(false, true)) {
                h();
                if (this.f99849m.decrementAndGet() == 0) {
                    this.f99846j.cancel();
                }
            }
        }

        @Override // rb.o
        public void clear() {
            this.f99844h.clear();
        }

        public void d(K k10) {
            if (k10 == null) {
                k10 = (K) f99837s;
            }
            this.f99843g.remove(k10);
            if (this.f99849m.decrementAndGet() == 0) {
                this.f99846j.cancel();
                if (this.f99853q || getAndIncrement() != 0) {
                    return;
                }
                this.f99844h.clear();
            }
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f99853q = true;
            return 2;
        }

        boolean g(boolean z10, boolean z11, org.reactivestreams.v<?> vVar, io.reactivex.internal.queue.c<?> cVar) {
            if (this.f99847k.get()) {
                cVar.clear();
                return true;
            }
            if (this.f99842f) {
                if (!z10 || !z11) {
                    return false;
                }
                Throwable th = this.f99850n;
                if (th != null) {
                    vVar.onError(th);
                } else {
                    vVar.onComplete();
                }
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th2 = this.f99850n;
            if (th2 != null) {
                cVar.clear();
                vVar.onError(th2);
                return true;
            }
            if (!z11) {
                return false;
            }
            vVar.onComplete();
            return true;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f99844h.isEmpty();
        }

        void k() {
            Throwable th;
            io.reactivex.internal.queue.c<io.reactivex.flowables.b<K, V>> cVar = this.f99844h;
            org.reactivestreams.v<? super io.reactivex.flowables.b<K, V>> vVar = this.f99838b;
            int iAddAndGet = 1;
            while (!this.f99847k.get()) {
                boolean z10 = this.f99851o;
                if (z10 && !this.f99842f && (th = this.f99850n) != null) {
                    cVar.clear();
                    vVar.onError(th);
                    return;
                }
                vVar.onNext(null);
                if (z10) {
                    Throwable th2 = this.f99850n;
                    if (th2 != null) {
                        vVar.onError(th2);
                        return;
                    } else {
                        vVar.onComplete();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        void l() {
            io.reactivex.internal.queue.c<io.reactivex.flowables.b<K, V>> cVar = this.f99844h;
            org.reactivestreams.v<? super io.reactivex.flowables.b<K, V>> vVar = this.f99838b;
            int iAddAndGet = 1;
            do {
                long j10 = this.f99848l.get();
                long j11 = 0;
                while (j11 != j10) {
                    boolean z10 = this.f99851o;
                    io.reactivex.flowables.b<K, V> bVarPoll = cVar.poll();
                    boolean z11 = bVarPoll == null;
                    if (g(z10, z11, vVar, cVar)) {
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    vVar.onNext(bVarPoll);
                    j11++;
                }
                if (j11 == j10 && g(this.f99851o, cVar.isEmpty(), vVar, cVar)) {
                    return;
                }
                if (j11 != 0) {
                    if (j10 != Long.MAX_VALUE) {
                        this.f99848l.addAndGet(-j11);
                    }
                    this.f99846j.request(j11);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // rb.o
        @pb.g
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public io.reactivex.flowables.b<K, V> poll() {
            return this.f99844h.poll();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99852p) {
                return;
            }
            Iterator<c<K, V>> it = this.f99843g.values().iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.f99843g.clear();
            Queue<c<K, V>> queue = this.f99845i;
            if (queue != null) {
                queue.clear();
            }
            this.f99852p = true;
            this.f99851o = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99852p) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99852p = true;
            Iterator<c<K, V>> it = this.f99843g.values().iterator();
            while (it.hasNext()) {
                it.next().onError(th);
            }
            this.f99843g.clear();
            Queue<c<K, V>> queue = this.f99845i;
            if (queue != null) {
                queue.clear();
            }
            this.f99850n = th;
            this.f99851o = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            boolean z10;
            if (this.f99852p) {
                return;
            }
            io.reactivex.internal.queue.c<io.reactivex.flowables.b<K, V>> cVar = this.f99844h;
            try {
                K kApply = this.f99839c.apply(t10);
                Object obj = kApply != null ? kApply : f99837s;
                c<K, V> cVarE = this.f99843g.get(obj);
                if (cVarE != null) {
                    z10 = false;
                } else {
                    if (this.f99847k.get()) {
                        return;
                    }
                    cVarE = c.e(kApply, this.f99841e, this, this.f99842f);
                    this.f99843g.put(obj, cVarE);
                    this.f99849m.getAndIncrement();
                    z10 = true;
                }
                try {
                    V vApply = this.f99840d.apply(t10);
                    io.reactivex.internal.functions.b.g(vApply, "The valueSelector returned null");
                    cVarE.f99854b.onNext(vApply);
                    h();
                    if (z10) {
                        cVar.offer(cVarE);
                        b();
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f99846j.cancel();
                    onError(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f99846j.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99846j, wVar)) {
                this.f99846j = wVar;
                this.f99838b.onSubscribe(this);
                wVar.request(this.f99841e);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99848l, j10);
                b();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableGroupBy.java */
    static final class c<K, T> extends io.reactivex.flowables.b<K, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d<T, K> f99854b;

        protected c(K k10, d<T, K> dVar) {
            super(k10);
            this.f99854b = dVar;
        }

        public static <T, K> c<K, T> e(K k10, int i10, b<?, K, T> bVar, boolean z10) {
            return new c<>(k10, new d(i10, bVar, k10, z10));
        }

        public void onComplete() {
            this.f99854b.onComplete();
        }

        public void onError(Throwable th) {
            this.f99854b.onError(th);
        }

        public void onNext(T t10) {
            this.f99854b.onNext(t10);
        }

        @Override // io.reactivex.l
        protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
            this.f99854b.subscribe(vVar);
        }
    }

    /* JADX INFO: compiled from: FlowableGroupBy.java */
    static final class d<T, K> extends io.reactivex.internal.subscriptions.c<T> implements org.reactivestreams.u<T> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f99855n = -3852313036005250360L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final K f99856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.queue.c<T> f99857c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final b<?, K, T> f99858d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f99859e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f99861g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Throwable f99862h;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f99866l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f99867m;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f99860f = new AtomicLong();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicBoolean f99863i = new AtomicBoolean();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.v<? super T>> f99864j = new AtomicReference<>();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final AtomicBoolean f99865k = new AtomicBoolean();

        d(int i10, b<?, K, T> bVar, K k10, boolean z10) {
            this.f99857c = new io.reactivex.internal.queue.c<>(i10);
            this.f99858d = bVar;
            this.f99856b = k10;
            this.f99859e = z10;
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f99866l) {
                g();
            } else {
                h();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99863i.compareAndSet(false, true)) {
                this.f99858d.d(this.f99856b);
                b();
            }
        }

        @Override // rb.o
        public void clear() {
            io.reactivex.internal.queue.c<T> cVar = this.f99857c;
            while (cVar.poll() != null) {
                this.f99867m++;
            }
            k();
        }

        boolean d(boolean z10, boolean z11, org.reactivestreams.v<? super T> vVar, boolean z12, long j10) {
            if (this.f99863i.get()) {
                while (this.f99857c.poll() != null) {
                    j10++;
                }
                if (j10 != 0) {
                    this.f99858d.f99846j.request(j10);
                }
                return true;
            }
            if (!z10) {
                return false;
            }
            if (z12) {
                if (!z11) {
                    return false;
                }
                Throwable th = this.f99862h;
                if (th != null) {
                    vVar.onError(th);
                } else {
                    vVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f99862h;
            if (th2 != null) {
                this.f99857c.clear();
                vVar.onError(th2);
                return true;
            }
            if (!z11) {
                return false;
            }
            vVar.onComplete();
            return true;
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f99866l = true;
            return 2;
        }

        void g() {
            Throwable th;
            io.reactivex.internal.queue.c<T> cVar = this.f99857c;
            org.reactivestreams.v<? super T> vVar = this.f99864j.get();
            int iAddAndGet = 1;
            while (true) {
                if (vVar != null) {
                    if (this.f99863i.get()) {
                        return;
                    }
                    boolean z10 = this.f99861g;
                    if (z10 && !this.f99859e && (th = this.f99862h) != null) {
                        cVar.clear();
                        vVar.onError(th);
                        return;
                    }
                    vVar.onNext(null);
                    if (z10) {
                        Throwable th2 = this.f99862h;
                        if (th2 != null) {
                            vVar.onError(th2);
                            return;
                        } else {
                            vVar.onComplete();
                            return;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (vVar == null) {
                    vVar = this.f99864j.get();
                }
            }
        }

        void h() {
            io.reactivex.internal.queue.c<T> cVar = this.f99857c;
            boolean z10 = this.f99859e;
            org.reactivestreams.v<? super T> vVar = this.f99864j.get();
            int iAddAndGet = 1;
            while (true) {
                if (vVar != null) {
                    long j10 = this.f99860f.get();
                    long j11 = 0;
                    while (j11 != j10) {
                        boolean z11 = this.f99861g;
                        T tPoll = cVar.poll();
                        boolean z12 = tPoll == null;
                        if (d(z11, z12, vVar, z10, j11)) {
                            return;
                        }
                        if (z12) {
                            break;
                        }
                        vVar.onNext(tPoll);
                        j11++;
                    }
                    if (j11 == j10 && d(this.f99861g, cVar.isEmpty(), vVar, z10, j11)) {
                        return;
                    }
                    if (j11 != 0) {
                        if (j10 != Long.MAX_VALUE) {
                            this.f99860f.addAndGet(-j11);
                        }
                        this.f99858d.f99846j.request(j11);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (vVar == null) {
                    vVar = this.f99864j.get();
                }
            }
        }

        @Override // rb.o
        public boolean isEmpty() {
            if (!this.f99857c.isEmpty()) {
                return false;
            }
            k();
            return true;
        }

        void k() {
            int i10 = this.f99867m;
            if (i10 != 0) {
                this.f99867m = 0;
                this.f99858d.f99846j.request(i10);
            }
        }

        public void onComplete() {
            this.f99861g = true;
            b();
        }

        public void onError(Throwable th) {
            this.f99862h = th;
            this.f99861g = true;
            b();
        }

        public void onNext(T t10) {
            this.f99857c.offer(t10);
            b();
        }

        @Override // rb.o
        @pb.g
        public T poll() {
            T tPoll = this.f99857c.poll();
            if (tPoll != null) {
                this.f99867m++;
                return tPoll;
            }
            k();
            return null;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99860f, j10);
                b();
            }
        }

        @Override // org.reactivestreams.u
        public void subscribe(org.reactivestreams.v<? super T> vVar) {
            if (!this.f99865k.compareAndSet(false, true)) {
                io.reactivex.internal.subscriptions.g.b(new IllegalStateException("Only one Subscriber allowed!"), vVar);
                return;
            }
            vVar.onSubscribe(this);
            this.f99864j.lazySet(vVar);
            b();
        }
    }

    public o1(io.reactivex.l<T> lVar, qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, int i10, boolean z10, qb.o<? super qb.g<Object>, ? extends Map<K, Object>> oVar3) {
        super(lVar);
        this.f99830b = oVar;
        this.f99831c = oVar2;
        this.f99832d = i10;
        this.f99833e = z10;
        this.f99834f = oVar3;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super io.reactivex.flowables.b<K, V>> vVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> mapApply;
        try {
            if (this.f99834f == null) {
                mapApply = new ConcurrentHashMap<>();
                concurrentLinkedQueue = null;
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                mapApply = this.f99834f.apply(new a(concurrentLinkedQueue));
            }
            this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f99830b, this.f99831c, this.f99832d, this.f99833e, mapApply, concurrentLinkedQueue));
        } catch (Exception e10) {
            io.reactivex.exceptions.a.b(e10);
            vVar.onSubscribe(io.reactivex.internal.util.h.INSTANCE);
            vVar.onError(e10);
        }
    }
}