package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwu implements zzblk {
    final /* synthetic */ zzbli zza;
    final /* synthetic */ zzbwz zzb;

    zzbwu(zzbwz zzbwzVar, zzbli zzbliVar) {
        this.zza = zzbliVar;
        Objects.requireNonNull(zzbwzVar);
        this.zzb = zzbwzVar;
    }

    @Override // com.google.android.libraries.places.internal.zzblk
    public final void zza(zzbjk zzbjkVar) {
        this.zzb.zze(this.zza, zzbjkVar);
    }
}