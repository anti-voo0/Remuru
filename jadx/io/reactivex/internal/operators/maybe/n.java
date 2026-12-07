package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeDelaySubscriptionOtherPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n<T, U> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<U> f100831b;

    /* JADX INFO: compiled from: MaybeDelaySubscriptionOtherPublisher.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f100832b = 706635022205076709L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100833a;

        a(io.reactivex.v<? super T> vVar) {
            this.f100833a = vVar;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100833a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100833a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100833a.onSuccess(t10);
        }
    }

    /* JADX INFO: compiled from: MaybeDelaySubscriptionOtherPublisher.java */
    static final class b<T> implements io.reactivex.q<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T> f100834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.y<T> f100835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f100836c;

        b(io.reactivex.v<? super T> vVar, io.reactivex.y<T> yVar) {
            this.f100834a = new a<>(vVar);
            this.f100835b = yVar;
        }

        void a() {
            io.reactivex.y<T> yVar = this.f100835b;
            this.f100835b = null;
            yVar.subscribe(this.f100834a);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100836c.cancel();
            this.f100836c = io.reactivex.internal.subscriptions.j.CANCELLED;
            io.reactivex.internal.disposables.d.a(this.f100834a);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f100834a.get());
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            org.reactivestreams.w wVar = this.f100836c;
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar != jVar) {
                this.f100836c = jVar;
                a();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            org.reactivestreams.w wVar = this.f100836c;
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar == jVar) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100836c = jVar;
                this.f100834a.f100833a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            org.reactivestreams.w wVar = this.f100836c;
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar != jVar) {
                wVar.cancel();
                this.f100836c = jVar;
                a();
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100836c, wVar)) {
                this.f100836c = wVar;
                this.f100834a.f100833a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public n(io.reactivex.y<T> yVar, org.reactivestreams.u<U> uVar) {
        super(yVar);
        this.f100831b = uVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100831b.subscribe(new b(vVar, this.f100599a));
    }
}