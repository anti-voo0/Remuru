package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlt implements Runnable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzp zzc;
    private final /* synthetic */ boolean zzd;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzdl zze;
    private final /* synthetic */ zzlp zzf;

    zzlt(zzlp zzlpVar, String str, String str2, zzp zzpVar, boolean z10, com.google.android.gms.internal.measurement.zzdl zzdlVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzpVar;
        this.zzd = z10;
        this.zze = zzdlVar;
        this.zzf = zzlpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        try {
            zzgb zzgbVarZza = zzlp.zza(this.zzf);
            if (zzgbVarZza == null) {
                this.zzf.zzj().zzg().zza("Failed to get user properties; not connected to service", this.zza, this.zzb);
                return;
            }
            Preconditions.checkNotNull(this.zzc);
            Bundle bundleZza = zzop.zza((List<zzok>) zzgbVarZza.zza(this.zza, this.zzb, this.zzd, this.zzc));
            zzlp.zze(this.zzf);
            this.zzf.zzq().zza(this.zze, bundleZza);
        } catch (RemoteException e10) {
            this.zzf.zzj().zzg().zza("Failed to get user properties; remote exception", this.zza, e10);
        } finally {
            this.zzf.zzq().zza(this.zze, bundle);
        }
    }
}