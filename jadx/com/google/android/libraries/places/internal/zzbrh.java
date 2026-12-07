package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbrh implements Runnable {
    final /* synthetic */ zzbma zza;
    final /* synthetic */ zzbrj zzb;

    zzbrh(zzbrj zzbrjVar, zzbma zzbmaVar) {
        this.zza = zzbmaVar;
        Objects.requireNonNull(zzbrjVar);
        this.zzb = zzbrjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzf().zza(this.zza);
    }
}