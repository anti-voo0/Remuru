package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
class zzbsg extends zzbmq {
    private final zzbmq zza;

    zzbsg(zzbmq zzbmqVar) {
        j0.F(zzbmqVar, "delegate can not be null");
        this.zza = zzbmqVar;
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("delegate", this.zza);
        return bVarC.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbmq
    public final String zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbmq
    public void zzb(zzbmm zzbmmVar) {
        this.zza.zzb(zzbmmVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbmq
    public void zzc() {
        this.zza.zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzbmq
    public final void zzd() {
        this.zza.zzd();
    }
}