package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableReduceSeedSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n2<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final R f101916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<R, ? super T, R> f101917c;

    /* JADX INFO: compiled from: ObservableReduceSeedSingle.java */
    static final class a<T, R> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super R> f101918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<R, ? super T, R> f101919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        R f101920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f101921d;

        a(io.reactivex.n0<? super R> n0Var, qb.c<R, ? super T, R> cVar, R r10) {
            this.f101918a = n0Var;
            this.f101920c = r10;
            this.f101919b = cVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101921d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101921d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            R r10 = this.f101920c;
            if (r10 != null) {
                this.f101920c = null;
                this.f101918a.onSuccess(r10);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101920c == null) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101920c = null;
                this.f101918a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            R r10 = this.f101920c;
            if (r10 != null) {
                try {
                    R rApply = this.f101919b.apply(r10, t10);
                    io.reactivex.internal.functions.b.g(rApply, "The reducer returned a null value");
                    this.f101920c = rApply;
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f101921d.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101921d, cVar)) {
                this.f101921d = cVar;
                this.f101918a.onSubscribe(this);
            }
        }
    }

    public n2(io.reactivex.g0<T> g0Var, R r10, qb.c<R, ? super T, R> cVar) {
        this.f101915a = g0Var;
        this.f101916b = r10;
        this.f101917c = cVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        this.f101915a.b(new a(n0Var, this.f101917c, this.f101916b));
    }
}