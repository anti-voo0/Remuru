package com.google.common.util.concurrent;

import com.google.common.util.concurrent.e2;
import com.google.common.util.concurrent.f;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: FluentFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@y5.f("Use FluentFuture.from(Futures.immediate*Future) or SettableFuture")
@com.google.common.annotations.b(emulated = true)
public abstract class u0<V> extends m1<V> {

    /* JADX INFO: compiled from: FluentFuture.java */
    static abstract class a<V> extends u0<V> implements f.i<V> {
        a() {
        }

        @Override // com.google.common.util.concurrent.f, com.google.common.util.concurrent.t1
        public final void addListener(Runnable listener, Executor executor) {
            super.addListener(listener, executor);
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        @y5.a
        public final boolean cancel(boolean mayInterruptIfRunning) {
            return super.cancel(mayInterruptIfRunning);
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        @d2
        @y5.a
        public final V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        @d2
        @y5.a
        public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j10, timeUnit);
        }
    }

    u0() {
    }

    @Deprecated
    public static <V> u0<V> d(u0<V> future) {
        future.getClass();
        return future;
    }

    public static <V> u0<V> e(t1<V> future) {
        return future instanceof u0 ? (u0) future : new z0(future);
    }

    public final void a(e1<? super V> callback, Executor executor) {
        h1.c(this, callback, executor);
    }

    @com.google.common.annotations.d
    @e2.a("AVAILABLE but requires exceptionType to be Throwable.class")
    public final <X extends Throwable> u0<V> b(Class<X> exceptionType, com.google.common.base.t<? super X, ? extends V> fallback, Executor executor) {
        return (u0) com.google.common.util.concurrent.a.i(this, exceptionType, fallback, executor);
    }

    @com.google.common.annotations.d
    @e2.a("AVAILABLE but requires exceptionType to be Throwable.class")
    public final <X extends Throwable> u0<V> c(Class<X> exceptionType, x<? super X, ? extends V> fallback, Executor executor) {
        return (u0) com.google.common.util.concurrent.a.j(this, exceptionType, fallback, executor);
    }

    public final <T> u0<T> f(com.google.common.base.t<? super V, T> function, Executor executor) {
        return (u0) r.i(this, function, executor);
    }

    public final <T> u0<T> g(x<? super V, T> function, Executor executor) {
        return (u0) r.j(this, function, executor);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public final u0<V> h(long timeout, TimeUnit unit, ScheduledExecutorService scheduledExecutor) {
        return (u0) (isDone() ? this : a3.l(this, timeout, unit, scheduledExecutor));
    }
}