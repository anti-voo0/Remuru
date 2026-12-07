package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzasg {
    private final zzbma zza;
    private final zzbio zzb;
    private final String zzc;

    private zzasg(int i10, zzbmf zzbmfVar, String str, zzbio zzbioVar, zzbma zzbmaVar, String str2) {
        this.zzb = zzbioVar;
        this.zza = zzbmaVar;
        this.zzc = str2;
    }

    public static zzasg zza(zzbmf zzbmfVar, zzbio zzbioVar, zzbma zzbmaVar, String str) {
        zzbmfVar.getClass();
        zzbioVar.getClass();
        zzbmaVar.getClass();
        str.getClass();
        return new zzasg(2, zzbmfVar, null, zzbioVar, zzbmaVar, str);
    }

    public final zzbma zzb() {
        return this.zza;
    }

    public final zzbio zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzc;
    }
}