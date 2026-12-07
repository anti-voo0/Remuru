package com.google.android.libraries.places.internal;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpt {
    public static final zzpt zza;
    public static final zzpt zzb;
    public static final zzpt zzc;
    public static final zzpt zzd;
    public static final zzpt zze;
    public static final zzpt zzf;
    public static final zzpt zzg;
    private static final /* synthetic */ zzpt[] zzh;

    static {
        zzpt zzptVar = new zzpt("MEDIA", 0);
        zza = zzptVar;
        zzpt zzptVar2 = new zzpt("ADDRESS", 1);
        zzb = zzptVar2;
        zzpt zzptVar3 = new zzpt("RATING", 2);
        zzc = zzptVar3;
        zzpt zzptVar4 = new zzpt("PRICE", 3);
        zzd = zzptVar4;
        zzpt zzptVar5 = new zzpt("TYPE", 4);
        zze = zzptVar5;
        zzpt zzptVar6 = new zzpt("ACCESSIBLE_ENTRANCE_ICON", 5);
        zzf = zzptVar6;
        zzpt zzptVar7 = new zzpt("OPEN_NOW_STATUS", 6);
        zzg = zzptVar7;
        zzpt[] zzptVarArr = {zzptVar, zzptVar2, zzptVar3, zzptVar4, zzptVar5, zzptVar6, zzptVar7};
        zzh = zzptVarArr;
        EnumEntriesKt.c(zzptVarArr);
    }

    private zzpt(String str, int i10) {
    }

    public static zzpt valueOf(String str) {
        return (zzpt) Enum.valueOf(zzpt.class, str);
    }

    public static zzpt[] values() {
        return (zzpt[]) zzh.clone();
    }
}