package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleDoOnSuccess.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f102962b;

    /* JADX INFO: compiled from: SingleDoOnSuccess.java */
    final class a implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102963a;

        a(io.reactivex.n0<? super T> n0Var) {
            this.f102963a = n0Var;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102963a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102963a.onSubscribe(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                t.this.f102962b.accept(t10);
                this.f102963a.onSuccess(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102963a.onError(th);
            }
        }
    }

    public t(io.reactivex.q0<T> q0Var, qb.g<? super T> gVar) {
        this.f102961a = q0Var;
        this.f102962b = gVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102961a.subscribe(new a(n0Var));
    }
}