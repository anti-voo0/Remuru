package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbto implements Runnable {
    final /* synthetic */ zzbtp zza;

    zzbto(zzbtp zzbtpVar) {
        Objects.requireNonNull(zzbtpVar);
        this.zza = zzbtpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbtp zzbtpVar = this.zza;
        zzbtr zzbtrVar = zzbtpVar.zzc;
        zzbtrVar.zzy().remove(zzbtpVar.zza);
        if (zzbtrVar.zzE().zzc() == zzbjj.SHUTDOWN && zzbtrVar.zzy().isEmpty()) {
            zzbtrVar.zzi();
        }
    }
}