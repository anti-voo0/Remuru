package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqv implements Runnable {
    final /* synthetic */ zzbjf zza;
    final /* synthetic */ zzbrk zzb;

    zzbqv(zzbrk zzbrkVar, zzbjf zzbjfVar) {
        this.zza = zzbjfVar;
        Objects.requireNonNull(zzbrkVar);
        this.zzb = zzbrkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzq().zzv(this.zza);
    }
}