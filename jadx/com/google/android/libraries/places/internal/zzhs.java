package com.google.android.libraries.places.internal;

import com.google.android.gms.maps.model.LatLng;
import com.google.common.util.concurrent.m2;
import com.google.common.util.concurrent.t1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhs {
    private final zzblq zza;
    private final zziy zzb;

    zzhs(zzblq zzblqVar, zziy zziyVar) {
        this.zza = zzblqVar;
        this.zzb = zziyVar;
    }

    public final t1 zza(LatLng latLng, com.google.android.libraries.places.api.auth.zzb zzbVar, String str) {
        zzavr zzavrVar = (zzavr) zzavs.zzb(this.zza).zze(zzcdx.zza(this.zzb.zzb(str, "results.placeId,results.types")), zzew.zza(zzbVar.zzb()));
        zzavi zzaviVarZza = zzavj.zza();
        double d10 = latLng.latitude;
        double d11 = latLng.longitude;
        StringBuilder sb2 = new StringBuilder(String.valueOf(d10).length() + 1 + String.valueOf(d11).length());
        sb2.append(d10);
        sb2.append(",");
        sb2.append(d11);
        zzaviVarZza.zza(sb2.toString());
        zzavj zzavjVar = (zzavj) zzaviVarZza.zzG();
        m2 m2VarA = m2.a();
        zzcdu.zza(zzavrVar.zzc().zza(zzavs.zza(), zzavrVar.zzd()), zzavjVar, new zzhr(this, m2VarA));
        return m2VarA;
    }
}