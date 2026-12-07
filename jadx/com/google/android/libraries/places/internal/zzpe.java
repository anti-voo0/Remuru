package com.google.android.libraries.places.internal;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpe {
    public static final zzpe zza;
    public static final zzpe zzb;
    public static final zzpe zzc;
    public static final zzpe zzd;
    private static final /* synthetic */ zzpe[] zze;

    static {
        zzpe zzpeVar = new zzpe("REVIEWS_ARENT_VERIFIED", 0);
        zza = zzpeVar;
        zzpe zzpeVar2 = new zzpe("ABOUT_RESULTS", 1);
        zzb = zzpeVar2;
        zzpe zzpeVar3 = new zzpe("REVIEW_ORDERING", 2);
        zzc = zzpeVar3;
        zzpe zzpeVar4 = new zzpe("REPORT_BUSINESS_CONDUCT", 3);
        zzd = zzpeVar4;
        zzpe[] zzpeVarArr = {zzpeVar, zzpeVar2, zzpeVar3, zzpeVar4};
        zze = zzpeVarArr;
        EnumEntriesKt.c(zzpeVarArr);
    }

    private zzpe(String str, int i10) {
    }

    public static zzpe valueOf(String str) {
        return (zzpe) Enum.valueOf(zzpe.class, str);
    }

    public static zzpe[] values() {
        return (zzpe[]) zze.clone();
    }
}