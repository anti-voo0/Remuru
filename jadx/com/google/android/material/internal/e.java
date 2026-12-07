package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.q2;
import androidx.core.view.r4;

/* JADX INFO: compiled from: EdgeToEdgeUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f79605a = 128;

    private e() {
    }

    public static void a(@o0 Window window, boolean z10) {
        b(window, z10, null, null);
    }

    public static void b(@o0 Window window, boolean z10, @androidx.annotation.l @q0 Integer num, @androidx.annotation.l @q0 Integer num2) {
        boolean z11 = num == null || num.intValue() == 0;
        boolean z12 = num2 == null || num2.intValue() == 0;
        if (z11 || z12) {
            int iB = com.google.android.material.color.u.b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z11) {
                num = Integer.valueOf(iB);
            }
            if (z12) {
                num2 = Integer.valueOf(iB);
            }
        }
        q2.c(window, !z10);
        int iE = e(window.getContext(), z10);
        int iC = c(window.getContext(), z10);
        j(window, iE);
        i(window, iC);
        h(window, f(iE, com.google.android.material.color.u.q(num.intValue())));
        g(window, f(iC, com.google.android.material.color.u.q(num2.intValue())));
    }

    private static int c(Context context, boolean z10) {
        if (z10 && Build.VERSION.SDK_INT < 27) {
            return androidx.core.graphics.h.D(com.google.android.material.color.u.b(context, R.attr.navigationBarColor, -16777216), 128);
        }
        if (z10) {
            return 0;
        }
        return com.google.android.material.color.u.b(context, R.attr.navigationBarColor, -16777216);
    }

    public static int d(@o0 Window window) {
        if (Build.VERSION.SDK_INT < 35) {
            return window.getNavigationBarColor();
        }
        return 0;
    }

    private static int e(Context context, boolean z10) {
        if (z10) {
            return 0;
        }
        return com.google.android.material.color.u.b(context, R.attr.statusBarColor, -16777216);
    }

    private static boolean f(int i10, boolean z10) {
        if (com.google.android.material.color.u.q(i10)) {
            return true;
        }
        return i10 == 0 && z10;
    }

    public static void g(@o0 Window window, boolean z10) {
        new r4(window, window.getDecorView()).h(z10);
    }

    public static void h(@o0 Window window, boolean z10) {
        new r4(window, window.getDecorView()).i(z10);
    }

    public static void i(@o0 Window window, @androidx.annotation.l int i10) {
        if (Build.VERSION.SDK_INT < 35) {
            window.setNavigationBarColor(i10);
        }
    }

    public static void j(@o0 Window window, @androidx.annotation.l int i10) {
        if (Build.VERSION.SDK_INT < 35) {
            window.setStatusBarColor(i10);
        }
    }
}