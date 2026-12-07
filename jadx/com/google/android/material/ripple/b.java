package com.google.android.material.ripple;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.StateSet;
import androidx.annotation.c1;
import androidx.annotation.l;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u;
import androidx.annotation.u0;
import androidx.core.graphics.h;
import d.a;

/* JADX INFO: compiled from: RippleUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final boolean f80284a = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m1
    static final String f80291h = "Use a non-transparent color for the default color as it will be used to finish ripple animations.";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f80285b = {R.attr.state_pressed};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f80286c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f80287d = {R.attr.state_selected, R.attr.state_pressed};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f80288e = {R.attr.state_selected};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f80289f = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m1
    static final String f80290g = b.class.getSimpleName();

    /* JADX INFO: compiled from: RippleUtils.java */
    private static class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @u
        public static Drawable b(@o0 Context context, @u0 int i10) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new RippleDrawable(com.google.android.material.color.u.k(context, a.b.G0, ColorStateList.valueOf(0)), null, new InsetDrawable((Drawable) gradientDrawable, i10, i10, i10, i10));
        }
    }

    private b() {
    }

    @o0
    public static ColorStateList a(@q0 ColorStateList colorStateList) {
        int[] iArr = f80286c;
        return new ColorStateList(new int[][]{f80288e, iArr, StateSet.NOTHING}, new int[]{d(colorStateList, f80287d), d(colorStateList, iArr), d(colorStateList, f80285b)});
    }

    @o0
    public static Drawable b(@o0 Context context, @u0 int i10) {
        return a.b(context, i10);
    }

    @l
    private static int c(@l int i10) {
        return h.D(i10, Math.min(Color.alpha(i10) * 2, 255));
    }

    @l
    private static int d(@q0 ColorStateList colorStateList, int[] iArr) {
        return c(colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0);
    }

    @o0
    public static ColorStateList e(@q0 ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0) {
            Color.alpha(colorStateList.getColorForState(f80289f, 0));
        }
        return colorStateList;
    }

    public static boolean f(@o0 int[] iArr) {
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 : iArr) {
            if (i10 == 16842910) {
                z10 = true;
            } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                z11 = true;
            }
        }
        return z10 && z11;
    }
}