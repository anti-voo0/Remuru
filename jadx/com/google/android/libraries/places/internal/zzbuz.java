package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuz implements Runnable {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ zzbvb zzb;

    zzbuz(zzbvb zzbvbVar, Runnable runnable) {
        this.zza = runnable;
        Objects.requireNonNull(zzbvbVar);
        this.zzb = zzbvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.run();
        zzbvb zzbvbVar = this.zzb;
        zzbva zzbvaVar = new zzbva(zzbvbVar);
        zzbno zzbnoVar = zzbvbVar.zzd.zza.zze;
        zzbnoVar.zzb(zzbvaVar);
        zzbnoVar.zza();
    }
}