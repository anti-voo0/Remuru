package com.google.android.libraries.places.internal;

import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqr {

    @h
    final zzblj zza;

    @h
    final zzbng zzb;

    private zzbqr(zzblj zzbljVar, zzbng zzbngVar) {
        this.zza = zzbljVar;
        this.zzb = zzbngVar;
    }

    public final zzbqr zza(zzblj zzbljVar) {
        return new zzbqr(zzbljVar, this.zzb);
    }

    public final zzbqr zzb(zzbng zzbngVar) {
        return new zzbqr(this.zza, zzbngVar);
    }

    /* synthetic */ zzbqr(zzblj zzbljVar, zzbng zzbngVar, byte[] bArr) {
        this(null, null);
    }
}