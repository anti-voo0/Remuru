package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.a;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.b f88195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppMeasurementSdk f88196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f88197c;

    public e(AppMeasurementSdk appMeasurementSdk, a.b bVar) {
        this.f88195a = bVar;
        this.f88196b = appMeasurementSdk;
        g gVar = new g(this);
        this.f88197c = gVar;
        appMeasurementSdk.registerOnMeasurementEventListener(gVar);
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final void a(Set<String> set) {
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final a.b zza() {
        return this.f88195a;
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final void zzb() {
    }
}