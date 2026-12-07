package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbnv implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbpd zzb;
    final /* synthetic */ zzbma zzc;
    final /* synthetic */ zzbnw zzd;

    zzbnv(zzbnw zzbnwVar, zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        this.zza = zzbngVar;
        this.zzb = zzbpdVar;
        this.zzc = zzbmaVar;
        Objects.requireNonNull(zzbnwVar);
        this.zzd = zzbnwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzd.zzk(this.zza, this.zzb, this.zzc);
    }
}