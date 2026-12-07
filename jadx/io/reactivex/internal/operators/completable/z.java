package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableMaterialize.java */
/* JADX INFO: loaded from: classes7.dex */
@pb.e
public final class z<T> extends io.reactivex.k0<io.reactivex.a0<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.c f98955a;

    public z(io.reactivex.c cVar) {
        this.f98955a = cVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super io.reactivex.a0<T>> n0Var) {
        this.f98955a.subscribe(new io.reactivex.internal.operators.mixed.i(n0Var));
    }
}