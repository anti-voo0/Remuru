package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbpz implements Runnable {
    final /* synthetic */ zzbis zza;
    final /* synthetic */ zzbma zzb;
    final /* synthetic */ zzbql zzc;

    zzbpz(zzbql zzbqlVar, zzbis zzbisVar, zzbma zzbmaVar) {
        this.zza = zzbisVar;
        this.zzb = zzbmaVar;
        Objects.requireNonNull(zzbqlVar);
        this.zzc = zzbqlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzk().zza(this.zza, this.zzb);
    }
}