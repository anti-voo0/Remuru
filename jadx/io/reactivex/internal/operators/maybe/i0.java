package io.reactivex.internal.operators.maybe;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MaybeFromAction.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i0<T> extends io.reactivex.s<T> implements Callable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final qb.a f100764a;

    public i0(qb.a aVar) {
        this.f100764a = aVar;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        this.f100764a.run();
        return null;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        io.reactivex.disposables.c cVarF = io.reactivex.disposables.d.f(io.reactivex.internal.functions.a.f98614b);
        vVar.onSubscribe(cVarF);
        if (cVarF.isDisposed()) {
            return;
        }
        try {
            this.f100764a.run();
            if (cVarF.isDisposed()) {
                return;
            }
            vVar.onComplete();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            if (cVarF.isDisposed()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                vVar.onError(th);
            }
        }
    }
}