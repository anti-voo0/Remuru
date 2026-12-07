package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvb extends zzbql {
    final zzbjo zza;
    final zzbmf zzb;
    final zzbio zzc;
    final /* synthetic */ zzbvc zzd;
    private final long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbvb(zzbvc zzbvcVar, zzbjo zzbjoVar, zzbmf zzbmfVar, zzbio zzbioVar) {
        super(zzbvcVar.zza.zzp(zzbioVar), zzbvcVar.zza.zzv(), zzbioVar.zzb());
        Objects.requireNonNull(zzbvcVar);
        this.zzd = zzbvcVar;
        this.zza = zzbjoVar;
        this.zzb = zzbmfVar;
        this.zzc = zzbioVar;
        this.zze = System.nanoTime();
    }

    @Override // com.google.android.libraries.places.internal.zzbql
    protected final void zzg() {
        zzbva zzbvaVar = new zzbva(this);
        zzbno zzbnoVar = this.zzd.zza.zze;
        zzbnoVar.zzb(zzbvaVar);
        zzbnoVar.zza();
    }

    final void zzl() {
        zzbjo zzbjoVarZzb = this.zza.zzb();
        try {
            zzbit zzbitVarZze = this.zzd.zze(this.zzb, this.zzc.zzh(zzbja.zza, Long.valueOf(System.nanoTime() - this.zze)));
            this.zza.zzc(zzbjoVarZzb);
            Runnable runnableZzf = zzf(zzbitVarZze);
            if (runnableZzf != null) {
                zzbvc zzbvcVar = this.zzd;
                zzbvcVar.zza.zzp(this.zzc).execute(new zzbuz(this, runnableZzf));
            } else {
                zzbvc zzbvcVar2 = this.zzd;
                zzbva zzbvaVar = new zzbva(this);
                zzbno zzbnoVar = zzbvcVar2.zza.zze;
                zzbnoVar.zzb(zzbvaVar);
                zzbnoVar.zza();
            }
        } catch (Throwable th) {
            this.zza.zzc(zzbjoVarZzb);
            throw th;
        }
    }
}