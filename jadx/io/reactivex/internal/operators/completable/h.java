package io.reactivex.internal.operators.completable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: CompletableDefer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends io.reactivex.i> f98834a;

    public h(Callable<? extends io.reactivex.i> callable) {
        this.f98834a = callable;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        try {
            io.reactivex.i iVarCall = this.f98834a.call();
            io.reactivex.internal.functions.b.g(iVarCall, "The completableSupplier returned a null CompletableSource");
            iVarCall.subscribe(fVar);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.g(th, fVar);
        }
    }
}