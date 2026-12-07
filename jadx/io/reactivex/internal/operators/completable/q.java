package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableFromAction.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final qb.a f98925a;

    public q(qb.a aVar) {
        this.f98925a = aVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        io.reactivex.disposables.c cVarF = io.reactivex.disposables.d.f(io.reactivex.internal.functions.a.f98614b);
        fVar.onSubscribe(cVarF);
        try {
            this.f98925a.run();
            if (cVarF.isDisposed()) {
                return;
            }
            fVar.onComplete();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            if (cVarF.isDisposed()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                fVar.onError(th);
            }
        }
    }
}