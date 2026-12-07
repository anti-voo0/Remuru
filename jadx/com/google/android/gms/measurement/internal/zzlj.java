package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlj implements Runnable {
    private final /* synthetic */ Bundle zza;
    private final /* synthetic */ zzlh zzb;
    private final /* synthetic */ zzlh zzc;
    private final /* synthetic */ long zzd;
    private final /* synthetic */ zzlg zze;

    zzlj(zzlg zzlgVar, Bundle bundle, zzlh zzlhVar, zzlh zzlhVar2, long j10) {
        this.zza = bundle;
        this.zzb = zzlhVar;
        this.zzc = zzlhVar2;
        this.zzd = j10;
        this.zze = zzlgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzlg.zza(this.zze, this.zza, this.zzb, this.zzc, this.zzd);
    }
}