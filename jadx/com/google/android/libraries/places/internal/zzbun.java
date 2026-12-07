package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbun extends zzbsv {
    final /* synthetic */ zzbvi zza;

    /* synthetic */ zzbun(zzbvi zzbviVar, byte[] bArr) {
        Objects.requireNonNull(zzbviVar);
        this.zza = zzbviVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbsv
    protected final void zzd() {
        this.zza.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzbsv
    protected final void zze() {
        zzbvi zzbviVar = this.zza;
        if (zzbviVar.zzM().get()) {
            return;
        }
        zzbviVar.zzm();
    }
}