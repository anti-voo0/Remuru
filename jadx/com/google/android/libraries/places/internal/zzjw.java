package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.Leg;
import com.google.android.libraries.places.api.model.RoutingSummary;
import java.time.Duration;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzjw {
    zzjw() {
    }

    public static final RoutingSummary zza(zzbay zzbayVar) {
        ArrayList arrayList = new ArrayList();
        for (zzbax zzbaxVar : zzbayVar.zza()) {
            arrayList.add(Leg.newInstance(Duration.ofSeconds(zzbaxVar.zza().zzc(), r2.zze()), zzbaxVar.zzc()));
        }
        return RoutingSummary.newInstance(arrayList);
    }
}