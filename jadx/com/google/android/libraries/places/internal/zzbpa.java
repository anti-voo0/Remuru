package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbpa implements zzbpe {
    final /* synthetic */ zzbpb zza;
    private final zzbis zzb;
    private zzbng zzc;

    public zzbpa(zzbpb zzbpbVar, zzbis zzbisVar) {
        Objects.requireNonNull(zzbpbVar);
        this.zza = zzbpbVar;
        j0.F(zzbisVar, "observer");
        this.zzb = zzbisVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpe
    public final void zza(zzbma zzbmaVar) {
        int i10 = zzcel.zza;
        this.zza.zzj().execute(new zzbow(this, zzcel.zzb(), zzbmaVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbzu
    public final void zzb(zzbzt zzbztVar) {
        int i10 = zzcel.zza;
        this.zza.zzj().execute(new zzbox(this, zzcel.zzb(), zzbztVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbpe
    public final void zzc(zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        int i10 = zzcel.zza;
        zzbpb zzbpbVar = this.zza;
        zzbjr zzbjrVarZzg = zzbpbVar.zzg();
        if (zzbngVar.zzg() == zzbnd.CANCELLED && zzbjrVarZzg != null && zzbjrVarZzg.zzb()) {
            zzbngVar = zzbpbVar.zzm().zzc();
            zzbmaVar = new zzbma();
        }
        zzbpbVar.zzj().execute(new zzboy(this, zzcel.zzb(), zzbngVar, zzbmaVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbzu
    public final void zzd() {
        zzbpb zzbpbVar = this.zza;
        zzbmd zzbmdVarZza = zzbpbVar.zzi().zza();
        if (zzbmdVarZza == zzbmd.UNARY || zzbmdVarZza == zzbmd.SERVER_STREAMING) {
            return;
        }
        int i10 = zzcel.zza;
        zzbpbVar.zzj().execute(new zzboz(this, zzcel.zzb()));
    }

    final /* synthetic */ void zze(zzbng zzbngVar) {
        this.zzc = zzbngVar;
        this.zza.zzo().zzl(zzbngVar);
    }

    final /* synthetic */ zzbis zzf() {
        return this.zzb;
    }

    final /* synthetic */ zzbng zzg() {
        return this.zzc;
    }
}