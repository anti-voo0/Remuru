package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbti extends zzbsc {
    final /* synthetic */ zzbpc zza;
    final /* synthetic */ zzbtj zzb;

    zzbti(zzbtj zzbtjVar, zzbpc zzbpcVar) {
        this.zza = zzbpcVar;
        Objects.requireNonNull(zzbtjVar);
        this.zzb = zzbtjVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbsc
    protected final zzbpc zze() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbsc, com.google.android.libraries.places.internal.zzbpc
    public final void zzf(zzbpe zzbpeVar) {
        this.zzb.zzg().zza();
        this.zza.zzf(new zzbth(this, zzbpeVar));
    }
}