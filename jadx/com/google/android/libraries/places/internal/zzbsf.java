package com.google.android.libraries.places.internal;

import com.google.common.base.b0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
class zzbsf extends zzblq {
    private final zzblq zza;

    zzbsf(zzblq zzblqVar) {
        this.zza = zzblqVar;
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("delegate", this.zza);
        return bVarC.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final zzbit zza(zzbmf zzbmfVar, zzbio zzbioVar) {
        return this.zza.zza(zzbmfVar, zzbioVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final String zzb() {
        return this.zza.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzblq
    public zzblq zzd() {
        zzblq zzblqVar = this.zza;
        ((zzbvi) zzblqVar).zzg();
        return zzblqVar;
    }
}