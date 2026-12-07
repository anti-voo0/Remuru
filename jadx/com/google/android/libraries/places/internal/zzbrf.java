package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbrf implements Runnable {
    final /* synthetic */ zzbzt zza;
    final /* synthetic */ zzbrj zzb;

    zzbrf(zzbrj zzbrjVar, zzbzt zzbztVar) {
        this.zza = zzbztVar;
        Objects.requireNonNull(zzbrjVar);
        this.zzb = zzbrjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzf().zzb(this.zza);
    }
}