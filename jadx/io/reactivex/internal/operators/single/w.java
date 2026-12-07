package io.reactivex.internal.operators.single;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SingleError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends Throwable> f102987a;

    public w(Callable<? extends Throwable> callable) {
        this.f102987a = callable;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        try {
            Throwable thCall = this.f102987a.call();
            io.reactivex.internal.functions.b.g(thCall, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = thCall;
        } catch (Throwable th) {
            th = th;
            io.reactivex.exceptions.a.b(th);
        }
        io.reactivex.internal.disposables.e.l(th, n0Var);
    }
}