package io.reactivex.internal.observers;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CallbackCompletableObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c, qb.g<Throwable>, io.reactivex.observers.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f98676c = -4361286194466301354L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final qb.g<? super Throwable> f98677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f98678b;

    public j(qb.a aVar) {
        this.f98677a = this;
        this.f98678b = aVar;
    }

    @Override // io.reactivex.observers.g
    public boolean a() {
        return this.f98677a != this;
    }

    @Override // qb.g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void accept(Throwable th) {
        io.reactivex.plugins.a.Y(new OnErrorNotImplementedException(th));
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        io.reactivex.internal.disposables.d.a(this);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return get() == io.reactivex.internal.disposables.d.DISPOSED;
    }

    @Override // io.reactivex.f
    public void onComplete() {
        try {
            this.f98678b.run();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
        }
        lazySet(io.reactivex.internal.disposables.d.DISPOSED);
    }

    @Override // io.reactivex.f
    public void onError(Throwable th) {
        try {
            this.f98677a.accept(th);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(th2);
        }
        lazySet(io.reactivex.internal.disposables.d.DISPOSED);
    }

    @Override // io.reactivex.f
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.disposables.d.f(this, cVar);
    }

    public j(qb.g<? super Throwable> gVar, qb.a aVar) {
        this.f98677a = gVar;
        this.f98678b = aVar;
    }
}