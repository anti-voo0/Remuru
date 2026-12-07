package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableFromRunnable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f98946a;

    public u(Runnable runnable) {
        this.f98946a = runnable;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        io.reactivex.disposables.c cVarF = io.reactivex.disposables.d.f(io.reactivex.internal.functions.a.f98614b);
        fVar.onSubscribe(cVarF);
        try {
            this.f98946a.run();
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