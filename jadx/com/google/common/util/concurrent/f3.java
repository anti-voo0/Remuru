package com.google.common.util.concurrent;

import com.google.common.collect.k6;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: WrappingExecutorService.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
abstract class f3 implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f84865a;

    protected f3(ExecutorService delegate) {
        delegate.getClass();
        this.f84865a = delegate;
    }

    public static /* synthetic */ void a(Callable callable) {
        try {
            callable.call();
        } catch (Exception e10) {
            f2.b(e10);
            com.google.common.base.v0.w(e10);
            throw new RuntimeException(e10);
        }
    }

    private <T> k6<Callable<T>> d(Collection<? extends Callable<T>> tasks) {
        k6.a aVarS = k6.s();
        Iterator<? extends Callable<T>> it = tasks.iterator();
        while (it.hasNext()) {
            aVarS.j(c(it.next()));
        }
        return aVarS.l();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        return this.f84865a.awaitTermination(timeout, unit);
    }

    protected Runnable b(Runnable command) {
        final Callable callableC = c(Executors.callable(command, null));
        return new Runnable() { // from class: com.google.common.util.concurrent.e3
            @Override // java.lang.Runnable
            public final void run() {
                f3.a(callableC);
            }
        };
    }

    protected abstract <T> Callable<T> c(Callable<T> callable);

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.activity.d1.a(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        this.f84865a.execute(b(command));
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException {
        return this.f84865a.invokeAll(d(tasks));
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f84865a.invokeAny(d(collection));
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f84865a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f84865a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f84865a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @y5.a
    public final List<Runnable> shutdownNow() {
        return this.f84865a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> task) {
        ExecutorService executorService = this.f84865a;
        task.getClass();
        return executorService.submit(c(task));
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException {
        return this.f84865a.invokeAll(d(tasks), timeout, unit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f84865a.invokeAny(d(collection), j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable task) {
        return this.f84865a.submit(b(task));
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable task, @d2 T result) {
        return this.f84865a.submit(b(task), result);
    }
}