package io.reactivex.internal.operators.completable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: CompletableToSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends T> f98927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f98928c;

    /* JADX INFO: compiled from: CompletableToSingle.java */
    final class a implements io.reactivex.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.n0<? super T> f98929a;

        a(io.reactivex.n0<? super T> n0Var) {
            this.f98929a = n0Var;
        }

        @Override // io.reactivex.f
        public void onComplete() {
            T tCall;
            q0 q0Var = q0.this;
            Callable<? extends T> callable = q0Var.f98927b;
            if (callable != null) {
                try {
                    tCall = callable.call();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f98929a.onError(th);
                    return;
                }
            } else {
                tCall = q0Var.f98928c;
            }
            if (tCall == null) {
                this.f98929a.onError(new NullPointerException("The value supplied is null"));
            } else {
                this.f98929a.onSuccess(tCall);
            }
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98929a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98929a.onSubscribe(cVar);
        }
    }

    public q0(io.reactivex.i iVar, Callable<? extends T> callable, T t10) {
        this.f98926a = iVar;
        this.f98928c = t10;
        this.f98927b = callable;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f98926a.subscribe(new a(n0Var));
    }
}