package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbhf {
    private static volatile zzbmf zza;

    private zzbhf() {
    }

    public static zzbmf zza() {
        zzbmf zzbmfVarZzf;
        zzbmf zzbmfVar = zza;
        if (zzbmfVar != null) {
            return zzbmfVar;
        }
        synchronized (zzbhf.class) {
            try {
                zzbmfVarZzf = zza;
                if (zzbmfVarZzf == null) {
                    zzbmb zzbmbVarZzi = zzbmf.zzi(null, null);
                    zzbmbVarZzi.zzc(zzbmd.UNARY);
                    zzbmbVarZzi.zzd(zzbmf.zzh("google.internal.maps.mapsmobilesdks.v1.MapsMobileSDKsService", "GetSession"));
                    zzbmbVarZzi.zze(true);
                    zzbmbVarZzi.zza(zzcdh.zza(zzbha.zze()));
                    zzbmbVarZzi.zzb(zzcdh.zza(zzbhc.zze()));
                    zzbmfVarZzf = zzbmbVarZzi.zzf();
                    zza = zzbmfVarZzf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbmfVarZzf;
    }

    public static zzbhe zzb(zzbip zzbipVar) {
        return (zzbhe) zzcdj.zzb(new zzbhd(), zzbipVar, zzbio.zza);
    }
}