package com.google.android.libraries.places.internal;

import androidx.annotation.n;
import com.google.android.libraries.places.R;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzop {
    public static final zzop zza;
    public static final zzop zzb;
    public static final zzop zzc;
    private static final /* synthetic */ zzop[] zzf;
    private final int zzd;
    private final int zze;

    static {
        zzop zzopVar = new zzop("WHITE", 0, 0, R.color.place_details_attribution_color_white);
        zza = zzopVar;
        zzop zzopVar2 = new zzop("GRAY", 1, 1, R.color.place_details_attribution_color_gray);
        zzb = zzopVar2;
        zzop zzopVar3 = new zzop("BLACK", 2, 2, R.color.place_details_attribution_color_black);
        zzc = zzopVar3;
        zzop[] zzopVarArr = {zzopVar, zzopVar2, zzopVar3};
        zzf = zzopVarArr;
        EnumEntriesKt.c(zzopVarArr);
    }

    private zzop(String str, @n int i10, int i11, int i12) {
        this.zzd = i11;
        this.zze = i12;
    }

    public static zzop valueOf(String str) {
        return (zzop) Enum.valueOf(zzop.class, str);
    }

    public static zzop[] values() {
        return (zzop[]) zzf.clone();
    }

    public final int zza() {
        return this.zzd;
    }

    public final int zzb() {
        return this.zze;
    }
}