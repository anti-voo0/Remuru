package com.google.common.util.concurrent;

import com.google.common.collect.l5;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ForwardingFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
public abstract class a1<V> extends l5 implements Future<V> {

    /* JADX INFO: compiled from: ForwardingFuture.java */
    public static abstract class a<V> extends a1<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Future<V> f84793a;

        protected a(Future<V> delegate) {
            delegate.getClass();
            this.f84793a = delegate;
        }

        @Override // com.google.common.util.concurrent.a1, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return this.f84793a;
        }

        @Override // com.google.common.util.concurrent.a1
        protected final Future<V> P4() {
            return this.f84793a;
        }
    }

    protected a1() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.l5
    public abstract Future<? extends V> P4();

    @Override // java.util.concurrent.Future
    @y5.a
    public boolean cancel(boolean mayInterruptIfRunning) {
        return P4().cancel(mayInterruptIfRunning);
    }

    @Override // java.util.concurrent.Future
    @d2
    @y5.a
    public V get() throws ExecutionException, InterruptedException {
        return P4().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return P4().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return P4().isDone();
    }

    @Override // java.util.concurrent.Future
    @d2
    @y5.a
    public V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        return P4().get(timeout, unit);
    }
}