package com.google.android.libraries.places.widget.internal.photoviewer;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.annotation.i1;
import androidx.annotation.q;
import com.google.android.libraries.places.R;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzx {

    @l
    private final Context zza;
    private final int zzb;

    public zzx(@l Context context, int i10) {
        Intrinsics.p(context, "context");
        this.zza = context;
        this.zzb = i10;
    }

    private final float zzc(@i1 int i10, @q int i11) {
        int[] PlacesMaterialThemeAttrs = R.styleable.PlacesMaterialThemeAttrs;
        Intrinsics.o(PlacesMaterialThemeAttrs, "PlacesMaterialThemeAttrs");
        TypedArray typedArrayObtainStyledAttributes = this.zza.obtainStyledAttributes(this.zzb, PlacesMaterialThemeAttrs);
        float dimension = typedArrayObtainStyledAttributes.getDimension(i10, r1.getResources().getDimensionPixelSize(i11));
        typedArrayObtainStyledAttributes.recycle();
        return dimension;
    }

    public final float zza() {
        return zzc(R.styleable.PlacesMaterialThemeAttrs_placesSpacingMedium, R.dimen.gmp_sys_measurement_spacing_medium);
    }

    public final float zzb() {
        return zzc(R.styleable.PlacesMaterialThemeAttrs_placesSpacingLarge, R.dimen.gmp_sys_measurement_spacing_large);
    }
}