package io.reactivex.internal.observers;

import androidx.compose.animation.core.a2;
import io.reactivex.n0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FutureSingleObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r<T> extends CountDownLatch implements n0<T>, Future<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f98705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f98706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.c> f98707c;

    public r() {
        super(1);
        this.f98707c = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        io.reactivex.disposables.c cVar;
        io.reactivex.internal.disposables.d dVar;
        do {
            cVar = this.f98707c.get();
            if (cVar == this || cVar == (dVar = io.reactivex.internal.disposables.d.DISPOSED)) {
                return false;
            }
        } while (!a2.a(this.f98707c, cVar, dVar));
        if (cVar != null) {
            cVar.dispose();
        }
        countDown();
        return true;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            io.reactivex.internal.util.e.b();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.f98706b;
        if (th == null) {
            return this.f98705a;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return io.reactivex.internal.disposables.d.b(this.f98707c.get());
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return isDone();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // io.reactivex.n0
    public void onError(Throwable th) {
        io.reactivex.disposables.c cVar;
        do {
            cVar = this.f98707c.get();
            if (cVar == io.reactivex.internal.disposables.d.DISPOSED) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f98706b = th;
        } while (!a2.a(this.f98707c, cVar, this));
        countDown();
    }

    @Override // io.reactivex.n0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.disposables.d.f(this.f98707c, cVar);
    }

    @Override // io.reactivex.n0
    public void onSuccess(T t10) {
        io.reactivex.disposables.c cVar = this.f98707c.get();
        if (cVar == io.reactivex.internal.disposables.d.DISPOSED) {
            return;
        }
        this.f98705a = t10;
        a2.a(this.f98707c, cVar, this);
        countDown();
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (getCount() != 0) {
            io.reactivex.internal.util.e.b();
            if (!await(j10, timeUnit)) {
                throw new TimeoutException(io.reactivex.internal.util.k.e(j10, timeUnit));
            }
        }
        if (!isCancelled()) {
            Throwable th = this.f98706b;
            if (th == null) {
                return this.f98705a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}