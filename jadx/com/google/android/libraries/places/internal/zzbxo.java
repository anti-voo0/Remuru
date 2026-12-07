package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxo implements Runnable {
    final /* synthetic */ zzbxp zza;

    zzbxo(zzbxp zzbxpVar) {
        Objects.requireNonNull(zzbxpVar);
        this.zza = zzbxpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbyw zzbywVar = this.zza.zzf;
        zzbywVar.zzae(true);
        zzbyj zzbyjVarZzV = zzbywVar.zzV();
        zzbyj zzbyjVarZzV2 = zzbywVar.zzV();
        zzbywVar.zzY().zzc(zzbywVar.zzV().zza(), zzbyjVarZzV2.zzb(), zzbyjVarZzV.zzc());
    }
}