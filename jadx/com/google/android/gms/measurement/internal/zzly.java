package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzly implements Runnable {
    private final /* synthetic */ zzp zza;
    private final /* synthetic */ zzlp zzb;

    zzly(zzlp zzlpVar, zzp zzpVar) {
        this.zza = zzpVar;
        this.zzb = zzlpVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzgb zzgbVarZza = zzlp.zza(this.zzb);
        if (zzgbVarZza == null) {
            this.zzb.zzj().zzg().zza("Discarding data. Failed to send app launch");
            return;
        }
        try {
            Preconditions.checkNotNull(this.zza);
            zzgbVarZza.zzd(this.zza);
            this.zzb.zzh().zzac();
            this.zzb.zza(zzgbVarZza, (AbstractSafeParcelable) null, this.zza);
            zzlp.zze(this.zzb);
        } catch (RemoteException e10) {
            this.zzb.zzj().zzg().zza("Failed to send app launch to the service", e10);
        }
    }
}