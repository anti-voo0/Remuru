package io.reactivex.internal.operators.mixed;

import io.reactivex.a0;
import io.reactivex.n0;
import io.reactivex.v;

/* JADX INFO: compiled from: MaterializeSingleObserver.java */
/* JADX INFO: loaded from: classes7.dex */
@pb.e
public final class i<T> implements n0<T>, v<T>, io.reactivex.f, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final n0<? super a0<T>> f101097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    io.reactivex.disposables.c f101098b;

    public i(n0<? super a0<T>> n0Var) {
        this.f101097a = n0Var;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        this.f101098b.dispose();
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f101098b.isDisposed();
    }

    @Override // io.reactivex.v
    public void onComplete() {
        this.f101097a.onSuccess(a0.a());
    }

    @Override // io.reactivex.n0
    public void onError(Throwable th) {
        this.f101097a.onSuccess(a0.b(th));
    }

    @Override // io.reactivex.n0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.disposables.d.h(this.f101098b, cVar)) {
            this.f101098b = cVar;
            this.f101097a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.n0
    public void onSuccess(T t10) {
        this.f101097a.onSuccess(a0.c(t10));
    }
}