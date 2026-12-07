package io.reactivex.internal.schedulers;

import androidx.compose.animation.core.a2;
import io.reactivex.j0;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: IoScheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g extends j0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final k f103121f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final k f103123h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f103125j = 60;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final c f103128m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static boolean f103131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final a f103132q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadFactory f103133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<a> f103134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f103120e = "RxCachedThreadScheduler";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f103122g = "RxCachedWorkerPoolEvictor";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f103124i = "rx2.io-keep-alive-time";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f103129n = "rx2.io-priority";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f103130o = "rx2.io-scheduled-release";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final TimeUnit f103127l = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f103126k = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* JADX INFO: compiled from: IoScheduler.java */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f103135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ConcurrentLinkedQueue<c> f103136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.disposables.b f103137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ScheduledExecutorService f103138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Future<?> f103139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ThreadFactory f103140f;

        a(long j10, TimeUnit timeUnit, ThreadFactory threadFactory) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j10) : 0L;
            this.f103135a = nanos;
            this.f103136b = new ConcurrentLinkedQueue<>();
            this.f103137c = new io.reactivex.disposables.b();
            this.f103140f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, g.f103123h);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.f103138d = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.f103139e = scheduledFutureScheduleWithFixedDelay;
        }

        void a() {
            if (this.f103136b.isEmpty()) {
                return;
            }
            long jNanoTime = System.nanoTime();
            for (c cVar : this.f103136b) {
                if (cVar.i() > jNanoTime) {
                    return;
                }
                if (this.f103136b.remove(cVar)) {
                    this.f103137c.a(cVar);
                }
            }
        }

        c b() {
            if (this.f103137c.isDisposed()) {
                return g.f103128m;
            }
            while (!this.f103136b.isEmpty()) {
                c cVarPoll = this.f103136b.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f103140f);
            this.f103137c.c(cVar);
            return cVar;
        }

        long c() {
            return System.nanoTime();
        }

        void d(c cVar) {
            cVar.j(System.nanoTime() + this.f103135a);
            this.f103136b.offer(cVar);
        }

        void e() {
            this.f103137c.dispose();
            Future<?> future = this.f103139e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f103138d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    static final class b extends j0.c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f103142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c f103143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f103144d = new AtomicBoolean();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.disposables.b f103141a = new io.reactivex.disposables.b();

        b(a aVar) {
            this.f103142b = aVar;
            this.f103143c = aVar.b();
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c c(@pb.f Runnable runnable, long j10, @pb.f TimeUnit timeUnit) {
            return this.f103141a.isDisposed() ? io.reactivex.internal.disposables.e.INSTANCE : this.f103143c.e(runnable, j10, timeUnit, this.f103141a);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f103144d.compareAndSet(false, true)) {
                this.f103141a.dispose();
                if (g.f103131p) {
                    this.f103143c.e(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.f103142b.d(this.f103143c);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103144d.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103142b.d(this.f103143c);
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    static final class c extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f103145c;

        c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f103145c = 0L;
        }

        public long i() {
            return this.f103145c;
        }

        public void j(long j10) {
            this.f103145c = j10;
        }
    }

    static {
        c cVar = new c(new k("RxCachedThreadSchedulerShutdown"));
        f103128m = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        k kVar = new k("RxCachedThreadScheduler", iMax, false);
        f103121f = kVar;
        f103123h = new k("RxCachedWorkerPoolEvictor", iMax, false);
        f103131p = Boolean.getBoolean("rx2.io-scheduled-release");
        a aVar = new a(0L, null, kVar);
        f103132q = aVar;
        aVar.e();
    }

    public g() {
        this(f103121f);
    }

    @Override // io.reactivex.j0
    @pb.f
    public j0.c d() {
        return new b(this.f103134d.get());
    }

    @Override // io.reactivex.j0
    public void i() {
        a aVar;
        a aVar2;
        do {
            aVar = this.f103134d.get();
            aVar2 = f103132q;
            if (aVar == aVar2) {
                return;
            }
        } while (!a2.a(this.f103134d, aVar, aVar2));
        aVar.e();
    }

    @Override // io.reactivex.j0
    public void j() {
        a aVar = new a(f103126k, f103127l, this.f103133c);
        if (a2.a(this.f103134d, f103132q, aVar)) {
            return;
        }
        aVar.e();
    }

    public int l() {
        return this.f103134d.get().f103137c.g();
    }

    public g(ThreadFactory threadFactory) {
        this.f103133c = threadFactory;
        this.f103134d = new AtomicReference<>(f103132q);
        j();
    }
}