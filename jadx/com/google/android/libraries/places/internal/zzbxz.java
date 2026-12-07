package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxz implements zzbyd {
    final /* synthetic */ Object zza;
    final /* synthetic */ zzbyw zzb;

    zzbxz(zzbyw zzbywVar, Object obj) {
        this.zza = obj;
        Objects.requireNonNull(zzbywVar);
        this.zzb = zzbywVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbyd
    public final void zza(zzbyu zzbyuVar) {
        zzbyuVar.zza.zzt(this.zzb.zzD().zze(this.zza));
        zzbyuVar.zza.zzu();
    }
}