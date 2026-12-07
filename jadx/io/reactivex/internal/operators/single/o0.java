package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: SingleOnErrorReturn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends T> f102907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f102908c;

    /* JADX INFO: compiled from: SingleOnErrorReturn.java */
    final class a implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.n0<? super T> f102909a;

        a(io.reactivex.n0<? super T> n0Var) {
            this.f102909a = n0Var;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            T tApply;
            o0 o0Var = o0.this;
            qb.o<? super Throwable, ? extends T> oVar = o0Var.f102907b;
            if (oVar != null) {
                try {
                    tApply = oVar.apply(th);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f102909a.onError(new CompositeException(th, th2));
                    return;
                }
            } else {
                tApply = o0Var.f102908c;
            }
            if (tApply != null) {
                this.f102909a.onSuccess(tApply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th);
            this.f102909a.onError(nullPointerException);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102909a.onSubscribe(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102909a.onSuccess(t10);
        }
    }

    public o0(io.reactivex.q0<? extends T> q0Var, qb.o<? super Throwable, ? extends T> oVar, T t10) {
        this.f102906a = q0Var;
        this.f102907b = oVar;
        this.f102908c = t10;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102906a.subscribe(new a(n0Var));
    }
}