package io.reactivex.internal.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.i0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ForEachWhileObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<T> extends AtomicReference<io.reactivex.disposables.c> implements i0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f98697e = -4403180040475402120L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final qb.r<? super T> f98698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super Throwable> f98699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.a f98700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f98701d;

    public p(qb.r<? super T> rVar, qb.g<? super Throwable> gVar, qb.a aVar) {
        this.f98698a = rVar;
        this.f98699b = gVar;
        this.f98700c = aVar;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        io.reactivex.internal.disposables.d.a(this);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return io.reactivex.internal.disposables.d.b(get());
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        if (this.f98701d) {
            return;
        }
        this.f98701d = true;
        try {
            this.f98700c.run();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        if (this.f98701d) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f98701d = true;
        try {
            this.f98699b.accept(th);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        if (this.f98701d) {
            return;
        }
        try {
            if (this.f98698a.test(t10)) {
                return;
            }
            io.reactivex.internal.disposables.d.a(this);
            onComplete();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.d.a(this);
            onError(th);
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.disposables.d.f(this, cVar);
    }
}