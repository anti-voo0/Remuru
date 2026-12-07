package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableSampleTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f99672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f99673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f99674e;

    /* JADX INFO: compiled from: FlowableSampleTimed.java */
    static final class a<T> extends c<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f99675j = -7139995637533111443L;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicInteger f99676i;

        a(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            super(vVar, j10, timeUnit, j0Var);
            this.f99676i = new AtomicInteger(1);
        }

        @Override // io.reactivex.internal.operators.flowable.l3.c
        void b() {
            c();
            if (this.f99676i.decrementAndGet() == 0) {
                this.f99679a.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f99676i.incrementAndGet() == 2) {
                c();
                if (this.f99676i.decrementAndGet() == 0) {
                    this.f99679a.onComplete();
                }
            }
        }
    }

    /* JADX INFO: compiled from: FlowableSampleTimed.java */
    static final class b<T> extends c<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99677i = -7139995637533111443L;

        b(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            super(vVar, j10, timeUnit, j0Var);
        }

        @Override // io.reactivex.internal.operators.flowable.l3.c
        void b() {
            this.f99679a.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            c();
        }
    }

    /* JADX INFO: compiled from: FlowableSampleTimed.java */
    static abstract class c<T> extends AtomicReference<T> implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99678h = -3517602651313910099L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f99681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.j0 f99682d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicLong f99683e = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f99684f = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        org.reactivestreams.w f99685g;

        c(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f99679a = vVar;
            this.f99680b = j10;
            this.f99681c = timeUnit;
            this.f99682d = j0Var;
        }

        void a() {
            io.reactivex.internal.disposables.d.a(this.f99684f);
        }

        abstract void b();

        void c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.f99683e.get() != 0) {
                    this.f99679a.onNext(andSet);
                    io.reactivex.internal.util.d.e(this.f99683e, 1L);
                } else {
                    cancel();
                    this.f99679a.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            a();
            this.f99685g.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            a();
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            a();
            this.f99679a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            lazySet(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99685g, wVar)) {
                this.f99685g = wVar;
                this.f99679a.onSubscribe(this);
                io.reactivex.internal.disposables.h hVar = this.f99684f;
                io.reactivex.j0 j0Var = this.f99682d;
                long j10 = this.f99680b;
                io.reactivex.disposables.c cVarH = j0Var.h(this, j10, j10, this.f99681c);
                hVar.getClass();
                io.reactivex.internal.disposables.d.c(hVar, cVarH);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99683e, j10);
            }
        }
    }

    public l3(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, boolean z10) {
        super(lVar);
        this.f99671b = j10;
        this.f99672c = timeUnit;
        this.f99673d = j0Var;
        this.f99674e = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.subscribers.e eVar = new io.reactivex.subscribers.e(vVar, false);
        if (this.f99674e) {
            this.f98956a.subscribe((io.reactivex.q) new a(eVar, this.f99671b, this.f99672c, this.f99673d));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new b(eVar, this.f99671b, this.f99672c, this.f99673d));
        }
    }
}