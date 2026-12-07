package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleNever.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m0 extends io.reactivex.k0<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.reactivex.k0<Object> f102887a = new m0();

    private m0() {
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Object> n0Var) {
        n0Var.onSubscribe(io.reactivex.internal.disposables.e.NEVER);
    }
}