package com.google.android.libraries.places.internal;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.annotation.h1;
import androidx.annotation.l;
import com.google.android.libraries.places.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzoo {
    @l
    @JvmStatic
    public static final int zza(@qd.l Context context, @h1 int i10) {
        Intrinsics.p(context, "context");
        zzop zzopVar = zzop.zza;
        int[] PlacesMaterialThemeAttrs = R.styleable.PlacesMaterialThemeAttrs;
        Intrinsics.o(PlacesMaterialThemeAttrs, "PlacesMaterialThemeAttrs");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, PlacesMaterialThemeAttrs);
        int i11 = typedArrayObtainStyledAttributes.getInt((typedArrayObtainStyledAttributes.getResources().getConfiguration().uiMode & 48) == 32 ? R.styleable.PlacesMaterialThemeAttrs_placesColorAttributionDarkTheme : R.styleable.PlacesMaterialThemeAttrs_placesColorAttributionLightTheme, -1);
        if (i11 != zzopVar.zza()) {
            zzopVar = zzop.zzb;
            if (i11 != zzopVar.zza()) {
                zzop zzopVar2 = zzop.zzc;
                if (i11 == zzopVar2.zza()) {
                    zzopVar = zzopVar2;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return context.getColor(zzopVar.zzb());
    }
}