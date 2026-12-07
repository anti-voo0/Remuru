package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zznc {
    public static zzany zza(zzmv zzmvVar, zzmu zzmuVar) {
        return zzb(zzmvVar, zzmuVar == zzmu.AUTOCOMPLETE_WIDGET ? 2 : 3, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
    }

    public static zzany zzb(zzmv zzmvVar, int i10, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        int i11;
        zzmu zzmuVar2 = zzmu.PROGRAMMATIC_KOTLIN_API;
        int iOrdinal = zzmvVar.zzc().ordinal();
        if (iOrdinal != 0) {
            i11 = 4;
            if (iOrdinal != 1) {
                i11 = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? 1 : 8 : 7 : 5;
            }
        } else {
            i11 = 2;
        }
        int i12 = zzmuVar == zzmuVar2 ? 2 : 3;
        zzany zzanyVarZza = zzaof.zza();
        zzxr zzxrVarZza = zzxw.zza();
        zzxrVarZza.zza(zzmvVar.zza());
        zzxrVarZza.zzb(zzmvVar.zzb());
        zzanyVarZza.zza((zzxw) zzxrVarZza.zzG());
        zzanyVarZza.zzg(i10 == 2);
        zzanyVarZza.zzr(i10);
        zzanyVarZza.zzq(i11);
        zzanyVarZza.zzs(i12);
        zzanyVarZza.zzi("5.0.0");
        zzanyVarZza.zzm(zzbVar.zza());
        String strZzc = zzbVar.zzc();
        if (strZzc != null) {
            zzakq zzakqVarZza = zzakr.zza();
            zzakqVarZza.zza(strZzc);
            zzanyVarZza.zzl(zzakqVarZza);
        }
        return zzanyVarZza;
    }
}