package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableSamplePublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k3<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f99625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<?> f99626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f99627c;

    /* JADX INFO: compiled from: FlowableSamplePublisher.java */
    static final class a<T> extends c<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99628i = -3029755663834015785L;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicInteger f99629g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f99630h;

        a(org.reactivestreams.v<? super T> vVar, org.reactivestreams.u<?> uVar) {
            super(vVar, uVar);
            this.f99629g = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.k3.c
        void b() {
            this.f99630h = true;
            if (this.f99629g.getAndIncrement() == 0) {
                c();
                this.f99633a.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.k3.c
        void e() {
            if (this.f99629g.getAndIncrement() == 0) {
                do {
                    boolean z10 = this.f99630h;
                    c();
                    if (z10) {
                        this.f99633a.onComplete();
                        return;
                    }
                } while (this.f99629g.decrementAndGet() != 0);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableSamplePublisher.java */
    static final class b<T> extends c<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99631g = -3029755663834015785L;

        b(org.reactivestreams.v<? super T> vVar, org.reactivestreams.u<?> uVar) {
            super(vVar, uVar);
        }

        @Override // io.reactivex.internal.operators.flowable.k3.c
        void b() {
            this.f99633a.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.k3.c
        void e() {
            c();
        }
    }

    /* JADX INFO: compiled from: FlowableSamplePublisher.java */
    static abstract class c<T> extends AtomicReference<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99632f = -3517602651313910099L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.u<?> f99634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicLong f99635c = new AtomicLong();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99636d = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        org.reactivestreams.w f99637e;

        c(org.reactivestreams.v<? super T> vVar, org.reactivestreams.u<?> uVar) {
            this.f99633a = vVar;
            this.f99634b = uVar;
        }

        public void a() {
            this.f99637e.cancel();
            b();
        }

        abstract void b();

        void c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.f99635c.get() != 0) {
                    this.f99633a.onNext(andSet);
                    io.reactivex.internal.util.d.e(this.f99635c, 1L);
                } else {
                    cancel();
                    this.f99633a.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f99636d);
            this.f99637e.cancel();
        }

        public void d(Throwable th) {
            this.f99637e.cancel();
            this.f99633a.onError(th);
        }

        abstract void e();

        void f(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this.f99636d, wVar, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            io.reactivex.internal.subscriptions.j.a(this.f99636d);
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f99636d);
            this.f99633a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            lazySet(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99637e, wVar)) {
                this.f99637e = wVar;
                this.f99633a.onSubscribe(this);
                if (this.f99636d.get() == null) {
                    this.f99634b.subscribe(new d(this));
                    wVar.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99635c, j10);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableSamplePublisher.java */
    static final class d<T> implements io.reactivex.q<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c<T> f99638a;

        d(c<T> cVar) {
            this.f99638a = cVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99638a.a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99638a.d(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            this.f99638a.e();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            this.f99638a.f(wVar);
        }
    }

    public k3(org.reactivestreams.u<T> uVar, org.reactivestreams.u<?> uVar2, boolean z10) {
        this.f99625a = uVar;
        this.f99626b = uVar2;
        this.f99627c = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.subscribers.e eVar = new io.reactivex.subscribers.e(vVar, false);
        if (this.f99627c) {
            this.f99625a.subscribe(new a(eVar, this.f99626b));
        } else {
            this.f99625a.subscribe(new b(eVar, this.f99626b));
        }
    }
}