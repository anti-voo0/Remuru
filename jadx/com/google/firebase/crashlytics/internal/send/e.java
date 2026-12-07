package com.google.firebase.crashlytics.internal.send;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import com.google.android.datatransport.f;
import com.google.android.datatransport.h;
import com.google.android.datatransport.l;
import com.google.android.datatransport.runtime.n;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.c1;
import com.google.firebase.crashlytics.internal.common.k0;
import com.google.firebase.crashlytics.internal.common.x;
import com.google.firebase.crashlytics.internal.g;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ReportQueue.java */
/* JADX INFO: loaded from: classes5.dex */
final class e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f89231l = 1000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f89232m = 60000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f89233n = 3600000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f89234o = 2000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f89235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f89236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f89237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f89238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f89239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue<Runnable> f89240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ThreadPoolExecutor f89241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l<g0> f89242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final k0 f89243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f89244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f89245k;

    /* JADX INFO: compiled from: ReportQueue.java */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f89246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TaskCompletionSource<x> f89247b;

        @Override // java.lang.Runnable
        public void run() {
            e.this.n(this.f89246a, this.f89247b);
            e.this.f89243i.e();
            double dG = e.this.g();
            g.f().b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dG / 1000.0d)) + " s for report: " + this.f89246a.d());
            e.o(dG);
        }

        private b(x xVar, TaskCompletionSource<x> taskCompletionSource) {
            this.f89246a = xVar;
            this.f89247b = taskCompletionSource;
        }
    }

    e(l<g0> lVar, com.google.firebase.crashlytics.internal.settings.d dVar, k0 k0Var) {
        this(dVar.f89275f, dVar.f89276g, ((long) dVar.f89277h) * 1000, lVar, k0Var);
    }

    public static /* synthetic */ void a(e eVar, TaskCompletionSource taskCompletionSource, boolean z10, x xVar, Exception exc) {
        eVar.getClass();
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (z10) {
            eVar.j();
        }
        taskCompletionSource.trySetResult(xVar);
    }

    public static /* synthetic */ void b(e eVar, CountDownLatch countDownLatch) {
        eVar.getClass();
        try {
            n.a(eVar.f89242h, h.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double g() {
        return Math.min(3600000.0d, Math.pow(this.f89236b, h()) * (60000.0d / this.f89235a));
    }

    private int h() {
        if (this.f89245k == 0) {
            this.f89245k = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f89245k) / this.f89237c);
        int iMin = l() ? Math.min(100, this.f89244j + iCurrentTimeMillis) : Math.max(0, this.f89244j - iCurrentTimeMillis);
        if (this.f89244j != iMin) {
            this.f89244j = iMin;
            this.f89245k = System.currentTimeMillis();
        }
        return iMin;
    }

    private boolean k() {
        return this.f89240f.size() < this.f89239e;
    }

    private boolean l() {
        return this.f89240f.size() == this.f89239e;
    }

    private long m() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(final x xVar, final TaskCompletionSource<x> taskCompletionSource) {
        g.f().b("Sending report through Google DataTransport: " + xVar.d());
        final boolean z10 = SystemClock.elapsedRealtime() - this.f89238d < 2000;
        this.f89242h.a(f.z(xVar.b()), new com.google.android.datatransport.n() { // from class: com.google.firebase.crashlytics.internal.send.d
            @Override // com.google.android.datatransport.n
            public final void a(Exception exc) {
                e.a(this.f89227a, taskCompletionSource, z10, xVar, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(double d10) {
        try {
            Thread.sleep((long) d10);
        } catch (InterruptedException unused) {
        }
    }

    TaskCompletionSource<x> i(x xVar, boolean z10) {
        synchronized (this.f89240f) {
            try {
                TaskCompletionSource<x> taskCompletionSource = new TaskCompletionSource<>();
                if (!z10) {
                    n(xVar, taskCompletionSource);
                    return taskCompletionSource;
                }
                this.f89243i.d();
                if (!k()) {
                    h();
                    g.f().b("Dropping report due to queue being full: " + xVar.d());
                    this.f89243i.c();
                    taskCompletionSource.trySetResult(xVar);
                    return taskCompletionSource;
                }
                g.f().b("Enqueueing report: " + xVar.d());
                g.f().b("Queue size: " + this.f89240f.size());
                this.f89241g.execute(new b(xVar, taskCompletionSource));
                g.f().b("Closing task for report: " + xVar.d());
                taskCompletionSource.trySetResult(xVar);
                return taskCompletionSource;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"DiscouragedApi", "ThreadPoolCreation"})
    public void j() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: com.google.firebase.crashlytics.internal.send.c
            @Override // java.lang.Runnable
            public final void run() {
                e.b(this.f89225a, countDownLatch);
            }
        }).start();
        c1.g(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    @SuppressLint({"ThreadPoolCreation"})
    e(double d10, double d11, long j10, l<g0> lVar, k0 k0Var) {
        this.f89235a = d10;
        this.f89236b = d11;
        this.f89237c = j10;
        this.f89242h = lVar;
        this.f89243i = k0Var;
        this.f89238d = SystemClock.elapsedRealtime();
        int i10 = (int) d10;
        this.f89239e = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.f89240f = arrayBlockingQueue;
        this.f89241g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f89244j = 0;
        this.f89245k = 0L;
    }
}