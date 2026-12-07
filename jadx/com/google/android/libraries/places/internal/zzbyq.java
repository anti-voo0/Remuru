package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyq implements Runnable {
    final /* synthetic */ zzbyu zza;
    final /* synthetic */ zzbyt zzb;

    zzbyq(zzbyt zzbytVar, zzbyu zzbyuVar) {
        this.zza = zzbyuVar;
        Objects.requireNonNull(zzbytVar);
        this.zzb = zzbytVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzx(this.zza);
    }
}