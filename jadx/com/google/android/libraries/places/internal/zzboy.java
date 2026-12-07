package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzboy extends zzbpu {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbma zzb;
    final /* synthetic */ zzbpa zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzboy(zzbpa zzbpaVar, zzcek zzcekVar, zzbng zzbngVar, zzbma zzbmaVar) {
        super(zzbpaVar.zza.zzl());
        this.zza = zzbngVar;
        this.zzb = zzbmaVar;
        Objects.requireNonNull(zzbpaVar);
        this.zzc = zzbpaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpu
    public final void zza() {
        int i10 = zzcel.zza;
        zzbpa zzbpaVar = this.zzc;
        zzbpaVar.zza.zzm().zzb();
        zzbng zzbngVarZzg = this.zza;
        zzbma zzbmaVar = this.zzb;
        if (zzbpaVar.zzg() != null) {
            zzbngVarZzg = zzbpaVar.zzg();
            zzbmaVar = new zzbma();
        }
        try {
            zzbpb.zzq(zzbpaVar.zzf(), zzbngVarZzg, zzbmaVar);
        } finally {
            this.zzc.zza.zzk().zzb(zzbngVarZzg.zzj());
        }
    }
}