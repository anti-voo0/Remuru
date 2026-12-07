package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableCollectSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t<T, U> extends io.reactivex.k0<U> implements rb.d<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f102210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends U> f102211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.b<? super U, ? super T> f102212c;

    /* JADX INFO: compiled from: ObservableCollectSingle.java */
    static final class a<T, U> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super U> f102213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.b<? super U, ? super T> f102214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final U f102215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f102216d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f102217e;

        a(io.reactivex.n0<? super U> n0Var, U u10, qb.b<? super U, ? super T> bVar) {
            this.f102213a = n0Var;
            this.f102214b = bVar;
            this.f102215c = u10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102216d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102216d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102217e) {
                return;
            }
            this.f102217e = true;
            this.f102213a.onSuccess(this.f102215c);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102217e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102217e = true;
                this.f102213a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102217e) {
                return;
            }
            try {
                this.f102214b.accept(this.f102215c, t10);
            } catch (Throwable th) {
                this.f102216d.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102216d, cVar)) {
                this.f102216d = cVar;
                this.f102213a.onSubscribe(this);
            }
        }
    }

    public t(io.reactivex.g0<T> g0Var, Callable<? extends U> callable, qb.b<? super U, ? super T> bVar) {
        this.f102210a = g0Var;
        this.f102211b = callable;
        this.f102212c = bVar;
    }

    @Override // rb.d
    public io.reactivex.b0<U> a() {
        return io.reactivex.plugins.a.R(new s(this.f102210a, this.f102211b, this.f102212c));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super U> n0Var) {
        try {
            U uCall = this.f102211b.call();
            io.reactivex.internal.functions.b.g(uCall, "The initialSupplier returned a null value");
            this.f102210a.b(new a(n0Var, uCall, this.f102212c));
        } catch (Throwable th) {
            io.reactivex.internal.disposables.e.l(th, n0Var);
        }
    }
}