package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: SingleDoOnEvent.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.b<? super T, ? super Throwable> f102932b;

    /* JADX INFO: compiled from: SingleDoOnEvent.java */
    final class a implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.n0<? super T> f102933a;

        a(io.reactivex.n0<? super T> n0Var) {
            this.f102933a = n0Var;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            try {
                r.this.f102932b.accept(null, th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f102933a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102933a.onSubscribe(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                r.this.f102932b.accept(t10, null);
                this.f102933a.onSuccess(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102933a.onError(th);
            }
        }
    }

    public r(io.reactivex.q0<T> q0Var, qb.b<? super T, ? super Throwable> bVar) {
        this.f102931a = q0Var;
        this.f102932b = bVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102931a.subscribe(new a(n0Var));
    }
}