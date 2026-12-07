package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbta implements Runnable {
    final /* synthetic */ zzbtr zza;

    zzbta(zzbtr zzbtrVar) {
        Objects.requireNonNull(zzbtrVar);
        this.zza = zzbtrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbtr zzbtrVar = this.zza;
        if (zzbtrVar.zzE().zzc() == zzbjj.IDLE) {
            zzbtrVar.zzo().zza(2, "CONNECTING as requested");
            zzbtrVar.zzh(zzbjj.CONNECTING);
            zzbtrVar.zzf();
        }
    }
}