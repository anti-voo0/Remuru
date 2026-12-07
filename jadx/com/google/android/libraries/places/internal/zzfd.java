package com.google.android.libraries.places.internal;

import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfd implements zzbia {
    private final zzbid zza;

    private zzfd(zzbid zzbidVar) {
        this.zza = zzbidVar;
    }

    public static zzfd zzc(zzbid zzbidVar) {
        return new zzfd(zzbidVar);
    }

    @Override // com.google.android.libraries.places.internal.zzceo
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final k6 zzb() {
        k6 k6VarZ = k6.z(((zzbig) this.zza).zzb());
        zzbic.zza(k6VarZ);
        return k6VarZ;
    }
}