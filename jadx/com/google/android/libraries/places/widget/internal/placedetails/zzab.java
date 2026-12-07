package com.google.android.libraries.places.widget.internal.placedetails;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzab {
    public static final zzab zza;
    public static final zzab zzb;
    public static final zzab zzc;
    private static final /* synthetic */ zzab[] zzd;

    static {
        zzab zzabVar = new zzab("PLACE_DETAILS_COMPACT", 0);
        zza = zzabVar;
        zzab zzabVar2 = new zzab("PLACE_DETAILS_FULL", 1);
        zzb = zzabVar2;
        zzab zzabVar3 = new zzab("PLACE_SEARCH", 2);
        zzc = zzabVar3;
        zzab[] zzabVarArr = {zzabVar, zzabVar2, zzabVar3};
        zzd = zzabVarArr;
        EnumEntriesKt.c(zzabVarArr);
    }

    private zzab(String str, int i10) {
    }

    public static zzab valueOf(String str) {
        return (zzab) Enum.valueOf(zzab.class, str);
    }

    public static zzab[] values() {
        return (zzab[]) zzd.clone();
    }
}