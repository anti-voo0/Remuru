package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzgv implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzgs zzb;

    zzgv(zzgs zzgsVar, boolean z10) {
        this.zza = z10;
        this.zzb = zzgsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgs.zza(this.zzb).zza(this.zza);
    }
}