package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyc implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbpd zzb;
    final /* synthetic */ zzbma zzc;
    final /* synthetic */ zzbyw zzd;

    zzbyc(zzbyw zzbywVar, zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        this.zza = zzbngVar;
        this.zzb = zzbpdVar;
        this.zzc = zzbmaVar;
        Objects.requireNonNull(zzbywVar);
        this.zzd = zzbywVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbyw zzbywVar = this.zzd;
        zzbywVar.zzae(true);
        zzbywVar.zzY().zzc(this.zza, this.zzb, this.zzc);
    }
}