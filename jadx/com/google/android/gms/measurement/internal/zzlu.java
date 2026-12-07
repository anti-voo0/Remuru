package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlu implements Runnable {
    private final /* synthetic */ zzp zza;
    private final /* synthetic */ boolean zzb;
    private final /* synthetic */ zzok zzc;
    private final /* synthetic */ zzlp zzd;

    zzlu(zzlp zzlpVar, zzp zzpVar, boolean z10, zzok zzokVar) {
        this.zza = zzpVar;
        this.zzb = z10;
        this.zzc = zzokVar;
        this.zzd = zzlpVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzgb zzgbVarZza = zzlp.zza(this.zzd);
        if (zzgbVarZza == null) {
            this.zzd.zzj().zzg().zza("Discarding data. Failed to set user property");
            return;
        }
        Preconditions.checkNotNull(this.zza);
        this.zzd.zza(zzgbVarZza, this.zzb ? null : this.zzc, this.zza);
        zzlp.zze(this.zzd);
    }
}