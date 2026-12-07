package com.google.firebase.crashlytics;

import androidx.annotation.b0;
import androidx.annotation.o0;
import com.google.firebase.analytics.connector.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import r6.a;

/* JADX INFO: compiled from: AnalyticsDeferredProxy.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r6.a<com.google.firebase.analytics.connector.a> f88376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.crashlytics.internal.analytics.a f88377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile f6.b f88378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @b0("this")
    private final List<f6.a> f88379d;

    public d(r6.a<com.google.firebase.analytics.connector.a> aVar) {
        this(aVar, new f6.c(), new com.google.firebase.crashlytics.internal.analytics.f());
    }

    public static void a(d dVar, r6.b bVar) {
        dVar.getClass();
        com.google.firebase.crashlytics.internal.g.f().b("AnalyticsConnector now available.");
        com.google.firebase.analytics.connector.a aVar = (com.google.firebase.analytics.connector.a) bVar.get();
        com.google.firebase.crashlytics.internal.analytics.e eVar = new com.google.firebase.crashlytics.internal.analytics.e(aVar);
        f fVar = new f();
        if (g(aVar, fVar) == null) {
            com.google.firebase.crashlytics.internal.g.f().m("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        com.google.firebase.crashlytics.internal.g.f().b("Registered Firebase Analytics listener.");
        com.google.firebase.crashlytics.internal.analytics.d dVar2 = new com.google.firebase.crashlytics.internal.analytics.d();
        com.google.firebase.crashlytics.internal.analytics.c cVar = new com.google.firebase.crashlytics.internal.analytics.c(eVar, 500, TimeUnit.MILLISECONDS);
        synchronized (dVar) {
            try {
                Iterator<f6.a> it = dVar.f88379d.iterator();
                while (it.hasNext()) {
                    dVar2.a(it.next());
                }
                fVar.d(dVar2);
                fVar.e(cVar);
                dVar.f88378c = dVar2;
                dVar.f88377b = cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void c(d dVar, f6.a aVar) {
        synchronized (dVar) {
            try {
                if (dVar.f88378c instanceof f6.c) {
                    dVar.f88379d.add(aVar);
                }
                dVar.f88378c.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void f() {
        this.f88376a.a(new a.InterfaceC1304a() { // from class: com.google.firebase.crashlytics.c
            @Override // r6.a.InterfaceC1304a
            public final void a(r6.b bVar) {
                d.a(this.f88375a, bVar);
            }
        });
    }

    @d6.a
    private static a.InterfaceC0933a g(@o0 com.google.firebase.analytics.connector.a aVar, @o0 f fVar) {
        a.InterfaceC0933a interfaceC0933aE = aVar.e("clx", fVar);
        if (interfaceC0933aE != null) {
            return interfaceC0933aE;
        }
        com.google.firebase.crashlytics.internal.g.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        a.InterfaceC0933a interfaceC0933aE2 = aVar.e("crash", fVar);
        if (interfaceC0933aE2 != null) {
            com.google.firebase.crashlytics.internal.g.f().m("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return interfaceC0933aE2;
    }

    public com.google.firebase.crashlytics.internal.analytics.a d() {
        return new b(this);
    }

    public f6.b e() {
        return new a(this);
    }

    public d(r6.a<com.google.firebase.analytics.connector.a> aVar, @o0 f6.b bVar, @o0 com.google.firebase.crashlytics.internal.analytics.a aVar2) {
        this.f88376a = aVar;
        this.f88378c = bVar;
        this.f88379d = new ArrayList();
        this.f88377b = aVar2;
        f();
    }
}