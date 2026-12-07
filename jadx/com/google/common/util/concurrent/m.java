package com.google.common.util.concurrent;

import com.google.common.util.concurrent.j2;
import com.google.common.util.concurrent.m;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;

/* JADX INFO: compiled from: AbstractScheduledService.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public abstract class m implements j2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s1 f85005b = new s1(m.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f85006a = new g(this, null);

    /* JADX INFO: compiled from: AbstractScheduledService.java */
    class a extends j2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduledExecutorService f85007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f85008b;

        a(final m this$0, final ScheduledExecutorService val$executor) {
            this.f85007a = val$executor;
            this.f85008b = this$0;
        }

        @Override // com.google.common.util.concurrent.j2.a
        public void a(j2.b from, Throwable failure) {
            this.f85007a.shutdown();
        }

        @Override // com.google.common.util.concurrent.j2.a
        public void e(j2.b from) {
            this.f85007a.shutdown();
        }
    }

    /* JADX INFO: compiled from: AbstractScheduledService.java */
    class b implements ThreadFactory {
        b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return a2.n(m.this.n(), runnable);
        }
    }

    /* JADX INFO: compiled from: AbstractScheduledService.java */
    interface c {
        void cancel(boolean mayInterruptIfRunning);

        boolean isCancelled();
    }

    /* JADX INFO: compiled from: AbstractScheduledService.java */
    public static abstract class d extends f {

        /* JADX INFO: compiled from: AbstractScheduledService.java */
        private final class a implements Callable<Void> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Runnable f85010a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ScheduledExecutorService f85011b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final q f85012c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final ReentrantLock f85013d = new ReentrantLock();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @z5.a("lock")
            @tb.a
            private c f85014e;

            a(q service, ScheduledExecutorService executor, Runnable runnable) {
                this.f85010a = runnable;
                this.f85011b = executor;
                this.f85012c = service;
            }

            @z5.a("lock")
            private c b(b schedule) {
                c cVar = this.f85014e;
                if (cVar == null) {
                    c cVar2 = new c(this.f85013d, d(schedule));
                    this.f85014e = cVar2;
                    return cVar2;
                }
                if (!cVar.f85019b.isCancelled()) {
                    this.f85014e.f85019b = d(schedule);
                }
                return this.f85014e;
            }

            private ScheduledFuture<Void> d(b schedule) {
                return this.f85011b.schedule(this, schedule.f85016a, schedule.f85017b);
            }

            @tb.a
            public Void a() throws Exception {
                this.f85010a.run();
                c();
                return null;
            }

            @y5.a
            public c c() {
                c eVar;
                try {
                    b bVarD = d.this.d();
                    this.f85013d.lock();
                    try {
                        eVar = b(bVarD);
                        this.f85013d.unlock();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            eVar = new e(h1.m());
                        } finally {
                            this.f85013d.unlock();
                        }
                    }
                    if (th != null) {
                        this.f85012c.t(th);
                    }
                    return eVar;
                } catch (Throwable th2) {
                    f2.b(th2);
                    this.f85012c.t(th2);
                    return new e(h1.m());
                }
            }

            @Override // java.util.concurrent.Callable
            @tb.a
            public /* bridge */ /* synthetic */ Void call() throws Exception {
                a();
                return null;
            }
        }

        /* JADX INFO: compiled from: AbstractScheduledService.java */
        protected static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f85016a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final TimeUnit f85017b;

            public b(long delay, TimeUnit unit) {
                this.f85016a = delay;
                unit.getClass();
                this.f85017b = unit;
            }
        }

        /* JADX INFO: compiled from: AbstractScheduledService.java */
        private static final class c implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ReentrantLock f85018a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @z5.a("lock")
            private Future<Void> f85019b;

            c(ReentrantLock lock, Future<Void> currentFuture) {
                this.f85018a = lock;
                this.f85019b = currentFuture;
            }

            @Override // com.google.common.util.concurrent.m.c
            public void cancel(boolean mayInterruptIfRunning) {
                this.f85018a.lock();
                try {
                    this.f85019b.cancel(mayInterruptIfRunning);
                } finally {
                    this.f85018a.unlock();
                }
            }

            @Override // com.google.common.util.concurrent.m.c
            public boolean isCancelled() {
                this.f85018a.lock();
                try {
                    return this.f85019b.isCancelled();
                } finally {
                    this.f85018a.unlock();
                }
            }
        }

        @Override // com.google.common.util.concurrent.m.f
        final c c(q service, ScheduledExecutorService executor, Runnable runnable) {
            return new a(service, executor, runnable).c();
        }

        protected abstract b d() throws Exception;
    }

    /* JADX INFO: compiled from: AbstractScheduledService.java */
    private static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Future<?> f85020a;

        e(Future<?> delegate) {
            this.f85020a = delegate;
        }

        @Override // com.google.common.util.concurrent.m.c
        public void cancel(boolean mayInterruptIfRunning) {
            this.f85020a.cancel(mayInterruptIfRunning);
        }

        @Override // com.google.common.util.concurrent.m.c
        public boolean isCancelled() {
            return this.f85020a.isCancelled();
        }
    }

    /* JADX INFO: compiled from: AbstractScheduledService.java */
    public static abstract class f {

        /* JADX INFO: compiled from: AbstractScheduledService.java */
        class a extends f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f85021a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f85022b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ TimeUnit f85023c;

            a(final long val$initialDelay, final long val$delay, final TimeUnit val$unit) {
                this.f85021a = val$initialDelay;
                this.f85022b = val$delay;
                this.f85023c = val$unit;
            }

            @Override // com.google.common.util.concurrent.m.f
            public c c(q service, ScheduledExecutorService executor, Runnable task) {
                return new e(executor.scheduleWithFixedDelay(task, this.f85021a, this.f85022b, this.f85023c));
            }
        }

        /* JADX INFO: compiled from: AbstractScheduledService.java */
        class b extends f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f85024a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f85025b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ TimeUnit f85026c;

            b(final long val$initialDelay, final long val$period, final TimeUnit val$unit) {
                this.f85024a = val$initialDelay;
                this.f85025b = val$period;
                this.f85026c = val$unit;
            }

            @Override // com.google.common.util.concurrent.m.f
            public c c(q service, ScheduledExecutorService executor, Runnable task) {
                return new e(executor.scheduleAtFixedRate(task, this.f85024a, this.f85025b, this.f85026c));
            }
        }

        private f() {
        }

        public static f a(final long initialDelay, final long delay, final TimeUnit unit) {
            unit.getClass();
            com.google.common.base.j0.p(delay > 0, "delay must be > 0, found %s", delay);
            return new a(initialDelay, delay, unit);
        }

        public static f b(final long initialDelay, final long period, final TimeUnit unit) {
            unit.getClass();
            com.google.common.base.j0.p(period > 0, "period must be > 0, found %s", period);
            return new b(initialDelay, period, unit);
        }

        abstract c c(q service, ScheduledExecutorService executor, Runnable runnable);

        f(a aVar) {
        }
    }

    protected m() {
    }

    @Override // com.google.common.util.concurrent.j2
    public final void a(j2.a listener, Executor executor) {
        this.f85006a.a(listener, executor);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void b(long timeout, TimeUnit unit) throws TimeoutException {
        this.f85006a.b(timeout, unit);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void c(long timeout, TimeUnit unit) throws TimeoutException {
        this.f85006a.c(timeout, unit);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void d() {
        this.f85006a.d();
    }

    @Override // com.google.common.util.concurrent.j2
    public final Throwable e() {
        return this.f85006a.e();
    }

    @Override // com.google.common.util.concurrent.j2
    public final void f() {
        this.f85006a.f();
    }

    @Override // com.google.common.util.concurrent.j2
    @y5.a
    public final j2 g() {
        this.f85006a.g();
        return this;
    }

    @Override // com.google.common.util.concurrent.j2
    @y5.a
    public final j2 h() {
        this.f85006a.h();
        return this;
    }

    @Override // com.google.common.util.concurrent.j2
    public final boolean isRunning() {
        return this.f85006a.isRunning();
    }

    protected ScheduledExecutorService k() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new b());
        a(new a(this, scheduledExecutorServiceNewSingleThreadScheduledExecutor), m0.INSTANCE);
        return scheduledExecutorServiceNewSingleThreadScheduledExecutor;
    }

    protected abstract void l() throws Exception;

    protected abstract f m();

    protected String n() {
        return getClass().getSimpleName();
    }

    protected void o() throws Exception {
    }

    protected void p() throws Exception {
    }

    @Override // com.google.common.util.concurrent.j2
    public final j2.b state() {
        return this.f85006a.state();
    }

    public String toString() {
        return n() + " [" + this.f85006a.state() + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AbstractScheduledService.java */
    final class g extends q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @tb.a
        private volatile c f85027p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @tb.a
        private volatile ScheduledExecutorService f85028q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final ReentrantLock f85029r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final Runnable f85030s;

        /* JADX INFO: compiled from: AbstractScheduledService.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.f85029r.lock();
                try {
                    c cVar = g.this.f85027p;
                    Objects.requireNonNull(cVar);
                    if (!cVar.isCancelled()) {
                        m.this.l();
                    }
                } catch (Throwable th) {
                    try {
                        f2.b(th);
                        try {
                            m.this.getClass();
                        } catch (Exception e10) {
                            f2.b(e10);
                            m.f85005b.a().log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e10);
                        }
                        g.this.t(th);
                        c cVar2 = g.this.f85027p;
                        Objects.requireNonNull(cVar2);
                        cVar2.cancel(false);
                    } finally {
                        g.this.f85029r.unlock();
                    }
                }
            }
        }

        private g() {
            this.f85029r = new ReentrantLock();
            this.f85030s = new a();
        }

        public static /* synthetic */ void A(g gVar) {
            gVar.getClass();
            try {
                gVar.f85029r.lock();
                try {
                    if (gVar.state() != j2.b.STOPPING) {
                        return;
                    }
                    m.this.getClass();
                    gVar.f85029r.unlock();
                    gVar.v();
                } finally {
                    gVar.f85029r.unlock();
                }
            } catch (Throwable th) {
                f2.b(th);
                gVar.t(th);
            }
        }

        public static /* synthetic */ String y(g gVar) {
            return m.this.n() + " " + gVar.state();
        }

        public static /* synthetic */ void z(g gVar) {
            gVar.f85029r.lock();
            try {
                m.this.getClass();
                Objects.requireNonNull(gVar.f85028q);
                gVar.f85027p = m.this.m().c(m.this.f85006a, gVar.f85028q, gVar.f85030s);
                gVar.u();
            } catch (Throwable th) {
                try {
                    f2.b(th);
                    gVar.t(th);
                    if (gVar.f85027p != null) {
                        gVar.f85027p.cancel(false);
                    }
                } finally {
                    gVar.f85029r.unlock();
                }
            }
        }

        @Override // com.google.common.util.concurrent.q
        protected final void m() {
            this.f85028q = a2.s(m.this.k(), new com.google.common.base.s0() { // from class: com.google.common.util.concurrent.n
                @Override // com.google.common.base.s0
                public final Object get() {
                    return m.g.y(this.f85033a);
                }
            });
            this.f85028q.execute(new Runnable() { // from class: com.google.common.util.concurrent.o
                @Override // java.lang.Runnable
                public final void run() {
                    m.g.z(this.f85040a);
                }
            });
        }

        @Override // com.google.common.util.concurrent.q
        protected final void n() {
            Objects.requireNonNull(this.f85027p);
            Objects.requireNonNull(this.f85028q);
            this.f85027p.cancel(false);
            this.f85028q.execute(new Runnable() { // from class: com.google.common.util.concurrent.p
                @Override // java.lang.Runnable
                public final void run() {
                    m.g.A(this.f85051a);
                }
            });
        }

        @Override // com.google.common.util.concurrent.q
        public String toString() {
            return m.this.toString();
        }

        /* synthetic */ g(m mVar, a aVar) {
            this();
        }
    }
}