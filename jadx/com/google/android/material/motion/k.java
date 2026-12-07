package com.google.android.material.motion;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.core.graphics.r;
import androidx.dynamicanimation.animation.o;
import k5.a;

/* JADX INFO: compiled from: MotionUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f79851a = "cubic-bezier";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f79852b = "path";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f79853c = "(";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f79854d = ")";

    private k() {
    }

    private static float a(String[] strArr, int i10) {
        float f10 = Float.parseFloat(strArr[i10]);
        if (f10 >= 0.0f && f10 <= 1.0f) {
            return f10;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f10);
    }

    private static String b(String str, String str2) {
        return androidx.core.content.g.a(str, 1, str2.length() + 1);
    }

    private static TimeInterpolator c(String str) {
        if (!e(str, "cubic-bezier")) {
            if (e(str, "path")) {
                return new PathInterpolator(r.e(b(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(str));
        }
        String[] strArrSplit = b(str, "cubic-bezier").split(",");
        if (strArrSplit.length == 4) {
            return new PathInterpolator(a(strArrSplit, 0), a(strArrSplit, 1), a(strArrSplit, 2), a(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    private static boolean d(String str) {
        return e(str, "cubic-bezier") || e(str, "path");
    }

    private static boolean e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("(");
        return str.startsWith(sb2.toString()) && str.endsWith(")");
    }

    public static int f(@o0 Context context, @androidx.annotation.f int i10, int i11) {
        return com.google.android.material.resources.b.h(context, i10, i11);
    }

    @o0
    public static TimeInterpolator g(@o0 Context context, @androidx.annotation.f int i10, @o0 TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        return d(strValueOf) ? c(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }

    @o0
    public static o h(@o0 Context context, @androidx.annotation.f int i10, @h1 int i11) {
        TypedValue typedValueA = com.google.android.material.resources.b.a(context, i10);
        TypedArray typedArrayObtainStyledAttributes = typedValueA == null ? context.obtainStyledAttributes(null, a.o.S7, 0, i11) : context.obtainStyledAttributes(typedValueA.resourceId, a.o.S7);
        o oVar = new o();
        try {
            float f10 = typedArrayObtainStyledAttributes.getFloat(a.o.U7, Float.MIN_VALUE);
            if (f10 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f11 = typedArrayObtainStyledAttributes.getFloat(a.o.T7, Float.MIN_VALUE);
            if (f11 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            oVar.i(f10);
            oVar.g(f11);
            return oVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}