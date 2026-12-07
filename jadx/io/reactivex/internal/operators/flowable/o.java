package io.reactivex.internal.operators.flowable;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableBufferBoundary.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o<T, U extends Collection<? super T>, Open, Close> extends io.reactivex.internal.operators.flowable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<U> f99803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final org.reactivestreams.u<? extends Open> f99804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.o<? super Open, ? extends org.reactivestreams.u<? extends Close>> f99805d;

    /* JADX INFO: compiled from: FlowableBufferBoundary.java */
    static final class a<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99806o = -8466418554264089604L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super C> f99807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Callable<C> f99808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final org.reactivestreams.u<? extends Open> f99809c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.o<? super Open, ? extends org.reactivestreams.u<? extends Close>> f99810d;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f99815i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f99817k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f99818l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f99820n;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final io.reactivex.internal.queue.c<C> f99816j = new io.reactivex.internal.queue.c<>(io.reactivex.l.bufferSize());

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.disposables.b f99811e = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f99812f = new AtomicLong();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99813g = new AtomicReference<>();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Map<Long, C> f99819m = new LinkedHashMap();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final io.reactivex.internal.util.c f99814h = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableBufferBoundary.java */
        static final class C1084a<Open> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Open>, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f99821b = -8498650778633225126L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, ?, Open, ?> f99822a;

            C1084a(a<?, ?, Open, ?> aVar) {
                this.f99822a = aVar;
            }

            @Override // io.reactivex.disposables.c
            public void dispose() {
                io.reactivex.internal.subscriptions.j.a(this);
            }

            @Override // io.reactivex.disposables.c
            public boolean isDisposed() {
                return get() == io.reactivex.internal.subscriptions.j.CANCELLED;
            }

            @Override // org.reactivestreams.v
            public void onComplete() {
                lazySet(io.reactivex.internal.subscriptions.j.CANCELLED);
                this.f99822a.e(this);
            }

            @Override // org.reactivestreams.v
            public void onError(Throwable th) {
                lazySet(io.reactivex.internal.subscriptions.j.CANCELLED);
                this.f99822a.a(this, th);
            }

            @Override // org.reactivestreams.v
            public void onNext(Open open) {
                this.f99822a.d(open);
            }

            @Override // io.reactivex.q, org.reactivestreams.v
            public void onSubscribe(org.reactivestreams.w wVar) {
                io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
            }
        }

        a(org.reactivestreams.v<? super C> vVar, org.reactivestreams.u<? extends Open> uVar, qb.o<? super Open, ? extends org.reactivestreams.u<? extends Close>> oVar, Callable<C> callable) {
            this.f99807a = vVar;
            this.f99808b = callable;
            this.f99809c = uVar;
            this.f99810d = oVar;
        }

        void a(io.reactivex.disposables.c cVar, Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f99813g);
            this.f99811e.b(cVar);
            onError(th);
        }

        void b(b<T, C> bVar, long j10) {
            boolean z10;
            this.f99811e.b(bVar);
            if (this.f99811e.g() == 0) {
                io.reactivex.internal.subscriptions.j.a(this.f99813g);
                z10 = true;
            } else {
                z10 = false;
            }
            synchronized (this) {
                try {
                    Map<Long, C> map = this.f99819m;
                    if (map == null) {
                        return;
                    }
                    this.f99816j.offer(map.remove(Long.valueOf(j10)));
                    if (z10) {
                        this.f99815i = true;
                    }
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            long j10 = this.f99820n;
            org.reactivestreams.v<? super C> vVar = this.f99807a;
            io.reactivex.internal.queue.c<C> cVar = this.f99816j;
            int iAddAndGet = 1;
            do {
                long j11 = this.f99812f.get();
                while (j10 != j11) {
                    if (this.f99817k) {
                        cVar.clear();
                        return;
                    }
                    boolean z10 = this.f99815i;
                    if (z10 && this.f99814h.get() != null) {
                        cVar.clear();
                        io.reactivex.internal.util.c cVar2 = this.f99814h;
                        n.a(cVar2, cVar2, vVar);
                        return;
                    }
                    C cPoll = cVar.poll();
                    boolean z11 = cPoll == null;
                    if (z10 && z11) {
                        vVar.onComplete();
                        return;
                    } else {
                        if (z11) {
                            break;
                        }
                        vVar.onNext(cPoll);
                        j10++;
                    }
                }
                if (j10 == j11) {
                    if (this.f99817k) {
                        cVar.clear();
                        return;
                    }
                    if (this.f99815i) {
                        if (this.f99814h.get() != null) {
                            cVar.clear();
                            io.reactivex.internal.util.c cVar3 = this.f99814h;
                            n.a(cVar3, cVar3, vVar);
                            return;
                        } else if (cVar.isEmpty()) {
                            vVar.onComplete();
                            return;
                        }
                    }
                }
                this.f99820n = j10;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (io.reactivex.internal.subscriptions.j.a(this.f99813g)) {
                this.f99817k = true;
                this.f99811e.dispose();
                synchronized (this) {
                    this.f99819m = null;
                }
                if (getAndIncrement() != 0) {
                    this.f99816j.clear();
                }
            }
        }

        void d(Open open) {
            try {
                C cCall = this.f99808b.call();
                io.reactivex.internal.functions.b.g(cCall, "The bufferSupplier returned a null Collection");
                C c10 = cCall;
                org.reactivestreams.u<? extends Close> uVarApply = this.f99810d.apply(open);
                io.reactivex.internal.functions.b.g(uVarApply, "The bufferClose returned a null Publisher");
                org.reactivestreams.u<? extends Close> uVar = uVarApply;
                long j10 = this.f99818l;
                this.f99818l = 1 + j10;
                synchronized (this) {
                    try {
                        Map<Long, C> map = this.f99819m;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j10), c10);
                        b bVar = new b(this, j10);
                        this.f99811e.c(bVar);
                        uVar.subscribe(bVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.internal.subscriptions.j.a(this.f99813g);
                onError(th2);
            }
        }

        void e(C1084a<Open> c1084a) {
            this.f99811e.b(c1084a);
            if (this.f99811e.g() == 0) {
                io.reactivex.internal.subscriptions.j.a(this.f99813g);
                this.f99815i = true;
                c();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99811e.dispose();
            synchronized (this) {
                try {
                    Map<Long, C> map = this.f99819m;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        this.f99816j.offer(it.next());
                    }
                    this.f99819m = null;
                    this.f99815i = true;
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f99814h;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99811e.dispose();
            synchronized (this) {
                this.f99819m = null;
            }
            this.f99815i = true;
            c();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            synchronized (this) {
                try {
                    Map<Long, C> map = this.f99819m;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        it.next().add(t10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this.f99813g, wVar)) {
                C1084a c1084a = new C1084a(this);
                this.f99811e.c(c1084a);
                this.f99809c.subscribe(c1084a);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.a(this.f99812f, j10);
            c();
        }
    }

    /* JADX INFO: compiled from: FlowableBufferBoundary.java */
    static final class b<T, C extends Collection<? super T>> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f99823c = -8498650778633225126L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T, C, ?, ?> f99824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99825b;

        b(a<T, C, ?, ?> aVar, long j10) {
            this.f99824a = aVar;
            this.f99825b = j10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            org.reactivestreams.w wVar = get();
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar != jVar) {
                lazySet(jVar);
                this.f99824a.b(this, this.f99825b);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            org.reactivestreams.w wVar = get();
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar == jVar) {
                io.reactivex.plugins.a.Y(th);
            } else {
                lazySet(jVar);
                this.f99824a.a(this, th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            org.reactivestreams.w wVar = get();
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar != jVar) {
                lazySet(jVar);
                wVar.cancel();
                this.f99824a.b(this, this.f99825b);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    public o(io.reactivex.l<T> lVar, org.reactivestreams.u<? extends Open> uVar, qb.o<? super Open, ? extends org.reactivestreams.u<? extends Close>> oVar, Callable<U> callable) {
        super(lVar);
        this.f99804c = uVar;
        this.f99805d = oVar;
        this.f99803b = callable;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        a aVar = new a(vVar, this.f99804c, this.f99805d, this.f99803b);
        vVar.onSubscribe(aVar);
        this.f98956a.subscribe((io.reactivex.q) aVar);
    }
}