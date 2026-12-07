package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleFromUnsafeSource.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102837a;

    public f0(io.reactivex.q0<T> q0Var) {
        this.f102837a = q0Var;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102837a.subscribe(n0Var);
    }
}