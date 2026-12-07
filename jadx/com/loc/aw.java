package com.loc;

import android.content.Context;
import android.os.Looper;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: SDKLogHandler.java */
/* JADX INFO: loaded from: classes5.dex */
public final class aw extends at implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ExecutorService f91607e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static WeakReference<Context> f91609g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f91611d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Set<Integer> f91608f = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadFactory f91610h = new ThreadFactory() { // from class: com.loc.aw.2

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f91615a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "pama#" + this.f91615a.getAndIncrement()) { // from class: com.loc.aw.2.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        super.run();
                    } catch (Throwable unused) {
                    }
                }
            };
        }
    };

    private aw(Context context) {
        this.f91611d = context;
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.f91589b = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
            } else {
                String string = defaultUncaughtExceptionHandler.toString();
                if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                    this.f91590c = false;
                    return;
                }
                Thread.setDefaultUncaughtExceptionHandler(this);
            }
            this.f91590c = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized void b() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            ExecutorService executorService = f91607e;
            if (executorService != null) {
                executorService.shutdown();
            }
            bm.a();
        } finally {
        }
        try {
            if (at.f91588a != null) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                at atVar = at.f91588a;
                if (defaultUncaughtExceptionHandler == atVar && (uncaughtExceptionHandler = atVar.f91589b) != null) {
                    Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
                }
            }
            at.f91588a = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void c() {
        WeakReference<Context> weakReference = f91609g;
        if (weakReference != null && weakReference.get() != null) {
            au.a(f91609g.get());
            return;
        }
        at atVar = at.f91588a;
        if (atVar != null) {
            atVar.a();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        a(th, 0, null, null);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f91589b;
        if (uncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.f91589b.uncaughtException(thread, th);
        }
    }

    public static synchronized aw a(Context context, x xVar) throws l {
        if (xVar == null) {
            throw new l("sdk info is null");
        }
        if (xVar.a() == null || "".equals(xVar.a())) {
            throw new l("sdk name is invalid");
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!f91608f.add(Integer.valueOf(xVar.hashCode()))) {
            return (aw) at.f91588a;
        }
        at atVar = at.f91588a;
        if (atVar == null) {
            at.f91588a = new aw(context);
        } else {
            atVar.f91590c = false;
        }
        at atVar2 = at.f91588a;
        atVar2.a(xVar, atVar2.f91590c);
        return (aw) at.f91588a;
    }

    public static void b(x xVar, String str, String str2) {
        try {
            at atVar = at.f91588a;
            if (atVar != null) {
                atVar.a(xVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(Throwable th, String str, String str2) {
        try {
            at atVar = at.f91588a;
            if (atVar != null) {
                atVar.a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.loc.at
    protected final void a() {
        au.a(this.f91611d);
    }

    public static void a(x xVar, String str, l lVar) {
        if (lVar != null) {
            a(xVar, str, lVar.c(), lVar.d(), lVar.e(), lVar.b());
        }
    }

    @Override // com.loc.at
    protected final void a(x xVar, String str, String str2) {
        ax.a(xVar, this.f91611d, str2, str);
    }

    public static void a(x xVar, String str, String str2, String str3, String str4) {
        a(xVar, str, str2, str3, "", str4);
    }

    public static void a(x xVar, String str, String str2, String str3, String str4, String str5) {
        try {
            if (at.f91588a != null) {
                at.f91588a.a(xVar, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",csid:" + str4 + ",code:" + str5, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.loc.at
    protected final void a(final x xVar, final boolean z10) {
        try {
            ct.a().b(new cu() { // from class: com.loc.aw.1
                @Override // com.loc.cu
                public final void a() {
                    try {
                        synchronized (Looper.getMainLooper()) {
                            au.a(xVar);
                        }
                        if (z10) {
                            ax.a(aw.this.f91611d);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.loc.at
    protected final void a(Throwable th, int i10, String str, String str2) {
        ax.a(this.f91611d, th, i10, str, str2);
    }
}