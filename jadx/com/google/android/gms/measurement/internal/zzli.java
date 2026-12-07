package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzli implements Runnable {
    private final /* synthetic */ zzlh zza;
    private final /* synthetic */ zzlh zzb;
    private final /* synthetic */ long zzc;
    private final /* synthetic */ boolean zzd;
    private final /* synthetic */ zzlg zze;

    zzli(zzlg zzlgVar, zzlh zzlhVar, zzlh zzlhVar2, long j10, boolean z10) {
        this.zza = zzlhVar;
        this.zzb = zzlhVar2;
        this.zzc = j10;
        this.zzd = z10;
        this.zze = zzlgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzlg.zza(this.zze, this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}