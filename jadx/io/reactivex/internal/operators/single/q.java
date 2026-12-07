package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: SingleDoOnError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super Throwable> f102922b;

    /* JADX INFO: compiled from: SingleDoOnError.java */
    final class a implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.n0<? super T> f102923a;

        a(io.reactivex.n0<? super T> n0Var) {
            this.f102923a = n0Var;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            try {
                q.this.f102922b.accept(th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f102923a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102923a.onSubscribe(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102923a.onSuccess(t10);
        }
    }

    public q(io.reactivex.q0<T> q0Var, qb.g<? super Throwable> gVar) {
        this.f102921a = q0Var;
        this.f102922b = gVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102921a.subscribe(new a(n0Var));
    }
}