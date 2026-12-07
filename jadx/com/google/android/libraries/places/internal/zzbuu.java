package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuu implements Runnable {
    final /* synthetic */ zzbvc zza;

    zzbuu(zzbvc zzbvcVar) {
        Objects.requireNonNull(zzbvcVar);
        this.zza = zzbvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbvc zzbvcVar = this.zza;
        zzbvi zzbviVar = zzbvcVar.zza;
        if (zzbviVar.zzH() == null) {
            if (zzbvcVar.zzf().get() == zzbvi.zzh) {
                zzbvcVar.zzf().set(null);
            }
            zzbviVar.zzL().zza(zzbvi.zzc);
        }
    }
}