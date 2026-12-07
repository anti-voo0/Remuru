package io.reactivex.internal.schedulers;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AbstractDirectTask.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class a extends AtomicReference<Future<?>> implements io.reactivex.disposables.c, io.reactivex.schedulers.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f103060c = 1811839108042568751L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final FutureTask<Void> f103061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final FutureTask<Void> f103062e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Runnable f103063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Thread f103064b;

    static {
        Runnable runnable = io.reactivex.internal.functions.a.f98614b;
        f103061d = new FutureTask<>(runnable, null);
        f103062e = new FutureTask<>(runnable, null);
    }

    a(Runnable runnable) {
        this.f103063a = runnable;
    }

    @Override // io.reactivex.schedulers.a
    public Runnable a() {
        return this.f103063a;
    }

    public final void b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f103061d) {
                return;
            }
            if (future2 == f103062e) {
                future.cancel(this.f103064b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f103061d || future == (futureTask = f103062e) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f103064b != Thread.currentThread());
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        Future<?> future = get();
        return future == f103061d || future == f103062e;
    }
}