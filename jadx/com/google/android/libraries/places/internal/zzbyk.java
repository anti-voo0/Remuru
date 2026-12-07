package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyk implements zzbyd {
    final /* synthetic */ zzbyw zza;

    zzbyk(zzbyw zzbywVar) {
        Objects.requireNonNull(zzbywVar);
        this.zza = zzbywVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbyd
    public final void zza(zzbyu zzbyuVar) {
        zzbyuVar.zza.zzf(new zzbyt(this.zza, zzbyuVar));
    }
}