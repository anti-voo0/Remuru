package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import i5.a;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: classes3.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f77658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.persistence.d f77659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f77660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i5.a f77661d;

    @wb.a
    w(Executor executor, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, y yVar, i5.a aVar) {
        this.f77658a = executor;
        this.f77659b = dVar;
        this.f77660c = yVar;
        this.f77661d = aVar;
    }

    public static /* synthetic */ Object a(w wVar) {
        Iterator<com.google.android.datatransport.runtime.s> it = wVar.f77659b.R2().iterator();
        while (it.hasNext()) {
            wVar.f77660c.b(it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f77658a.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.u
            @Override // java.lang.Runnable
            public final void run() {
                w wVar = this.f77656a;
                wVar.f77661d.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.v
                    @Override // i5.a.InterfaceC1063a
                    public final Object F() {
                        w.a(wVar);
                        return null;
                    }
                });
            }
        });
    }
}