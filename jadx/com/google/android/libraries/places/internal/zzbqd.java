package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqd implements Runnable {
    final /* synthetic */ zzbql zza;

    zzbqd(zzbql zzbqlVar) {
        Objects.requireNonNull(zzbqlVar);
        this.zza = zzbqlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzk().zzd();
    }
}