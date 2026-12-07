package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuj extends zzbpu {
    final /* synthetic */ zzbis zza;
    final /* synthetic */ zzbng zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbuj(zzbuk zzbukVar, zzbis zzbisVar, zzbng zzbngVar) {
        super(zzbukVar.zzg());
        this.zza = zzbisVar;
        this.zzb = zzbngVar;
        Objects.requireNonNull(zzbukVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbpu
    public final void zza() {
        this.zza.zzc(this.zzb, new zzbma());
    }
}