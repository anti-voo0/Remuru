package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcco {
    public static final zzcey zza;
    public static final zzcey zzb;
    public static final zzcey zzc;
    public static final zzcey zzd;
    public static final zzcey zze;
    public final zzcey zzf;
    public final zzcey zzg;
    final int zzh;

    static {
        zzcey zzceyVar = zzcey.zza;
        zza = zzcex.zza(":status");
        zzb = zzcex.zza(":method");
        zzc = zzcex.zza(":path");
        zzd = zzcex.zza(":scheme");
        zze = zzcex.zza(":authority");
        zzcex.zza(":host");
        zzcex.zza(":version");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zzcco(String str, String str2) {
        this(zzcex.zza(str), zzcex.zza(str2));
        zzcey zzceyVar = zzcey.zza;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzcco) {
            zzcco zzccoVar = (zzcco) obj;
            if (this.zzf.equals(zzccoVar.zzf) && this.zzg.equals(zzccoVar.zzg)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzf.hashCode() + 527;
        return this.zzg.hashCode() + (iHashCode * 31);
    }

    public final String toString() {
        return String.format("%s: %s", this.zzf.zze(), this.zzg.zze());
    }

    public zzcco(zzcey zzceyVar, zzcey zzceyVar2) {
        this.zzf = zzceyVar;
        this.zzg = zzceyVar2;
        this.zzh = zzceyVar2.zzj() + zzceyVar.zzj() + 32;
    }
}