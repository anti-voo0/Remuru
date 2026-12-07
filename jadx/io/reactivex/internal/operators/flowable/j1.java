package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FlowableFromFuture.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j1<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Future<? extends T> f99564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f99566c;

    public j1(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        this.f99564a = future;
        this.f99565b = j10;
        this.f99566c = timeUnit;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.internal.subscriptions.f fVar = new io.reactivex.internal.subscriptions.f(vVar);
        vVar.onSubscribe(fVar);
        try {
            TimeUnit timeUnit = this.f99566c;
            T t10 = timeUnit != null ? this.f99564a.get(this.f99565b, timeUnit) : this.f99564a.get();
            if (t10 == null) {
                vVar.onError(new NullPointerException("The future returned null"));
            } else {
                fVar.d(t10);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            if (fVar.g()) {
                return;
            }
            vVar.onError(th);
        }
    }
}