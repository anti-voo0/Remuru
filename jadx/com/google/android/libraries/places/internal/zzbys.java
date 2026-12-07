package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbys implements Runnable {
    final /* synthetic */ zzbyt zza;

    zzbys(zzbyt zzbytVar) {
        Objects.requireNonNull(zzbytVar);
        this.zza = zzbytVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbyw zzbywVar = this.zza.zzb;
        if (zzbywVar.zzad()) {
            return;
        }
        zzbywVar.zzY().zzd();
    }
}