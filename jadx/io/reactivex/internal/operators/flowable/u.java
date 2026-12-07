package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableCollectSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u<T, U> extends io.reactivex.k0<U> implements rb.b<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends U> f100212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.b<? super U, ? super T> f100213c;

    /* JADX INFO: compiled from: FlowableCollectSingle.java */
    static final class a<T, U> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super U> f100214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.b<? super U, ? super T> f100215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final U f100216c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f100217d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f100218e;

        a(io.reactivex.n0<? super U> n0Var, U u10, qb.b<? super U, ? super T> bVar) {
            this.f100214a = n0Var;
            this.f100215b = bVar;
            this.f100216c = u10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100217d.cancel();
            this.f100217d = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100217d == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100218e) {
                return;
            }
            this.f100218e = true;
            this.f100217d = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100214a.onSuccess(this.f100216c);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100218e) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100218e = true;
            this.f100217d = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100214a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100218e) {
                return;
            }
            try {
                this.f100215b.accept(this.f100216c, t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100217d.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100217d, wVar)) {
                this.f100217d = wVar;
                this.f100214a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public u(io.reactivex.l<T> lVar, Callable<? extends U> callable, qb.b<? super U, ? super T> bVar) {
        this.f100211a = lVar;
        this.f100212b = callable;
        this.f100213c = bVar;
    }

    @Override // rb.b
    public io.reactivex.l<U> c() {
        return io.reactivex.plugins.a.P(new t(this.f100211a, this.f100212b, this.f100213c));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super U> n0Var) {
        try {
            U uCall = this.f100212b.call();
            io.reactivex.internal.functions.b.g(uCall, "The initialSupplier returned a null value");
            this.f100211a.subscribe((io.reactivex.q) new a(n0Var, uCall, this.f100213c));
        } catch (Throwable th) {
            io.reactivex.internal.disposables.e.l(th, n0Var);
        }
    }
}