package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y0<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends Throwable> f100521a;

    public y0(Callable<? extends Throwable> callable) {
        this.f100521a = callable;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        try {
            Throwable thCall = this.f100521a.call();
            io.reactivex.internal.functions.b.g(thCall, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = thCall;
        } catch (Throwable th) {
            th = th;
            io.reactivex.exceptions.a.b(th);
        }
        io.reactivex.internal.subscriptions.g.b(th, vVar);
    }
}