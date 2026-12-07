package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcdv extends zzbjy {
    final /* synthetic */ zzcdw zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzcdv(zzcdw zzcdwVar, zzbit zzbitVar) {
        super(zzbitVar);
        Objects.requireNonNull(zzcdwVar);
        this.zza = zzcdwVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbjz, com.google.android.libraries.places.internal.zzbit
    public final void zza(zzbis zzbisVar, zzbma zzbmaVar) {
        zzbmaVar.zzf(this.zza.zzb());
        zzf().zza(zzbisVar, zzbmaVar);
    }
}