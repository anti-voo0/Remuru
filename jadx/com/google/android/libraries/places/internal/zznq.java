package com.google.android.libraries.places.internal;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zznq {
    @l
    public static int zza(@l int i10, @l int i11, @l int i12) {
        return zzb(i10, i11, i12) ? i12 : i11;
    }

    public static boolean zzb(@l int i10, @l int i11, @l int i12) {
        double dZze = zze(i10);
        double dZzd = zzd(zze(i11), dZze);
        return dZzd <= 3.0d && dZzd <= zzd(zze(i12), dZze);
    }

    public static void zzc(ImageView imageView, @l int i10) {
        Drawable drawable = imageView.getDrawable();
        int iRgb = Color.rgb(Color.red(i10), Color.green(i10), Color.blue(i10));
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setColorFilter(iRgb, PorterDuff.Mode.SRC_ATOP);
        drawableMutate.setAlpha(Color.alpha(i10));
    }

    private static double zzd(double d10, double d11) {
        return Math.round(((Math.max(d10, d11) + 0.05d) / (Math.min(d10, d11) + 0.05d)) * 100.0d) / 100.0d;
    }

    private static double zze(@l int i10) {
        return (zzf(((double) Color.red(i10)) / 255.0d) * 0.2126d) + (zzf(((double) Color.green(i10)) / 255.0d) * 0.7152d) + (zzf(((double) Color.blue(i10)) / 255.0d) * 0.0722d);
    }

    private static double zzf(double d10) {
        return d10 <= 0.03928d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
    }
}