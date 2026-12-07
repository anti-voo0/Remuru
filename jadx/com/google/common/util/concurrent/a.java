package com.google.common.util.concurrent;

import com.google.common.util.concurrent.u0;
import java.lang.Throwable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AbstractCatchingFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
abstract class a<V, X extends Throwable, F, T> extends u0.a<V> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z5.b
    @tb.a
    t1<? extends V> f84787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    Class<X> f84788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.b
    @tb.a
    F f84789c;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractCatchingFuture.java */
    private static final class C0902a<V, X extends Throwable> extends a<V, X, x<? super X, ? extends V>, t1<? extends V>> {
        C0902a(t1<? extends V> input, Class<X> exceptionType, x<? super X, ? extends V> fallback) {
            super(input, exceptionType, fallback);
        }

        @Override // com.google.common.util.concurrent.a
        void l(Object result) {
            setFuture((t1) result);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public t1<? extends V> k(x<? super X, ? extends V> fallback, X cause) throws Exception {
            t1<? extends V> t1VarApply = fallback.apply(cause);
            com.google.common.base.j0.V(t1VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", fallback);
            return t1VarApply;
        }

        void n(t1<? extends V> result) {
            setFuture(result);
        }
    }

    /* JADX INFO: compiled from: AbstractCatchingFuture.java */
    private static final class b<V, X extends Throwable> extends a<V, X, com.google.common.base.t<? super X, ? extends V>, V> {
        b(t1<? extends V> input, Class<X> exceptionType, com.google.common.base.t<? super X, ? extends V> fallback) {
            super(input, exceptionType, fallback);
        }

        @Override // com.google.common.util.concurrent.a
        @d2
        Object k(Object fallback, Throwable cause) throws Exception {
            return ((com.google.common.base.t) fallback).apply(cause);
        }

        @Override // com.google.common.util.concurrent.a
        void l(@d2 V result) {
            set(result);
        }

        @d2
        V m(com.google.common.base.t<? super X, ? extends V> tVar, X x10) throws Exception {
            return (V) tVar.apply(x10);
        }
    }

    a(t1<? extends V> inputFuture, Class<X> exceptionType, F fallback) {
        inputFuture.getClass();
        this.f84787a = inputFuture;
        exceptionType.getClass();
        this.f84788b = exceptionType;
        fallback.getClass();
        this.f84789c = fallback;
    }

    static <V, X extends Throwable> t1<V> i(t1<? extends V> input, Class<X> exceptionType, com.google.common.base.t<? super X, ? extends V> fallback, Executor executor) {
        b bVar = new b((t1) input, (Class) exceptionType, fallback);
        input.addListener(bVar, a2.p(executor, bVar));
        return bVar;
    }

    static <X extends Throwable, V> t1<V> j(t1<? extends V> input, Class<X> exceptionType, x<? super X, ? extends V> fallback, Executor executor) {
        C0902a c0902a = new C0902a((t1) input, (Class) exceptionType, fallback);
        input.addListener(c0902a, a2.p(executor, c0902a));
        return c0902a;
    }

    @Override // com.google.common.util.concurrent.f
    protected final void afterDone() {
        maybePropagateCancellationTo(this.f84787a);
        this.f84787a = null;
        this.f84788b = null;
        this.f84789c = null;
    }

    @d2
    @y5.g
    abstract T k(F fallback, X throwable) throws Exception;

    @y5.g
    abstract void l(@d2 T result);

    @Override // com.google.common.util.concurrent.f
    @tb.a
    protected String pendingToString() {
        String str;
        t1<? extends V> t1Var = this.f84787a;
        Class<X> cls = this.f84788b;
        F f10 = this.f84789c;
        String strPendingToString = super.pendingToString();
        if (t1Var != null) {
            str = "inputFuture=[" + t1Var + "], ";
        } else {
            str = "";
        }
        if (cls == null || f10 == null) {
            if (strPendingToString != null) {
                return androidx.camera.core.k.a(str, strPendingToString);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + f10 + "]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [F, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        t1<? extends V> t1Var = this.f84787a;
        Class<X> cls = this.f84788b;
        F f10 = this.f84789c;
        if (((f10 == null) || ((t1Var == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        ?? r32 = (Class<X>) null;
        this.f84787a = null;
        try {
            th = t1Var instanceof com.google.common.util.concurrent.internal.a ? com.google.common.util.concurrent.internal.b.a((com.google.common.util.concurrent.internal.a) t1Var) : null;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + t1Var.getClass() + " threw " + e10.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        Object objJ = th == null ? h1.j(t1Var) : null;
        if (th == null) {
            set(objJ);
            return;
        }
        if (!cls.isInstance(th)) {
            setFuture(t1Var);
            return;
        }
        try {
            Object objK = k(f10, th);
            this.f84788b = null;
            this.f84789c = null;
            l(objK);
        } catch (Throwable th2) {
            try {
                f2.b(th2);
                setException(th2);
            } finally {
                this.f84788b = null;
                this.f84789c = null;
            }
        }
    }
}