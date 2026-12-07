package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zztk implements Runnable {
    final /* synthetic */ zztj zza;
    final /* synthetic */ zztl zzb;

    zztk(zztl zztlVar, zztj zztjVar) {
        this.zza = zztjVar;
        Objects.requireNonNull(zztlVar);
        this.zzb = zztlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzc().remove(this.zza);
    }
}