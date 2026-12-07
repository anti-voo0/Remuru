package com.google.common.util.concurrent;

import com.google.common.base.b0;
import com.google.common.collect.k6;
import com.google.common.util.concurrent.e2;
import com.google.common.util.concurrent.f;
import com.google.common.util.concurrent.k0;
import com.google.common.util.concurrent.o1;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b(emulated = true)
public final class h1 extends n1 {

    /* JADX INFO: Add missing generic type declarations: [O] */
    /* JADX INFO: compiled from: Futures.java */
    class a<O> implements Future<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Future f84873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.t f84874b;

        a(final Future val$input, final com.google.common.base.t val$function) {
            this.f84873a = val$input;
            this.f84874b = val$function;
        }

        private O a(I i10) throws ExecutionException {
            try {
                return (O) this.f84874b.apply(i10);
            } catch (Throwable th) {
                throw new ExecutionException(th);
            }
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean mayInterruptIfRunning) {
            return this.f84873a.cancel(mayInterruptIfRunning);
        }

        @Override // java.util.concurrent.Future
        public O get() throws ExecutionException, InterruptedException {
            return a(this.f84873a.get());
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f84873a.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f84873a.isDone();
        }

        @Override // java.util.concurrent.Future
        public O get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
            return a(this.f84873a.get(timeout, unit));
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    private static final class b<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future<V> f84875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e1<? super V> f84876b;

        b(Future<V> future, e1<? super V> callback) {
            this.f84875a = future;
            this.f84876b = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Future<V> future = this.f84875a;
            if ((future instanceof com.google.common.util.concurrent.internal.a) && (thA = com.google.common.util.concurrent.internal.b.a((com.google.common.util.concurrent.internal.a) future)) != null) {
                this.f84876b.onFailure(thA);
                return;
            }
            try {
                this.f84876b.onSuccess(h1.j(this.f84875a));
            } catch (ExecutionException e10) {
                this.f84876b.onFailure(e10.getCause());
            } catch (Throwable th) {
                this.f84876b.onFailure(th);
            }
        }

        public String toString() {
            b0.b bVarC = com.google.common.base.b0.c(this);
            bVarC.s(this.f84876b);
            return bVarC.toString();
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    @com.google.common.annotations.b
    public static final class c<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f84877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k6<t1<? extends V>> f84878b;

        /* JADX INFO: compiled from: Futures.java */
        class a implements Callable<Void> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f84879a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f84880b;

            a(final c this$0, final Runnable val$combiner) {
                this.f84879a = val$combiner;
                this.f84880b = this$0;
            }

            @tb.a
            public Void a() throws Exception {
                this.f84879a.run();
                return null;
            }

            @Override // java.util.concurrent.Callable
            @tb.a
            public /* bridge */ /* synthetic */ Void call() throws Exception {
                a();
                return null;
            }
        }

        /* synthetic */ c(boolean z10, k6 k6Var, a aVar) {
            this(z10, k6Var);
        }

        public <C> t1<C> a(Callable<C> combiner, Executor executor) {
            return new l0(this.f84878b, this.f84877a, executor, combiner);
        }

        public <C> t1<C> b(w<C> combiner, Executor executor) {
            return new l0(this.f84878b, this.f84877a, executor, combiner);
        }

        public t1<?> c(final Runnable combiner, Executor executor) {
            return a(new a(this, combiner), executor);
        }

        private c(boolean allMustSucceed, k6<t1<? extends V>> futures) {
            this.f84877a = allMustSucceed;
            this.f84878b = futures;
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    private static final class d<T> extends com.google.common.util.concurrent.f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        private e<T> f84881a;

        /* synthetic */ d(e eVar, a aVar) {
            this(eVar);
        }

        @Override // com.google.common.util.concurrent.f
        protected void afterDone() {
            this.f84881a = null;
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        public boolean cancel(boolean interruptIfRunning) {
            e<T> eVar = this.f84881a;
            if (!super.cancel(interruptIfRunning)) {
                return false;
            }
            Objects.requireNonNull(eVar);
            eVar.g(interruptIfRunning);
            return true;
        }

        @Override // com.google.common.util.concurrent.f
        @tb.a
        protected String pendingToString() {
            e<T> eVar = this.f84881a;
            if (eVar == null) {
                return null;
            }
            return "inputCount=[" + ((e) eVar).f84885d.length + "], remaining=[" + ((e) eVar).f84884c.get() + "]";
        }

        private d(e<T> state) {
            this.f84881a = state;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Futures.java */
    static final class e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f84882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f84883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicInteger f84884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final t1<? extends T>[] f84885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile int f84886e;

        /* synthetic */ e(t1[] t1VarArr, a aVar) {
            this(t1VarArr);
        }

        private void e() {
            if (this.f84884c.decrementAndGet() == 0 && this.f84882a) {
                for (t1<? extends T> t1Var : this.f84885d) {
                    if (t1Var != null) {
                        t1Var.cancel(this.f84883b);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(k6<com.google.common.util.concurrent.f<T>> delegates, int inputFutureIndex) {
            t1<? extends T> t1Var = this.f84885d[inputFutureIndex];
            Objects.requireNonNull(t1Var);
            t1<? extends T> t1Var2 = t1Var;
            this.f84885d[inputFutureIndex] = null;
            for (int i10 = this.f84886e; i10 < delegates.size(); i10++) {
                if (delegates.get(i10).setFuture(t1Var2)) {
                    e();
                    this.f84886e = i10 + 1;
                    return;
                }
            }
            this.f84886e = delegates.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(boolean interruptIfRunning) {
            this.f84882a = true;
            if (!interruptIfRunning) {
                this.f84883b = false;
            }
            e();
        }

        private e(t1<? extends T>[] inputFutures) {
            this.f84882a = false;
            this.f84883b = true;
            this.f84886e = 0;
            this.f84885d = inputFutures;
            this.f84884c = new AtomicInteger(inputFutures.length);
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    private static final class f<V> extends f.j<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @z5.b
        @tb.a
        private t1<V> f84887a;

        f(final t1<V> delegate) {
            this.f84887a = delegate;
        }

        @Override // com.google.common.util.concurrent.f
        protected void afterDone() {
            this.f84887a = null;
        }

        @Override // com.google.common.util.concurrent.f
        @tb.a
        protected String pendingToString() {
            t1<V> t1Var = this.f84887a;
            if (t1Var == null) {
                return null;
            }
            return "delegate=[" + t1Var + "]";
        }

        @Override // java.lang.Runnable
        public void run() {
            t1<V> t1Var = this.f84887a;
            if (t1Var != null) {
                setFuture(t1Var);
            }
        }
    }

    private h1() {
    }

    public static <I, O> t1<O> A(t1<I> input, x<? super I, ? extends O> function, Executor executor) {
        return r.j(input, function, executor);
    }

    public static <V> c<V> B(Iterable<? extends t1<? extends V>> futures) {
        return new c<>(false, k6.x(futures), null);
    }

    @SafeVarargs
    public static <V> c<V> C(t1<? extends V>... futures) {
        return new c<>(false, k6.E(futures), null);
    }

    public static <V> c<V> D(Iterable<? extends t1<? extends V>> futures) {
        return new c<>(true, k6.x(futures), null);
    }

    @SafeVarargs
    public static <V> c<V> E(t1<? extends V>... futures) {
        return new c<>(true, k6.E(futures), null);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <V> t1<V> F(t1<V> delegate, long time, TimeUnit unit, ScheduledExecutorService scheduledExecutor) {
        return delegate.isDone() ? delegate : a3.l(delegate, time, unit, scheduledExecutor);
    }

    private static void G(Throwable cause) {
        if (!(cause instanceof Error)) {
            throw new UncheckedExecutionException(cause);
        }
        throw new p0(cause);
    }

    public static <V> void c(final t1<V> future, final e1<? super V> callback, Executor executor) {
        callback.getClass();
        future.addListener(new b(future, callback), executor);
    }

    public static <V> t1<List<V>> d(Iterable<? extends t1<? extends V>> futures) {
        return new k0.a(k6.x(futures), true);
    }

    @SafeVarargs
    public static <V> t1<List<V>> e(t1<? extends V>... futures) {
        return new k0.a(k6.E(futures), true);
    }

    @com.google.common.annotations.d
    @e2.a("AVAILABLE but requires exceptionType to be Throwable.class")
    public static <V, X extends Throwable> t1<V> f(t1<? extends V> input, Class<X> exceptionType, com.google.common.base.t<? super X, ? extends V> fallback, Executor executor) {
        return com.google.common.util.concurrent.a.i(input, exceptionType, fallback, executor);
    }

    @com.google.common.annotations.d
    @e2.a("AVAILABLE but requires exceptionType to be Throwable.class")
    public static <V, X extends Throwable> t1<V> g(t1<? extends V> input, Class<X> exceptionType, x<? super X, ? extends V> fallback, Executor executor) {
        return com.google.common.util.concurrent.a.j(input, exceptionType, fallback, executor);
    }

    @com.google.common.annotations.c
    @d2
    @com.google.common.annotations.d
    @y5.a
    public static <V, X extends Exception> V h(Future<V> future, Class<X> cls) throws Exception {
        return (V) l1.g(future, cls);
    }

    @com.google.common.annotations.c
    @d2
    @com.google.common.annotations.d
    @y5.a
    public static <V, X extends Exception> V i(Future<V> future, Class<X> cls, long j10, TimeUnit timeUnit) throws Exception {
        return (V) l1.h(future, cls, j10, timeUnit);
    }

    @d2
    @y5.a
    public static <V> V j(Future<V> future) throws ExecutionException {
        com.google.common.base.j0.x0(future.isDone(), "Future was expected to be done: %s", future);
        return (V) d3.f(future);
    }

    @d2
    @y5.a
    public static <V> V k(Future<V> future) {
        future.getClass();
        try {
            return (V) d3.f(future);
        } catch (ExecutionException e10) {
            G(e10.getCause());
            throw null;
        }
    }

    private static <T> t1<? extends T>[] l(Iterable<? extends t1<? extends T>> futures) {
        return (t1[]) (futures instanceof Collection ? (Collection) futures : k6.x(futures)).toArray(new t1[0]);
    }

    public static <V> t1<V> m() {
        o1.a<Object> aVar = o1.a.f85044a;
        return aVar != null ? aVar : new o1.a();
    }

    public static <V> t1<V> n(Throwable throwable) {
        throwable.getClass();
        return new o1.b(throwable);
    }

    public static <V> t1<V> o(@d2 V v10) {
        return v10 == null ? (t1<V>) o1.f85041b : new o1(v10);
    }

    public static t1<Void> p() {
        return o1.f85041b;
    }

    public static <T> k6<t1<T>> q(Iterable<? extends t1<? extends T>> futures) {
        t1[] t1VarArrL = l(futures);
        a aVar = null;
        final e eVar = new e(t1VarArrL, aVar);
        k6.a aVarT = k6.t(t1VarArrL.length);
        for (int i10 = 0; i10 < t1VarArrL.length; i10++) {
            aVarT.j(new d(eVar, aVar));
        }
        final k6<t1<T>> k6VarE = aVarT.l();
        for (final int i11 = 0; i11 < t1VarArrL.length; i11++) {
            t1VarArrL[i11].addListener(new Runnable() { // from class: com.google.common.util.concurrent.f1
                @Override // java.lang.Runnable
                public final void run() {
                    eVar.f(k6VarE, i11);
                }
            }, m0.INSTANCE);
        }
        return k6VarE;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <I, O> Future<O> r(final Future<I> input, final com.google.common.base.t<? super I, ? extends O> function) {
        input.getClass();
        function.getClass();
        return new a(input, function);
    }

    public static <V> t1<V> s(t1<V> future) {
        if (future.isDone()) {
            return future;
        }
        f fVar = new f(future);
        future.addListener(fVar, m0.INSTANCE);
        return fVar;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <O> t1<O> t(w<O> callable, long delay, TimeUnit timeUnit, ScheduledExecutorService executorService) {
        b3 b3VarI = b3.i(callable);
        final ScheduledFuture<?> scheduledFutureSchedule = executorService.schedule(b3VarI, delay, timeUnit);
        b3VarI.addListener(new Runnable() { // from class: com.google.common.util.concurrent.g1
            @Override // java.lang.Runnable
            public final void run() {
                scheduledFutureSchedule.cancel(false);
            }
        }, m0.INSTANCE);
        return b3VarI;
    }

    public static t1<Void> u(Runnable runnable, Executor executor) {
        b3 b3VarJ = b3.j(runnable, null);
        executor.execute(b3VarJ);
        return b3VarJ;
    }

    public static <O> t1<O> v(Callable<O> callable, Executor executor) {
        b3 b3VarK = b3.k(callable);
        executor.execute(b3VarK);
        return b3VarK;
    }

    public static <O> t1<O> w(w<O> callable, Executor executor) {
        b3 b3VarI = b3.i(callable);
        executor.execute(b3VarI);
        return b3VarI;
    }

    public static <V> t1<List<V>> x(Iterable<? extends t1<? extends V>> futures) {
        return new k0.a(k6.x(futures), false);
    }

    @SafeVarargs
    public static <V> t1<List<V>> y(t1<? extends V>... futures) {
        return new k0.a(k6.E(futures), false);
    }

    public static <I, O> t1<O> z(t1<I> input, com.google.common.base.t<? super I, ? extends O> function, Executor executor) {
        return r.i(input, function, executor);
    }
}