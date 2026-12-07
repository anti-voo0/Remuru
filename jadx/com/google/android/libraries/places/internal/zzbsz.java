package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbsz implements Runnable {
    final /* synthetic */ zzbtr zza;

    zzbsz(zzbtr zzbtrVar) {
        Objects.requireNonNull(zzbtrVar);
        this.zza = zzbtrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbtr zzbtrVar = this.zza;
        zzbtrVar.zzt(null);
        zzbtrVar.zzo().zza(2, "CONNECTING after backoff");
        zzbtrVar.zzh(zzbjj.CONNECTING);
        zzbtrVar.zzf();
    }
}