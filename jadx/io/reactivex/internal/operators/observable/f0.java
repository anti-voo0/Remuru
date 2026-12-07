package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableDefer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f0<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends io.reactivex.g0<? extends T>> f101474a;

    public f0(Callable<? extends io.reactivex.g0<? extends T>> callable) {
        this.f101474a = callable;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        try {
            io.reactivex.g0<? extends T> g0VarCall = this.f101474a.call();
            io.reactivex.internal.functions.b.g(g0VarCall, "null ObservableSource supplied");
            g0VarCall.b(i0Var);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
        }
    }
}