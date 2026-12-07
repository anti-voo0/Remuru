package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzih implements Runnable {
    private final /* synthetic */ zzaf zza;
    private final /* synthetic */ zzp zzb;
    private final /* synthetic */ zzia zzc;

    zzih(zzia zziaVar, zzaf zzafVar, zzp zzpVar) {
        this.zza = zzafVar;
        this.zzb = zzpVar;
        this.zzc = zziaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzia.zza(this.zzc).zzr();
        if (this.zza.zzc.zza() == null) {
            zzia.zza(this.zzc).zza(this.zza, this.zzb);
        } else {
            zzia.zza(this.zzc).zzb(this.zza, this.zzb);
        }
    }
}