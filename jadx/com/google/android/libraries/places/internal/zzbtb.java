package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbtb implements Runnable {
    final /* synthetic */ zzbtc zza;

    zzbtb(zzbtc zzbtcVar) {
        Objects.requireNonNull(zzbtcVar);
        this.zza = zzbtcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbtr zzbtrVar = this.zza.zzb;
        zzbtrVar.zzv(null);
        zzbtrVar.zzx(null);
        zzbtrVar.zzw().zzd(zzbng.zzi.zze("InternalSubchannel closed transport due to address change"));
    }
}