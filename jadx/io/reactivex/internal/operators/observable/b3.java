package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableScanSeed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b3<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<R, ? super T, R> f101315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<R> f101316c;

    /* JADX INFO: compiled from: ObservableScanSeed.java */
    static final class a<T, R> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<R, ? super T, R> f101318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        R f101319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f101320d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f101321e;

        a(io.reactivex.i0<? super R> i0Var, qb.c<R, ? super T, R> cVar, R r10) {
            this.f101317a = i0Var;
            this.f101318b = cVar;
            this.f101319c = r10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101320d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101320d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101321e) {
                return;
            }
            this.f101321e = true;
            this.f101317a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101321e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101321e = true;
                this.f101317a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101321e) {
                return;
            }
            try {
                R rApply = this.f101318b.apply(this.f101319c, t10);
                io.reactivex.internal.functions.b.g(rApply, "The accumulator returned a null value");
                this.f101319c = rApply;
                this.f101317a.onNext(rApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101320d.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101320d, cVar)) {
                this.f101320d = cVar;
                this.f101317a.onSubscribe(this);
                this.f101317a.onNext(this.f101319c);
            }
        }
    }

    public b3(io.reactivex.g0<T> g0Var, Callable<R> callable, qb.c<R, ? super T, R> cVar) {
        super(g0Var);
        this.f101315b = cVar;
        this.f101316c = callable;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super R> i0Var) {
        try {
            R rCall = this.f101316c.call();
            io.reactivex.internal.functions.b.g(rCall, "The seed supplied is null");
            this.f101221a.b(new a(i0Var, this.f101315b, rCall));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
        }
    }
}