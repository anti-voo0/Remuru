package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcam {
    public static final zzcco zza;
    public static final zzcco zzb;
    public static final zzcco zzc;
    public static final zzcco zzd;
    public static final zzcco zze;
    public static final zzcco zzf;

    static {
        zzcey zzceyVar = zzcco.zzd;
        zzcey zzceyVar2 = zzcey.zza;
        zza = new zzcco(zzceyVar, zzcex.zza("https"));
        zzb = new zzcco(zzceyVar, zzcex.zza("http"));
        zzcey zzceyVar3 = zzcco.zzb;
        zzc = new zzcco(zzceyVar3, zzcex.zza("POST"));
        zzd = new zzcco(zzceyVar3, zzcex.zza("GET"));
        zze = new zzcco(zzbsq.zzg.zzd(), "application/grpc");
        zzf = new zzcco("te", "trailers");
    }
}