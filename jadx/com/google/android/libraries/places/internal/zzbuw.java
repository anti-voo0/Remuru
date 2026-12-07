package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuw implements Runnable {
    final /* synthetic */ zzbvc zza;

    zzbuw(zzbvc zzbvcVar) {
        Objects.requireNonNull(zzbvcVar);
        this.zza = zzbvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza.zze();
    }
}