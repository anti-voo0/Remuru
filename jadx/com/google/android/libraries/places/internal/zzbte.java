package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbte implements Runnable {
    final /* synthetic */ zzbtr zza;

    zzbte(zzbtr zzbtrVar) {
        Objects.requireNonNull(zzbtrVar);
        this.zza = zzbtrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbtr zzbtrVar = this.zza;
        zzbtrVar.zzo().zza(2, "Terminated");
        zzbvi zzbviVar = ((zzbve) zzbtrVar.zzl()).zzb.zzj;
        zzbviVar.zzG().remove(zzbtrVar);
        zzbviVar.zzW().zze(zzbtrVar);
        zzbviVar.zzq();
    }
}