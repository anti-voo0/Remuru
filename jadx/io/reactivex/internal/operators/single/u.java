package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: SingleDoOnTerminate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f102971b;

    /* JADX INFO: compiled from: SingleDoOnTerminate.java */
    final class a implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102972a;

        a(io.reactivex.n0<? super T> n0Var) {
            this.f102972a = n0Var;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            try {
                u.this.f102971b.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f102972a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102972a.onSubscribe(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                u.this.f102971b.run();
                this.f102972a.onSuccess(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102972a.onError(th);
            }
        }
    }

    public u(io.reactivex.q0<T> q0Var, qb.a aVar) {
        this.f102970a = q0Var;
        this.f102971b = aVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102970a.subscribe(new a(n0Var));
    }
}