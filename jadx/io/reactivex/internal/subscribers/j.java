package io.reactivex.internal.subscribers;

import androidx.compose.animation.core.a2;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: FutureSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j<T> extends CountDownLatch implements io.reactivex.q<T>, Future<T>, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f103246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f103247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<w> f103248c;

    public j() {
        super(1);
        this.f103248c = new AtomicReference<>();
    }

    @Override // org.reactivestreams.w
    public void cancel() {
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
        Throwable th = this.f103247b;
        if (th == null) {
            return this.f103246a;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f103248c.get() == io.reactivex.internal.subscriptions.j.CANCELLED;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        w wVar;
        if (this.f103246a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            wVar = this.f103248c.get();
            if (wVar == this || wVar == io.reactivex.internal.subscriptions.j.CANCELLED) {
                return;
            }
        } while (!a2.a(this.f103248c, wVar, this));
        countDown();
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        w wVar;
        do {
            wVar = this.f103248c.get();
            if (wVar == this || wVar == io.reactivex.internal.subscriptions.j.CANCELLED) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f103247b = th;
        } while (!a2.a(this.f103248c, wVar, this));
        countDown();
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        if (this.f103246a == null) {
            this.f103246a = t10;
        } else {
            this.f103248c.get().cancel();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        io.reactivex.internal.subscriptions.j.i(this.f103248c, wVar, Long.MAX_VALUE);
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        w wVar;
        io.reactivex.internal.subscriptions.j jVar;
        do {
            wVar = this.f103248c.get();
            if (wVar == this || wVar == (jVar = io.reactivex.internal.subscriptions.j.CANCELLED)) {
                return false;
            }
        } while (!a2.a(this.f103248c, wVar, jVar));
        if (wVar != null) {
            wVar.cancel();
        }
        countDown();
        return true;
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
            Throwable th = this.f103247b;
            if (th == null) {
                return this.f103246a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}