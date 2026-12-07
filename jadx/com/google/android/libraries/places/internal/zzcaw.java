package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcaw extends zzbsv {
    final /* synthetic */ zzcbe zza;

    zzcaw(zzcbe zzcbeVar) {
        Objects.requireNonNull(zzcbeVar);
        this.zza = zzcbeVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbsv
    protected final void zzd() {
        this.zza.zzD().zzc(true);
    }

    @Override // com.google.android.libraries.places.internal.zzbsv
    protected final void zze() {
        this.zza.zzD().zzc(false);
    }
}