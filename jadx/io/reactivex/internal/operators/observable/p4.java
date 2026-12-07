package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObserverResourceWrapper.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p4<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f102051c = -8612022020200669122L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i0<? super T> f102052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.c> f102053b = new AtomicReference<>();

    public p4(io.reactivex.i0<? super T> i0Var) {
        this.f102052a = i0Var;
    }

    public void a(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.disposables.d.e(this, cVar);
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        io.reactivex.internal.disposables.d.a(this.f102053b);
        io.reactivex.internal.disposables.d.a(this);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f102053b.get() == io.reactivex.internal.disposables.d.DISPOSED;
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        dispose();
        this.f102052a.onComplete();
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        dispose();
        this.f102052a.onError(th);
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        this.f102052a.onNext(t10);
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.disposables.d.f(this.f102053b, cVar)) {
            this.f102052a.onSubscribe(this);
        }
    }
}