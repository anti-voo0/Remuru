package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzboz extends zzbpu {
    final /* synthetic */ zzbpa zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzboz(zzbpa zzbpaVar, zzcek zzcekVar) {
        super(zzbpaVar.zza.zzl());
        Objects.requireNonNull(zzbpaVar);
        this.zza = zzbpaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpu
    public final void zza() {
        int i10 = zzcel.zza;
        zzbpa zzbpaVar = this.zza;
        if (zzbpaVar.zzg() != null) {
            return;
        }
        try {
            zzbpaVar.zzf().zzd();
        } catch (Throwable th) {
            this.zza.zze(zzbng.zzb.zzd(th).zze("Failed to call onReady."));
        }
    }
}