package com.amap.api.col.s;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ThreadPoolExecutorUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile o f71338c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BlockingQueue<Runnable> f71339a = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f71340b;

    private o() {
        this.f71340b = null;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        this.f71340b = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors * 2, 1L, TimeUnit.SECONDS, this.f71339a, new ThreadPoolExecutor.AbortPolicy());
    }

    public static o a() {
        if (f71338c == null) {
            synchronized (o.class) {
                try {
                    if (f71338c == null) {
                        f71338c = new o();
                    }
                } finally {
                }
            }
        }
        return f71338c;
    }

    public static void c() {
        if (f71338c != null) {
            synchronized (o.class) {
                try {
                    if (f71338c != null) {
                        f71338c.f71340b.shutdownNow();
                        f71338c.f71340b = null;
                        f71338c = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void b(Runnable runnable) {
        ExecutorService executorService = this.f71340b;
        if (executorService != null) {
            executorService.execute(runnable);
        }
    }
}