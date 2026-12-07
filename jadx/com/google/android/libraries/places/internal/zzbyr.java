package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyr implements Runnable {
    final /* synthetic */ zzbzt zza;
    final /* synthetic */ zzbyt zzb;

    zzbyr(zzbyt zzbytVar, zzbzt zzbztVar) {
        this.zza = zzbztVar;
        Objects.requireNonNull(zzbytVar);
        this.zzb = zzbytVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzY().zzb(this.zza);
    }
}