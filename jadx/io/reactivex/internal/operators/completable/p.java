package io.reactivex.internal.operators.completable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: CompletableErrorSupplier.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends Throwable> f98921a;

    public p(Callable<? extends Throwable> callable) {
        this.f98921a = callable;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        try {
            Throwable thCall = this.f98921a.call();
            io.reactivex.internal.functions.b.g(thCall, "The error returned is null");
            th = thCall;
        } catch (Throwable th) {
            th = th;
            io.reactivex.exceptions.a.b(th);
        }
        io.reactivex.internal.disposables.e.g(th, fVar);
    }
}