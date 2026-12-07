package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbup implements Runnable {
    final /* synthetic */ zzbuq zza;

    zzbup(zzbuq zzbuqVar) {
        Objects.requireNonNull(zzbuqVar);
        this.zza = zzbuqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb.zzn();
    }
}