package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbri implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbpd zzb;
    final /* synthetic */ zzbma zzc;
    final /* synthetic */ zzbrj zzd;

    zzbri(zzbrj zzbrjVar, zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        this.zza = zzbngVar;
        this.zzb = zzbpdVar;
        this.zzc = zzbmaVar;
        Objects.requireNonNull(zzbrjVar);
        this.zzd = zzbrjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzd.zzf().zzc(this.zza, this.zzb, this.zzc);
    }
}