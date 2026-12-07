package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzmi implements Runnable {
    private final /* synthetic */ boolean zza = true;
    private final /* synthetic */ zzp zzb;
    private final /* synthetic */ boolean zzc;
    private final /* synthetic */ zzaf zzd;
    private final /* synthetic */ zzaf zze;
    private final /* synthetic */ zzlp zzf;

    zzmi(zzlp zzlpVar, boolean z10, zzp zzpVar, boolean z11, zzaf zzafVar, zzaf zzafVar2) {
        this.zzb = zzpVar;
        this.zzc = z11;
        this.zzd = zzafVar;
        this.zze = zzafVar2;
        this.zzf = zzlpVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzgb zzgbVarZza = zzlp.zza(this.zzf);
        if (zzgbVarZza == null) {
            this.zzf.zzj().zzg().zza("Discarding data. Failed to send conditional user property to service");
            return;
        }
        if (this.zza) {
            Preconditions.checkNotNull(this.zzb);
            this.zzf.zza(zzgbVarZza, this.zzc ? null : this.zzd, this.zzb);
        } else {
            try {
                if (TextUtils.isEmpty(this.zze.zza)) {
                    Preconditions.checkNotNull(this.zzb);
                    zzgbVarZza.zza(this.zzd, this.zzb);
                } else {
                    zzgbVarZza.zza(this.zzd);
                }
            } catch (RemoteException e10) {
                this.zzf.zzj().zzg().zza("Failed to send conditional user property to the service", e10);
            }
        }
        zzlp.zze(this.zzf);
    }
}