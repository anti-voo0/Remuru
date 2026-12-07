package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvg extends zzboc {
    final zzbkz zza;
    final zzbkq zzb;
    final zzbot zzc;
    final zzbou zzd;
    List zze;
    zzbtr zzf;
    boolean zzg;
    boolean zzh;
    zzbnn zzi;
    final /* synthetic */ zzbvi zzj;

    zzbvg(zzbvi zzbviVar, zzbkz zzbkzVar) {
        Objects.requireNonNull(zzbviVar);
        this.zzj = zzbviVar;
        j0.F(zzbkzVar, "args");
        this.zze = zzbkzVar.zza();
        this.zza = zzbkzVar;
        zzbkq zzbkqVarZzb = zzbkq.zzb("Subchannel", zzbviVar.zzb());
        this.zzb = zzbkqVarZzb;
        zzbou zzbouVar = new zzbou(zzbkqVarZzb, 0, zzbviVar.zzx().zza(), "Subchannel for ".concat(String.valueOf(zzbkzVar.zza())));
        this.zzd = zzbouVar;
        this.zzc = new zzbot(zzbouVar, zzbviVar.zzx());
    }

    public final String toString() {
        return this.zzb.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbli
    public final void zza(zzblk zzblkVar) {
        zzbvi zzbviVar = this.zzj;
        zzbno zzbnoVar = zzbviVar.zze;
        zzbnoVar.zzc();
        j0.h0(!this.zzg, "already started");
        j0.h0(!this.zzh, "already shutdown");
        j0.h0(!zzbviVar.zzP(), "Channel is being terminated");
        this.zzg = true;
        zzbph zzbphVarZzu = zzbviVar.zzu();
        String strZzb = zzbviVar.zzb();
        ScheduledExecutorService scheduledExecutorServiceZzb = zzbphVarZzu.zzb();
        zzbve zzbveVar = new zzbve(this, zzblkVar);
        zzbor zzborVarZzS = zzbviVar.zzS();
        zzbkj zzbkjVarZzW = zzbviVar.zzW();
        zzbos zzbosVarZza = zzborVarZzS.zza();
        zzbou zzbouVar = this.zzd;
        zzbkq zzbkqVar = this.zzb;
        zzbot zzbotVar = this.zzc;
        List listZzB = zzbviVar.zzB();
        zzbtr zzbtrVar = new zzbtr(this.zza, strZzb, zzbviVar.zzC(), zzbviVar.zzal(), zzbviVar.zzu(), scheduledExecutorServiceZzb, zzbviVar.zzz(), zzbnoVar, zzbveVar, zzbkjVarZzW, zzbosVarZza, zzbouVar, zzbkqVar, zzbotVar, listZzB);
        zzbkf zzbkfVar = new zzbkf();
        zzbkfVar.zza("Child Subchannel started");
        zzbkfVar.zzc(zzbkg.CT_INFO);
        zzbkfVar.zzb(zzbviVar.zzx().zza());
        zzbkfVar.zzd(zzbtrVar);
        zzbviVar.zzU().zza(zzbkfVar.zze());
        this.zzf = zzbtrVar;
        zzbviVar.zzW().zzb(zzbtrVar);
        zzbviVar.zzG().add(zzbtrVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbli
    public final void zzb() {
        zzbnn zzbnnVar;
        zzbvi zzbviVar = this.zzj;
        zzbno zzbnoVar = zzbviVar.zze;
        zzbnoVar.zzc();
        if (this.zzf == null) {
            this.zzh = true;
            return;
        }
        if (!this.zzh) {
            this.zzh = true;
        } else {
            if (!zzbviVar.zzP() || (zzbnnVar = this.zzi) == null) {
                return;
            }
            zzbnnVar.zza();
            this.zzi = null;
        }
        if (zzbviVar.zzP()) {
            this.zzf.zzd(zzbvi.zzc);
        } else {
            this.zzi = zzbnoVar.zzd(new zzbtw(new zzbvf(this)), 5L, TimeUnit.SECONDS, zzbviVar.zzu().zzb());
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbli
    public final void zzc() {
        this.zzj.zze.zzc();
        j0.h0(this.zzg, "not started");
        if (this.zzh) {
            return;
        }
        this.zzf.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbli
    public final void zzd(List list) {
        this.zzj.zze.zzc();
        this.zze = list;
        this.zzf.zzb(list);
    }

    @Override // com.google.android.libraries.places.internal.zzbli
    public final Object zze() {
        j0.h0(this.zzg, "Subchannel is not started");
        return this.zzf;
    }
}