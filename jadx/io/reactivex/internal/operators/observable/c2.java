package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableNever.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c2 extends io.reactivex.b0<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.reactivex.b0<Object> f101345a = new c2();

    private c2() {
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super Object> i0Var) {
        i0Var.onSubscribe(io.reactivex.internal.disposables.e.NEVER);
    }
}