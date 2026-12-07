package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbif {
    private final List zza = zzbhy.zza(1);
    private final List zzb = zzbhy.zza(0);

    /* synthetic */ zzbif(int i10, int i11, zzbie zzbieVar) {
    }

    public final zzbif zza(zzbid zzbidVar) {
        this.zza.add(zzbidVar);
        return this;
    }

    public final zzbig zzb() {
        return new zzbig(this.zza, this.zzb, null);
    }
}