package io.reactivex.internal.operators.single;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SingleFromCallable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends T> f102817a;

    public d0(Callable<? extends T> callable) {
        this.f102817a = callable;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        io.reactivex.disposables.c cVarF = io.reactivex.disposables.d.f(io.reactivex.internal.functions.a.f98614b);
        n0Var.onSubscribe(cVarF);
        if (cVarF.isDisposed()) {
            return;
        }
        try {
            T tCall = this.f102817a.call();
            io.reactivex.internal.functions.b.g(tCall, "The callable returned a null value");
            if (cVarF.isDisposed()) {
                return;
            }
            n0Var.onSuccess(tCall);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            if (cVarF.isDisposed()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                n0Var.onError(th);
            }
        }
    }
}