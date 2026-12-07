package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbpw extends zzbpu {
    final /* synthetic */ zzbql zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbpw(zzbql zzbqlVar, zzbjo zzbjoVar) {
        super(zzbjoVar);
        Objects.requireNonNull(zzbqlVar);
        this.zza = zzbqlVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpu
    public final void zza() {
        this.zza.zzi();
    }
}