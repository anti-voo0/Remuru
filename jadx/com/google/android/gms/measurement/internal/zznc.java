package com.google.android.gms.measurement.internal;

import androidx.annotation.n1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zznc {
    final /* synthetic */ zznb zza;
    private zznf zzb;

    zznc(zznb zznbVar) {
        this.zza = zznbVar;
    }

    @n1
    final void zza(long j10) {
        this.zzb = new zznf(this, this.zza.zzb().currentTimeMillis(), j10);
        zznb.zza(this.zza).postDelayed(this.zzb, 2000L);
    }

    @n1
    final void zza() {
        this.zza.zzt();
        if (this.zzb != null) {
            zznb.zza(this.zza).removeCallbacks(this.zzb);
        }
        this.zza.zzk().zzn.zza(false);
        this.zza.zza(false);
        if (this.zza.zze().zza(zzbj.zzck) && this.zza.zzm().zzau()) {
            this.zza.zzj().zzp().zza("Retrying trigger URI registration in foreground");
            this.zza.zzm().zzas();
        }
    }
}