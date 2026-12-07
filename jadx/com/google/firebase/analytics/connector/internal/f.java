package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
/* JADX INFO: loaded from: classes5.dex */
final class f implements AppMeasurementSdk.OnEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ c f88198a;

    public f(c cVar) {
        this.f88198a = cVar;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjj
    public final void onEvent(String str, String str2, Bundle bundle, long j10) {
        if (this.f88198a.f88185a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", d.c(str2));
            c.b(this.f88198a).a(2, bundle2);
        }
    }
}