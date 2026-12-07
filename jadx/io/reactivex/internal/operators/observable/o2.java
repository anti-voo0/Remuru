package io.reactivex.internal.operators.observable;

import io.reactivex.internal.operators.observable.n2;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableReduceWithSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o2<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<R> f101986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<R, ? super T, R> f101987c;

    public o2(io.reactivex.g0<T> g0Var, Callable<R> callable, qb.c<R, ? super T, R> cVar) {
        this.f101985a = g0Var;
        this.f101986b = callable;
        this.f101987c = cVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        try {
            R rCall = this.f101986b.call();
            io.reactivex.internal.functions.b.g(rCall, "The seedSupplier returned a null value");
            this.f101985a.b(new n2.a(n0Var, this.f101987c, rCall));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.l(th, n0Var);
        }
    }
}