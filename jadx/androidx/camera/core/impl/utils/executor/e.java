package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.activity.d1;
import androidx.annotation.o0;
import androidx.camera.core.impl.utils.futures.n;
import androidx.concurrent.futures.d;
import com.google.common.util.concurrent.t1;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends AbstractExecutorService implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal<ScheduledExecutorService> f4730b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f4731a;

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    class a extends ThreadLocal<ScheduledExecutorService> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return h.a();
            }
            if (Looper.myLooper() != null) {
                return new e(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    class b implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f4732a;

        b(Runnable runnable) {
            this.f4732a = runnable;
        }

        public Void a() {
            this.f4732a.run();
            return null;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            a();
            return null;
        }
    }

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    private static class c<V> implements RunnableScheduledFuture<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<d.a<V>> f4734a = new AtomicReference<>(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f4735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Callable<V> f4736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final t1<V> f4737d;

        /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
        class a implements d.c<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Handler f4738a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Callable f4739b;

            /* JADX INFO: renamed from: androidx.camera.core.impl.utils.executor.e$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
            class RunnableC0018a implements Runnable {
                RunnableC0018a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f4734a.getAndSet(null) != null) {
                        a aVar = a.this;
                        aVar.f4738a.removeCallbacks(c.this);
                    }
                }
            }

            a(Handler handler, Callable callable) {
                this.f4738a = handler;
                this.f4739b = callable;
            }

            @Override // androidx.concurrent.futures.d.c
            public Object a(@o0 d.a<V> aVar) throws RejectedExecutionException {
                aVar.a(new RunnableC0018a(), d.a());
                c.this.f4734a.set(aVar);
                return "HandlerScheduledFuture-" + this.f4739b.toString();
            }
        }

        c(Handler handler, long j10, Callable<V> callable) {
            this.f4735b = j10;
            this.f4736c = callable;
            this.f4737d = androidx.concurrent.futures.d.a(new a(handler, callable));
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return this.f4737d.cancel(z10);
        }

        @Override // java.util.concurrent.Future
        public V get() throws ExecutionException, InterruptedException {
            return this.f4737d.get();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f4735b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f4737d.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f4737d.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            d.a andSet = this.f4734a.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.c(this.f4736c.call());
                } catch (Exception e10) {
                    andSet.f(e10);
                }
            }
        }

        @Override // java.util.concurrent.Future
        public V get(long j10, @o0 TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f4737d.get(j10, timeUnit);
        }
    }

    e(@o0 Handler handler) {
        this.f4731a = handler;
    }

    private RejectedExecutionException a() {
        return new RejectedExecutionException(this.f4731a + " is shutting down");
    }

    static ScheduledExecutorService b() {
        ScheduledExecutorService scheduledExecutorService = f4730b.get();
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException("Current thread has no looper!");
        }
        e eVar = new e(new Handler(looperMyLooper));
        f4730b.set(eVar);
        return eVar;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, @o0 TimeUnit timeUnit) {
        throw new UnsupportedOperationException(e.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        d1.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@o0 Runnable runnable) {
        if (!this.f4731a.post(runnable)) {
            throw a();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(@o0 Runnable runnable, long j10, @o0 TimeUnit timeUnit) {
        return schedule(new b(runnable), j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    @o0
    public ScheduledFuture<?> scheduleAtFixedRate(@o0 Runnable runnable, long j10, long j11, @o0 TimeUnit timeUnit) {
        throw new UnsupportedOperationException(e.class.getSimpleName().concat(" does not yet support fixed-rate scheduling."));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    @o0
    public ScheduledFuture<?> scheduleWithFixedDelay(@o0 Runnable runnable, long j10, long j11, @o0 TimeUnit timeUnit) {
        throw new UnsupportedOperationException(e.class.getSimpleName().concat(" does not yet support fixed-delay scheduling."));
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException(e.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    @Override // java.util.concurrent.ExecutorService
    @o0
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(e.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    @o0
    public <V> ScheduledFuture<V> schedule(@o0 Callable<V> callable, long j10, @o0 TimeUnit timeUnit) {
        long jConvert = TimeUnit.MILLISECONDS.convert(j10, timeUnit) + SystemClock.uptimeMillis();
        c cVar = new c(this.f4731a, jConvert, callable);
        return this.f4731a.postAtTime(cVar, jConvert) ? cVar : n.o(a());
    }
}