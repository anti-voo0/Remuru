package com.google.android.libraries.places.internal;

import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbnj extends RuntimeException {
    private final zzbng zza;

    public zzbnj(zzbng zzbngVar, @h zzbma zzbmaVar) {
        super(zzbng.zzc(zzbngVar), zzbngVar.zzi());
        this.zza = zzbngVar;
    }

    public final zzbng zza() {
        return this.zza;
    }
}