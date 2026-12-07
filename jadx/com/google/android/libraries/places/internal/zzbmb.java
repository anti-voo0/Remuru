package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbmb {
    private zzbmc zza;
    private zzbmc zzb;
    private zzbmd zzc;
    private String zzd;
    private boolean zze;

    private zzbmb() {
        throw null;
    }

    public final zzbmb zza(zzbmc zzbmcVar) {
        this.zza = zzbmcVar;
        return this;
    }

    public final zzbmb zzb(zzbmc zzbmcVar) {
        this.zzb = zzbmcVar;
        return this;
    }

    public final zzbmb zzc(zzbmd zzbmdVar) {
        this.zzc = zzbmdVar;
        return this;
    }

    public final zzbmb zzd(String str) {
        this.zzd = str;
        return this;
    }

    public final zzbmb zze(boolean z10) {
        this.zze = true;
        return this;
    }

    public final zzbmf zzf() {
        return new zzbmf(this.zzc, this.zzd, this.zza, this.zzb, null, false, false, this.zze, null);
    }

    /* synthetic */ zzbmb(byte[] bArr) {
    }
}