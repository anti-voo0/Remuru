package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.o0;
import k5.a;

/* JADX INFO: compiled from: CalendarStyle.java */
/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    final a f79058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    final a f79059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    final a f79060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    final a f79061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    final a f79062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    final a f79063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    final a f79064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    final Paint f79065h;

    b(@o0 Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(com.google.android.material.resources.b.m(context, a.c.J8, j.class.getCanonicalName()).data, a.o.E6);
        this.f79058a = a.a(context, typedArrayObtainStyledAttributes.getResourceId(a.o.J6, 0));
        this.f79064g = a.a(context, typedArrayObtainStyledAttributes.getResourceId(a.o.H6, 0));
        this.f79059b = a.a(context, typedArrayObtainStyledAttributes.getResourceId(a.o.I6, 0));
        this.f79060c = a.a(context, typedArrayObtainStyledAttributes.getResourceId(a.o.K6, 0));
        ColorStateList colorStateListA = com.google.android.material.resources.c.a(context, typedArrayObtainStyledAttributes, a.o.M6);
        this.f79061d = a.a(context, typedArrayObtainStyledAttributes.getResourceId(a.o.O6, 0));
        this.f79062e = a.a(context, typedArrayObtainStyledAttributes.getResourceId(a.o.N6, 0));
        this.f79063f = a.a(context, typedArrayObtainStyledAttributes.getResourceId(a.o.P6, 0));
        Paint paint = new Paint();
        this.f79065h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}