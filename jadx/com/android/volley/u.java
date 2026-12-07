package com.android.volley;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.android.volley.e;
import com.android.volley.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: WaitingRequestManager.java */
/* JADX INFO: loaded from: classes3.dex */
class u implements n.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, List<n<?>>> f72751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f72752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private final o f72753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final f f72754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private final BlockingQueue<n<?>> f72755e;

    u(@o0 o oVar) {
        this.f72751a = new HashMap();
        this.f72753c = oVar;
        this.f72752b = oVar.i();
        this.f72754d = null;
        this.f72755e = null;
    }

    @Override // com.android.volley.n.c
    public synchronized void a(n<?> nVar) {
        BlockingQueue<n<?>> blockingQueue;
        try {
            String cacheKey = nVar.getCacheKey();
            List<n<?>> listRemove = this.f72751a.remove(cacheKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (t.f72611b) {
                    t.f("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), cacheKey);
                }
                n<?> nVarRemove = listRemove.remove(0);
                this.f72751a.put(cacheKey, listRemove);
                nVarRemove.setNetworkRequestCompleteListener(this);
                o oVar = this.f72753c;
                if (oVar != null) {
                    oVar.n(nVarRemove);
                } else if (this.f72754d != null && (blockingQueue = this.f72755e) != null) {
                    try {
                        blockingQueue.put(nVarRemove);
                    } catch (InterruptedException e10) {
                        t.c("Couldn't add request to queue. %s", e10.toString());
                        Thread.currentThread().interrupt();
                        this.f72754d.d();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.volley.n.c
    public void b(n<?> nVar, q<?> qVar) {
        List<n<?>> listRemove;
        e.a aVar = qVar.f72607b;
        if (aVar == null || aVar.a()) {
            a(nVar);
            return;
        }
        String cacheKey = nVar.getCacheKey();
        synchronized (this) {
            listRemove = this.f72751a.remove(cacheKey);
        }
        if (listRemove != null) {
            if (t.f72611b) {
                t.f("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), cacheKey);
            }
            Iterator<n<?>> it = listRemove.iterator();
            while (it.hasNext()) {
                this.f72752b.a(it.next(), qVar);
            }
        }
    }

    synchronized boolean c(n<?> nVar) {
        try {
            String cacheKey = nVar.getCacheKey();
            if (!this.f72751a.containsKey(cacheKey)) {
                this.f72751a.put(cacheKey, null);
                nVar.setNetworkRequestCompleteListener(this);
                if (t.f72611b) {
                    t.b("new request, sending to network %s", cacheKey);
                }
                return false;
            }
            List<n<?>> arrayList = this.f72751a.get(cacheKey);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            nVar.addMarker("waiting-for-response");
            arrayList.add(nVar);
            this.f72751a.put(cacheKey, arrayList);
            if (t.f72611b) {
                t.b("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    u(@o0 f fVar, @o0 BlockingQueue<n<?>> blockingQueue, r rVar) {
        this.f72751a = new HashMap();
        this.f72753c = null;
        this.f72752b = rVar;
        this.f72754d = fVar;
        this.f72755e = blockingQueue;
    }
}