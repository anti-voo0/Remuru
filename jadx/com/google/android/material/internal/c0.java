package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.i1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.w1;
import d.a;
import k5.a;

/* JADX INFO: compiled from: ThemeEnforcement.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f79599b = "Theme.AppCompat";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f79601d = "Theme.MaterialComponents";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f79598a = {a.b.J0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f79600c = {a.c.f104589m2};

    private c0() {
    }

    public static void a(@o0 Context context) {
        e(context, f79598a, "Theme.AppCompat");
    }

    private static void b(@o0 Context context, AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.Df, i10, i11);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(a.o.Ff, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z10) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(a.c.N6, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                e(context, f79600c, "Theme.MaterialComponents");
            }
        }
        e(context, f79598a, "Theme.AppCompat");
    }

    public static void c(@o0 Context context) {
        e(context, f79600c, "Theme.MaterialComponents");
    }

    private static void d(@o0 Context context, AttributeSet attributeSet, @o0 @i1 int[] iArr, @androidx.annotation.f int i10, @h1 int i11, @q0 @i1 int... iArr2) {
        boolean zG;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.Df, i10, i11);
        if (!typedArrayObtainStyledAttributes.getBoolean(a.o.Gf, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zG = typedArrayObtainStyledAttributes.getResourceId(a.o.Ef, -1) != -1;
        } else {
            zG = g(context, attributeSet, iArr, i10, i11, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zG) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    private static void e(@o0 Context context, @o0 int[] iArr, String str) {
        if (!j(context, iArr)) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("The style on this component requires your app theme to be ", str, " (or a descendant)."));
        }
    }

    public static boolean f(@o0 Context context) {
        return j(context, f79598a);
    }

    private static boolean g(@o0 Context context, AttributeSet attributeSet, @o0 @i1 int[] iArr, @androidx.annotation.f int i10, @h1 int i11, @o0 @i1 int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        for (int i12 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i12, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    public static boolean h(@o0 Context context) {
        return com.google.android.material.resources.b.c(context, a.c.M6, false);
    }

    public static boolean i(@o0 Context context) {
        return j(context, f79600c);
    }

    private static boolean j(@o0 Context context, @o0 int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    @o0
    public static TypedArray k(@o0 Context context, AttributeSet attributeSet, @o0 @i1 int[] iArr, @androidx.annotation.f int i10, @h1 int i11, @i1 int... iArr2) {
        b(context, attributeSet, i10, i11);
        d(context, attributeSet, iArr, i10, i11, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
    }

    public static w1 l(@o0 Context context, AttributeSet attributeSet, @o0 @i1 int[] iArr, @androidx.annotation.f int i10, @h1 int i11, @i1 int... iArr2) {
        b(context, attributeSet, i10, i11);
        d(context, attributeSet, iArr, i10, i11, iArr2);
        return w1.G(context, attributeSet, iArr, i10, i11);
    }
}