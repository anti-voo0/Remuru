package io.reactivex;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f103377a = Boolean.getBoolean("rx2.scheduler.use-nanotime");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f103378b = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: compiled from: Scheduler.java */
    static final class a implements io.reactivex.disposables.c, Runnable, io.reactivex.schedulers.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @pb.f
        final Runnable f103379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @pb.f
        final c f103380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @pb.g
        Thread f103381c;

        a(@pb.f Runnable runnable, @pb.f c cVar) {
            this.f103379a = runnable;
            this.f103380b = cVar;
        }

        @Override // io.reactivex.schedulers.a
        public Runnable a() {
            return this.f103379a;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f103381c == Thread.currentThread()) {
                c cVar = this.f103380b;
                if (cVar instanceof io.reactivex.internal.schedulers.i) {
                    ((io.reactivex.internal.schedulers.i) cVar).h();
                    return;
                }
            }
            this.f103380b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103380b.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103381c = Thread.currentThread();
            try {
                this.f103379a.run();
            } finally {
                dispose();
                this.f103381c = null;
            }
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    static final class b implements io.reactivex.disposables.c, Runnable, io.reactivex.schedulers.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @pb.f
        final Runnable f103382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @pb.f
        final c f103383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f103384c;

        b(@pb.f Runnable runnable, @pb.f c cVar) {
            this.f103382a = runnable;
            this.f103383b = cVar;
        }

        @Override // io.reactivex.schedulers.a
        public Runnable a() {
            return this.f103382a;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f103384c = true;
            this.f103383b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103384c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f103384c) {
                return;
            }
            try {
                this.f103382a.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f103383b.dispose();
                throw io.reactivex.internal.util.k.f(th);
            }
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class c implements io.reactivex.disposables.c {

        /* JADX INFO: compiled from: Scheduler.java */
        final class a implements Runnable, io.reactivex.schedulers.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @pb.f
            final Runnable f103385a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @pb.f
            final io.reactivex.internal.disposables.h f103386b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final long f103387c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f103388d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            long f103389e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            long f103390f;

            a(long j10, @pb.f Runnable runnable, long j11, @pb.f io.reactivex.internal.disposables.h hVar, long j12) {
                this.f103385a = runnable;
                this.f103386b = hVar;
                this.f103387c = j12;
                this.f103389e = j11;
                this.f103390f = j10;
            }

            @Override // io.reactivex.schedulers.a
            public Runnable a() {
                return this.f103385a;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                long j10;
                this.f103385a.run();
                if (this.f103386b.isDisposed()) {
                    return;
                }
                c cVar = c.this;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long jA = cVar.a(timeUnit);
                long j11 = j0.f103378b;
                long j12 = jA + j11;
                long j13 = this.f103389e;
                if (j12 >= j13) {
                    long j14 = this.f103387c;
                    if (jA >= j13 + j14 + j11) {
                        long j15 = this.f103387c;
                        j10 = jA + j15;
                        long j16 = this.f103388d + 1;
                        this.f103388d = j16;
                        this.f103390f = j10 - (j15 * j16);
                    } else {
                        long j17 = this.f103390f;
                        long j18 = this.f103388d + 1;
                        this.f103388d = j18;
                        j10 = (j18 * j14) + j17;
                    }
                }
                this.f103389e = jA;
                io.reactivex.internal.disposables.h hVar = this.f103386b;
                io.reactivex.disposables.c cVarC = c.this.c(this, j10 - jA, timeUnit);
                hVar.getClass();
                io.reactivex.internal.disposables.d.c(hVar, cVarC);
            }
        }

        public long a(@pb.f TimeUnit timeUnit) {
            return j0.c(timeUnit);
        }

        @pb.f
        public io.reactivex.disposables.c b(@pb.f Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        @pb.f
        public abstract io.reactivex.disposables.c c(@pb.f Runnable runnable, long j10, @pb.f TimeUnit timeUnit);

        @pb.f
        public io.reactivex.disposables.c d(@pb.f Runnable runnable, long j10, long j11, @pb.f TimeUnit timeUnit) {
            io.reactivex.internal.disposables.h hVar = new io.reactivex.internal.disposables.h();
            io.reactivex.internal.disposables.h hVar2 = new io.reactivex.internal.disposables.h(hVar);
            Runnable runnableB0 = io.reactivex.plugins.a.b0(runnable);
            long nanos = timeUnit.toNanos(j11);
            long jA = a(TimeUnit.NANOSECONDS);
            io.reactivex.disposables.c cVarC = c(new a(timeUnit.toNanos(j10) + jA, runnableB0, jA, hVar2, nanos), j10, timeUnit);
            if (cVarC == io.reactivex.internal.disposables.e.INSTANCE) {
                return cVarC;
            }
            io.reactivex.internal.disposables.d.c(hVar, cVarC);
            return hVar2;
        }
    }

    public static long b() {
        return f103378b;
    }

    static long c(TimeUnit timeUnit) {
        return !f103377a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    @pb.f
    public abstract c d();

    public long e(@pb.f TimeUnit timeUnit) {
        return c(timeUnit);
    }

    @pb.f
    public io.reactivex.disposables.c f(@pb.f Runnable runnable) {
        return g(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    @pb.f
    public io.reactivex.disposables.c g(@pb.f Runnable runnable, long j10, @pb.f TimeUnit timeUnit) {
        c cVarD = d();
        a aVar = new a(io.reactivex.plugins.a.b0(runnable), cVarD);
        cVarD.c(aVar, j10, timeUnit);
        return aVar;
    }

    @pb.f
    public io.reactivex.disposables.c h(@pb.f Runnable runnable, long j10, long j11, @pb.f TimeUnit timeUnit) {
        c cVarD = d();
        b bVar = new b(io.reactivex.plugins.a.b0(runnable), cVarD);
        io.reactivex.disposables.c cVarD2 = cVarD.d(bVar, j10, j11, timeUnit);
        return cVarD2 == io.reactivex.internal.disposables.e.INSTANCE ? cVarD2 : bVar;
    }

    public void i() {
    }

    public void j() {
    }

    @pb.f
    public <S extends j0 & io.reactivex.disposables.c> S k(@pb.f qb.o<l<l<io.reactivex.c>>, io.reactivex.c> oVar) {
        return new io.reactivex.internal.schedulers.q(oVar, this);
    }
}