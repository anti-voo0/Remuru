package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlz implements Runnable {
    private final /* synthetic */ zzp zza;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzdl zzb;
    private final /* synthetic */ zzlp zzc;

    zzlz(zzlp zzlpVar, zzp zzpVar, com.google.android.gms.internal.measurement.zzdl zzdlVar) {
        this.zza = zzpVar;
        this.zzb = zzdlVar;
        this.zzc = zzlpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!this.zzc.zzk().zzn().zzj()) {
                this.zzc.zzj().zzv().zza("Analytics storage consent denied; will not get app instance id");
                this.zzc.zzm().zzc((String) null);
                this.zzc.zzk().zze.zza(null);
                return;
            }
            zzgb zzgbVarZza = zzlp.zza(this.zzc);
            if (zzgbVarZza == null) {
                this.zzc.zzj().zzg().zza("Failed to get app instance id");
                return;
            }
            Preconditions.checkNotNull(this.zza);
            String strZzb = zzgbVarZza.zzb(this.zza);
            if (strZzb != null) {
                this.zzc.zzm().zzc(strZzb);
                this.zzc.zzk().zze.zza(strZzb);
            }
            zzlp.zze(this.zzc);
            this.zzc.zzq().zza(this.zzb, strZzb);
        } catch (RemoteException e10) {
            this.zzc.zzj().zzg().zza("Failed to get app instance id", e10);
        } finally {
            this.zzc.zzq().zza(this.zzb, (String) null);
        }
    }
}