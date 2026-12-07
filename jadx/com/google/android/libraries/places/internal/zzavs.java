package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzavs {
    private static volatile zzbmf zza;

    private zzavs() {
    }

    public static zzbmf zza() {
        zzbmf zzbmfVarZzf;
        zzbmf zzbmfVar = zza;
        if (zzbmfVar != null) {
            return zzbmfVar;
        }
        synchronized (zzavs.class) {
            try {
                zzbmfVarZzf = zza;
                if (zzbmfVarZzf == null) {
                    zzbmb zzbmbVarZzi = zzbmf.zzi(null, null);
                    zzbmbVarZzi.zzc(zzbmd.UNARY);
                    zzbmbVarZzi.zzd(zzbmf.zzh("google.maps.geocode.v4.GeocodeService", "GeocodeLocation"));
                    zzbmbVarZzi.zze(true);
                    zzbmbVarZzi.zza(zzcdh.zza(zzavj.zzc()));
                    zzbmbVarZzi.zzb(zzcdh.zza(zzavl.zzc()));
                    zzbmfVarZzf = zzbmbVarZzi.zzf();
                    zza = zzbmfVarZzf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbmfVarZzf;
    }

    public static zzavr zzb(zzbip zzbipVar) {
        return (zzavr) zzcdi.zzb(new zzavq(), zzbipVar, zzbio.zza);
    }
}