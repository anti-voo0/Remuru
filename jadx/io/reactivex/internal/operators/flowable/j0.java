package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableDefer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j0<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends org.reactivestreams.u<? extends T>> f99563a;

    public j0(Callable<? extends org.reactivestreams.u<? extends T>> callable) {
        this.f99563a = callable;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        try {
            org.reactivestreams.u<? extends T> uVarCall = this.f99563a.call();
            io.reactivex.internal.functions.b.g(uVarCall, "The publisher supplied is null");
            uVarCall.subscribe(vVar);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}