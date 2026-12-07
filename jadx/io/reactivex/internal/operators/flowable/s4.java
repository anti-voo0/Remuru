package io.reactivex.internal.operators.flowable;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableToListSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s4<T, U extends Collection<? super T>> extends io.reactivex.k0<U> implements rb.b<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<U> f100135b;

    /* JADX INFO: compiled from: FlowableToListSingle.java */
    static final class a<T, U extends Collection<? super T>> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super U> f100136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f100137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        U f100138c;

        a(io.reactivex.n0<? super U> n0Var, U u10) {
            this.f100136a = n0Var;
            this.f100138c = u10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100137b.cancel();
            this.f100137b = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100137b == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100137b = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100136a.onSuccess(this.f100138c);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100138c = null;
            this.f100137b = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100136a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100138c.add(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100137b, wVar)) {
                this.f100137b = wVar;
                this.f100136a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public s4(io.reactivex.l<T> lVar) {
        this(lVar, io.reactivex.internal.util.b.INSTANCE);
    }

    @Override // rb.b
    public io.reactivex.l<U> c() {
        return io.reactivex.plugins.a.P(new r4(this.f100134a, this.f100135b));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super U> n0Var) {
        try {
            U uCall = this.f100135b.call();
            io.reactivex.internal.functions.b.g(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f100134a.subscribe((io.reactivex.q) new a(n0Var, uCall));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.l(th, n0Var);
        }
    }

    public s4(io.reactivex.l<T> lVar, Callable<U> callable) {
        this.f100134a = lVar;
        this.f100135b = callable;
    }
}