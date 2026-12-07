package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzma implements Runnable {
    private final /* synthetic */ zzlh zza;
    private final /* synthetic */ zzlp zzb;

    zzma(zzlp zzlpVar, zzlh zzlhVar) {
        this.zza = zzlhVar;
        this.zzb = zzlpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgb zzgbVarZza = zzlp.zza(this.zzb);
        if (zzgbVarZza == null) {
            this.zzb.zzj().zzg().zza("Failed to send current screen to service");
            return;
        }
        try {
            zzlh zzlhVar = this.zza;
            if (zzlhVar == null) {
                zzgbVarZza.zza(0L, (String) null, (String) null, this.zzb.zza().getPackageName());
            } else {
                zzgbVarZza.zza(zzlhVar.zzc, zzlhVar.zza, zzlhVar.zzb, this.zzb.zza().getPackageName());
            }
            zzlp.zze(this.zzb);
        } catch (RemoteException e10) {
            this.zzb.zzj().zzg().zza("Failed to send current screen to the service", e10);
        }
    }
}