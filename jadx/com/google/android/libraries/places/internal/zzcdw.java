package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcdw implements zzbiu {
    private final zzbma zza;

    zzcdw(zzbma zzbmaVar) {
        j0.F(zzbmaVar, "extraHeaders");
        this.zza = zzbmaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbiu
    public final zzbit zza(zzbmf zzbmfVar, zzbio zzbioVar, zzbip zzbipVar) {
        return new zzcdv(this, zzbipVar.zza(zzbmfVar, zzbioVar));
    }

    final /* synthetic */ zzbma zzb() {
        return this.zza;
    }
}