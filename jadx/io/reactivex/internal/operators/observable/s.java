package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableCollect.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s<T, U> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends U> f102164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.b<? super U, ? super T> f102165c;

    /* JADX INFO: compiled from: ObservableCollect.java */
    static final class a<T, U> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super U> f102166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.b<? super U, ? super T> f102167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final U f102168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f102169d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f102170e;

        a(io.reactivex.i0<? super U> i0Var, U u10, qb.b<? super U, ? super T> bVar) {
            this.f102166a = i0Var;
            this.f102167b = bVar;
            this.f102168c = u10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102169d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102169d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102170e) {
                return;
            }
            this.f102170e = true;
            this.f102166a.onNext(this.f102168c);
            this.f102166a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102170e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102170e = true;
                this.f102166a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102170e) {
                return;
            }
            try {
                this.f102167b.accept(this.f102168c, t10);
            } catch (Throwable th) {
                this.f102169d.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102169d, cVar)) {
                this.f102169d = cVar;
                this.f102166a.onSubscribe(this);
            }
        }
    }

    public s(io.reactivex.g0<T> g0Var, Callable<? extends U> callable, qb.b<? super U, ? super T> bVar) {
        super(g0Var);
        this.f102164b = callable;
        this.f102165c = bVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super U> i0Var) {
        try {
            U uCall = this.f102164b.call();
            io.reactivex.internal.functions.b.g(uCall, "The initialSupplier returned a null value");
            this.f101221a.b(new a(i0Var, uCall, this.f102165c));
        } catch (Throwable th) {
            io.reactivex.internal.disposables.e.k(th, i0Var);
        }
    }
}