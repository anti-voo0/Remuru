package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqz implements Runnable {
    final /* synthetic */ zzbjr zza;
    final /* synthetic */ zzbrk zzb;

    zzbqz(zzbrk zzbrkVar, zzbjr zzbjrVar) {
        this.zza = zzbjrVar;
        Objects.requireNonNull(zzbrkVar);
        this.zzb = zzbrkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzq().zza(this.zza);
    }
}