package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqc implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbql zzb;

    zzbqc(zzbql zzbqlVar, int i10) {
        this.zza = i10;
        Objects.requireNonNull(zzbqlVar);
        this.zzb = zzbqlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzk().zzc(this.zza);
    }
}