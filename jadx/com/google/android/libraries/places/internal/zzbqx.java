package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqx implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbrk zzb;

    zzbqx(zzbrk zzbrkVar, int i10) {
        this.zza = i10;
        Objects.requireNonNull(zzbrkVar);
        this.zzb = zzbrkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzq().zzc(this.zza);
    }
}