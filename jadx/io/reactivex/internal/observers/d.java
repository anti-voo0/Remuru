package io.reactivex.internal.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.n0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: BiConsumerSingleObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> extends AtomicReference<io.reactivex.disposables.c> implements n0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f98663b = 4943102778943297569L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final qb.b<? super T, ? super Throwable> f98664a;

    public d(qb.b<? super T, ? super Throwable> bVar) {
        this.f98664a = bVar;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        io.reactivex.internal.disposables.d.a(this);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return get() == io.reactivex.internal.disposables.d.DISPOSED;
    }

    @Override // io.reactivex.n0
    public void onError(Throwable th) {
        try {
            lazySet(io.reactivex.internal.disposables.d.DISPOSED);
            this.f98664a.accept(null, th);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.n0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.disposables.d.f(this, cVar);
    }

    @Override // io.reactivex.n0
    public void onSuccess(T t10) {
        try {
            lazySet(io.reactivex.internal.disposables.d.DISPOSED);
            this.f98664a.accept(t10, null);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
        }
    }
}