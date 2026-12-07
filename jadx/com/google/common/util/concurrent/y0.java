package com.google.common.util.concurrent;

import com.google.common.collect.l5;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ForwardingExecutorService.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public abstract class y0 extends l5 implements ExecutorService, AutoCloseable {
    protected y0() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.l5
    public abstract ExecutorService P4();

    @Override // java.util.concurrent.ExecutorService
    @y5.b
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        return P4().awaitTermination(timeout, unit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.activity.d1.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        P4().execute(command);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException {
        return P4().invokeAll(tasks);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) P4().invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return P4().isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return P4().isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        P4().shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @y5.a
    public List<Runnable> shutdownNow() {
        return P4().shutdownNow();
    }

    public <T> Future<T> submit(Callable<T> task) {
        return P4().submit(task);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException {
        return P4().invokeAll(tasks, timeout, unit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) P4().invokeAny(collection, j10, timeUnit);
    }

    public Future<?> submit(Runnable task) {
        return P4().submit(task);
    }

    public <T> Future<T> submit(Runnable task, @d2 T result) {
        return P4().submit(task, result);
    }
}