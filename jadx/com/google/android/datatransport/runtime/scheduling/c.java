package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.n;
import com.google.android.datatransport.runtime.k;
import com.google.android.datatransport.runtime.s;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.y;
import com.google.android.datatransport.runtime.x;
import i5.a;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f77561f = Logger.getLogger(x.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f77562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f77563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.backends.e f77564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.persistence.d f77565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i5.a f77566e;

    @wb.a
    public c(Executor executor, com.google.android.datatransport.runtime.backends.e eVar, y yVar, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, i5.a aVar) {
        this.f77563b = executor;
        this.f77564c = eVar;
        this.f77562a = yVar;
        this.f77565d = dVar;
        this.f77566e = aVar;
    }

    public static /* synthetic */ Object b(c cVar, s sVar, k kVar) {
        cVar.f77565d.B4(sVar, kVar);
        cVar.f77562a.b(sVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final s sVar, n nVar, k kVar) {
        cVar.getClass();
        try {
            com.google.android.datatransport.runtime.backends.n nVar2 = cVar.f77564c.get(sVar.b());
            if (nVar2 == null) {
                String str = String.format("Transport backend '%s' is not registered", sVar.b());
                f77561f.warning(str);
                nVar.a(new IllegalArgumentException(str));
            } else {
                final k kVarA = nVar2.a(kVar);
                cVar.f77566e.d(new a.InterfaceC1063a() { // from class: com.google.android.datatransport.runtime.scheduling.b
                    @Override // i5.a.InterfaceC1063a
                    public final Object F() {
                        c.b(this.f77558a, sVar, kVarA);
                        return null;
                    }
                });
                nVar.a(null);
            }
        } catch (Exception e10) {
            f77561f.warning("Error scheduling event " + e10.getMessage());
            nVar.a(e10);
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.e
    public void a(final s sVar, final k kVar, final n nVar) {
        this.f77563b.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.f77554a, sVar, nVar, kVar);
            }
        });
    }
}