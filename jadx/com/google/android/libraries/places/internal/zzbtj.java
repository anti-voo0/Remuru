package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
final class zzbtj extends zzbse {
    private final zzbpr zza;
    private final zzbos zzb;

    /* synthetic */ zzbtj(zzbpr zzbprVar, zzbos zzbosVar, byte[] bArr) {
        this.zza = zzbprVar;
        this.zzb = zzbosVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbse
    protected final zzbpr zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbse, com.google.android.libraries.places.internal.zzbpf
    public final zzbpc zzb(zzbmf zzbmfVar, zzbma zzbmaVar, zzbio zzbioVar, zzbja[] zzbjaVarArr) {
        return new zzbti(this, this.zza.zzb(zzbmfVar, zzbmaVar, zzbioVar, zzbjaVarArr));
    }

    final /* synthetic */ zzbos zzg() {
        return this.zzb;
    }
}