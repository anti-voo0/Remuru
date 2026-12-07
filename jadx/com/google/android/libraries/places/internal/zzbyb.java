package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyb implements Runnable {
    final /* synthetic */ zzbyw zza;

    zzbyb(zzbyw zzbywVar) {
        Objects.requireNonNull(zzbywVar);
        this.zza = zzbywVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbyw zzbywVar = this.zza;
        if (zzbywVar.zzad()) {
            return;
        }
        zzbywVar.zzY().zzd();
    }
}