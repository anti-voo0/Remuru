package io.reactivex.internal.operators.observable;

import io.reactivex.internal.operators.observable.z2;

/* JADX INFO: compiled from: ObservableJust.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s1<T> extends io.reactivex.b0<T> implements rb.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f102180a;

    public s1(T t10) {
        this.f102180a = t10;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        z2.a aVar = new z2.a(i0Var, this.f102180a);
        i0Var.onSubscribe(aVar);
        aVar.run();
    }

    @Override // rb.m, java.util.concurrent.Callable
    public T call() {
        return this.f102180a;
    }
}