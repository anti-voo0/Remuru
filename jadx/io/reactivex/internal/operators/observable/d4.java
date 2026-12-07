package io.reactivex.internal.operators.observable;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableToListSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d4<T, U extends Collection<? super T>> extends io.reactivex.k0<U> implements rb.d<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<U> f101422b;

    /* JADX INFO: compiled from: ObservableToListSingle.java */
    static final class a<T, U extends Collection<? super T>> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super U> f101423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        U f101424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101425c;

        a(io.reactivex.n0<? super U> n0Var, U u10) {
            this.f101423a = n0Var;
            this.f101424b = u10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101425c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101425c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            U u10 = this.f101424b;
            this.f101424b = null;
            this.f101423a.onSuccess(u10);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101424b = null;
            this.f101423a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101424b.add(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101425c, cVar)) {
                this.f101425c = cVar;
                this.f101423a.onSubscribe(this);
            }
        }
    }

    public d4(io.reactivex.g0<T> g0Var, int i10) {
        this.f101421a = g0Var;
        this.f101422b = io.reactivex.internal.functions.a.f(i10);
    }

    @Override // rb.d
    public io.reactivex.b0<U> a() {
        return io.reactivex.plugins.a.R(new c4(this.f101421a, this.f101422b));
    }

    @Override // io.reactivex.k0
    public void subscribeActual(io.reactivex.n0<? super U> n0Var) {
        try {
            U uCall = this.f101422b.call();
            io.reactivex.internal.functions.b.g(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f101421a.b(new a(n0Var, uCall));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.l(th, n0Var);
        }
    }

    public d4(io.reactivex.g0<T> g0Var, Callable<U> callable) {
        this.f101421a = g0Var;
        this.f101422b = callable;
    }
}