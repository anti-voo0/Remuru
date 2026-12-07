package io.reactivex.internal.observers;

import io.reactivex.i0;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BlockingBaseObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e<T> extends CountDownLatch implements i0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f98665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f98666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.disposables.c f98667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f98668d;

    public e() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.e.b();
                await();
            } catch (InterruptedException e10) {
                dispose();
                throw io.reactivex.internal.util.k.f(e10);
            }
        }
        Throwable th = this.f98666b;
        if (th == null) {
            return this.f98665a;
        }
        throw io.reactivex.internal.util.k.f(th);
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        this.f98668d = true;
        io.reactivex.disposables.c cVar = this.f98667c;
        if (cVar != null) {
            cVar.dispose();
        }
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return this.f98668d;
    }

    @Override // io.reactivex.i0
    public final void onComplete() {
        countDown();
    }

    @Override // io.reactivex.i0
    public final void onSubscribe(io.reactivex.disposables.c cVar) {
        this.f98667c = cVar;
        if (this.f98668d) {
            cVar.dispose();
        }
    }
}