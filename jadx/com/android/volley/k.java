package com.android.volley;

import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.m1;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: NetworkDispatcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class k extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<n<?>> f72568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f72569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f72570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f72571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f72572e = false;

    public k(BlockingQueue<n<?>> blockingQueue, j jVar, e eVar, r rVar) {
        this.f72568a = blockingQueue;
        this.f72569b = jVar;
        this.f72570c = eVar;
        this.f72571d = rVar;
    }

    @TargetApi(14)
    private void a(n<?> nVar) {
        TrafficStats.setThreadStatsTag(nVar.getTrafficStatsTag());
    }

    private void b(n<?> nVar, VolleyError volleyError) {
        this.f72571d.c(nVar, nVar.parseNetworkError(volleyError));
    }

    private void c() throws InterruptedException {
        d(this.f72568a.take());
    }

    @m1
    void d(n<?> nVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        nVar.sendEvent(3);
        try {
            try {
                try {
                    nVar.addMarker("network-queue-take");
                    if (nVar.isCanceled()) {
                        nVar.finish("network-discard-cancelled");
                        nVar.notifyListenerResponseNotUsable();
                        return;
                    }
                    TrafficStats.setThreadStatsTag(nVar.getTrafficStatsTag());
                    l lVarA = this.f72569b.a(nVar);
                    nVar.addMarker("network-http-complete");
                    if (lVarA.f72577e && nVar.hasHadResponseDelivered()) {
                        nVar.finish("not-modified");
                        nVar.notifyListenerResponseNotUsable();
                        return;
                    }
                    q<?> networkResponse = nVar.parseNetworkResponse(lVarA);
                    nVar.addMarker("network-parse-complete");
                    if (nVar.shouldCache() && networkResponse.f72607b != null) {
                        this.f72570c.c(nVar.getCacheKey(), networkResponse.f72607b);
                        nVar.addMarker("network-cache-written");
                    }
                    nVar.markDelivered();
                    this.f72571d.a(nVar, networkResponse);
                    nVar.notifyListenerResponseReceived(networkResponse);
                } catch (VolleyError e10) {
                    e10.b(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    this.f72571d.c(nVar, nVar.parseNetworkError(e10));
                    nVar.notifyListenerResponseNotUsable();
                }
            } catch (Exception e11) {
                t.d(e11, "Unhandled exception %s", e11.toString());
                VolleyError volleyError = new VolleyError(e11);
                volleyError.b(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.f72571d.c(nVar, volleyError);
                nVar.notifyListenerResponseNotUsable();
            }
        } finally {
            nVar.sendEvent(4);
        }
    }

    public void e() {
        this.f72572e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                c();
            } catch (InterruptedException unused) {
                if (this.f72572e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                t.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}