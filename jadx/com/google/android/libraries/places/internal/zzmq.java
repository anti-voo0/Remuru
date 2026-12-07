package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmq implements zzbia {
    private final zzbid zza;

    private zzmq(zzbid zzbidVar, zzbid zzbidVar2) {
        this.zza = zzbidVar;
    }

    public static zzmq zza(zzbid zzbidVar, zzbid zzbidVar2) {
        return new zzmq(zzbidVar, zzbidVar2);
    }

    @Override // com.google.android.libraries.places.internal.zzceo
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzev((Context) this.zza.zzb(), zzeo.zzc());
    }
}