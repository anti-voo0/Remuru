package com.google.android.libraries.places.internal;

import com.google.common.base.b0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbse implements zzbpr {
    zzbse() {
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("delegate", zza());
        return bVarC.toString();
    }

    protected abstract zzbpr zza();

    @Override // com.google.android.libraries.places.internal.zzbvu
    public final Runnable zzao(zzbvt zzbvtVar) {
        zza().zzao(zzbvtVar);
        return null;
    }

    @Override // com.google.android.libraries.places.internal.zzbpf
    public zzbpc zzb(zzbmf zzbmfVar, zzbma zzbmaVar, zzbio zzbioVar, zzbja[] zzbjaVarArr) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbkv
    public final zzbkq zzc() {
        return zza().zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzbvu
    public void zzd(zzbng zzbngVar) {
        zza().zzd(zzbngVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbvu
    public void zze(zzbng zzbngVar) {
        zza().zze(zzbngVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbpr
    public final zzbik zzf() {
        return zza().zzf();
    }
}