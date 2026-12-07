package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzmb implements Runnable {
    private final /* synthetic */ zzp zza;
    private final /* synthetic */ zzlp zzb;

    zzmb(zzlp zzlpVar, zzp zzpVar) {
        this.zza = zzpVar;
        this.zzb = zzlpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgb zzgbVarZza = zzlp.zza(this.zzb);
        if (zzgbVarZza == null) {
            this.zzb.zzj().zzu().zza("Failed to send app backgrounded");
            return;
        }
        try {
            Preconditions.checkNotNull(this.zza);
            zzgbVarZza.zzc(this.zza);
            zzlp.zze(this.zzb);
        } catch (RemoteException e10) {
            this.zzb.zzj().zzg().zza("Failed to send app backgrounded to the service", e10);
        }
    }
}