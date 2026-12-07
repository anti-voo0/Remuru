package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbua implements Runnable {
    final /* synthetic */ zzbvi zza;

    zzbua(zzbvi zzbviVar) {
        Objects.requireNonNull(zzbviVar);
        this.zza = zzbviVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzl(true);
    }
}