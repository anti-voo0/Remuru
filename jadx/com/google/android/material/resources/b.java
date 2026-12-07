package com.google.android.material.resources;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.u0;
import k5.a;

/* JADX INFO: compiled from: MaterialAttributes.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class b {
    @q0
    public static TypedValue a(@o0 Context context, @androidx.annotation.f int i10) {
        return b(context.getTheme(), i10);
    }

    @q0
    public static TypedValue b(@o0 Resources.Theme theme, @androidx.annotation.f int i10) {
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean c(@o0 Context context, @androidx.annotation.f int i10, boolean z10) {
        return d(context.getTheme(), i10, z10);
    }

    public static boolean d(@o0 Resources.Theme theme, @androidx.annotation.f int i10, boolean z10) {
        TypedValue typedValueB = b(theme, i10);
        return (typedValueB == null || typedValueB.type != 18) ? z10 : typedValueB.data != 0;
    }

    public static boolean e(@o0 Context context, @androidx.annotation.f int i10, @o0 String str) {
        return m(context, i10, str).data != 0;
    }

    public static float f(@o0 Resources.Theme theme, @androidx.annotation.f int i10, float f10) {
        TypedValue typedValueB = b(theme, i10);
        return (typedValueB == null || typedValueB.type != 5) ? f10 : typedValueB.getDimension(theme.getResources().getDisplayMetrics());
    }

    @u0
    public static int g(@o0 Context context, @androidx.annotation.f int i10, @q int i11) {
        float f10 = f(context.getTheme(), i10, Float.NaN);
        return Float.isNaN(f10) ? (int) context.getResources().getDimension(i11) : (int) f10;
    }

    public static int h(@o0 Context context, @androidx.annotation.f int i10, int i11) {
        return i(context.getTheme(), i10, i11);
    }

    public static int i(@o0 Resources.Theme theme, @androidx.annotation.f int i10, int i11) {
        TypedValue typedValueB = b(theme, i10);
        return (typedValueB == null || typedValueB.type != 16) ? i11 : typedValueB.data;
    }

    @u0
    public static int j(@o0 Context context) {
        return g(context, a.c.E9, a.f.Kg);
    }

    public static int k(@o0 Context context, @androidx.annotation.f int i10, @o0 String str) {
        return m(context, i10, str).data;
    }

    public static int l(@o0 View view, @androidx.annotation.f int i10) {
        return n(view, i10).data;
    }

    @o0
    public static TypedValue m(@o0 Context context, @androidx.annotation.f int i10, @o0 String str) {
        TypedValue typedValueA = a(context, i10);
        if (typedValueA != null) {
            return typedValueA;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i10)));
    }

    @o0
    public static TypedValue n(@o0 View view, @androidx.annotation.f int i10) {
        return m(view.getContext(), i10, view.getClass().getCanonicalName());
    }
}