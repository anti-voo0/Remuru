package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableJust.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x1<T> extends io.reactivex.l<T> implements rb.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f100467a;

    public x1(T t10) {
        this.f100467a = t10;
    }

    @Override // rb.m, java.util.concurrent.Callable
    public T call() {
        return this.f100467a;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        vVar.onSubscribe(new io.reactivex.internal.subscriptions.h(vVar, this.f100467a));
    }
}