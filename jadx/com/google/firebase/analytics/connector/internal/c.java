package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjf;
import com.google.firebase.analytics.connector.a;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Set<String> f88185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.b f88186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AppMeasurementSdk f88187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f88188d;

    public c(AppMeasurementSdk appMeasurementSdk, a.b bVar) {
        this.f88186b = bVar;
        this.f88187c = appMeasurementSdk;
        f fVar = new f(this);
        this.f88188d = fVar;
        appMeasurementSdk.registerOnMeasurementEventListener(fVar);
        this.f88185a = new HashSet();
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final void a(Set<String> set) {
        this.f88185a.clear();
        Set<String> set2 = this.f88185a;
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if (hashSet.size() >= 50) {
                break;
            }
            if (d.j(str) && d.k(str)) {
                String strZzb = zzjf.zzb(str);
                if (strZzb != null) {
                    str = strZzb;
                }
                Preconditions.checkNotNull(str);
                hashSet.add(str);
            }
        }
        set2.addAll(hashSet);
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final a.b zza() {
        return this.f88186b;
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final void zzb() {
        this.f88185a.clear();
    }
}