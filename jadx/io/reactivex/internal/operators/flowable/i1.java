package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableFromCallable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i1<T> extends io.reactivex.l<T> implements Callable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends T> f99518a;

    public i1(Callable<? extends T> callable) {
        this.f99518a = callable;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        T tCall = this.f99518a.call();
        io.reactivex.internal.functions.b.g(tCall, "The callable returned a null value");
        return tCall;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.internal.subscriptions.f fVar = new io.reactivex.internal.subscriptions.f(vVar);
        vVar.onSubscribe(fVar);
        try {
            T tCall = this.f99518a.call();
            io.reactivex.internal.functions.b.g(tCall, "The callable returned a null value");
            fVar.d(tCall);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            if (fVar.g()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                vVar.onError(th);
            }
        }
    }
}