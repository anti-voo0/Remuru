package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableWindowBoundary.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w4<T, B> extends io.reactivex.internal.operators.flowable.a<T, io.reactivex.l<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<B> f100420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f100421c;

    /* JADX INFO: compiled from: FlowableWindowBoundary.java */
    static final class a<T, B> extends io.reactivex.subscribers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, B> f100422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f100423c;

        a(b<T, B> bVar) {
            this.f100422b = bVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100423c) {
                return;
            }
            this.f100423c = true;
            this.f100422b.b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100423c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100423c = true;
                this.f100422b.c(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(B b10) {
            if (this.f100423c) {
                return;
            }
            this.f100422b.d();
        }
    }

    /* JADX INFO: compiled from: FlowableWindowBoundary.java */
    static final class b<T, B> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f100424m = 2233020065421370272L;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final Object f100425n = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super io.reactivex.l<T>> f100426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f100427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a<T, B> f100428c = new a<>(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f100429d = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicInteger f100430e = new AtomicInteger(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.queue.a<Object> f100431f = new io.reactivex.internal.queue.a<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final io.reactivex.internal.util.c f100432g = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicBoolean f100433h = new AtomicBoolean();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicLong f100434i = new AtomicLong();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f100435j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        io.reactivex.processors.h<T> f100436k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f100437l;

        b(org.reactivestreams.v<? super io.reactivex.l<T>> vVar, int i10) {
            this.f100426a = vVar;
            this.f100427b = i10;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super io.reactivex.l<T>> vVar = this.f100426a;
            io.reactivex.internal.queue.a<Object> aVar = this.f100431f;
            io.reactivex.internal.util.c cVar = this.f100432g;
            long j10 = this.f100437l;
            int iAddAndGet = 1;
            while (this.f100430e.get() != 0) {
                io.reactivex.processors.h<T> hVar = this.f100436k;
                boolean z10 = this.f100435j;
                if (z10 && cVar.get() != null) {
                    aVar.clear();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar);
                    if (hVar != null) {
                        this.f100436k = null;
                        hVar.onError(thC);
                    }
                    vVar.onError(thC);
                    return;
                }
                Object objPoll = aVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    cVar.getClass();
                    Throwable thC2 = io.reactivex.internal.util.k.c(cVar);
                    if (thC2 == null) {
                        if (hVar != null) {
                            this.f100436k = null;
                            hVar.onComplete();
                        }
                        vVar.onComplete();
                        return;
                    }
                    if (hVar != null) {
                        this.f100436k = null;
                        hVar.onError(thC2);
                    }
                    vVar.onError(thC2);
                    return;
                }
                if (z11) {
                    this.f100437l = j10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != f100425n) {
                    hVar.onNext((T) objPoll);
                } else {
                    if (hVar != null) {
                        this.f100436k = null;
                        hVar.onComplete();
                    }
                    if (!this.f100433h.get()) {
                        io.reactivex.processors.h<T> hVarL = io.reactivex.processors.h.l(this.f100427b, this);
                        this.f100436k = hVarL;
                        this.f100430e.getAndIncrement();
                        if (j10 != this.f100434i.get()) {
                            j10++;
                            vVar.onNext(hVarL);
                        } else {
                            io.reactivex.internal.subscriptions.j.a(this.f100429d);
                            this.f100428c.dispose();
                            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Could not deliver a window due to lack of requests");
                            cVar.getClass();
                            io.reactivex.internal.util.k.a(cVar, missingBackpressureException);
                            this.f100435j = true;
                        }
                    }
                }
            }
            aVar.clear();
            this.f100436k = null;
        }

        void b() {
            io.reactivex.internal.subscriptions.j.a(this.f100429d);
            this.f100435j = true;
            a();
        }

        void c(Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f100429d);
            io.reactivex.internal.util.c cVar = this.f100432g;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100435j = true;
                a();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100433h.compareAndSet(false, true)) {
                this.f100428c.dispose();
                if (this.f100430e.decrementAndGet() == 0) {
                    io.reactivex.internal.subscriptions.j.a(this.f100429d);
                }
            }
        }

        void d() {
            this.f100431f.offer(f100425n);
            a();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100428c.dispose();
            this.f100435j = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100428c.dispose();
            io.reactivex.internal.util.c cVar = this.f100432g;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100435j = true;
                a();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100431f.offer(t10);
            a();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this.f100429d, wVar, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.a(this.f100434i, j10);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f100430e.decrementAndGet() == 0) {
                io.reactivex.internal.subscriptions.j.a(this.f100429d);
            }
        }
    }

    public w4(io.reactivex.l<T> lVar, org.reactivestreams.u<B> uVar, int i10) {
        super(lVar);
        this.f100420b = uVar;
        this.f100421c = i10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super io.reactivex.l<T>> vVar) {
        b bVar = new b(vVar, this.f100421c);
        vVar.onSubscribe(bVar);
        bVar.d();
        this.f100420b.subscribe(bVar.f100428c);
        this.f98956a.subscribe((io.reactivex.q) bVar);
    }
}