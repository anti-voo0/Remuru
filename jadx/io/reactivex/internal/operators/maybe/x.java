package io.reactivex.internal.operators.maybe;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MaybeErrorCallable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends Throwable> f100933a;

    public x(Callable<? extends Throwable> callable) {
        this.f100933a = callable;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        vVar.onSubscribe(io.reactivex.internal.disposables.e.INSTANCE);
        try {
            Throwable thCall = this.f100933a.call();
            io.reactivex.internal.functions.b.g(thCall, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = thCall;
        } catch (Throwable th) {
            th = th;
            io.reactivex.exceptions.a.b(th);
        }
        vVar.onError(th);
    }
}