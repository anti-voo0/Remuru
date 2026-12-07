package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeJust.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t0<T> extends io.reactivex.s<T> implements rb.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final T f100900a;

    public t0(T t10) {
        this.f100900a = t10;
    }

    @Override // rb.m, java.util.concurrent.Callable
    public T call() {
        return this.f100900a;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        vVar.onSubscribe(io.reactivex.internal.disposables.e.INSTANCE);
        vVar.onSuccess(this.f100900a);
    }
}