package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzcea extends zzcdz {
    final /* synthetic */ zzceb zza;

    protected zzcea(zzceb zzcebVar) {
        Objects.requireNonNull(zzcebVar);
        this.zza = zzcebVar;
    }

    @Override // com.google.android.libraries.places.internal.zzcdz, com.google.android.libraries.places.internal.zzblc
    public void zzb(zzbjj zzbjjVar, zzblj zzbljVar) {
        zzceb zzcebVar = this.zza;
        if (zzcebVar.zzh() == zzbjj.SHUTDOWN) {
            return;
        }
        zzcebVar.zzi(zzbjjVar);
        zzcebVar.zzj(zzbljVar);
        zzced zzcedVar = zzcebVar.zza;
        if (zzcedVar.zzf) {
            return;
        }
        zzcedVar.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzcdz
    protected final zzblc zzf() {
        return this.zza.zza.zzk();
    }
}