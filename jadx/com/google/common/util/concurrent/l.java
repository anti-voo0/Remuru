package com.google.common.util.concurrent;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: AbstractListeningExecutorService.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@y5.b
@o0
public abstract class l extends AbstractExecutorService implements x1, AutoCloseable {
    @Override // com.google.common.util.concurrent.x1, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.activity.d1.a(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    @y5.a
    protected final <T> RunnableFuture<T> newTaskFor(Runnable runnable, @d2 T value) {
        return b3.j(runnable, value);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    @y5.a
    protected final <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        return b3.k(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.common.util.concurrent.x1
    @y5.a
    public t1<?> submit(Runnable task) {
        return (t1) super.submit(task);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.common.util.concurrent.x1
    @y5.a
    public <T> t1<T> submit(Runnable task, @d2 T result) {
        return (t1) super.submit(task, (Object) result);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.common.util.concurrent.x1
    @y5.a
    public <T> t1<T> submit(Callable<T> task) {
        return (t1) super.submit((Callable) task);
    }
}