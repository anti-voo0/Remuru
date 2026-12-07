package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzln implements Runnable {
    private final /* synthetic */ zzlh zza;
    private final /* synthetic */ long zzb;
    private final /* synthetic */ zzlg zzc;

    zzln(zzlg zzlgVar, zzlh zzlhVar, long j10) {
        this.zza = zzlhVar;
        this.zzb = j10;
        this.zzc = zzlgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzlg.zza(this.zzc, this.zza, false, this.zzb);
        zzlg zzlgVar = this.zzc;
        zzlgVar.zza = null;
        zzlgVar.zzo().zza((zzlh) null);
    }
}