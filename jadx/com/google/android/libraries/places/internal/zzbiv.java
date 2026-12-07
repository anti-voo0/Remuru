package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbiv extends zzbip {
    private final zzbip zza;
    private final zzbiu zzb;

    /* synthetic */ zzbiv(zzbip zzbipVar, zzbiu zzbiuVar, byte[] bArr) {
        this.zza = zzbipVar;
        j0.F(zzbiuVar, "interceptor");
        this.zzb = zzbiuVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final zzbit zza(zzbmf zzbmfVar, zzbio zzbioVar) {
        return this.zzb.zza(zzbmfVar, zzbioVar, this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final String zzb() {
        return this.zza.zzb();
    }
}