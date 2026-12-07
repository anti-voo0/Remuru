package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqp implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbqs zzb;

    zzbqp(zzbqs zzbqsVar, zzbng zzbngVar) {
        this.zza = zzbngVar;
        Objects.requireNonNull(zzbqsVar);
        this.zzb = zzbqsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzm().zzd(this.zza);
    }
}