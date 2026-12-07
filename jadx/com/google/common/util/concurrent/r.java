package com.google.common.util.concurrent;

import com.google.common.util.concurrent.u0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AbstractTransformFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
abstract class r<I, O, F, T> extends u0.a<O> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z5.b
    @tb.a
    t1<? extends I> f85101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    F f85102b;

    /* JADX INFO: compiled from: AbstractTransformFuture.java */
    private static final class a<I, O> extends r<I, O, x<? super I, ? extends O>, t1<? extends O>> {
        a(t1<? extends I> inputFuture, x<? super I, ? extends O> function) {
            super(inputFuture, function);
        }

        @Override // com.google.common.util.concurrent.r
        void l(Object result) {
            setFuture((t1) result);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.r
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public t1<? extends O> k(x<? super I, ? extends O> function, @d2 I input) throws Exception {
            t1<? extends O> t1VarApply = function.apply(input);
            com.google.common.base.j0.V(t1VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", function);
            return t1VarApply;
        }

        void n(t1<? extends O> result) {
            setFuture(result);
        }
    }

    /* JADX INFO: compiled from: AbstractTransformFuture.java */
    private static final class b<I, O> extends r<I, O, com.google.common.base.t<? super I, ? extends O>, O> {
        b(t1<? extends I> inputFuture, com.google.common.base.t<? super I, ? extends O> function) {
            super(inputFuture, function);
        }

        @Override // com.google.common.util.concurrent.r
        @d2
        Object k(Object function, @d2 Object input) throws Exception {
            return ((com.google.common.base.t) function).apply(input);
        }

        @Override // com.google.common.util.concurrent.r
        void l(@d2 O result) {
            set(result);
        }

        @d2
        O m(com.google.common.base.t<? super I, ? extends O> tVar, @d2 I i10) {
            return (O) tVar.apply(i10);
        }
    }

    r(t1<? extends I> inputFuture, F function) {
        inputFuture.getClass();
        this.f85101a = inputFuture;
        function.getClass();
        this.f85102b = function;
    }

    static <I, O> t1<O> i(t1<I> input, com.google.common.base.t<? super I, ? extends O> function, Executor executor) {
        function.getClass();
        b bVar = new b((t1) input, function);
        input.addListener(bVar, a2.p(executor, bVar));
        return bVar;
    }

    static <I, O> t1<O> j(t1<I> input, x<? super I, ? extends O> function, Executor executor) {
        executor.getClass();
        a aVar = new a((t1) input, function);
        input.addListener(aVar, a2.p(executor, aVar));
        return aVar;
    }

    @Override // com.google.common.util.concurrent.f
    protected final void afterDone() {
        maybePropagateCancellationTo(this.f85101a);
        this.f85101a = null;
        this.f85102b = null;
    }

    @d2
    @y5.g
    abstract T k(F function, @d2 I result) throws Exception;

    @y5.g
    abstract void l(@d2 T result);

    @Override // com.google.common.util.concurrent.f
    @tb.a
    protected String pendingToString() {
        String str;
        t1<? extends I> t1Var = this.f85101a;
        F f10 = this.f85102b;
        String strPendingToString = super.pendingToString();
        if (t1Var != null) {
            str = "inputFuture=[" + t1Var + "], ";
        } else {
            str = "";
        }
        if (f10 == null) {
            if (strPendingToString != null) {
                return androidx.camera.core.k.a(str, strPendingToString);
            }
            return null;
        }
        return str + "function=[" + f10 + "]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        t1<? extends I> t1Var = this.f85101a;
        F f10 = this.f85102b;
        if ((isCancelled() | (t1Var == null)) || (f10 == null)) {
            return;
        }
        this.f85101a = null;
        if (t1Var.isCancelled()) {
            setFuture(t1Var);
            return;
        }
        try {
            try {
                Object objK = k(f10, h1.j(t1Var));
                this.f85102b = null;
                l(objK);
            } catch (Throwable th) {
                try {
                    f2.b(th);
                    setException(th);
                } finally {
                    this.f85102b = null;
                }
            }
        } catch (Error e10) {
            setException(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e11) {
            setException(e11.getCause());
        } catch (Exception e12) {
            setException(e12);
        }
    }
}