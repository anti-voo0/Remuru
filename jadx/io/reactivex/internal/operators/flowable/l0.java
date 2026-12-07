package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableDelaySubscriptionOther.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l0<T, U> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f99644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<U> f99645b;

    /* JADX INFO: compiled from: FlowableDelaySubscriptionOther.java */
    static final class a<T> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99646e = 2259811067697317255L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.u<? extends T> f99648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a<T>.C1083a f99649c = new C1083a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99650d = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableDelaySubscriptionOther.java */
        final class C1083a extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f99651b = -3892798459447644106L;

            C1083a() {
            }

            @Override // org.reactivestreams.v
            public void onComplete() {
                if (get() != io.reactivex.internal.subscriptions.j.CANCELLED) {
                    a.this.a();
                }
            }

            @Override // org.reactivestreams.v
            public void onError(Throwable th) {
                if (get() != io.reactivex.internal.subscriptions.j.CANCELLED) {
                    a.this.f99647a.onError(th);
                } else {
                    io.reactivex.plugins.a.Y(th);
                }
            }

            @Override // org.reactivestreams.v
            public void onNext(Object obj) {
                org.reactivestreams.w wVar = get();
                io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
                if (wVar != jVar) {
                    lazySet(jVar);
                    wVar.cancel();
                    a.this.a();
                }
            }

            @Override // io.reactivex.q, org.reactivestreams.v
            public void onSubscribe(org.reactivestreams.w wVar) {
                if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
                    wVar.request(Long.MAX_VALUE);
                }
            }
        }

        a(org.reactivestreams.v<? super T> vVar, org.reactivestreams.u<? extends T> uVar) {
            this.f99647a = vVar;
            this.f99648b = uVar;
        }

        void a() {
            this.f99648b.subscribe(this);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f99649c);
            io.reactivex.internal.subscriptions.j.a(this.f99650d);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99647a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99647a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99647a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f99650d, this, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.subscriptions.j.b(this.f99650d, this, j10);
            }
        }
    }

    public l0(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<U> uVar2) {
        this.f99644a = uVar;
        this.f99645b = uVar2;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar, this.f99644a);
        vVar.onSubscribe(aVar);
        this.f99645b.subscribe(aVar.f99649c);
    }
}