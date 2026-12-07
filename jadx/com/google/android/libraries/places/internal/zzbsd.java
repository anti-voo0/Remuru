package com.google.android.libraries.places.internal;

import com.google.common.base.b0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbsd implements zzbpe {
    zzbsd() {
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("delegate", zze());
        return bVarC.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbpe
    public final void zza(zzbma zzbmaVar) {
        zze().zza(zzbmaVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbzu
    public final void zzb(zzbzt zzbztVar) {
        zze().zzb(zzbztVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbpe
    public void zzc(zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbzu
    public final void zzd() {
        zze().zzd();
    }

    protected abstract zzbpe zze();
}