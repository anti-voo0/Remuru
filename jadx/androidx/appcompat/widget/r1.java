package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: ThemeUtils.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
public class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3002a = "ThemeUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f3003b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f3004c = {-16842910};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f3005d = {R.attr.state_focused};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f3006e = {R.attr.state_activated};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f3007f = {R.attr.state_pressed};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int[] f3008g = {R.attr.state_checked};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[] f3009h = {R.attr.state_selected};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int[] f3010i = {-16842919, -16842908};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int[] f3011j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f3012k = new int[1];

    private r1() {
    }

    public static void a(@androidx.annotation.o0 View view, @androidx.annotation.o0 Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(a.m.S0);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(a.m.f96161g3)) {
                view.getClass().toString();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @androidx.annotation.o0
    public static ColorStateList b(int i10, int i11) {
        return new ColorStateList(new int[][]{f3004c, f3011j}, new int[]{i11, i10});
    }

    public static int c(@androidx.annotation.o0 Context context, int i10) {
        ColorStateList colorStateListF = f(context, i10);
        if (colorStateListF != null && colorStateListF.isStateful()) {
            return colorStateListF.getColorForState(f3004c, colorStateListF.getDefaultColor());
        }
        TypedValue typedValueG = g();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueG, true);
        return e(context, i10, typedValueG.getFloat());
    }

    public static int d(@androidx.annotation.o0 Context context, int i10) {
        int[] iArr = f3012k;
        iArr[0] = i10;
        w1 w1VarF = w1.F(context, null, iArr);
        try {
            return w1VarF.c(0, 0);
        } finally {
            w1VarF.I();
        }
    }

    static int e(@androidx.annotation.o0 Context context, int i10, float f10) {
        return androidx.core.graphics.h.D(d(context, i10), Math.round(Color.alpha(r0) * f10));
    }

    @androidx.annotation.q0
    public static ColorStateList f(@androidx.annotation.o0 Context context, int i10) {
        int[] iArr = f3012k;
        iArr[0] = i10;
        w1 w1VarF = w1.F(context, null, iArr);
        try {
            return w1VarF.d(0);
        } finally {
            w1VarF.I();
        }
    }

    private static TypedValue g() {
        ThreadLocal<TypedValue> threadLocal = f3003b;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}