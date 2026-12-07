package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbtf implements Runnable {
    final /* synthetic */ zzbpr zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzbtr zzc;

    zzbtf(zzbtr zzbtrVar, zzbpr zzbprVar, boolean z10) {
        this.zza = zzbprVar;
        this.zzb = z10;
        Objects.requireNonNull(zzbtrVar);
        this.zzc = zzbtrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzz().zza(this.zza, this.zzb);
    }
}