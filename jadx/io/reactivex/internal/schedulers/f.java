package io.reactivex.internal.schedulers;

import androidx.compose.animation.core.a2;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: InstantPeriodicTask.java */
/* JADX INFO: loaded from: classes7.dex */
final class f implements Callable<Void>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final FutureTask<Void> f103114f = new FutureTask<>(io.reactivex.internal.functions.a.f98614b, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f103115a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ExecutorService f103118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Thread f103119e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<Future<?>> f103117c = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<Future<?>> f103116b = new AtomicReference<>();

    f(Runnable runnable, ExecutorService executorService) {
        this.f103115a = runnable;
        this.f103118d = executorService;
    }

    public Void a() throws Exception {
        this.f103119e = Thread.currentThread();
        try {
            this.f103115a.run();
            c(this.f103118d.submit(this));
            this.f103119e = null;
        } catch (Throwable th) {
            this.f103119e = null;
            io.reactivex.plugins.a.Y(th);
        }
        return null;
    }

    void b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f103117c.get();
            if (future2 == f103114f) {
                future.cancel(this.f103119e != Thread.currentThread());
                return;
            }
        } while (!a2.a(this.f103117c, future2, future));
    }

    void c(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f103116b.get();
            if (future2 == f103114f) {
                future.cancel(this.f103119e != Thread.currentThread());
                return;
            }
        } while (!a2.a(this.f103116b, future2, future));
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        a();
        return null;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        AtomicReference<Future<?>> atomicReference = this.f103117c;
        FutureTask<Void> futureTask = f103114f;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.f103119e != Thread.currentThread());
        }
        Future<?> andSet2 = this.f103116b.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.f103119e != Thread.currentThread());
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f103117c.get() == f103114f;
    }
}