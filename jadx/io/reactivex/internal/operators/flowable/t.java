package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableCollect.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t<T, U> extends io.reactivex.internal.operators.flowable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends U> f100139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.b<? super U, ? super T> f100140c;

    /* JADX INFO: compiled from: FlowableCollect.java */
    static final class a<T, U> extends io.reactivex.internal.subscriptions.f<U> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final long f100141q = -3589550218733891694L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final qb.b<? super U, ? super T> f100142m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final U f100143n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        org.reactivestreams.w f100144o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f100145p;

        a(org.reactivestreams.v<? super U> vVar, U u10, qb.b<? super U, ? super T> bVar) {
            super(vVar);
            this.f100142m = bVar;
            this.f100143n = u10;
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f100144o.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100145p) {
                return;
            }
            this.f100145p = true;
            d(this.f100143n);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100145p) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100145p = true;
                this.f103328b.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100145p) {
                return;
            }
            try {
                this.f100142m.accept(this.f100143n, t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100144o.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100144o, wVar)) {
                this.f100144o = wVar;
                this.f103328b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public t(io.reactivex.l<T> lVar, Callable<? extends U> callable, qb.b<? super U, ? super T> bVar) {
        super(lVar);
        this.f100139b = callable;
        this.f100140c = bVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        try {
            U uCall = this.f100139b.call();
            io.reactivex.internal.functions.b.g(uCall, "The initial value supplied is null");
            this.f98956a.subscribe((io.reactivex.q) new a(vVar, uCall, this.f100140c));
        } catch (Throwable th) {
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}