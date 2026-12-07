package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbsa implements zzbpf {

    @e
    final zzbng zza;
    private final zzbpd zzb;

    zzbsa(zzbng zzbngVar, zzbpd zzbpdVar) {
        j0.e(!zzbngVar.zzj(), "error must not be OK");
        this.zza = zzbngVar;
        this.zzb = zzbpdVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpf
    public final zzbpc zzb(zzbmf zzbmfVar, zzbma zzbmaVar, zzbio zzbioVar, zzbja[] zzbjaVarArr) {
        return new zzbrz(this.zza, this.zzb, zzbjaVarArr);
    }

    @Override // com.google.android.libraries.places.internal.zzbkv
    public final zzbkq zzc() {
        throw new UnsupportedOperationException("Not a real transport");
    }
}