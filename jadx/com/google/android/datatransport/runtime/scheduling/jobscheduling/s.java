package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.c1;
import androidx.annotation.m1;
import com.google.android.datatransport.runtime.backends.g;
import com.google.android.datatransport.runtime.backends.h;
import com.google.android.datatransport.runtime.firebase.transport.c;
import com.google.android.datatransport.runtime.k;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import i5.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes3.dex */
public class s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f77636j = "Uploader";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f77637k = "GDT_CLIENT_METRICS";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.backends.e f77639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.persistence.d f77640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y f77641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f77642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i5.a f77643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.persistence.c f77646i;

    @wb.a
    public s(Context context, com.google.android.datatransport.runtime.backends.e eVar, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, y yVar, Executor executor, i5.a aVar, @com.google.android.datatransport.runtime.time.h com.google.android.datatransport.runtime.time.a aVar2, @com.google.android.datatransport.runtime.time.b com.google.android.datatransport.runtime.time.a aVar3, com.google.android.datatransport.runtime.scheduling.persistence.c cVar) {
        this.f77638a = context;
        this.f77639b = eVar;
        this.f77640c = dVar;
        this.f77641d = yVar;
        this.f77642e = executor;
        this.f77643f = aVar;
        this.f77644g = aVar2;
        this.f77645h = aVar3;
        this.f77646i = cVar;
    }

    public static /* synthetic */ Object b(s sVar, Iterable iterable, com.google.android.datatransport.runtime.s sVar2, long j10) {
        sVar.f77640c.H3(iterable);
        sVar.f77640c.I0(sVar2, sVar.f77644g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object c(s sVar) {
        sVar.f77646i.a();
        return null;
    }

    public static /* synthetic */ Object e(s sVar, Iterable iterable) {
        sVar.f77640c.H2(iterable);
        return null;
    }

    public static /* synthetic */ Object f(s sVar, com.google.android.datatransport.runtime.s sVar2, int i10) {
        sVar.f77641d.b(sVar2, i10 + 1);
        return null;
    }

    public static /* synthetic */ Object g(s sVar, com.google.android.datatransport.runtime.s sVar2, long j10) {
        sVar.f77640c.I0(sVar2, sVar.f77644g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object h(s sVar, Map map) {
        sVar.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            sVar.f77646i.c(((Integer) r0.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final s sVar, final com.google.android.datatransport.runtime.s sVar2, final int i10, Runnable runnable) {
        sVar.getClass();
        try {
            try {
                i5.a aVar = sVar.f77643f;
                final com.google.android.datatransport.runtime.scheduling.persistence.d dVar = sVar.f77640c;
                Objects.requireNonNull(dVar);
                aVar.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.h
                    @Override // i5.a.InterfaceC1063a
                    public final Object F() {
                        return Integer.valueOf(dVar.w());
                    }
                });
                if (sVar.k()) {
                    sVar.l(sVar2, i10);
                } else {
                    sVar.f77643f.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.j
                        @Override // i5.a.InterfaceC1063a
                        public final Object F() {
                            s.f(this.f77615a, sVar2, i10);
                            return null;
                        }
                    });
                }
                runnable.run();
            } catch (SynchronizationException unused) {
                sVar.f77641d.b(sVar2, i10 + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    @m1
    public com.google.android.datatransport.runtime.k j(com.google.android.datatransport.runtime.backends.n nVar) {
        i5.a aVar = this.f77643f;
        final com.google.android.datatransport.runtime.scheduling.persistence.c cVar = this.f77646i;
        Objects.requireNonNull(cVar);
        com.google.android.datatransport.runtime.firebase.transport.a aVar2 = (com.google.android.datatransport.runtime.firebase.transport.a) aVar.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.l
            @Override // i5.a.InterfaceC1063a
            public final Object F() {
                return cVar.b();
            }
        });
        k.a aVarA = com.google.android.datatransport.runtime.k.a();
        aVarA.i(this.f77644g.a());
        aVarA.o(this.f77645h.a());
        aVarA.n("GDT_CLIENT_METRICS");
        com.google.android.datatransport.e eVarB = com.google.android.datatransport.e.b("proto");
        aVar2.getClass();
        aVarA.h(new com.google.android.datatransport.runtime.j(eVarB, com.google.android.datatransport.runtime.o.b(aVar2)));
        return nVar.a(aVarA.d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f77638a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @c1({c1.a.LIBRARY_GROUP})
    @y5.a
    public com.google.android.datatransport.runtime.backends.h l(final com.google.android.datatransport.runtime.s sVar, int i10) {
        com.google.android.datatransport.runtime.backends.h hVarB;
        com.google.android.datatransport.runtime.backends.n nVar = this.f77639b.get(sVar.b());
        com.google.android.datatransport.runtime.backends.h hVarE = com.google.android.datatransport.runtime.backends.h.e(0L);
        final long j10 = 0;
        while (((Boolean) this.f77643f.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.m
            @Override // i5.a.InterfaceC1063a
            public final Object F() {
                return Boolean.valueOf(this.f77623a.f77640c.E3(sVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f77643f.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.n
                @Override // i5.a.InterfaceC1063a
                public final Object F() {
                    return this.f77625a.f77640c.Y3(sVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return hVarE;
            }
            if (nVar == null) {
                g5.a.c("Uploader", "Unknown backend for %s, deleting event batch for it...", sVar);
                hVarB = com.google.android.datatransport.runtime.backends.h.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((com.google.android.datatransport.runtime.scheduling.persistence.k) it.next()).b());
                }
                if (sVar.e()) {
                    arrayList.add(j(nVar));
                }
                g.a aVarA = com.google.android.datatransport.runtime.backends.g.a();
                aVarA.b(arrayList);
                aVarA.c(sVar.c());
                hVarB = nVar.b(aVarA.a());
            }
            hVarE = hVarB;
            if (hVarE.c() == h.a.TRANSIENT_ERROR) {
                final com.google.android.datatransport.runtime.s sVar2 = sVar;
                this.f77643f.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.o
                    @Override // i5.a.InterfaceC1063a
                    public final Object F() {
                        s.b(this.f77627a, iterable, sVar2, j10);
                        return null;
                    }
                });
                this.f77641d.a(sVar2, i10 + 1, true);
                return hVarE;
            }
            com.google.android.datatransport.runtime.s sVar3 = sVar;
            this.f77643f.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.p
                @Override // i5.a.InterfaceC1063a
                public final Object F() {
                    s.e(this.f77631a, iterable);
                    return null;
                }
            });
            if (hVarE.c() == h.a.OK) {
                long jMax = Math.max(j10, hVarE.b());
                if (sVar3.e()) {
                    this.f77643f.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.q
                        @Override // i5.a.InterfaceC1063a
                        public final Object F() {
                            s.c(this.f77633a);
                            return null;
                        }
                    });
                }
                j10 = jMax;
            } else if (hVarE.c() == h.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strP = ((com.google.android.datatransport.runtime.scheduling.persistence.k) it2.next()).b().p();
                    if (map.containsKey(strP)) {
                        map.put(strP, Integer.valueOf(((Integer) map.get(strP)).intValue() + 1));
                    } else {
                        map.put(strP, 1);
                    }
                }
                this.f77643f.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.r
                    @Override // i5.a.InterfaceC1063a
                    public final Object F() {
                        s.h(this.f77634a, map);
                        return null;
                    }
                });
            }
            sVar = sVar3;
        }
        final com.google.android.datatransport.runtime.s sVar4 = sVar;
        this.f77643f.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.i
            @Override // i5.a.InterfaceC1063a
            public final Object F() {
                s.g(this.f77612a, sVar4, j10);
                return null;
            }
        });
        return hVarE;
    }

    public void m(final com.google.android.datatransport.runtime.s sVar, final int i10, final Runnable runnable) {
        this.f77642e.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.k
            @Override // java.lang.Runnable
            public final void run() {
                s.i(this.f77618a, sVar, i10, runnable);
            }
        });
    }
}