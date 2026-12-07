package com.google.android.libraries.places.internal;

import android.content.Context;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.f;
import androidx.annotation.h1;
import com.google.android.libraries.places.R;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzou {
    public static final /* synthetic */ int zza = 0;

    @h1
    private static final int zzb = R.style.PlacesMaterialTheme;

    @l
    private static final int[] zzc = {R.attr.placesColorSurface, R.attr.placesColorOutlineDecorative, R.attr.placesColorPrimary, R.attr.placesColorOnSurface, R.attr.placesColorOnSurfaceVariant, R.attr.placesColorSecondaryContainer, R.attr.placesColorOnSecondaryContainer, R.attr.placesColorNeutralContainer, R.attr.placesColorOnNeutralContainer, R.attr.placesColorOnNeutralContainerVariant, R.attr.placesColorPositiveContainer, R.attr.placesColorOnPositiveContainer, R.attr.placesColorPositive, R.attr.placesColorNegative, R.attr.placesColorInfo, R.attr.placesColorButtonBorder, R.attr.placesColorStarRating, R.attr.placesColorDisabledSurface};

    @l
    private static final int[] zzd = {R.attr.placesTextAppearanceBodySmall, R.attr.placesTextAppearanceBodyMedium, R.attr.placesTextAppearanceLabelMedium, R.attr.placesTextAppearanceLabelLarge, R.attr.placesTextAppearanceHeadlineMedium, R.attr.placesTextAppearanceDisplaySmall, R.attr.placesTextAppearanceTitleSmall, R.attr.placesTextAppearanceTitleMedium, R.attr.placesTextAppearanceTitleLarge};

    @l
    private static final int[] zze = {R.attr.placesSpacingExtraSmall, R.attr.placesSpacingSmall, R.attr.placesSpacingMedium, R.attr.placesSpacingLarge, R.attr.placesSpacingExtraLarge, R.attr.placesSpacingTwoExtraLarge};

    @l
    private static final int[] zzf = {R.attr.placesBorderWidth, R.attr.placesBorderWidthButton};

    @l
    private static final int[] zzg = {R.attr.placesCornerRadius, R.attr.placesCornerRadiusButton, R.attr.placesCornerRadiusThumbnail, R.attr.placesCornerRadiusCollageOuter, R.attr.placesCornerRadiusCard, R.attr.placesCornerRadiusDialog};

    @l
    private static final int[] zzh = {R.attr.placesColorAttributionLightTheme, R.attr.placesColorAttributionDarkTheme};

    public static final boolean zza(@l Context context, @h1 int i10) {
        Intrinsics.p(context, "context");
        return zzg(context, i10, zzh);
    }

    public static final boolean zzb(@l Context context, @h1 int i10) {
        Intrinsics.p(context, "context");
        return zzg(context, i10, zzc);
    }

    public static final boolean zzc(@l Context context, @h1 int i10) {
        Intrinsics.p(context, "context");
        return zzg(context, i10, zzf);
    }

    public static final boolean zzd(@l Context context, @h1 int i10) {
        Intrinsics.p(context, "context");
        return zzg(context, i10, zzg);
    }

    public static final boolean zze(@l Context context, @h1 int i10) {
        Intrinsics.p(context, "context");
        return zzg(context, i10, zze);
    }

    public static final boolean zzf(@l Context context, @h1 int i10) {
        Intrinsics.p(context, "context");
        return zzg(context, i10, zzd);
    }

    private static final boolean zzg(Context context, @h1 int i10, @f int[] iArr) {
        int i11 = zzb;
        if (i10 == i11) {
            return false;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i11);
        ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(context, i10);
        TypedValue typedValue = new TypedValue();
        TypedValue typedValue2 = new TypedValue();
        for (int i12 : iArr) {
            contextThemeWrapper.getTheme().resolveAttribute(i12, typedValue, true);
            if (!contextThemeWrapper2.getTheme().resolveAttribute(i12, typedValue2, true)) {
                return false;
            }
            if (typedValue.data != typedValue2.data) {
                return true;
            }
        }
        return false;
    }
}