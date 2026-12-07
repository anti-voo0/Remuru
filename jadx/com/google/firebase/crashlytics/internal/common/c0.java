package com.google.firebase.crashlytics.internal.common;

import android.annotation.SuppressLint;
import androidx.camera.camera2.internal.q2;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ExecutorUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f88441a = 2;

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f88442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicLong f88443b;

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorUtils.java */
        class C0934a extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f88444a;

            C0934a(Runnable runnable) {
                this.f88444a = runnable;
            }

            @Override // com.google.firebase.crashlytics.internal.common.e
            public void a() {
                this.f88444a.run();
            }
        }

        a(String str, AtomicLong atomicLong) {
            this.f88442a = str;
            this.f88443b = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C0934a(runnable));
            threadNewThread.setName(this.f88442a + this.f88443b.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f88446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ExecutorService f88447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f88448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TimeUnit f88449d;

        b(String str, ExecutorService executorService, long j10, TimeUnit timeUnit) {
            this.f88446a = str;
            this.f88447b = executorService;
            this.f88448c = j10;
            this.f88449d = timeUnit;
        }

        @Override // com.google.firebase.crashlytics.internal.common.e
        public void a() {
            try {
                com.google.firebase.crashlytics.internal.g.f().b("Executing shutdown hook for " + this.f88446a);
                this.f88447b.shutdown();
                if (this.f88447b.awaitTermination(this.f88448c, this.f88449d)) {
                    return;
                }
                com.google.firebase.crashlytics.internal.g.f().b(this.f88446a + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f88447b.shutdownNow();
            } catch (InterruptedException unused) {
                com.google.firebase.crashlytics.internal.g.f().b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f88446a));
                this.f88447b.shutdownNow();
            }
        }
    }

    private c0() {
    }

    private static void a(String str, ExecutorService executorService) {
        b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    @SuppressLint({"ThreadPoolCreation"})
    private static void b(String str, ExecutorService executorService, long j10, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j10, timeUnit), q2.a("Crashlytics Shutdown Hook for ", str)));
    }

    public static ExecutorService c(String str) {
        ExecutorService executorServiceF = f(e(str), new ThreadPoolExecutor.DiscardPolicy());
        a(str, executorServiceF);
        return executorServiceF;
    }

    public static ScheduledExecutorService d(String str) {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(e(str));
        a(str, scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        return scheduledExecutorServiceNewSingleThreadScheduledExecutor;
    }

    public static ThreadFactory e(String str) {
        return new a(str, new AtomicLong(1L));
    }

    @SuppressLint({"ThreadPoolCreation"})
    private static ExecutorService f(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}