package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbgs {
    private static volatile zzbmf zza;
    private static volatile zzbmf zzb;

    private zzbgs() {
    }

    public static zzbmf zza() {
        zzbmf zzbmfVarZzf;
        zzbmf zzbmfVar = zza;
        if (zzbmfVar != null) {
            return zzbmfVar;
        }
        synchronized (zzbgs.class) {
            try {
                zzbmfVarZzf = zza;
                if (zzbmfVarZzf == null) {
                    zzbmb zzbmbVarZzi = zzbmf.zzi(null, null);
                    zzbmbVarZzi.zzc(zzbmd.UNARY);
                    zzbmbVarZzi.zzd(zzbmf.zzh("google.internal.maps.gmpsdksbackend.v1.GmpSdksBackendService", "InitMapsJwt"));
                    zzbmbVarZzi.zze(true);
                    zzbmbVarZzi.zza(zzcdh.zza(zzbgu.zze()));
                    zzbmbVarZzi.zzb(zzcdh.zza(zzbgw.zzf()));
                    zzbmfVarZzf = zzbmbVarZzi.zzf();
                    zza = zzbmfVarZzf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbmfVarZzf;
    }

    public static zzbmf zzb() {
        zzbmf zzbmfVarZzf;
        zzbmf zzbmfVar = zzb;
        if (zzbmfVar != null) {
            return zzbmfVar;
        }
        synchronized (zzbgs.class) {
            try {
                zzbmfVarZzf = zzb;
                if (zzbmfVarZzf == null) {
                    zzbmb zzbmbVarZzi = zzbmf.zzi(null, null);
                    zzbmbVarZzi.zzc(zzbmd.UNARY);
                    zzbmbVarZzi.zzd(zzbmf.zzh("google.internal.maps.gmpsdksbackend.v1.GmpSdksBackendService", "GetPlaceWidgetMetadata"));
                    zzbmbVarZzi.zze(true);
                    zzbmbVarZzi.zza(zzcdh.zza(zzbgp.zze()));
                    zzbmbVarZzi.zzb(zzcdh.zza(zzbgy.zze()));
                    zzbmfVarZzf = zzbmbVarZzi.zzf();
                    zzb = zzbmfVarZzf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbmfVarZzf;
    }

    public static zzbgr zzc(zzbip zzbipVar) {
        return (zzbgr) zzcdj.zzb(new zzbgq(), zzbipVar, zzbio.zza);
    }
}