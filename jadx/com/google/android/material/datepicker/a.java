package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: compiled from: CalendarItemStyle.java */
/* JADX INFO: loaded from: classes4.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final Rect f79048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f79049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f79050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f79051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f79052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.shape.r f79053f;

    private a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, com.google.android.material.shape.r rVar, @o0 Rect rect) {
        androidx.core.util.t.i(rect.left);
        androidx.core.util.t.i(rect.top);
        androidx.core.util.t.i(rect.right);
        androidx.core.util.t.i(rect.bottom);
        this.f79048a = rect;
        this.f79049b = colorStateList2;
        this.f79050c = colorStateList;
        this.f79051d = colorStateList3;
        this.f79052e = i10;
        this.f79053f = rVar;
    }

    @o0
    static a a(@o0 Context context, @h1 int i10) {
        androidx.core.util.t.b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, a.o.Q6);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.R6, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.T6, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.S6, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.U6, 0));
        ColorStateList colorStateListA = com.google.android.material.resources.c.a(context, typedArrayObtainStyledAttributes, a.o.V6);
        ColorStateList colorStateListA2 = com.google.android.material.resources.c.a(context, typedArrayObtainStyledAttributes, a.o.f106339a7);
        ColorStateList colorStateListA3 = com.google.android.material.resources.c.a(context, typedArrayObtainStyledAttributes, a.o.Y6);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.Z6, 0);
        com.google.android.material.shape.r rVarM = com.google.android.material.shape.r.h(context, typedArrayObtainStyledAttributes.getResourceId(a.o.W6, 0), typedArrayObtainStyledAttributes.getResourceId(a.o.X6, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new a(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, rVarM, rect);
    }

    int b() {
        return this.f79048a.bottom;
    }

    @o0
    com.google.android.material.shape.r c() {
        return this.f79053f;
    }

    int d() {
        return this.f79048a.left;
    }

    int e() {
        return this.f79048a.right;
    }

    int f() {
        return this.f79048a.top;
    }

    void g(@o0 TextView textView) {
        h(textView, null, null);
    }

    void h(@o0 TextView textView, @q0 ColorStateList colorStateList, @q0 ColorStateList colorStateList2) {
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k();
        com.google.android.material.shape.k kVar2 = new com.google.android.material.shape.k();
        kVar.n(this.f79053f);
        kVar2.n(this.f79053f);
        if (colorStateList == null) {
            colorStateList = this.f79050c;
        }
        kVar.D0(colorStateList);
        kVar.W0(this.f79052e, this.f79051d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f79049b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f79049b.withAlpha(30), kVar, kVar2);
        Rect rect = this.f79048a;
        textView.setBackground(new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}