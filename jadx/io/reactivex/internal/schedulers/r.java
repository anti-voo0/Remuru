package io.reactivex.internal.schedulers;

import androidx.compose.animation.core.a2;
import io.reactivex.j0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleScheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r extends j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f103190e = "rx2.single-priority";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f103191f = "RxSingleScheduler";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final k f103192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final ScheduledExecutorService f103193h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadFactory f103194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<ScheduledExecutorService> f103195d;

    /* JADX INFO: compiled from: SingleScheduler.java */
    static final class a extends j0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ScheduledExecutorService f103196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.disposables.b f103197b = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f103198c;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.f103196a = scheduledExecutorService;
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c c(@pb.f Runnable runnable, long j10, @pb.f TimeUnit timeUnit) {
            if (this.f103198c) {
                return io.reactivex.internal.disposables.e.INSTANCE;
            }
            n nVar = new n(io.reactivex.plugins.a.b0(runnable), this.f103197b);
            this.f103197b.c(nVar);
            try {
                nVar.a(j10 <= 0 ? this.f103196a.submit((Callable) nVar) : this.f103196a.schedule((Callable) nVar, j10, timeUnit));
                return nVar;
            } catch (RejectedExecutionException e10) {
                dispose();
                io.reactivex.plugins.a.Y(e10);
                return io.reactivex.internal.disposables.e.INSTANCE;
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f103198c) {
                return;
            }
            this.f103198c = true;
            this.f103197b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103198c;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f103193h = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f103192g = new k("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public r() {
        this(f103192g);
    }

    static ScheduledExecutorService l(ThreadFactory threadFactory) {
        return p.a(threadFactory);
    }

    @Override // io.reactivex.j0
    @pb.f
    public j0.c d() {
        return new a(this.f103195d.get());
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c g(@pb.f Runnable runnable, long j10, TimeUnit timeUnit) {
        m mVar = new m(io.reactivex.plugins.a.b0(runnable));
        try {
            mVar.b(j10 <= 0 ? this.f103195d.get().submit(mVar) : this.f103195d.get().schedule(mVar, j10, timeUnit));
            return mVar;
        } catch (RejectedExecutionException e10) {
            io.reactivex.plugins.a.Y(e10);
            return io.reactivex.internal.disposables.e.INSTANCE;
        }
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c h(@pb.f Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        Runnable runnableB0 = io.reactivex.plugins.a.b0(runnable);
        if (j11 > 0) {
            l lVar = new l(runnableB0);
            try {
                lVar.b(this.f103195d.get().scheduleAtFixedRate(lVar, j10, j11, timeUnit));
                return lVar;
            } catch (RejectedExecutionException e10) {
                io.reactivex.plugins.a.Y(e10);
                return io.reactivex.internal.disposables.e.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.f103195d.get();
        f fVar = new f(runnableB0, scheduledExecutorService);
        try {
            fVar.b(j10 <= 0 ? scheduledExecutorService.submit(fVar) : scheduledExecutorService.schedule(fVar, j10, timeUnit));
            return fVar;
        } catch (RejectedExecutionException e11) {
            io.reactivex.plugins.a.Y(e11);
            return io.reactivex.internal.disposables.e.INSTANCE;
        }
    }

    @Override // io.reactivex.j0
    public void i() {
        ScheduledExecutorService andSet;
        ScheduledExecutorService scheduledExecutorService = this.f103195d.get();
        ScheduledExecutorService scheduledExecutorService2 = f103193h;
        if (scheduledExecutorService == scheduledExecutorService2 || (andSet = this.f103195d.getAndSet(scheduledExecutorService2)) == scheduledExecutorService2) {
            return;
        }
        andSet.shutdownNow();
    }

    @Override // io.reactivex.j0
    public void j() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorServiceA = null;
        do {
            scheduledExecutorService = this.f103195d.get();
            if (scheduledExecutorService != f103193h) {
                if (scheduledExecutorServiceA != null) {
                    scheduledExecutorServiceA.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorServiceA == null) {
                scheduledExecutorServiceA = p.a(this.f103194c);
            }
        } while (!a2.a(this.f103195d, scheduledExecutorService, scheduledExecutorServiceA));
    }

    public r(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f103195d = atomicReference;
        this.f103194c = threadFactory;
        atomicReference.lazySet(p.a(threadFactory));
    }
}