package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbym implements Runnable {
    final /* synthetic */ zzbma zza;
    final /* synthetic */ zzbyt zzb;

    zzbym(zzbyt zzbytVar, zzbma zzbmaVar) {
        this.zza = zzbmaVar;
        Objects.requireNonNull(zzbytVar);
        this.zzb = zzbytVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzY().zza(this.zza);
    }
}