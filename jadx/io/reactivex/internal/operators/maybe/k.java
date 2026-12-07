package io.reactivex.internal.operators.maybe;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MaybeDefer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends io.reactivex.y<? extends T>> f100786a;

    public k(Callable<? extends io.reactivex.y<? extends T>> callable) {
        this.f100786a = callable;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        try {
            io.reactivex.y<? extends T> yVarCall = this.f100786a.call();
            io.reactivex.internal.functions.b.g(yVarCall, "The maybeSupplier returned a null MaybeSource");
            yVarCall.subscribe(vVar);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.h(th, vVar);
        }
    }
}