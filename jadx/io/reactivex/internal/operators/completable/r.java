package io.reactivex.internal.operators.completable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: CompletableFromCallable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<?> f98931a;

    public r(Callable<?> callable) {
        this.f98931a = callable;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        io.reactivex.disposables.c cVarF = io.reactivex.disposables.d.f(io.reactivex.internal.functions.a.f98614b);
        fVar.onSubscribe(cVarF);
        try {
            this.f98931a.call();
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