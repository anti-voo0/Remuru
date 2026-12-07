package io.reactivex.internal.operators.maybe;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MaybeFromFuture.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l0<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Future<? extends T> f100811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f100813c;

    public l0(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        this.f100811a = future;
        this.f100812b = j10;
        this.f100813c = timeUnit;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        io.reactivex.disposables.c cVarF = io.reactivex.disposables.d.f(io.reactivex.internal.functions.a.f98614b);
        vVar.onSubscribe(cVarF);
        if (cVarF.isDisposed()) {
            return;
        }
        try {
            long j10 = this.f100812b;
            T t10 = j10 <= 0 ? this.f100811a.get() : this.f100811a.get(j10, this.f100813c);
            if (cVarF.isDisposed()) {
                return;
            }
            if (t10 == null) {
                vVar.onComplete();
            } else {
                vVar.onSuccess(t10);
            }
        } catch (Throwable th) {
            th = th;
            if (th instanceof ExecutionException) {
                th = th.getCause();
            }
            io.reactivex.exceptions.a.b(th);
            if (cVarF.isDisposed()) {
                return;
            }
            vVar.onError(th);
        }
    }
}