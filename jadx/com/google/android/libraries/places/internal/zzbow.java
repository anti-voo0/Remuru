package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbow extends zzbpu {
    final /* synthetic */ zzbma zza;
    final /* synthetic */ zzbpa zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbow(zzbpa zzbpaVar, zzcek zzcekVar, zzbma zzbmaVar) {
        super(zzbpaVar.zza.zzl());
        this.zza = zzbmaVar;
        Objects.requireNonNull(zzbpaVar);
        this.zzb = zzbpaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpu
    public final void zza() {
        int i10 = zzcel.zza;
        zzbpa zzbpaVar = this.zzb;
        if (zzbpaVar.zzg() != null) {
            return;
        }
        try {
            zzbpaVar.zzf().zza(this.zza);
        } catch (Throwable th) {
            this.zzb.zze(zzbng.zzb.zzd(th).zze("Failed to read headers"));
        }
    }
}