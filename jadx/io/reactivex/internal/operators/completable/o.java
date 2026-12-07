package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Throwable f98919a;

    public o(Throwable th) {
        this.f98919a = th;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        io.reactivex.internal.disposables.e.g(this.f98919a, fVar);
    }
}