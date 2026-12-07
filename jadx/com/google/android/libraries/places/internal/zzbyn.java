package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyn implements Runnable {
    final /* synthetic */ zzbyu zza;
    final /* synthetic */ zzbyo zzb;

    zzbyn(zzbyo zzbyoVar, zzbyu zzbyuVar) {
        this.zza = zzbyuVar;
        Objects.requireNonNull(zzbyoVar);
        this.zzb = zzbyoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzc.zzb.zzx(this.zza);
    }
}