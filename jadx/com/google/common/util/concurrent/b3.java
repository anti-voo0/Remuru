package com.google.common.util.concurrent;

import com.google.common.util.concurrent.u0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: TrustedListenableFutureTask.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
class b3<V> extends u0.a<V> implements RunnableFuture<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.a
    private volatile p1<?> f84815a;

    /* JADX INFO: compiled from: TrustedListenableFutureTask.java */
    private final class a extends p1<t1<V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final w<V> f84816d;

        a(w<V> callable) {
            callable.getClass();
            this.f84816d = callable;
        }

        @Override // com.google.common.util.concurrent.p1
        void a(Throwable error) {
            b3.this.setException(error);
        }

        @Override // com.google.common.util.concurrent.p1
        final boolean d() {
            return b3.this.isDone();
        }

        @Override // com.google.common.util.concurrent.p1
        String f() {
            return this.f84816d.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.p1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(t1<V> result) {
            b3.this.setFuture(result);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.p1
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public t1<V> e() throws Exception {
            t1<V> t1VarCall = this.f84816d.call();
            com.google.common.base.j0.V(t1VarCall, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f84816d);
            return t1VarCall;
        }
    }

    /* JADX INFO: compiled from: TrustedListenableFutureTask.java */
    private final class b extends p1<V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Callable<V> f84818d;

        b(Callable<V> callable) {
            callable.getClass();
            this.f84818d = callable;
        }

        @Override // com.google.common.util.concurrent.p1
        void a(Throwable error) {
            b3.this.setException(error);
        }

        @Override // com.google.common.util.concurrent.p1
        void b(@d2 V result) {
            b3.this.set(result);
        }

        @Override // com.google.common.util.concurrent.p1
        final boolean d() {
            return b3.this.isDone();
        }

        @Override // com.google.common.util.concurrent.p1
        @d2
        V e() throws Exception {
            return this.f84818d.call();
        }

        @Override // com.google.common.util.concurrent.p1
        String f() {
            return this.f84818d.toString();
        }
    }

    b3(w<V> callable) {
        this.f84815a = new a(callable);
    }

    static <V> b3<V> i(w<V> callable) {
        return new b3<>(callable);
    }

    static <V> b3<V> j(Runnable runnable, @d2 V result) {
        return new b3<>(Executors.callable(runnable, result));
    }

    static <V> b3<V> k(Callable<V> callable) {
        return new b3<>(callable);
    }

    @Override // com.google.common.util.concurrent.f
    protected void afterDone() {
        p1<?> p1Var;
        super.afterDone();
        if (wasInterrupted() && (p1Var = this.f84815a) != null) {
            p1Var.c();
        }
        this.f84815a = null;
    }

    @Override // com.google.common.util.concurrent.f
    @tb.a
    protected String pendingToString() {
        p1<?> p1Var = this.f84815a;
        if (p1Var == null) {
            return super.pendingToString();
        }
        return "task=[" + p1Var + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        p1<?> p1Var = this.f84815a;
        if (p1Var != null) {
            p1Var.run();
        }
        this.f84815a = null;
    }

    b3(Callable<V> callable) {
        this.f84815a = new b(callable);
    }
}