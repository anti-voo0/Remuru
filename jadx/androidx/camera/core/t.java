package androidx.camera.core;

import androidx.annotation.c1;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CameraExecutor.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class t implements Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f5623d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f5624e = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5626a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("mExecutorLock")
    @androidx.annotation.o0
    private ThreadPoolExecutor f5627b = b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f5622c = "CameraExecutor";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadFactory f5625f = new a();

    /* JADX INFO: compiled from: CameraExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f5628b = "CameraX-core_camera_%d";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f5629a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@androidx.annotation.o0 Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f5629a.getAndIncrement())));
            return thread;
        }
    }

    private static ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f5625f);
        threadPoolExecutor.setRejectedExecutionHandler(new s());
        return threadPoolExecutor;
    }

    void c() {
        synchronized (this.f5626a) {
            try {
                if (!this.f5627b.isShutdown()) {
                    this.f5627b.shutdown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(@androidx.annotation.o0 androidx.camera.core.impl.c0 c0Var) {
        ThreadPoolExecutor threadPoolExecutor;
        c0Var.getClass();
        synchronized (this.f5626a) {
            try {
                if (this.f5627b.isShutdown()) {
                    this.f5627b = b();
                }
                threadPoolExecutor = this.f5627b;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, c0Var.c().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@androidx.annotation.o0 Runnable runnable) {
        runnable.getClass();
        synchronized (this.f5626a) {
            this.f5627b.execute(runnable);
        }
    }
}