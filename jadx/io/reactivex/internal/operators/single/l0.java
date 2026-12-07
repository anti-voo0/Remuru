package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleMaterialize.java */
/* JADX INFO: loaded from: classes7.dex */
@pb.e
public final class l0<T> extends io.reactivex.k0<io.reactivex.a0<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.k0<T> f102881a;

    public l0(io.reactivex.k0<T> k0Var) {
        this.f102881a = k0Var;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super io.reactivex.a0<T>> n0Var) {
        this.f102881a.subscribe(new io.reactivex.internal.operators.mixed.i(n0Var));
    }
}