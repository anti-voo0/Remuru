package com.amap.api.col.s;

import android.content.Context;
import android.os.Looper;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: SDKLogHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends f1 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ExecutorService f71147e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static WeakReference<Context> f71149g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f71151d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Set<Integer> f71148f = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadFactory f71150h = new b();

    /* JADX INFO: compiled from: SDKLogHandler.java */
    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t0 f71152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f71153b;

        a(t0 t0Var, boolean z10) {
            this.f71152a = t0Var;
            this.f71153b = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                synchronized (Looper.getMainLooper()) {
                    g1.e(this.f71152a);
                }
                if (this.f71153b) {
                    j1.d(i1.this.f71151d);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: SDKLogHandler.java */
    static class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f71155a = new AtomicInteger(1);

        /* JADX INFO: compiled from: SDKLogHandler.java */
        final class a extends Thread {
            a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            }
        }

        b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new a(runnable, "pama#" + this.f71155a.getAndIncrement());
        }
    }

    private i1(Context context) {
        this.f71151d = context;
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.f71055a = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f71056b = true;
                return;
            }
            String string = defaultUncaughtExceptionHandler.toString();
            if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                this.f71056b = false;
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f71056b = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized i1 g(Context context, t0 t0Var) throws bh {
        if (t0Var == null) {
            throw new bh("sdk info is null");
        }
        if (t0Var.d() == null || "".equals(t0Var.d())) {
            throw new bh("sdk name is invalid");
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!f71148f.add(Integer.valueOf(t0Var.hashCode()))) {
            return (i1) f1.f71054c;
        }
        f1 f1Var = f1.f71054c;
        if (f1Var == null) {
            f1.f71054c = new i1(context);
        } else {
            f1Var.f71056b = false;
        }
        f1 f1Var2 = f1.f71054c;
        f1Var2.c(t0Var, f1Var2.f71056b);
        return (i1) f1.f71054c;
    }

    public static void h(t0 t0Var, String str, bh bhVar) {
        j(t0Var, str, bhVar.e(), bhVar.f(), bhVar.g(), bhVar.d());
    }

    public static void i(t0 t0Var, String str, String str2, String str3, String str4) {
        j(t0Var, str, str2, str3, "", str4);
    }

    public static void j(t0 t0Var, String str, String str2, String str3, String str4, String str5) {
        try {
            if (f1.f71054c != null) {
                f1.f71054c.b(t0Var, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",csid:" + str4 + ",code:" + str5, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    public static void k() {
        WeakReference<Context> weakReference = f71149g;
        if (weakReference != null && weakReference.get() != null) {
            g1.c(f71149g.get());
            return;
        }
        f1 f1Var = f1.f71054c;
        if (f1Var != null) {
            f1Var.a();
        }
    }

    public static void l(t0 t0Var, String str, String str2) {
        try {
            f1 f1Var = f1.f71054c;
            if (f1Var != null) {
                f1Var.b(t0Var, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static synchronized ExecutorService n() {
        try {
            ExecutorService executorService = f71147e;
            if (executorService == null || executorService.isShutdown()) {
                f71147e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256), f71150h);
            }
        } catch (Throwable unused) {
        }
        return f71147e;
    }

    public static void o(Throwable th, String str, String str2) {
        try {
            f1 f1Var = f1.f71054c;
            if (f1Var != null) {
                f1Var.d(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static synchronized i1 p() {
        return (i1) f1.f71054c;
    }

    @Override // com.amap.api.col.s.f1
    protected final void a() {
        g1.c(this.f71151d);
    }

    @Override // com.amap.api.col.s.f1
    protected final void b(t0 t0Var, String str, String str2) {
        j1.h(t0Var, this.f71151d, str2, str);
    }

    @Override // com.amap.api.col.s.f1
    protected final void c(t0 t0Var, boolean z10) {
        try {
            ExecutorService executorServiceN = n();
            if (executorServiceN != null && !executorServiceN.isShutdown()) {
                executorServiceN.submit(new a(t0Var, z10));
            }
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.col.s.f1
    protected final void d(Throwable th, int i10, String str, String str2) {
        j1.g(this.f71151d, th, i10, str, str2);
    }

    public final void m(Throwable th, String str, String str2) {
        if (th == null) {
            return;
        }
        try {
            d(th, 1, str, str2);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        d(th, 0, null, null);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f71055a;
        if (uncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.f71055a.uncaughtException(thread, th);
        }
    }
}