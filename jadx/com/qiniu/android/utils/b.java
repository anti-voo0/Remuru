package com.qiniu.android.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AsyncRun.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f94362a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f94363b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f94364c = 6;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ExecutorService f94365d = new ThreadPoolExecutor(f94363b, f94364c, 1000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());

    /* JADX INFO: compiled from: AsyncRun.java */
    class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f94366a;

        a(Runnable runnable) {
            this.f94366a = runnable;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            b.f94362a.post(this.f94366a);
            cancel();
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.utils.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncRun.java */
    class C1026b extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f94367a;

        C1026b(Runnable runnable) {
            this.f94367a = runnable;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            b.f94365d.submit(this.f94367a);
            cancel();
        }
    }

    private b() {
    }

    private static void c(int i10, TimerTask timerTask) {
        new Timer().schedule(timerTask, i10);
    }

    public static void d(int i10, Runnable runnable) {
        c(i10, new C1026b(runnable));
    }

    public static void e(Runnable runnable) {
        f94365d.submit(runnable);
    }

    public static void f(int i10, Runnable runnable) {
        c(i10, new a(runnable));
    }

    public static void g(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            f94362a.post(runnable);
        }
    }
}