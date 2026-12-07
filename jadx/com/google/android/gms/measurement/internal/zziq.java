package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zziq implements Runnable {
    private final /* synthetic */ zzp zza;
    private final /* synthetic */ zzia zzb;

    zziq(zzia zziaVar, zzp zzpVar) {
        this.zza = zzpVar;
        this.zzb = zziaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzia.zza(this.zzb).zzr();
        zznv zznvVarZza = zzia.zza(this.zzb);
        zzp zzpVar = this.zza;
        zznvVarZza.zzl().zzt();
        zznvVarZza.zzs();
        Preconditions.checkNotEmpty(zzpVar.zza);
        zznvVarZza.zzg(zzpVar);
        zznvVarZza.zzf(zzpVar);
    }
}