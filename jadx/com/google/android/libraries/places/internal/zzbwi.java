package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwi implements Runnable {
    final /* synthetic */ zzbwt zza;

    zzbwi(zzbwt zzbwtVar) {
        Objects.requireNonNull(zzbwtVar);
        this.zza = zzbwtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbwt zzbwtVar = this.zza;
        zzbwtVar.zzn(null);
        zzbwtVar.zzk().zzc();
        zzbwtVar.zzd();
    }
}