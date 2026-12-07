package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.activity.d1;
import androidx.annotation.g0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: GlideExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f75244d = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f75249i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile int f75250j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f75251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f75242b = "source";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f75243c = "disk-cache";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f75245e = "GlideExecutor";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f75246f = "source-unlimited";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f75247g = "animation";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f75248h = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlideExecutor.java */
    public static final class C0788a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final long f75252g = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f75253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f75254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f75255c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @o0
        private c f75256d = c.f75268d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f75257e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f75258f;

        C0788a(boolean z10) {
            this.f75253a = z10;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f75257e)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f75257e);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f75254b, this.f75255c, this.f75258f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new b(this.f75257e, this.f75256d, this.f75253a));
            if (this.f75258f != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public C0788a b(String str) {
            this.f75257e = str;
            return this;
        }

        public C0788a c(@g0(from = 1) int i10) {
            this.f75254b = i10;
            this.f75255c = i10;
            return this;
        }

        public C0788a d(long j10) {
            this.f75258f = j10;
            return this;
        }

        public C0788a e(@o0 c cVar) {
            this.f75256d = cVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f75259e = 9;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f75260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f75261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f75262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f75263d;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0789a extends Thread {
            C0789a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (b.this.f75262c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    b.this.f75261b.a(th);
                }
            }
        }

        b(String str, c cVar, boolean z10) {
            this.f75260a = str;
            this.f75261b = cVar;
            this.f75262c = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(@o0 Runnable runnable) {
            C0789a c0789a;
            c0789a = new C0789a(runnable, "glide-" + this.f75260a + "-thread-" + this.f75263d);
            this.f75263d = this.f75263d + 1;
            return c0789a;
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f75265a = new C0790a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f75266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f75267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f75268d;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0790a implements c {
            C0790a() {
            }

            @Override // com.bumptech.glide.load.engine.executor.a.c
            public void a(Throwable th) {
            }
        }

        /* JADX INFO: compiled from: GlideExecutor.java */
        class b implements c {
            b() {
            }

            @Override // com.bumptech.glide.load.engine.executor.a.c
            public void a(Throwable th) {
                if (th != null) {
                    Log.isLoggable("GlideExecutor", 6);
                }
            }
        }

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.a$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0791c implements c {
            C0791c() {
            }

            @Override // com.bumptech.glide.load.engine.executor.a.c
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f75266b = bVar;
            f75267c = new C0791c();
            f75268d = bVar;
        }

        void a(Throwable th);
    }

    @m1
    a(ExecutorService executorService) {
        this.f75251a = executorService;
    }

    public static int a() {
        if (f75250j == 0) {
            f75250j = Math.min(4, com.bumptech.glide.load.engine.executor.b.a());
        }
        return f75250j;
    }

    public static C0788a b() {
        int i10 = a() >= 4 ? 2 : 1;
        C0788a c0788a = new C0788a(true);
        c0788a.c(i10);
        c0788a.b("animation");
        return c0788a;
    }

    public static a c() {
        return b().a();
    }

    @Deprecated
    public static a d(int i10, c cVar) {
        C0788a c0788aB = b();
        c0788aB.c(i10);
        c0788aB.e(cVar);
        return c0788aB.a();
    }

    public static C0788a e() {
        C0788a c0788a = new C0788a(true);
        c0788a.c(1);
        c0788a.b("disk-cache");
        return c0788a;
    }

    public static a f() {
        return e().a();
    }

    @Deprecated
    public static a g(int i10, String str, c cVar) {
        C0788a c0788aE = e();
        c0788aE.c(i10);
        c0788aE.b(str);
        c0788aE.e(cVar);
        return c0788aE.a();
    }

    @Deprecated
    public static a h(c cVar) {
        C0788a c0788aE = e();
        c0788aE.e(cVar);
        return c0788aE.a();
    }

    public static C0788a i() {
        C0788a c0788a = new C0788a(false);
        c0788a.c(a());
        c0788a.b("source");
        return c0788a;
    }

    public static a k() {
        return i().a();
    }

    @Deprecated
    public static a o(int i10, String str, c cVar) {
        C0788a c0788aI = i();
        c0788aI.c(i10);
        c0788aI.b(str);
        c0788aI.e(cVar);
        return c0788aI.a();
    }

    @Deprecated
    public static a p(c cVar) {
        C0788a c0788aI = i();
        c0788aI.e(cVar);
        return c0788aI.a();
    }

    public static a r() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f75248h, TimeUnit.MILLISECONDS, new SynchronousQueue(), new b("source-unlimited", c.f75268d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, @o0 TimeUnit timeUnit) throws InterruptedException {
        return this.f75251a.awaitTermination(j10, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        d1.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@o0 Runnable runnable) {
        this.f75251a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @o0
    public <T> List<Future<T>> invokeAll(@o0 Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f75251a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @o0
    public <T> T invokeAny(@o0 Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f75251a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f75251a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f75251a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f75251a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @o0
    public List<Runnable> shutdownNow() {
        return this.f75251a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @o0
    public Future<?> submit(@o0 Runnable runnable) {
        return this.f75251a.submit(runnable);
    }

    public String toString() {
        return this.f75251a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    @o0
    public <T> List<Future<T>> invokeAll(@o0 Collection<? extends Callable<T>> collection, long j10, @o0 TimeUnit timeUnit) throws InterruptedException {
        return this.f75251a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@o0 Collection<? extends Callable<T>> collection, long j10, @o0 TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f75251a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @o0
    public <T> Future<T> submit(@o0 Runnable runnable, T t10) {
        return this.f75251a.submit(runnable, t10);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@o0 Callable<T> callable) {
        return this.f75251a.submit(callable);
    }
}