package com.google.android.libraries.places.internal;

import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuy implements Runnable {
    final /* synthetic */ zzbvb zza;
    final /* synthetic */ zzbvc zzb;

    zzbuy(zzbvc zzbvcVar, zzbvb zzbvbVar) {
        this.zza = zzbvbVar;
        Objects.requireNonNull(zzbvcVar);
        this.zzb = zzbvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbvc zzbvcVar = this.zzb;
        if (zzbvcVar.zzf().get() != zzbvi.zzh) {
            this.zza.zzl();
            return;
        }
        zzbvi zzbviVar = zzbvcVar.zza;
        if (zzbviVar.zzH() == null) {
            zzbviVar.zzI(new LinkedHashSet());
            zzbviVar.zzf.zza(zzbviVar.zzJ(), true);
        }
        zzbviVar.zzH().add(this.zza);
    }
}