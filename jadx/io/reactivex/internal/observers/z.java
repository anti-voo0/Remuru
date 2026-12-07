package io.reactivex.internal.observers;

import io.reactivex.n0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ResumeSingleObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z<T> implements n0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.c> f98745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n0<? super T> f98746b;

    public z(AtomicReference<io.reactivex.disposables.c> atomicReference, n0<? super T> n0Var) {
        this.f98745a = atomicReference;
        this.f98746b = n0Var;
    }

    @Override // io.reactivex.n0
    public void onError(Throwable th) {
        this.f98746b.onError(th);
    }

    @Override // io.reactivex.n0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.disposables.d.c(this.f98745a, cVar);
    }

    @Override // io.reactivex.n0
    public void onSuccess(T t10) {
        this.f98746b.onSuccess(t10);
    }
}