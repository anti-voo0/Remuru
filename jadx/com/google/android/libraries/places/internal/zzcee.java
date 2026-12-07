package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcee extends zzcea {
    final /* synthetic */ zzcef zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzcee(zzcef zzcefVar) {
        super(zzcefVar);
        Objects.requireNonNull(zzcefVar);
        this.zzb = zzcefVar;
    }

    @Override // com.google.android.libraries.places.internal.zzcea, com.google.android.libraries.places.internal.zzcdz, com.google.android.libraries.places.internal.zzblc
    public final void zzb(zzbjj zzbjjVar, zzblj zzbljVar) {
        super.zzb(zzbjjVar, zzbljVar);
        zzcef zzcefVar = this.zzb;
        if (zzcefVar.zzb.zzf || zzbjjVar != zzbjj.IDLE) {
            return;
        }
        zzcefVar.zzd().zzd();
    }
}