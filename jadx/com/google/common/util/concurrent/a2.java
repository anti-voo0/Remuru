package com.google.common.util.concurrent;

import com.google.common.collect.w7;
import com.google.common.util.concurrent.b1;
import com.google.common.util.concurrent.f;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: MoreExecutors.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b(emulated = true)
public final class a2 {

    /* JADX INFO: compiled from: MoreExecutors.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BlockingQueue f84794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t1 f84795b;

        a(final BlockingQueue val$queue, final t1 val$future) {
            this.f84794a = val$queue;
            this.f84795b = val$future;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f84794a.add(this.f84795b);
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Executor f84796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.s0 f84797b;

        b(final Executor val$executor, final com.google.common.base.s0 val$nameSupplier) {
            this.f84796a = val$executor;
            this.f84797b = val$nameSupplier;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            this.f84796a.execute(g0.g(command, this.f84797b));
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    class c extends f3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.s0 f84798b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ExecutorService delegate, final com.google.common.base.s0 val$nameSupplier) {
            super(delegate);
            this.f84798b = val$nameSupplier;
        }

        @Override // com.google.common.util.concurrent.f3
        protected Runnable b(Runnable command) {
            return g0.g(command, this.f84798b);
        }

        @Override // com.google.common.util.concurrent.f3
        protected <T> Callable<T> c(Callable<T> callable) {
            return g0.h(callable, this.f84798b);
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    class d extends g3 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.s0 f84799c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ScheduledExecutorService delegate, final com.google.common.base.s0 val$nameSupplier) {
            super(delegate);
            this.f84799c = val$nameSupplier;
        }

        @Override // com.google.common.util.concurrent.f3
        protected Runnable b(Runnable command) {
            return g0.g(command, this.f84799c);
        }

        @Override // com.google.common.util.concurrent.f3
        protected <T> Callable<T> c(Callable<T> callable) {
            return g0.h(callable, this.f84799c);
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    class e implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Executor f84800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f84801b;

        e(final Executor val$delegate, final com.google.common.util.concurrent.f val$future) {
            this.f84800a = val$delegate;
            this.f84801b = val$future;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            try {
                this.f84800a.execute(command);
            } catch (RejectedExecutionException e10) {
                this.f84801b.setException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    @com.google.common.annotations.e
    static class f {

        /* JADX INFO: compiled from: MoreExecutors.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ExecutorService f84802a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f84803b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ TimeUnit f84804c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ f f84805d;

            a(final f this$0, final ExecutorService val$service, final long val$terminationTimeout, final TimeUnit val$timeUnit) {
                this.f84802a = val$service;
                this.f84803b = val$terminationTimeout;
                this.f84804c = val$timeUnit;
                this.f84805d = this$0;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f84802a.shutdown();
                    this.f84802a.awaitTermination(this.f84803b, this.f84804c);
                } catch (InterruptedException unused) {
                }
            }
        }

        f() {
        }

        final void a(final ExecutorService service, final long terminationTimeout, final TimeUnit timeUnit) {
            service.getClass();
            timeUnit.getClass();
            b(a2.n("DelayedShutdownHook-for-" + service, new a(this, service, terminationTimeout, timeUnit)));
        }

        @com.google.common.annotations.e
        void b(Thread hook) {
            Runtime.getRuntime().addShutdownHook(hook);
        }

        final ExecutorService c(ThreadPoolExecutor executor) {
            return d(executor, 120L, TimeUnit.SECONDS);
        }

        final ExecutorService d(ThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit) {
            a2.v(executor);
            ExecutorService executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(executor);
            a(executor, terminationTimeout, timeUnit);
            return executorServiceUnconfigurableExecutorService;
        }

        final ScheduledExecutorService e(ScheduledThreadPoolExecutor executor) {
            return f(executor, 120L, TimeUnit.SECONDS);
        }

        final ScheduledExecutorService f(ScheduledThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit) {
            a2.v(executor);
            ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(executor);
            a(executor, terminationTimeout, timeUnit);
            return scheduledExecutorServiceUnconfigurableScheduledExecutorService;
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static class g extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExecutorService f84806a;

        g(ExecutorService delegate) {
            delegate.getClass();
            this.f84806a = delegate;
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
            return this.f84806a.awaitTermination(timeout, unit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable command) {
            this.f84806a.execute(command);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f84806a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f84806a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f84806a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.f84806a.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.f84806a + "]";
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final class h extends g implements y1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ScheduledExecutorService f84807b;

        /* JADX INFO: compiled from: MoreExecutors.java */
        private static final class a<V> extends b1.a<V> implements v1<V> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ScheduledFuture<?> f84808b;

            public a(t1<V> listenableDelegate, ScheduledFuture<?> scheduledDelegate) {
                super(listenableDelegate);
                this.f84808b = scheduledDelegate;
            }

            public int R4(Delayed other) {
                return this.f84808b.compareTo(other);
            }

            @Override // com.google.common.util.concurrent.a1, java.util.concurrent.Future
            public boolean cancel(boolean mayInterruptIfRunning) {
                boolean zCancel = super.cancel(mayInterruptIfRunning);
                if (zCancel) {
                    this.f84808b.cancel(mayInterruptIfRunning);
                }
                return zCancel;
            }

            @Override // java.lang.Comparable
            public int compareTo(Delayed other) {
                return this.f84808b.compareTo(other);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit unit) {
                return this.f84808b.getDelay(unit);
            }
        }

        /* JADX INFO: compiled from: MoreExecutors.java */
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private static final class b extends f.j<Void> implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Runnable f84809a;

            public b(Runnable delegate) {
                delegate.getClass();
                this.f84809a = delegate;
            }

            @Override // com.google.common.util.concurrent.f
            protected String pendingToString() {
                return "task=[" + this.f84809a + "]";
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f84809a.run();
                } catch (Throwable th) {
                    setException(th);
                    throw th;
                }
            }
        }

        h(ScheduledExecutorService delegate) {
            super(delegate);
            this.f84807b = delegate;
        }

        @Override // com.google.common.util.concurrent.y1, java.util.concurrent.ScheduledExecutorService
        public v1<?> scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit) {
            b bVar = new b(command);
            return new a(bVar, this.f84807b.scheduleAtFixedRate(bVar, initialDelay, period, unit));
        }

        @Override // com.google.common.util.concurrent.y1, java.util.concurrent.ScheduledExecutorService
        public v1<?> scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit) {
            b bVar = new b(command);
            return new a(bVar, this.f84807b.scheduleWithFixedDelay(bVar, initialDelay, delay, unit));
        }

        @Override // com.google.common.util.concurrent.y1, java.util.concurrent.ScheduledExecutorService
        public v1<?> schedule(Runnable command, long delay, TimeUnit unit) {
            b3 b3VarJ = b3.j(command, null);
            return new a(b3VarJ, this.f84807b.schedule(b3VarJ, delay, unit));
        }

        @Override // com.google.common.util.concurrent.y1, java.util.concurrent.ScheduledExecutorService
        public <V> v1<V> schedule(Callable<V> callable, long delay, TimeUnit unit) {
            b3 b3VarK = b3.k(callable);
            return new a(b3VarK, this.f84807b.schedule(b3VarK, delay, unit));
        }
    }

    private a2() {
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static void b(ExecutorService service, long terminationTimeout, TimeUnit timeUnit) {
        new f().a(service, terminationTimeout, timeUnit);
    }

    public static Executor c() {
        return m0.INSTANCE;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static ExecutorService d(ThreadPoolExecutor executor) {
        return new f().c(executor);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static ExecutorService e(ThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit) {
        return new f().d(executor, terminationTimeout, timeUnit);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static ScheduledExecutorService f(ScheduledThreadPoolExecutor executor) {
        return new f().e(executor);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static ScheduledExecutorService g(ScheduledThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit) {
        return new f().f(executor, terminationTimeout, timeUnit);
    }

    @com.google.common.annotations.c
    @d2
    @com.google.common.annotations.d
    static <T> T h(x1 x1Var, Collection<? extends Callable<T>> collection, boolean z10, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long jNanoTime;
        long jNanoTime2;
        x1Var.getClass();
        timeUnit.getClass();
        int size = collection.size();
        int i10 = 0;
        com.google.common.base.j0.d(size > 0);
        ArrayList arrayListU = w7.u(size);
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        long nanos = timeUnit.toNanos(j10);
        if (z10) {
            try {
                jNanoTime = System.nanoTime();
            } catch (Throwable th) {
                int size2 = arrayListU.size();
                while (i10 < size2) {
                    Object obj = arrayListU.get(i10);
                    i10++;
                    ((Future) obj).cancel(true);
                }
                throw th;
            }
        } else {
            jNanoTime = 0;
        }
        Iterator<? extends Callable<T>> it = collection.iterator();
        arrayListU.add(u(x1Var, it.next(), linkedBlockingQueue));
        int i11 = size - 1;
        int i12 = 1;
        ExecutionException executionException = null;
        while (true) {
            Future future = (Future) linkedBlockingQueue.poll();
            if (future != null) {
                jNanoTime2 = jNanoTime;
            } else {
                if (i11 > 0) {
                    i11--;
                    arrayListU.add(u(x1Var, it.next(), linkedBlockingQueue));
                    i12++;
                } else {
                    if (i12 == 0) {
                        if (executionException == null) {
                            throw new ExecutionException((Throwable) null);
                        }
                        throw executionException;
                    }
                    if (z10) {
                        future = (Future) linkedBlockingQueue.poll(nanos, TimeUnit.NANOSECONDS);
                        if (future == null) {
                            throw new TimeoutException();
                        }
                        jNanoTime2 = System.nanoTime();
                        nanos -= jNanoTime2 - jNanoTime;
                    } else {
                        future = (Future) linkedBlockingQueue.take();
                    }
                }
                jNanoTime2 = jNanoTime;
            }
            long j11 = nanos;
            int i13 = i11;
            if (future != null) {
                i12--;
                try {
                    T t10 = (T) future.get();
                    int size3 = arrayListU.size();
                    while (i10 < size3) {
                        Object obj2 = arrayListU.get(i10);
                        i10++;
                        ((Future) obj2).cancel(true);
                    }
                    return t10;
                } catch (InterruptedException e10) {
                    throw e10;
                } catch (ExecutionException e11) {
                    executionException = e11;
                    i11 = i13;
                    nanos = j11;
                    jNanoTime = jNanoTime2;
                } catch (Exception e12) {
                    executionException = new ExecutionException(e12);
                    i11 = i13;
                    nanos = j11;
                    jNanoTime = jNanoTime2;
                }
            }
            i11 = i13;
            nanos = j11;
            jNanoTime = jNanoTime2;
        }
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static boolean i() {
        if (System.getProperty("com.google.appengine.runtime.environment") == null) {
            return false;
        }
        try {
            Class.forName("com.google.appengine.api.utils.SystemProperty");
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return Class.forName("com.google.apphosting.api.ApiProxy").getMethod("getCurrentEnvironment", null).invoke(null, null) != null;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static x1 j(ExecutorService delegate) {
        return delegate instanceof x1 ? (x1) delegate : delegate instanceof ScheduledExecutorService ? new h((ScheduledExecutorService) delegate) : new g(delegate);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static y1 k(ScheduledExecutorService delegate) {
        return delegate instanceof y1 ? (y1) delegate : new h(delegate);
    }

    @com.google.common.annotations.c
    public static x1 l() {
        return new n0();
    }

    @com.google.common.annotations.c
    public static Executor m(Executor delegate) {
        return new i2(delegate);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    static Thread n(String name, Runnable runnable) {
        name.getClass();
        runnable.getClass();
        Thread threadNewThread = o().newThread(runnable);
        Objects.requireNonNull(threadNewThread);
        try {
            threadNewThread.setName(name);
        } catch (SecurityException unused) {
        }
        return threadNewThread;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static ThreadFactory o() {
        if (!i()) {
            return Executors.defaultThreadFactory();
        }
        try {
            return (ThreadFactory) Class.forName("com.google.appengine.api.ThreadManager").getMethod("currentRequestThreadFactory", null).invoke(null, null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException e10) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e10);
        } catch (InvocationTargetException e11) {
            com.google.common.base.v0.q(e11.getCause());
            throw null;
        }
    }

    static Executor p(final Executor delegate, final com.google.common.util.concurrent.f<?> future) {
        delegate.getClass();
        future.getClass();
        return delegate == m0.INSTANCE ? delegate : new e(delegate, future);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    static Executor q(final Executor executor, final com.google.common.base.s0<String> nameSupplier) {
        executor.getClass();
        nameSupplier.getClass();
        return new b(executor, nameSupplier);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    static ExecutorService r(final ExecutorService service, final com.google.common.base.s0<String> nameSupplier) {
        service.getClass();
        nameSupplier.getClass();
        return new c(service, nameSupplier);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    static ScheduledExecutorService s(final ScheduledExecutorService service, final com.google.common.base.s0<String> nameSupplier) {
        service.getClass();
        nameSupplier.getClass();
        return new d(service, nameSupplier);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    @y5.a
    public static boolean t(ExecutorService service, long timeout, TimeUnit unit) {
        long nanos = unit.toNanos(timeout) / 2;
        service.shutdown();
        try {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (!service.awaitTermination(nanos, timeUnit)) {
                service.shutdownNow();
                service.awaitTermination(nanos, timeUnit);
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            service.shutdownNow();
        }
        return service.isTerminated();
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static <T> t1<T> u(x1 executorService, Callable<T> task, final BlockingQueue<Future<T>> queue) {
        t1<T> t1VarSubmit = executorService.submit((Callable) task);
        t1VarSubmit.addListener(new a(queue, t1VarSubmit), m0.INSTANCE);
        return t1VarSubmit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static void v(ThreadPoolExecutor executor) {
        y2 y2Var = new y2();
        y2Var.e(true);
        y2Var.h(executor.getThreadFactory());
        executor.setThreadFactory(y2Var.b());
    }
}