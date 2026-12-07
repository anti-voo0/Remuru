package com.nostra13.universalimageloader.core;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import androidx.compose.material3.ob;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DefaultConfigurationFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.nostra13.universalimageloader.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultConfigurationFactory.java */
    private static class ThreadFactoryC0993a implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final AtomicInteger f93107e = new AtomicInteger(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f93110c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f93111d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f93109b = new AtomicInteger(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadGroup f93108a = Thread.currentThread().getThreadGroup();

        ThreadFactoryC0993a(int i10, String str) {
            this.f93111d = i10;
            StringBuilder sbA = ob.a(str);
            sbA.append(f93107e.getAndIncrement());
            sbA.append("-thread-");
            this.f93110c = sbA.toString();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f93108a, runnable, this.f93110c + this.f93109b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(this.f93111d);
            return thread;
        }
    }

    public static com.nostra13.universalimageloader.core.display.a a() {
        return new com.nostra13.universalimageloader.core.display.f();
    }

    public static c8.a b(Context context, d8.a aVar, long j10, int i10) {
        d8.a aVar2;
        File fileH = h(context);
        if (j10 > 0 || i10 > 0) {
            try {
                aVar2 = aVar;
            } catch (IOException e10) {
                e = e10;
                aVar2 = aVar;
            }
            try {
                return new com.nostra13.universalimageloader.cache.disc.impl.ext.b(com.nostra13.universalimageloader.utils.f.e(context, "uil-images"), fileH, aVar2, j10, i10);
            } catch (IOException e11) {
                e = e11;
                com.nostra13.universalimageloader.utils.d.d(e);
                return new com.nostra13.universalimageloader.cache.disc.impl.c(com.nostra13.universalimageloader.utils.f.b(context, true), fileH, aVar2);
            }
        }
        aVar2 = aVar;
        return new com.nostra13.universalimageloader.cache.disc.impl.c(com.nostra13.universalimageloader.utils.f.b(context, true), fileH, aVar2);
    }

    public static Executor c(int i10, int i11, com.nostra13.universalimageloader.core.assist.g gVar) {
        return new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) (gVar == com.nostra13.universalimageloader.core.assist.g.LIFO ? new com.nostra13.universalimageloader.core.assist.deque.c() : new LinkedBlockingQueue()), new ThreadFactoryC0993a(i11, "uil-pool-"));
    }

    public static d8.a d() {
        return new d8.b();
    }

    public static com.nostra13.universalimageloader.core.decode.b e(boolean z10) {
        return new com.nostra13.universalimageloader.core.decode.a(z10);
    }

    public static com.nostra13.universalimageloader.core.download.b f(Context context) {
        return new com.nostra13.universalimageloader.core.download.a(context);
    }

    public static com.nostra13.universalimageloader.cache.memory.c g(Context context, int i10) {
        if (i10 == 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            int memoryClass = activityManager.getMemoryClass();
            if (m(context)) {
                memoryClass = activityManager.getLargeMemoryClass();
            }
            i10 = (memoryClass * 1048576) / 8;
        }
        return new com.nostra13.universalimageloader.cache.memory.impl.f(i10);
    }

    private static File h(Context context) {
        File fileB = com.nostra13.universalimageloader.utils.f.b(context, false);
        File file = new File(fileB, "uil-images");
        return (file.exists() || file.mkdir()) ? file : fileB;
    }

    public static Executor i() {
        return Executors.newCachedThreadPool(new ThreadFactoryC0993a(5, "uil-pool-d-"));
    }

    private static ThreadFactory j(int i10, String str) {
        return new ThreadFactoryC0993a(i10, str);
    }

    @TargetApi(11)
    private static int k(ActivityManager activityManager) {
        return activityManager.getLargeMemoryClass();
    }

    private static boolean l() {
        return true;
    }

    @TargetApi(11)
    private static boolean m(Context context) {
        return (context.getApplicationInfo().flags & 1048576) != 0;
    }
}