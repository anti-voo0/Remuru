package io.reactivex.internal.operators.single;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SingleDefer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends io.reactivex.q0<? extends T>> f102818a;

    public e(Callable<? extends io.reactivex.q0<? extends T>> callable) {
        this.f102818a = callable;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        try {
            io.reactivex.q0<? extends T> q0VarCall = this.f102818a.call();
            io.reactivex.internal.functions.b.g(q0VarCall, "The singleSupplier returned a null SingleSource");
            q0VarCall.subscribe(n0Var);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.l(th, n0Var);
        }
    }
}