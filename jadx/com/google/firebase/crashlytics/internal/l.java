package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.metadata.n;
import r6.a;

/* JADX INFO: compiled from: RemoteConfigDeferredProxy.java */
/* JADX INFO: loaded from: classes5.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r6.a<b7.a> f88671a;

    public l(r6.a<b7.a> aVar) {
        this.f88671a = aVar;
    }

    public static void a(e eVar, r6.b bVar) {
        ((b7.a) bVar.get()).a("firebase", eVar);
        g.f88666d.b("Registering RemoteConfig Rollouts subscriber");
    }

    public void b(n nVar) {
        if (nVar == null) {
            g.f88666d.m("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final e eVar = new e(nVar);
            this.f88671a.a(new a.InterfaceC1304a() { // from class: com.google.firebase.crashlytics.internal.k
                @Override // r6.a.InterfaceC1304a
                public final void a(r6.b bVar) {
                    l.a(eVar, bVar);
                }
            });
        }
    }
}