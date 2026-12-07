package com.android.volley;

import android.os.Process;
import androidx.annotation.m1;
import com.android.volley.e;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: CacheDispatcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends Thread {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f72544g = t.f72611b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<n<?>> f72545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue<n<?>> f72546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f72547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f72548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f72549e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f72550f;

    /* JADX INFO: compiled from: CacheDispatcher.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f72551a;

        a(n nVar) {
            this.f72551a = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.this.f72546b.put(this.f72551a);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public f(BlockingQueue<n<?>> blockingQueue, BlockingQueue<n<?>> blockingQueue2, e eVar, r rVar) {
        this.f72545a = blockingQueue;
        this.f72546b = blockingQueue2;
        this.f72547c = eVar;
        this.f72548d = rVar;
        this.f72550f = new u(this, blockingQueue2, rVar);
    }

    private void b() throws InterruptedException {
        c(this.f72545a.take());
    }

    @m1
    void c(n<?> nVar) throws InterruptedException {
        nVar.addMarker("cache-queue-take");
        nVar.sendEvent(1);
        try {
            if (nVar.isCanceled()) {
                nVar.finish("cache-discard-canceled");
                return;
            }
            e.a aVar = this.f72547c.get(nVar.getCacheKey());
            if (aVar == null) {
                nVar.addMarker("cache-miss");
                if (!this.f72550f.c(nVar)) {
                    this.f72546b.put(nVar);
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (aVar.b(jCurrentTimeMillis)) {
                nVar.addMarker("cache-hit-expired");
                nVar.setCacheEntry(aVar);
                if (!this.f72550f.c(nVar)) {
                    this.f72546b.put(nVar);
                }
                return;
            }
            nVar.addMarker("cache-hit");
            q<?> networkResponse = nVar.parseNetworkResponse(new l(aVar.f72536a, aVar.f72542g));
            nVar.addMarker("cache-hit-parsed");
            if (!networkResponse.b()) {
                nVar.addMarker("cache-parsing-failed");
                this.f72547c.a(nVar.getCacheKey(), true);
                nVar.setCacheEntry(null);
                if (!this.f72550f.c(nVar)) {
                    this.f72546b.put(nVar);
                }
                return;
            }
            if (aVar.d(jCurrentTimeMillis)) {
                nVar.addMarker("cache-hit-refresh-needed");
                nVar.setCacheEntry(aVar);
                networkResponse.f72609d = true;
                if (this.f72550f.c(nVar)) {
                    this.f72548d.a(nVar, networkResponse);
                } else {
                    this.f72548d.b(nVar, networkResponse, new a(nVar));
                }
            } else {
                this.f72548d.a(nVar, networkResponse);
            }
        } finally {
            nVar.sendEvent(2);
        }
    }

    public void d() {
        this.f72549e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (f72544g) {
            t.f("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f72547c.b();
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.f72549e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                t.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}