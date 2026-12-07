package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.a3;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableReduceWithSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b3<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f99059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<R> f99060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<R, ? super T, R> f99061c;

    public b3(org.reactivestreams.u<T> uVar, Callable<R> callable, qb.c<R, ? super T, R> cVar) {
        this.f99059a = uVar;
        this.f99060b = callable;
        this.f99061c = cVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        try {
            R rCall = this.f99060b.call();
            io.reactivex.internal.functions.b.g(rCall, "The seedSupplier returned a null value");
            this.f99059a.subscribe(new a3.a(n0Var, this.f99061c, rCall));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.l(th, n0Var);
        }
    }
}