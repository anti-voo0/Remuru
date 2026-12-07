package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqw implements Runnable {
    final /* synthetic */ zzbju zza;
    final /* synthetic */ zzbrk zzb;

    zzbqw(zzbrk zzbrkVar, zzbju zzbjuVar) {
        this.zza = zzbjuVar;
        Objects.requireNonNull(zzbrkVar);
        this.zzb = zzbrkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzq().zzd(this.zza);
    }
}