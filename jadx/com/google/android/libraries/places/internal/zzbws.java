package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbws {
    private final zzbli zza;
    private zzbjj zzb;
    private boolean zzc = false;
    private zzbjk zzd = zzbjk.zza(zzbjj.IDLE);

    public zzbws(zzbli zzbliVar, zzbjj zzbjjVar) {
        this.zza = zzbliVar;
        this.zzb = zzbjjVar;
    }

    public final zzbli zza() {
        return this.zza;
    }

    public final zzbjj zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zzc;
    }

    final /* synthetic */ void zzd(zzbjj zzbjjVar) {
        boolean z10;
        this.zzb = zzbjjVar;
        if (zzbjjVar == zzbjj.READY || zzbjjVar == zzbjj.TRANSIENT_FAILURE) {
            z10 = true;
        } else if (zzbjjVar != zzbjj.IDLE) {
            return;
        } else {
            z10 = false;
        }
        this.zzc = z10;
    }

    final /* synthetic */ zzbjj zze() {
        return this.zzd.zzc();
    }

    final /* synthetic */ zzbli zzf() {
        return this.zza;
    }

    final /* synthetic */ zzbjj zzg() {
        return this.zzb;
    }

    final /* synthetic */ zzbjk zzh() {
        return this.zzd;
    }

    final /* synthetic */ void zzi(zzbjk zzbjkVar) {
        this.zzd = zzbjkVar;
    }
}