package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbos {
    private final zzbzv zza;
    private final zzbtx zzb = zzbty.zza();
    private final zzbtx zzc = zzbty.zza();
    private final zzbtx zzd = zzbty.zza();
    private volatile long zze;

    zzbos(zzbzv zzbzvVar) {
        this.zza = zzbzvVar;
    }

    public final void zza() {
        this.zzb.zza(1L);
        this.zze = this.zza.zza();
    }

    public final void zzb(boolean z10) {
        if (z10) {
            this.zzc.zza(1L);
        } else {
            this.zzd.zza(1L);
        }
    }
}