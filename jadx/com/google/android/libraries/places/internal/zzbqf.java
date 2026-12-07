package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqf extends zzbpu {
    final zzbis zza;
    final zzbng zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbqf(zzbql zzbqlVar, zzbis zzbisVar, zzbng zzbngVar) {
        super(zzbqlVar.zzj());
        Objects.requireNonNull(zzbqlVar);
        this.zza = zzbisVar;
        this.zzb = zzbngVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpu
    public final void zza() {
        this.zza.zzc(this.zzb, new zzbma());
    }
}