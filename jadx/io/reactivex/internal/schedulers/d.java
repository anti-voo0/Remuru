package io.reactivex.internal.schedulers;

import io.reactivex.j0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ExecutorScheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final j0 f103083e = io.reactivex.schedulers.b.g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f103084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @pb.f
    final Executor f103085d;

    /* JADX INFO: compiled from: ExecutorScheduler.java */
    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f103086a;

        a(b bVar) {
            this.f103086a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.f103086a;
            io.reactivex.internal.disposables.h hVar = bVar.f103090b;
            io.reactivex.disposables.c cVarF = d.this.f(bVar);
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVarF);
        }
    }

    /* JADX INFO: compiled from: ExecutorScheduler.java */
    static final class b extends AtomicReference<Runnable> implements Runnable, io.reactivex.disposables.c, io.reactivex.schedulers.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f103088c = -4101336210206799084L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f103089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f103090b;

        b(Runnable runnable) {
            super(runnable);
            this.f103089a = new io.reactivex.internal.disposables.h();
            this.f103090b = new io.reactivex.internal.disposables.h();
        }

        @Override // io.reactivex.schedulers.a
        public Runnable a() {
            Runnable runnable = get();
            return runnable != null ? runnable : io.reactivex.internal.functions.a.f98614b;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (getAndSet(null) != null) {
                io.reactivex.internal.disposables.h hVar = this.f103089a;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                io.reactivex.internal.disposables.h hVar2 = this.f103090b;
                hVar2.getClass();
                io.reactivex.internal.disposables.d.a(hVar2);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                    lazySet(null);
                    io.reactivex.internal.disposables.h hVar = this.f103089a;
                    io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
                    hVar.lazySet(dVar);
                    this.f103090b.lazySet(dVar);
                } catch (Throwable th) {
                    lazySet(null);
                    this.f103089a.lazySet(io.reactivex.internal.disposables.d.DISPOSED);
                    this.f103090b.lazySet(io.reactivex.internal.disposables.d.DISPOSED);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public static final class c extends j0.c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f103091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f103092b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f103094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicInteger f103095e = new AtomicInteger();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.disposables.b f103096f = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.queue.a<Runnable> f103093c = new io.reactivex.internal.queue.a<>();

        /* JADX INFO: compiled from: ExecutorScheduler.java */
        static final class a extends AtomicBoolean implements Runnable, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f103097b = -2421395018820541164L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Runnable f103098a;

            a(Runnable runnable) {
                this.f103098a = runnable;
            }

            @Override // io.reactivex.disposables.c
            public void dispose() {
                lazySet(true);
            }

            @Override // io.reactivex.disposables.c
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.f103098a.run();
                } finally {
                    lazySet(true);
                }
            }
        }

        /* JADX INFO: compiled from: ExecutorScheduler.java */
        static final class b extends AtomicInteger implements Runnable, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private static final long f103099d = -3603436687413320876L;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            static final int f103100e = 0;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            static final int f103101f = 1;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            static final int f103102g = 2;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            static final int f103103h = 3;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            static final int f103104i = 4;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Runnable f103105a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final io.reactivex.internal.disposables.c f103106b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            volatile Thread f103107c;

            b(Runnable runnable, io.reactivex.internal.disposables.c cVar) {
                this.f103105a = runnable;
                this.f103106b = cVar;
            }

            void a() {
                io.reactivex.internal.disposables.c cVar = this.f103106b;
                if (cVar != null) {
                    cVar.b(this);
                }
            }

            @Override // io.reactivex.disposables.c
            public void dispose() {
                while (true) {
                    int i10 = get();
                    if (i10 >= 2) {
                        return;
                    }
                    if (i10 == 0) {
                        if (compareAndSet(0, 4)) {
                            a();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.f103107c;
                        if (thread != null) {
                            thread.interrupt();
                            this.f103107c = null;
                        }
                        set(4);
                        a();
                        return;
                    }
                }
            }

            @Override // io.reactivex.disposables.c
            public boolean isDisposed() {
                return get() >= 2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.f103107c = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.f103107c = null;
                        return;
                    }
                    try {
                        this.f103105a.run();
                        this.f103107c = null;
                        if (compareAndSet(1, 2)) {
                            a();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        this.f103107c = null;
                        if (compareAndSet(1, 2)) {
                            a();
                        } else {
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        }
                        throw th;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: io.reactivex.internal.schedulers.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorScheduler.java */
        final class RunnableC1136c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final io.reactivex.internal.disposables.h f103108a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Runnable f103109b;

            RunnableC1136c(io.reactivex.internal.disposables.h hVar, Runnable runnable) {
                this.f103108a = hVar;
                this.f103109b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                io.reactivex.internal.disposables.h hVar = this.f103108a;
                io.reactivex.disposables.c cVarB = c.this.b(this.f103109b);
                hVar.getClass();
                io.reactivex.internal.disposables.d.c(hVar, cVarB);
            }
        }

        public c(Executor executor, boolean z10) {
            this.f103092b = executor;
            this.f103091a = z10;
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c b(@pb.f Runnable runnable) {
            io.reactivex.disposables.c aVar;
            if (this.f103094d) {
                return io.reactivex.internal.disposables.e.INSTANCE;
            }
            Runnable runnableB0 = io.reactivex.plugins.a.b0(runnable);
            if (this.f103091a) {
                aVar = new b(runnableB0, this.f103096f);
                this.f103096f.c(aVar);
            } else {
                aVar = new a(runnableB0);
            }
            this.f103093c.offer(aVar);
            if (this.f103095e.getAndIncrement() != 0) {
                return aVar;
            }
            try {
                this.f103092b.execute(this);
                return aVar;
            } catch (RejectedExecutionException e10) {
                this.f103094d = true;
                this.f103093c.clear();
                io.reactivex.plugins.a.Y(e10);
                return io.reactivex.internal.disposables.e.INSTANCE;
            }
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c c(@pb.f Runnable runnable, long j10, @pb.f TimeUnit timeUnit) {
            if (j10 <= 0) {
                return b(runnable);
            }
            if (this.f103094d) {
                return io.reactivex.internal.disposables.e.INSTANCE;
            }
            io.reactivex.internal.disposables.h hVar = new io.reactivex.internal.disposables.h();
            io.reactivex.internal.disposables.h hVar2 = new io.reactivex.internal.disposables.h(hVar);
            n nVar = new n(new RunnableC1136c(hVar2, io.reactivex.plugins.a.b0(runnable)), this.f103096f);
            this.f103096f.c(nVar);
            Executor executor = this.f103092b;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    nVar.a(((ScheduledExecutorService) executor).schedule((Callable) nVar, j10, timeUnit));
                } catch (RejectedExecutionException e10) {
                    this.f103094d = true;
                    io.reactivex.plugins.a.Y(e10);
                    return io.reactivex.internal.disposables.e.INSTANCE;
                }
            } else {
                nVar.a(new io.reactivex.internal.schedulers.c(d.f103083e.g(nVar, j10, timeUnit)));
            }
            io.reactivex.internal.disposables.d.c(hVar, nVar);
            return hVar2;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f103094d) {
                return;
            }
            this.f103094d = true;
            this.f103096f.dispose();
            if (this.f103095e.getAndIncrement() == 0) {
                this.f103093c.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103094d;
        }

        @Override // java.lang.Runnable
        public void run() {
            io.reactivex.internal.queue.a<Runnable> aVar = this.f103093c;
            int iAddAndGet = 1;
            while (!this.f103094d) {
                do {
                    Runnable runnable = (Runnable) aVar.poll();
                    if (runnable != null) {
                        runnable.run();
                    } else if (this.f103094d) {
                        aVar.clear();
                        return;
                    } else {
                        iAddAndGet = this.f103095e.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } while (!this.f103094d);
                aVar.clear();
                return;
            }
            aVar.clear();
        }
    }

    public d(@pb.f Executor executor, boolean z10) {
        this.f103085d = executor;
        this.f103084c = z10;
    }

    @Override // io.reactivex.j0
    @pb.f
    public j0.c d() {
        return new c(this.f103085d, this.f103084c);
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c f(@pb.f Runnable runnable) {
        Runnable runnableB0 = io.reactivex.plugins.a.b0(runnable);
        try {
            if (this.f103085d instanceof ExecutorService) {
                m mVar = new m(runnableB0);
                mVar.b(((ExecutorService) this.f103085d).submit(mVar));
                return mVar;
            }
            if (this.f103084c) {
                c.b bVar = new c.b(runnableB0, null);
                this.f103085d.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnableB0);
            this.f103085d.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e10) {
            io.reactivex.plugins.a.Y(e10);
            return io.reactivex.internal.disposables.e.INSTANCE;
        }
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c g(@pb.f Runnable runnable, long j10, TimeUnit timeUnit) {
        Runnable runnableB0 = io.reactivex.plugins.a.b0(runnable);
        if (this.f103085d instanceof ScheduledExecutorService) {
            try {
                m mVar = new m(runnableB0);
                mVar.b(((ScheduledExecutorService) this.f103085d).schedule(mVar, j10, timeUnit));
                return mVar;
            } catch (RejectedExecutionException e10) {
                io.reactivex.plugins.a.Y(e10);
                return io.reactivex.internal.disposables.e.INSTANCE;
            }
        }
        b bVar = new b(runnableB0);
        io.reactivex.disposables.c cVarG = f103083e.g(new a(bVar), j10, timeUnit);
        io.reactivex.internal.disposables.h hVar = bVar.f103089a;
        hVar.getClass();
        io.reactivex.internal.disposables.d.c(hVar, cVarG);
        return bVar;
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c h(@pb.f Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        if (!(this.f103085d instanceof ScheduledExecutorService)) {
            return super.h(runnable, j10, j11, timeUnit);
        }
        try {
            l lVar = new l(io.reactivex.plugins.a.b0(runnable));
            lVar.b(((ScheduledExecutorService) this.f103085d).scheduleAtFixedRate(lVar, j10, j11, timeUnit));
            return lVar;
        } catch (RejectedExecutionException e10) {
            io.reactivex.plugins.a.Y(e10);
            return io.reactivex.internal.disposables.e.INSTANCE;
        }
    }
}