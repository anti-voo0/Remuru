package io.reactivex.internal.operators.observable;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableFromFuture.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e1<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Future<? extends T> f101452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f101453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f101454c;

    public e1(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        this.f101452a = future;
        this.f101453b = j10;
        this.f101454c = timeUnit;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.internal.observers.l lVar = new io.reactivex.internal.observers.l(i0Var);
        i0Var.onSubscribe(lVar);
        if (lVar.isDisposed()) {
            return;
        }
        try {
            TimeUnit timeUnit = this.f101454c;
            T t10 = timeUnit != null ? this.f101452a.get(this.f101453b, timeUnit) : this.f101452a.get();
            io.reactivex.internal.functions.b.g(t10, "Future returned null");
            lVar.b(t10);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            if (lVar.isDisposed()) {
                return;
            }
            i0Var.onError(th);
        }
    }
}