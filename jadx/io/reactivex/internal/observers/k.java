package io.reactivex.internal.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.n0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ConsumerSingleObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T> extends AtomicReference<io.reactivex.disposables.c> implements n0<T>, io.reactivex.disposables.c, io.reactivex.observers.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f98679c = -7012088219455310787L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final qb.g<? super T> f98680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super Throwable> f98681b;

    public k(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2) {
        this.f98680a = gVar;
        this.f98681b = gVar2;
    }

    @Override // io.reactivex.observers.g
    public boolean a() {
        return this.f98681b != io.reactivex.internal.functions.a.f98618f;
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
        lazySet(io.reactivex.internal.disposables.d.DISPOSED);
        try {
            this.f98681b.accept(th);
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
        lazySet(io.reactivex.internal.disposables.d.DISPOSED);
        try {
            this.f98680a.accept(t10);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
        }
    }
}