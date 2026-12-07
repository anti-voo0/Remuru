package io.reactivex.internal.operators.observable;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableToList.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c4<T, U extends Collection<? super T>> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<U> f101365b;

    /* JADX INFO: compiled from: ObservableToList.java */
    static final class a<T, U extends Collection<? super T>> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super U> f101366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f101367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        U f101368c;

        a(io.reactivex.i0<? super U> i0Var, U u10) {
            this.f101366a = i0Var;
            this.f101368c = u10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101367b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101367b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            U u10 = this.f101368c;
            this.f101368c = null;
            this.f101366a.onNext(u10);
            this.f101366a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101368c = null;
            this.f101366a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101368c.add(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101367b, cVar)) {
                this.f101367b = cVar;
                this.f101366a.onSubscribe(this);
            }
        }
    }

    public c4(io.reactivex.g0<T> g0Var, int i10) {
        super(g0Var);
        this.f101365b = io.reactivex.internal.functions.a.f(i10);
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super U> i0Var) {
        try {
            U uCall = this.f101365b.call();
            io.reactivex.internal.functions.b.g(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f101221a.b(new a(i0Var, uCall));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
        }
    }

    public c4(io.reactivex.g0<T> g0Var, Callable<U> callable) {
        super(g0Var);
        this.f101365b = callable;
    }
}