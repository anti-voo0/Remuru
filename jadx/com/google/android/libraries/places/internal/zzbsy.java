package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbsy extends zzbsv {
    final /* synthetic */ zzbtr zza;

    zzbsy(zzbtr zzbtrVar) {
        Objects.requireNonNull(zzbtrVar);
        this.zza = zzbtrVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbsv
    protected final void zzd() {
        zzbtr zzbtrVar = this.zza;
        ((zzbve) zzbtrVar.zzl()).zzb.zzj.zzf.zza(zzbtrVar, true);
    }

    @Override // com.google.android.libraries.places.internal.zzbsv
    protected final void zze() {
        zzbtr zzbtrVar = this.zza;
        ((zzbve) zzbtrVar.zzl()).zzb.zzj.zzf.zza(zzbtrVar, false);
    }
}