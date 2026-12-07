package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableFromCallable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d1<T> extends io.reactivex.b0<T> implements Callable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends T> f101386a;

    public d1(Callable<? extends T> callable) {
        this.f101386a = callable;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.internal.observers.l lVar = new io.reactivex.internal.observers.l(i0Var);
        i0Var.onSubscribe(lVar);
        if (lVar.isDisposed()) {
            return;
        }
        try {
            T tCall = this.f101386a.call();
            io.reactivex.internal.functions.b.g(tCall, "Callable returned null");
            lVar.b(tCall);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            if (lVar.isDisposed()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                i0Var.onError(th);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        T tCall = this.f101386a.call();
        io.reactivex.internal.functions.b.g(tCall, "The callable returned a null value");
        return tCall;
    }
}