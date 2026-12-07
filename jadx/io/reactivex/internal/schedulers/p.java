package io.reactivex.internal.schedulers;

import androidx.compose.animation.core.a2;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SchedulerPoolFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f103168b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f103170d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f103167a = "rx2.purge-enabled";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f103169c = "rx2.purge-period-seconds";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final AtomicReference<ScheduledExecutorService> f103171e = new AtomicReference<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Map<ScheduledThreadPoolExecutor, Object> f103172f = new ConcurrentHashMap();

    /* JADX INFO: compiled from: SchedulerPoolFactory.java */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList(p.f103172f.keySet());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) obj;
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    p.f103172f.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* JADX INFO: compiled from: SchedulerPoolFactory.java */
    static final class b implements qb.o<String, String> {
        b() {
        }

        public String a(String str) throws Exception {
            return System.getProperty(str);
        }

        @Override // qb.o
        public String apply(String str) throws Exception {
            return System.getProperty(str);
        }
    }

    static {
        b bVar = new b();
        boolean zB = b(true, "rx2.purge-enabled", true, true, bVar);
        f103168b = zB;
        f103170d = c(zB, "rx2.purge-period-seconds", 1, 1, bVar);
        e();
    }

    private p() {
        throw new IllegalStateException("No instances!");
    }

    public static ScheduledExecutorService a(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        f(f103168b, scheduledExecutorServiceNewScheduledThreadPool);
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    static boolean b(boolean z10, String str, boolean z11, boolean z12, qb.o<String, String> oVar) {
        if (!z10) {
            return z12;
        }
        try {
            String strApply = oVar.apply(str);
            if (strApply != null) {
                return "true".equals(strApply);
            }
        } catch (Throwable unused) {
        }
        return z11;
    }

    static int c(boolean z10, String str, int i10, int i11, qb.o<String, String> oVar) {
        if (!z10) {
            return i11;
        }
        try {
            String strApply = oVar.apply(str);
            if (strApply != null) {
                return Integer.parseInt(strApply);
            }
        } catch (Throwable unused) {
        }
        return i10;
    }

    public static void d() {
        ScheduledExecutorService andSet = f103171e.getAndSet(null);
        if (andSet != null) {
            andSet.shutdownNow();
        }
        f103172f.clear();
    }

    public static void e() {
        g(f103168b);
    }

    static void f(boolean z10, ScheduledExecutorService scheduledExecutorService) {
        if (z10 && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f103172f.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }

    static void g(boolean z10) {
        if (!z10) {
            return;
        }
        while (true) {
            AtomicReference<ScheduledExecutorService> atomicReference = f103171e;
            ScheduledExecutorService scheduledExecutorService = atomicReference.get();
            if (scheduledExecutorService != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new k("RxSchedulerPurge"));
            if (a2.a(atomicReference, scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                a aVar = new a();
                int i10 = f103170d;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(aVar, i10, i10, TimeUnit.SECONDS);
                return;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
    }
}