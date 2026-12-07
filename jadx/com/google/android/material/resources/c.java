package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.i1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.w1;
import d.a;
import k5.a;

/* JADX INFO: compiled from: MaterialResources.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f80249a = 1.3f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f80250b = 2.0f;

    private c() {
    }

    @q0
    public static ColorStateList a(@o0 Context context, @o0 TypedArray typedArray, @i1 int i10) {
        int resourceId;
        ColorStateList colorStateList;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateList = androidx.core.content.e.getColorStateList(context, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateList;
    }

    @q0
    public static ColorStateList b(@o0 Context context, @o0 w1 w1Var, @i1 int i10) {
        int iU;
        ColorStateList colorStateList;
        return (!w1Var.C(i10) || (iU = w1Var.u(i10, 0)) == 0 || (colorStateList = androidx.core.content.e.getColorStateList(context, iU)) == null) ? w1Var.d(i10) : colorStateList;
    }

    private static int c(TypedValue typedValue) {
        return typedValue.getComplexUnit();
    }

    public static int d(@o0 Context context, @o0 TypedArray typedArray, @i1 int i10, int i11) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i10, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i10, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i11);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    @q0
    public static Drawable e(@o0 Context context, @o0 TypedArray typedArray, @i1 int i10) {
        int resourceId;
        Drawable drawableB;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (drawableB = e.a.b(context, resourceId)) == null) ? typedArray.getDrawable(i10) : drawableB;
    }

    public static float f(@o0 Context context) {
        return context.getResources().getConfiguration().fontScale;
    }

    @i1
    public static int g(@o0 TypedArray typedArray, @i1 int i10, @i1 int i11) {
        return typedArray.hasValue(i10) ? i10 : i11;
    }

    @q0
    public static d h(@o0 Context context, @o0 TypedArray typedArray, @i1 int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return new d(context, resourceId);
    }

    public static int i(@o0 Context context, @h1 int i10, int i11) {
        if (i10 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, a.o.f106385d8);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(a.o.f106461i8, typedValue);
            if (!value) {
                value = typedArrayObtainStyledAttributes.getValue(a.o.f106431g8, typedValue);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                return typedValue.getComplexUnit() == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            }
        }
        return i11;
    }

    public static int j(@o0 Context context, @h1 int i10, int i11) {
        if (i10 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, a.m.f96128c6);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(a.m.f96137d6, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                return typedValue.getComplexUnit() == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            }
        }
        return i11;
    }

    public static boolean k(@o0 Context context) {
        return context.getResources().getConfiguration().fontScale >= f80249a;
    }

    public static boolean l(@o0 Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}