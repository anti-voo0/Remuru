package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlm implements Runnable {
    private final /* synthetic */ zzlg zza;

    zzlm(zzlg zzlgVar) {
        this.zza = zzlgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzlg.zza(this.zza, (zzlh) null);
    }
}