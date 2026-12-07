package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbza extends zzbmm {
    final /* synthetic */ zzbzb zza;
    private final zzbmm zzb;

    zzbza(zzbzb zzbzbVar, zzbmm zzbmmVar) {
        Objects.requireNonNull(zzbzbVar);
        this.zza = zzbzbVar;
        this.zzb = zzbmmVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbmm
    public final zzbng zza(zzbmo zzbmoVar) {
        zzbng zzbngVarZza = this.zzb.zza(zzbmoVar);
        if (zzbngVarZza.zzj()) {
            this.zza.zze().zzb();
            return zzbngVarZza;
        }
        zzbzb zzbzbVar = this.zza;
        zzbzbVar.zze().zza(new zzbyz(zzbzbVar));
        return zzbngVarZza;
    }
}