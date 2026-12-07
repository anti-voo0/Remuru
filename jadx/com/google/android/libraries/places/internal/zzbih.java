package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbih implements zzbid {
    private static final Object zza = new Object();
    private volatile zzbid zzb;
    private volatile Object zzc = zza;

    private zzbih(zzbid zzbidVar) {
        this.zzb = zzbidVar;
    }

    public static zzbid zza(zzbid zzbidVar) {
        return new zzbih(zzbidVar);
    }

    @Override // com.google.android.libraries.places.internal.zzceo
    public final Object zzb() {
        Object obj = this.zzc;
        if (obj != zza) {
            return obj;
        }
        zzbid zzbidVar = this.zzb;
        if (zzbidVar == null) {
            return this.zzc;
        }
        Object objZzb = zzbidVar.zzb();
        this.zzc = objZzb;
        this.zzb = null;
        return objZzb;
    }
}