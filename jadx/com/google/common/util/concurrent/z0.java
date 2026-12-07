package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ForwardingFluentFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
final class z0<V> extends u0<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t1<V> f85194a;

    z0(t1<V> delegate) {
        delegate.getClass();
        this.f85194a = delegate;
    }

    @Override // com.google.common.util.concurrent.f, com.google.common.util.concurrent.t1
    public void addListener(Runnable listener, Executor executor) {
        this.f85194a.addListener(listener, executor);
    }

    @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return this.f85194a.cancel(mayInterruptIfRunning);
    }

    @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
    @d2
    public V get() throws ExecutionException, InterruptedException {
        return this.f85194a.get();
    }

    @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f85194a.isCancelled();
    }

    @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
    public boolean isDone() {
        return this.f85194a.isDone();
    }

    @Override // com.google.common.util.concurrent.f
    public String toString() {
        return this.f85194a.toString();
    }

    @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
    @d2
    public V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f85194a.get(timeout, unit);
    }
}