package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleJust.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final T f102861a;

    public i0(T t10) {
        this.f102861a = t10;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        n0Var.onSubscribe(io.reactivex.internal.disposables.e.INSTANCE);
        n0Var.onSuccess(this.f102861a);
    }
}