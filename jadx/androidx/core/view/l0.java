package androidx.core.view;

import android.view.ViewGroup;

/* JADX INFO: compiled from: MarginLayoutParamsCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class l0 {
    private l0() {
    }

    @Deprecated
    public static int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        int layoutDirection = marginLayoutParams.getLayoutDirection();
        if (layoutDirection == 0 || layoutDirection == 1) {
            return layoutDirection;
        }
        return 0;
    }

    @androidx.annotation.w0(expression = "lp.getMarginEnd()")
    @Deprecated
    public static int b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginEnd();
    }

    @androidx.annotation.w0(expression = "lp.getMarginStart()")
    @Deprecated
    public static int c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginStart();
    }

    @androidx.annotation.w0(expression = "lp.isMarginRelative()")
    @Deprecated
    public static boolean d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.isMarginRelative();
    }

    @androidx.annotation.w0(expression = "lp.resolveLayoutDirection(layoutDirection)")
    @Deprecated
    public static void e(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.resolveLayoutDirection(i10);
    }

    @androidx.annotation.w0(expression = "lp.setLayoutDirection(layoutDirection)")
    @Deprecated
    public static void f(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.setLayoutDirection(i10);
    }

    @androidx.annotation.w0(expression = "lp.setMarginEnd(marginEnd)")
    @Deprecated
    public static void g(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.setMarginEnd(i10);
    }

    @androidx.annotation.w0(expression = "lp.setMarginStart(marginStart)")
    @Deprecated
    public static void h(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.setMarginStart(i10);
    }
}