package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeMaterialize.java */
/* JADX INFO: loaded from: classes7.dex */
@pb.e
public final class w0<T> extends io.reactivex.k0<io.reactivex.a0<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.s<T> f100932a;

    public w0(io.reactivex.s<T> sVar) {
        this.f100932a = sVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super io.reactivex.a0<T>> n0Var) {
        this.f100932a.subscribe(new io.reactivex.internal.operators.mixed.i(n0Var));
    }
}