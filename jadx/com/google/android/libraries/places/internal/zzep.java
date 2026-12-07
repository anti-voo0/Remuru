package com.google.android.libraries.places.internal;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzep {
    public static final zzep zza;
    private static final /* synthetic */ zzep[] zzb;

    static {
        zzep zzepVar = new zzep("SOLUTION_ID", 0);
        zza = zzepVar;
        zzep[] zzepVarArr = {zzepVar};
        zzb = zzepVarArr;
        EnumEntriesKt.c(zzepVarArr);
    }

    private zzep(String str, int i10) {
    }

    public static zzep[] values() {
        return (zzep[]) zzb.clone();
    }
}