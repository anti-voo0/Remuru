package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbub implements zzbor {
    final /* synthetic */ zzbzv zza;

    zzbub(zzbvi zzbviVar, zzbzv zzbzvVar) {
        this.zza = zzbzvVar;
        Objects.requireNonNull(zzbviVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbor
    public final zzbos zza() {
        return new zzbos(this.zza);
    }
}