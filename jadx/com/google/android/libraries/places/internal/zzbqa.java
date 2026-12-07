package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqa implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbql zzb;

    zzbqa(zzbql zzbqlVar, zzbng zzbngVar) {
        this.zza = zzbngVar;
        Objects.requireNonNull(zzbqlVar);
        this.zzb = zzbqlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbng zzbngVar = this.zza;
        this.zzb.zzk().zze(zzbngVar.zzh(), zzbngVar.zzi());
    }
}