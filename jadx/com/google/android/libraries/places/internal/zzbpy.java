package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbpy extends zzbpu {
    final /* synthetic */ zzbqk zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbpy(zzbql zzbqlVar, zzbqk zzbqkVar) {
        super(zzbqlVar.zzj());
        this.zza = zzbqkVar;
        Objects.requireNonNull(zzbqlVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbpu
    public final void zza() {
        this.zza.zze();
    }
}