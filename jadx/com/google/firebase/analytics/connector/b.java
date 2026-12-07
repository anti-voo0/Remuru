package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.b1;
import androidx.annotation.e1;
import androidx.annotation.m1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdv;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.a;
import com.google.firebase.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
/* JADX INFO: loaded from: classes5.dex */
public class b implements com.google.firebase.analytics.connector.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.firebase.analytics.connector.a f88180c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m1
    private final AppMeasurementSdk f88181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m1
    final Map<String, com.google.firebase.analytics.connector.internal.a> f88182b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
    class a implements a.InterfaceC0933a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ String f88183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final /* synthetic */ b f88184b;

        a(b bVar, String str) {
            this.f88183a = str;
            this.f88184b = bVar;
        }

        @Override // com.google.firebase.analytics.connector.a.InterfaceC0933a
        public void a() {
            if (this.f88184b.m(this.f88183a)) {
                a.b bVarZza = this.f88184b.f88182b.get(this.f88183a).zza();
                if (bVarZza != null) {
                    bVarZza.a(0, null);
                }
                this.f88184b.f88182b.remove(this.f88183a);
            }
        }

        @Override // com.google.firebase.analytics.connector.a.InterfaceC0933a
        @KeepForSdk
        public void b() {
            if (this.f88184b.m(this.f88183a) && this.f88183a.equals("fiam")) {
                this.f88184b.f88182b.get(this.f88183a).zzb();
            }
        }

        @Override // com.google.firebase.analytics.connector.a.InterfaceC0933a
        @KeepForSdk
        public void c(Set<String> set) {
            if (!this.f88184b.m(this.f88183a) || !this.f88183a.equals("fiam") || set == null || set.isEmpty()) {
                return;
            }
            this.f88184b.f88182b.get(this.f88183a).a(set);
        }
    }

    private b(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.checkNotNull(appMeasurementSdk);
        this.f88181a = appMeasurementSdk;
        this.f88182b = new ConcurrentHashMap();
    }

    @o0
    @KeepForSdk
    public static com.google.firebase.analytics.connector.a h() {
        return (com.google.firebase.analytics.connector.a) g.p().l(com.google.firebase.analytics.connector.a.class);
    }

    @o0
    @KeepForSdk
    public static com.google.firebase.analytics.connector.a i(@o0 g gVar) {
        return (com.google.firebase.analytics.connector.a) gVar.l(com.google.firebase.analytics.connector.a.class);
    }

    @o0
    @KeepForSdk
    @b1(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    public static com.google.firebase.analytics.connector.a j(@o0 g gVar, @o0 Context context, @o0 o6.d dVar) {
        Preconditions.checkNotNull(gVar);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(dVar);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (f88180c == null) {
            synchronized (b.class) {
                try {
                    if (f88180c == null) {
                        Bundle bundle = new Bundle(1);
                        if (gVar.B()) {
                            dVar.d(com.google.firebase.c.class, new e(), new d());
                            bundle.putBoolean("dataCollectionDefaultEnabled", gVar.A());
                        }
                        f88180c = new b(zzdv.zza(context, (String) null, (String) null, (String) null, bundle).zzb());
                    }
                } finally {
                }
            }
        }
        return f88180c;
    }

    static /* synthetic */ void k(o6.a aVar) {
        boolean z10 = ((com.google.firebase.c) aVar.a()).f88207a;
        synchronized (b.class) {
            ((b) Preconditions.checkNotNull(f88180c)).f88181a.zza(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m(@o0 String str) {
        return (str.isEmpty() || !this.f88182b.containsKey(str) || this.f88182b.get(str) == null) ? false : true;
    }

    @Override // com.google.firebase.analytics.connector.a
    @KeepForSdk
    public void a(@o0 String str, @o0 String str2, @o0 Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.d.m(str) && com.google.firebase.analytics.connector.internal.d.e(str2, bundle) && com.google.firebase.analytics.connector.internal.d.i(str, str2, bundle)) {
            com.google.firebase.analytics.connector.internal.d.d(str, str2, bundle);
            this.f88181a.logEvent(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.a
    @KeepForSdk
    public void b(@o0 String str, @o0 String str2, @o0 Object obj) {
        if (com.google.firebase.analytics.connector.internal.d.m(str) && com.google.firebase.analytics.connector.internal.d.f(str, str2)) {
            this.f88181a.setUserProperty(str, str2, obj);
        }
    }

    @Override // com.google.firebase.analytics.connector.a
    @n1
    @KeepForSdk
    public int c(@e1(min = 1) @o0 String str) {
        return this.f88181a.getMaxUserProperties(str);
    }

    @Override // com.google.firebase.analytics.connector.a
    @KeepForSdk
    public void clearConditionalUserProperty(@e1(max = 24, min = 1) @o0 String str, @o0 String str2, @o0 Bundle bundle) {
        if (str2 == null || com.google.firebase.analytics.connector.internal.d.e(str2, bundle)) {
            this.f88181a.clearConditionalUserProperty(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.a
    @n1
    @o0
    @KeepForSdk
    public List<a.c> d(@o0 String str, @e1(max = 23, min = 1) @o0 String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<Bundle> it = this.f88181a.getConditionalUserProperties(str, str2).iterator();
        while (it.hasNext()) {
            arrayList.add(com.google.firebase.analytics.connector.internal.d.b(it.next()));
        }
        return arrayList;
    }

    @Override // com.google.firebase.analytics.connector.a
    @n1
    @o0
    @KeepForSdk
    public a.InterfaceC0933a e(@o0 String str, @o0 a.b bVar) {
        Preconditions.checkNotNull(bVar);
        if (!com.google.firebase.analytics.connector.internal.d.m(str) || m(str)) {
            return null;
        }
        AppMeasurementSdk appMeasurementSdk = this.f88181a;
        com.google.firebase.analytics.connector.internal.a cVar = "fiam".equals(str) ? new com.google.firebase.analytics.connector.internal.c(appMeasurementSdk, bVar) : "clx".equals(str) ? new com.google.firebase.analytics.connector.internal.e(appMeasurementSdk, bVar) : null;
        if (cVar == null) {
            return null;
        }
        this.f88182b.put(str, cVar);
        return new a(this, str);
    }

    @Override // com.google.firebase.analytics.connector.a
    @KeepForSdk
    public void f(@o0 a.c cVar) {
        if (com.google.firebase.analytics.connector.internal.d.h(cVar)) {
            this.f88181a.setConditionalUserProperty(com.google.firebase.analytics.connector.internal.d.a(cVar));
        }
    }

    @Override // com.google.firebase.analytics.connector.a
    @n1
    @o0
    @KeepForSdk
    public Map<String, Object> g(boolean z10) {
        return this.f88181a.getUserProperties(null, null, z10);
    }
}