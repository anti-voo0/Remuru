package io.reactivex.internal.observers;

import io.reactivex.n0;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: BlockingMultiObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T> extends CountDownLatch implements n0<T>, io.reactivex.f, io.reactivex.v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f98669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f98670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.disposables.c f98671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f98672d;

    public h() {
        super(1);
    }

    public boolean a(long j10, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.e.b();
                if (!await(j10, timeUnit)) {
                    f();
                    return false;
                }
            } catch (InterruptedException e10) {
                f();
                throw io.reactivex.internal.util.k.f(e10);
            }
        }
        Throwable th = this.f98670b;
        if (th == null) {
            return true;
        }
        throw io.reactivex.internal.util.k.f(th);
    }

    public T b() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.e.b();
                await();
            } catch (InterruptedException e10) {
                f();
                throw io.reactivex.internal.util.k.f(e10);
            }
        }
        Throwable th = this.f98670b;
        if (th == null) {
            return this.f98669a;
        }
        throw io.reactivex.internal.util.k.f(th);
    }

    public T c(T t10) {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.e.b();
                await();
            } catch (InterruptedException e10) {
                f();
                throw io.reactivex.internal.util.k.f(e10);
            }
        }
        Throwable th = this.f98670b;
        if (th != null) {
            throw io.reactivex.internal.util.k.f(th);
        }
        T t11 = this.f98669a;
        return t11 != null ? t11 : t10;
    }

    public Throwable d() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.e.b();
                await();
            } catch (InterruptedException e10) {
                f();
                return e10;
            }
        }
        return this.f98670b;
    }

    public Throwable e(long j10, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.e.b();
                if (!await(j10, timeUnit)) {
                    f();
                    throw io.reactivex.internal.util.k.f(new TimeoutException(io.reactivex.internal.util.k.e(j10, timeUnit)));
                }
            } catch (InterruptedException e10) {
                f();
                throw io.reactivex.internal.util.k.f(e10);
            }
        }
        return this.f98670b;
    }

    void f() {
        this.f98672d = true;
        io.reactivex.disposables.c cVar = this.f98671c;
        if (cVar != null) {
            cVar.dispose();
        }
    }

    @Override // io.reactivex.f
    public void onComplete() {
        countDown();
    }

    @Override // io.reactivex.n0
    public void onError(Throwable th) {
        this.f98670b = th;
        countDown();
    }

    @Override // io.reactivex.n0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        this.f98671c = cVar;
        if (this.f98672d) {
            cVar.dispose();
        }
    }

    @Override // io.reactivex.n0
    public void onSuccess(T t10) {
        this.f98669a = t10;
        countDown();
    }
}