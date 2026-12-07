package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbzq implements zzbwf {
    private final zzbzo zza;

    private zzbzq(zzbzo zzbzoVar) {
        this.zza = zzbzoVar;
    }

    public static zzbzq zzc(zzbzo zzbzoVar) {
        return new zzbzq(zzbzoVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    public final Object zza() {
        return zzbzp.zza(this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    public final Object zzb(Object obj) {
        zzbzp.zzb(this.zza, obj);
        return null;
    }
}