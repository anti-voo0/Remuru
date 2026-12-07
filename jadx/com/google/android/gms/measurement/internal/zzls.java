package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzls implements Runnable {
    private final /* synthetic */ AtomicReference zza;
    private final /* synthetic */ zzp zzb;
    private final /* synthetic */ boolean zzc;
    private final /* synthetic */ zzlp zzd;

    zzls(zzlp zzlpVar, AtomicReference atomicReference, zzp zzpVar, boolean z10) {
        this.zza = atomicReference;
        this.zzb = zzpVar;
        this.zzc = z10;
        this.zzd = zzlpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgb zzgbVarZza;
        synchronized (this.zza) {
            try {
                try {
                    zzgbVarZza = zzlp.zza(this.zzd);
                } catch (RemoteException e10) {
                    this.zzd.zzj().zzg().zza("Failed to get all user properties; remote exception", e10);
                }
                if (zzgbVarZza == null) {
                    this.zzd.zzj().zzg().zza("Failed to get all user properties; not connected to service");
                    return;
                }
                Preconditions.checkNotNull(this.zzb);
                this.zza.set(zzgbVarZza.zza(this.zzb, this.zzc));
                zzlp.zze(this.zzd);
                this.zza.notify();
            } finally {
                this.zza.notify();
            }
        }
    }
}