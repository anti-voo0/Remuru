package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbnl implements Runnable {
    final /* synthetic */ zzbnm zza;
    final /* synthetic */ Runnable zzb;
    final /* synthetic */ zzbno zzc;

    zzbnl(zzbno zzbnoVar, zzbnm zzbnmVar, Runnable runnable) {
        this.zza = zzbnmVar;
        this.zzb = runnable;
        Objects.requireNonNull(zzbnoVar);
        this.zzc = zzbnoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbno zzbnoVar = this.zzc;
        zzbnoVar.zzb(this.zza);
        zzbnoVar.zza();
    }

    public final String toString() {
        return String.valueOf(this.zzb.toString()).concat("(scheduled in SynchronizationContext)");
    }
}