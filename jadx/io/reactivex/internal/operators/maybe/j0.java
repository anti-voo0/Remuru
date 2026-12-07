package io.reactivex.internal.operators.maybe;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MaybeFromCallable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j0<T> extends io.reactivex.s<T> implements Callable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends T> f100774a;

    public j0(Callable<? extends T> callable) {
        this.f100774a = callable;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return this.f100774a.call();
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        io.reactivex.disposables.c cVarF = io.reactivex.disposables.d.f(io.reactivex.internal.functions.a.f98614b);
        vVar.onSubscribe(cVarF);
        if (cVarF.isDisposed()) {
            return;
        }
        try {
            T tCall = this.f100774a.call();
            if (cVarF.isDisposed()) {
                return;
            }
            if (tCall == null) {
                vVar.onComplete();
            } else {
                vVar.onSuccess(tCall);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            if (cVarF.isDisposed()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                vVar.onError(th);
            }
        }
    }
}