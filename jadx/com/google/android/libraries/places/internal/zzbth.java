package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbth extends zzbsd {
    final /* synthetic */ zzbpe zza;
    final /* synthetic */ zzbti zzb;

    zzbth(zzbti zzbtiVar, zzbpe zzbpeVar) {
        this.zza = zzbpeVar;
        Objects.requireNonNull(zzbtiVar);
        this.zzb = zzbtiVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbsd, com.google.android.libraries.places.internal.zzbpe
    public final void zzc(zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        this.zzb.zzb.zzg().zzb(zzbngVar.zzj());
        this.zza.zzc(zzbngVar, zzbpdVar, zzbmaVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbsd
    protected final zzbpe zze() {
        return this.zza;
    }
}