package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzik implements Runnable {
    private final /* synthetic */ zzaf zza;
    private final /* synthetic */ zzia zzb;

    zzik(zzia zziaVar, zzaf zzafVar) {
        this.zza = zzafVar;
        this.zzb = zziaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzia.zza(this.zzb).zzr();
        if (this.zza.zzc.zza() == null) {
            zzia.zza(this.zzb).zza(this.zza);
        } else {
            zzia.zza(this.zzb).zzb(this.zza);
        }
    }
}