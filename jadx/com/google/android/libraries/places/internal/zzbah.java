package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbah {
    private static volatile zzbmf zza;
    private static volatile zzbmf zzb;
    private static volatile zzbmf zzc;
    private static volatile zzbmf zzd;
    private static volatile zzbmf zze;

    private zzbah() {
    }

    public static zzbmf zza() {
        zzbmf zzbmfVarZzf;
        zzbmf zzbmfVar = zza;
        if (zzbmfVar != null) {
            return zzbmfVar;
        }
        synchronized (zzbah.class) {
            try {
                zzbmfVarZzf = zza;
                if (zzbmfVarZzf == null) {
                    zzbmb zzbmbVarZzi = zzbmf.zzi(null, null);
                    zzbmbVarZzi.zzc(zzbmd.UNARY);
                    zzbmbVarZzi.zzd(zzbmf.zzh("google.maps.places.v1.Places", "SearchNearby"));
                    zzbmbVarZzi.zze(true);
                    zzbmbVarZzi.zza(zzcdh.zza(zzbbe.zzc()));
                    zzbmbVarZzi.zzb(zzcdh.zza(zzbbg.zzd()));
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
        synchronized (zzbah.class) {
            try {
                zzbmfVarZzf = zzb;
                if (zzbmfVarZzf == null) {
                    zzbmb zzbmbVarZzi = zzbmf.zzi(null, null);
                    zzbmbVarZzi.zzc(zzbmd.UNARY);
                    zzbmbVarZzi.zzd(zzbmf.zzh("google.maps.places.v1.Places", "SearchText"));
                    zzbmbVarZzi.zze(true);
                    zzbmbVarZzi.zza(zzcdh.zza(zzbbq.zzc()));
                    zzbmbVarZzi.zzb(zzcdh.zza(zzbbs.zzd()));
                    zzbmfVarZzf = zzbmbVarZzi.zzf();
                    zzb = zzbmfVarZzf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbmfVarZzf;
    }

    public static zzbmf zzc() {
        zzbmf zzbmfVarZzf;
        zzbmf zzbmfVar = zzc;
        if (zzbmfVar != null) {
            return zzbmfVar;
        }
        synchronized (zzbah.class) {
            try {
                zzbmfVarZzf = zzc;
                if (zzbmfVarZzf == null) {
                    zzbmb zzbmbVarZzi = zzbmf.zzi(null, null);
                    zzbmbVarZzi.zzc(zzbmd.UNARY);
                    zzbmbVarZzi.zzd(zzbmf.zzh("google.maps.places.v1.Places", "GetPhotoMedia"));
                    zzbmbVarZzi.zze(true);
                    zzbmbVarZzi.zza(zzcdh.zza(zzayc.zzc()));
                    zzbmbVarZzi.zzb(zzcdh.zza(zzayk.zzc()));
                    zzbmfVarZzf = zzbmbVarZzi.zzf();
                    zzc = zzbmfVarZzf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbmfVarZzf;
    }

    public static zzbmf zzd() {
        zzbmf zzbmfVarZzf;
        zzbmf zzbmfVar = zzd;
        if (zzbmfVar != null) {
            return zzbmfVar;
        }
        synchronized (zzbah.class) {
            try {
                zzbmfVarZzf = zzd;
                if (zzbmfVarZzf == null) {
                    zzbmb zzbmbVarZzi = zzbmf.zzi(null, null);
                    zzbmbVarZzi.zzc(zzbmd.UNARY);
                    zzbmbVarZzi.zzd(zzbmf.zzh("google.maps.places.v1.Places", "GetPlace"));
                    zzbmbVarZzi.zze(true);
                    zzbmbVarZzi.zza(zzcdh.zza(zzaye.zzc()));
                    zzbmbVarZzi.zzb(zzcdh.zza(zzbae.zzbg()));
                    zzbmfVarZzf = zzbmbVarZzi.zzf();
                    zzd = zzbmfVarZzf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbmfVarZzf;
    }

    public static zzbmf zze() {
        zzbmf zzbmfVarZzf;
        zzbmf zzbmfVar = zze;
        if (zzbmfVar != null) {
            return zzbmfVar;
        }
        synchronized (zzbah.class) {
            try {
                zzbmfVarZzf = zze;
                if (zzbmfVarZzf == null) {
                    zzbmb zzbmbVarZzi = zzbmf.zzi(null, null);
                    zzbmbVarZzi.zzc(zzbmd.UNARY);
                    zzbmbVarZzi.zzd(zzbmf.zzh("google.maps.places.v1.Places", "AutocompletePlaces"));
                    zzbmbVarZzi.zze(true);
                    zzbmbVarZzi.zza(zzcdh.zza(zzawi.zzc()));
                    zzbmbVarZzi.zzb(zzcdh.zza(zzaww.zzc()));
                    zzbmfVarZzf = zzbmbVarZzi.zzf();
                    zze = zzbmfVarZzf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbmfVarZzf;
    }

    public static zzbag zzf(zzbip zzbipVar) {
        return (zzbag) zzcdj.zzb(new zzbaf(), zzbipVar, zzbio.zza);
    }
}