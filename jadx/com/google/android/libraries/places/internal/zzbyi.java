package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyi implements Runnable {
    final zzbyg zza;
    final /* synthetic */ zzbyw zzb;

    zzbyi(zzbyw zzbywVar, zzbyg zzbygVar) {
        Objects.requireNonNull(zzbywVar);
        this.zzb = zzbywVar;
        this.zza = zzbygVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbyw zzbywVar = this.zzb;
        zzbyu zzbyuVarZzq = zzbywVar.zzq(zzbywVar.zzQ().zze, false);
        if (zzbyuVarZzq == null) {
            return;
        }
        zzbywVar.zzE().execute(new zzbyh(this, zzbyuVarZzq));
    }
}