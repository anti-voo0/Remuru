package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableWindowBoundarySupplier.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y4<T, B> extends io.reactivex.internal.operators.flowable.a<T, io.reactivex.l<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends org.reactivestreams.u<B>> f100540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f100541c;

    /* JADX INFO: compiled from: FlowableWindowBoundarySupplier.java */
    static final class a<T, B> extends io.reactivex.subscribers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, B> f100542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f100543c;

        a(b<T, B> bVar) {
            this.f100542b = bVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100543c) {
                return;
            }
            this.f100543c = true;
            this.f100542b.c();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100543c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100543c = true;
                this.f100542b.d(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(B b10) {
            if (this.f100543c) {
                return;
            }
            this.f100543c = true;
            dispose();
            this.f100542b.e(this);
        }
    }

    /* JADX INFO: compiled from: FlowableWindowBoundarySupplier.java */
    static final class b<T, B> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f100544n = 2233020065421370272L;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final a<Object, Object> f100545o = new a<>(null);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final Object f100546p = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super io.reactivex.l<T>> f100547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f100548b;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Callable<? extends org.reactivestreams.u<B>> f100554h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        org.reactivestreams.w f100556j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f100557k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        io.reactivex.processors.h<T> f100558l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f100559m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<a<T, B>> f100549c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f100550d = new AtomicInteger(1);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.queue.a<Object> f100551e = new io.reactivex.internal.queue.a<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.c f100552f = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicBoolean f100553g = new AtomicBoolean();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicLong f100555i = new AtomicLong();

        b(org.reactivestreams.v<? super io.reactivex.l<T>> vVar, int i10, Callable<? extends org.reactivestreams.u<B>> callable) {
            this.f100547a = vVar;
            this.f100548b = i10;
            this.f100554h = callable;
        }

        void a() {
            AtomicReference<a<T, B>> atomicReference = this.f100549c;
            a<Object, Object> aVar = f100545o;
            a<T, B> andSet = atomicReference.getAndSet((a<T, B>) aVar);
            if (andSet == null || andSet == aVar) {
                return;
            }
            andSet.dispose();
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super io.reactivex.l<T>> vVar = this.f100547a;
            io.reactivex.internal.queue.a<Object> aVar = this.f100551e;
            io.reactivex.internal.util.c cVar = this.f100552f;
            long j10 = this.f100559m;
            int iAddAndGet = 1;
            while (this.f100550d.get() != 0) {
                io.reactivex.processors.h<T> hVar = this.f100558l;
                boolean z10 = this.f100557k;
                if (z10 && cVar.get() != null) {
                    aVar.clear();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar);
                    if (hVar != null) {
                        this.f100558l = null;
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
                            this.f100558l = null;
                            hVar.onComplete();
                        }
                        vVar.onComplete();
                        return;
                    }
                    if (hVar != null) {
                        this.f100558l = null;
                        hVar.onError(thC2);
                    }
                    vVar.onError(thC2);
                    return;
                }
                if (z11) {
                    this.f100559m = j10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != f100546p) {
                    hVar.onNext((T) objPoll);
                } else {
                    if (hVar != null) {
                        this.f100558l = null;
                        hVar.onComplete();
                    }
                    if (!this.f100553g.get()) {
                        if (j10 != this.f100555i.get()) {
                            io.reactivex.processors.h<T> hVarL = io.reactivex.processors.h.l(this.f100548b, this);
                            this.f100558l = hVarL;
                            this.f100550d.getAndIncrement();
                            try {
                                org.reactivestreams.u<B> uVarCall = this.f100554h.call();
                                io.reactivex.internal.functions.b.g(uVarCall, "The other Callable returned a null Publisher");
                                org.reactivestreams.u<B> uVar = uVarCall;
                                a aVar2 = new a(this);
                                if (androidx.compose.animation.core.a2.a(this.f100549c, null, aVar2)) {
                                    uVar.subscribe(aVar2);
                                    j10++;
                                    vVar.onNext(hVarL);
                                }
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                cVar.getClass();
                                io.reactivex.internal.util.k.a(cVar, th);
                                this.f100557k = true;
                            }
                        } else {
                            this.f100556j.cancel();
                            a();
                            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Could not deliver a window due to lack of requests");
                            cVar.getClass();
                            io.reactivex.internal.util.k.a(cVar, missingBackpressureException);
                            this.f100557k = true;
                        }
                    }
                }
            }
            aVar.clear();
            this.f100558l = null;
        }

        void c() {
            this.f100556j.cancel();
            this.f100557k = true;
            b();
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100553g.compareAndSet(false, true)) {
                a();
                if (this.f100550d.decrementAndGet() == 0) {
                    this.f100556j.cancel();
                }
            }
        }

        void d(Throwable th) {
            this.f100556j.cancel();
            io.reactivex.internal.util.c cVar = this.f100552f;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100557k = true;
                b();
            }
        }

        void e(a<T, B> aVar) {
            androidx.compose.animation.core.a2.a(this.f100549c, aVar, null);
            this.f100551e.offer(f100546p);
            b();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            a();
            this.f100557k = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            a();
            io.reactivex.internal.util.c cVar = this.f100552f;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100557k = true;
                b();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100551e.offer(t10);
            b();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100556j, wVar)) {
                this.f100556j = wVar;
                this.f100547a.onSubscribe(this);
                this.f100551e.offer(f100546p);
                b();
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.a(this.f100555i, j10);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f100550d.decrementAndGet() == 0) {
                this.f100556j.cancel();
            }
        }
    }

    public y4(io.reactivex.l<T> lVar, Callable<? extends org.reactivestreams.u<B>> callable, int i10) {
        super(lVar);
        this.f100540b = callable;
        this.f100541c = i10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super io.reactivex.l<T>> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f100541c, this.f100540b));
    }
}