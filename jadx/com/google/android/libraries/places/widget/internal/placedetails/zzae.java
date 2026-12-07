package com.google.android.libraries.places.widget.internal.placedetails;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzae {
    public static final zzae zza;
    public static final zzae zzb;
    public static final zzae zzc;
    public static final zzae zzd;
    public static final zzae zze;
    public static final zzae zzf;
    private static final /* synthetic */ zzae[] zzg;

    static {
        zzae zzaeVar = new zzae("UNKNOWN", 0);
        zza = zzaeVar;
        zzae zzaeVar2 = new zzae("OPEN_NOW", 1);
        zzb = zzaeVar2;
        zzae zzaeVar3 = new zzae("OPEN_24_HOURS", 2);
        zzc = zzaeVar3;
        zzae zzaeVar4 = new zzae("CLOSED", 3);
        zzd = zzaeVar4;
        zzae zzaeVar5 = new zzae("TEMPORARILY_CLOSED", 4);
        zze = zzaeVar5;
        zzae zzaeVar6 = new zzae("PERMANENTLY_CLOSED", 5);
        zzf = zzaeVar6;
        zzae[] zzaeVarArr = {zzaeVar, zzaeVar2, zzaeVar3, zzaeVar4, zzaeVar5, zzaeVar6};
        zzg = zzaeVarArr;
        EnumEntriesKt.c(zzaeVarArr);
    }

    private zzae(String str, int i10) {
    }

    public static zzae valueOf(String str) {
        return (zzae) Enum.valueOf(zzae.class, str);
    }

    public static zzae[] values() {
        return (zzae[]) zzg.clone();
    }
}