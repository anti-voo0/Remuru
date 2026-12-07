package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwj implements Runnable {
    final /* synthetic */ zzbwt zza;

    zzbwj(zzbwt zzbwtVar) {
        Objects.requireNonNull(zzbwtVar);
        this.zza = zzbwtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbwt zzbwtVar = this.zza;
        zzbwtVar.zzl(null);
        if (zzbwtVar.zzk().zzb()) {
            zzbwtVar.zzd();
        }
    }
}