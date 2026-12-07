package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbva implements Runnable {
    final /* synthetic */ zzbvb zza;

    zzbva(zzbvb zzbvbVar) {
        Objects.requireNonNull(zzbvbVar);
        this.zza = zzbvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbvb zzbvbVar = this.zza;
        zzbvi zzbviVar = zzbvbVar.zzd.zza;
        if (zzbviVar.zzH() != null) {
            zzbviVar.zzH().remove(zzbvbVar);
            if (zzbviVar.zzH().isEmpty()) {
                zzbviVar.zzf.zza(zzbviVar.zzJ(), false);
                zzbviVar.zzI(null);
                if (zzbviVar.zzM().get()) {
                    zzbviVar.zzL().zza(zzbvi.zzc);
                }
            }
        }
    }
}