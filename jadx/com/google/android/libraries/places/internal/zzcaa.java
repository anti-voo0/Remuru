package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcaa {
    private static final zzbzy zza = new zzbzy(zzbzv.zza);
    private final zzbzv zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private final zzbtx zzg;
    private volatile long zzh;

    public zzcaa() {
        this.zzg = zzbty.zza();
        this.zzb = zzbzv.zza;
    }

    public static zzbzy zze() {
        return zza;
    }

    public final void zza() {
        this.zzc++;
        this.zzb.zza();
    }

    public final void zzb(boolean z10) {
        if (z10) {
            this.zzd++;
        } else {
            this.zze++;
        }
    }

    public final void zzc(int i10) {
        if (i10 == 0) {
            return;
        }
        this.zzf += (long) i10;
        this.zzb.zza();
    }

    public final void zzd() {
        this.zzg.zza(1L);
        this.zzh = this.zzb.zza();
    }

    /* synthetic */ zzcaa(zzbzv zzbzvVar, byte[] bArr) {
        this.zzg = zzbty.zza();
        this.zzb = zzbzvVar;
    }
}