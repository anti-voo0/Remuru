package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbur implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbus zzb;

    zzbur(zzbus zzbusVar, zzbng zzbngVar) {
        this.zza = zzbngVar;
        Objects.requireNonNull(zzbusVar);
        this.zzb = zzbusVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb(this.zza);
    }
}