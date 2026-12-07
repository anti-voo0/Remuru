package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k0<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends R> f102875b;

    /* JADX INFO: compiled from: SingleMap.java */
    static final class a<T, R> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super R> f102876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends R> f102877b;

        a(io.reactivex.n0<? super R> n0Var, qb.o<? super T, ? extends R> oVar) {
            this.f102876a = n0Var;
            this.f102877b = oVar;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102876a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102876a.onSubscribe(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                R rApply = this.f102877b.apply(t10);
                io.reactivex.internal.functions.b.g(rApply, "The mapper function returned a null value.");
                this.f102876a.onSuccess(rApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                onError(th);
            }
        }
    }

    public k0(io.reactivex.q0<? extends T> q0Var, qb.o<? super T, ? extends R> oVar) {
        this.f102874a = q0Var;
        this.f102875b = oVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        this.f102874a.subscribe(new a(n0Var, this.f102875b));
    }
}