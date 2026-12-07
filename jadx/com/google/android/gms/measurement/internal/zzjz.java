package com.google.android.gms.measurement.internal;

import android.util.SparseArray;
import com.google.common.util.concurrent.e1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzjz implements e1<Object> {
    private final /* synthetic */ zznk zza;
    private final /* synthetic */ zzjk zzb;

    zzjz(zzjk zzjkVar, zznk zznkVar) {
        this.zza = zznkVar;
        this.zzb = zzjkVar;
    }

    private final void zza() {
        SparseArray sparseArrayZzh = this.zzb.zzk().zzh();
        zznk zznkVar = this.zza;
        sparseArrayZzh.put(zznkVar.zzc, Long.valueOf(zznkVar.zzb));
        this.zzb.zzk().zza(sparseArrayZzh);
    }

    @Override // com.google.common.util.concurrent.e1
    public final void onFailure(Throwable th) {
        this.zzb.zzt();
        zzjk.zza(this.zzb, false);
        if (!this.zzb.zze().zza(zzbj.zzcm)) {
            this.zzb.zzas();
            this.zzb.zzj().zzg().zza("registerTriggerAsync failed with throwable", th);
            return;
        }
        int iZza = (this.zzb.zze().zza(zzbj.zzck) ? zzjk.zza(this.zzb, th) : 2) - 1;
        if (iZza == 0) {
            this.zzb.zzj().zzu().zza("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", zzgi.zza(this.zzb.zzg().zzad()), zzgi.zza(th.toString()));
            zzjk.zza(this.zzb, 1);
            this.zzb.zzal().add(this.zza);
            return;
        }
        if (iZza != 1) {
            if (iZza != 2) {
                return;
            }
            this.zzb.zzj().zzg().zza("registerTriggerAsync failed. Dropping URI. App ID, Throwable", zzgi.zza(this.zzb.zzg().zzad()), th);
            zza();
            zzjk.zza(this.zzb, 1);
            this.zzb.zzas();
            return;
        }
        this.zzb.zzal().add(this.zza);
        if (zzjk.zza(this.zzb) > 32) {
            zzjk.zza(this.zzb, 1);
            this.zzb.zzj().zzu().zza("registerTriggerAsync failed. May try later. App ID, throwable", zzgi.zza(this.zzb.zzg().zzad()), zzgi.zza(th.toString()));
            return;
        }
        this.zzb.zzj().zzu().zza("registerTriggerAsync failed. App ID, delay in seconds, throwable", zzgi.zza(this.zzb.zzg().zzad()), zzgi.zza(String.valueOf(zzjk.zza(this.zzb))), zzgi.zza(th.toString()));
        zzjk zzjkVar = this.zzb;
        zzjk.zzb(zzjkVar, zzjk.zza(zzjkVar));
        zzjk zzjkVar2 = this.zzb;
        zzjk.zza(zzjkVar2, zzjk.zza(zzjkVar2) << 1);
    }

    @Override // com.google.common.util.concurrent.e1
    public final void onSuccess(Object obj) {
        this.zzb.zzt();
        if (!this.zzb.zze().zza(zzbj.zzcm)) {
            zzjk.zza(this.zzb, false);
            this.zzb.zzas();
            this.zzb.zzj().zzc().zza("registerTriggerAsync ran. uri", this.zza.zza);
        } else {
            zza();
            zzjk.zza(this.zzb, false);
            zzjk.zza(this.zzb, 1);
            this.zzb.zzj().zzc().zza("Successfully registered trigger URI", this.zza.zza);
            this.zzb.zzas();
        }
    }
}