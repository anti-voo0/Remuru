package com.google.common.util.concurrent;

import com.google.common.collect.g6;
import com.google.common.util.concurrent.u;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: CombinedFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
final class l0<V> extends u<Object, V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @z5.b
    @tb.a
    private l0<V>.c<?> f84995i;

    /* JADX INFO: compiled from: CombinedFuture.java */
    private final class a extends l0<V>.c<t1<V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final w<V> f84996f;

        a(w<V> callable, Executor listenerExecutor) {
            super(listenerExecutor);
            callable.getClass();
            this.f84996f = callable;
        }

        @Override // com.google.common.util.concurrent.p1
        String f() {
            return this.f84996f.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.p1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public t1<V> e() throws Exception {
            t1<V> t1VarCall = this.f84996f.call();
            com.google.common.base.j0.V(t1VarCall, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f84996f);
            return t1VarCall;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.l0.c
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(t1<V> value) {
            l0.this.setFuture(value);
        }
    }

    /* JADX INFO: compiled from: CombinedFuture.java */
    private final class b extends l0<V>.c<V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Callable<V> f84998f;

        b(Callable<V> callable, Executor listenerExecutor) {
            super(listenerExecutor);
            callable.getClass();
            this.f84998f = callable;
        }

        @Override // com.google.common.util.concurrent.p1
        @d2
        V e() throws Exception {
            return this.f84998f.call();
        }

        @Override // com.google.common.util.concurrent.p1
        String f() {
            return this.f84998f.toString();
        }

        @Override // com.google.common.util.concurrent.l0.c
        void i(@d2 V value) {
            l0.this.set(value);
        }
    }

    /* JADX INFO: compiled from: CombinedFuture.java */
    private abstract class c<T> extends p1<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Executor f85000d;

        c(Executor listenerExecutor) {
            listenerExecutor.getClass();
            this.f85000d = listenerExecutor;
        }

        @Override // com.google.common.util.concurrent.p1
        final void a(Throwable error) {
            l0.this.f84995i = null;
            if (error instanceof ExecutionException) {
                l0.this.setException(((ExecutionException) error).getCause());
            } else if (error instanceof CancellationException) {
                l0.this.cancel(false);
            } else {
                l0.this.setException(error);
            }
        }

        @Override // com.google.common.util.concurrent.p1
        final void b(@d2 T result) {
            l0.this.f84995i = null;
            i(result);
        }

        @Override // com.google.common.util.concurrent.p1
        final boolean d() {
            return l0.this.isDone();
        }

        final void h() {
            try {
                this.f85000d.execute(this);
            } catch (RejectedExecutionException e10) {
                l0.this.setException(e10);
            }
        }

        abstract void i(@d2 T value);
    }

    l0(g6<? extends t1<?>> futures, boolean allMustSucceed, Executor listenerExecutor, w<V> callable) {
        super(futures, allMustSucceed, false);
        this.f84995i = new a(callable, listenerExecutor);
        p();
    }

    @Override // com.google.common.util.concurrent.f
    protected void interruptTask() {
        l0<V>.c<?> cVar = this.f84995i;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // com.google.common.util.concurrent.u
    void k(int index, @tb.a Object returnValue) {
    }

    @Override // com.google.common.util.concurrent.u
    void n() {
        l0<V>.c<?> cVar = this.f84995i;
        if (cVar != null) {
            cVar.h();
        }
    }

    @Override // com.google.common.util.concurrent.u
    void t(u.a reason) {
        super.t(reason);
        if (reason == u.a.OUTPUT_FUTURE_DONE) {
            this.f84995i = null;
        }
    }

    l0(g6<? extends t1<?>> futures, boolean allMustSucceed, Executor listenerExecutor, Callable<V> callable) {
        super(futures, allMustSucceed, false);
        this.f84995i = new b(callable, listenerExecutor);
        p();
    }
}