package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import com.google.android.material.internal.c0;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public final class CircularProgressIndicatorSpec extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f80059q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @u0
    public int f80060r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @u0
    public int f80061s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f80062t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f80063u;

    public CircularProgressIndicatorSpec(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104498g1);
    }

    public CircularProgressIndicatorSpec(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10) {
        this(context, attributeSet, i10, CircularProgressIndicator.B);
    }

    public CircularProgressIndicatorSpec(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11) {
        super(context, attributeSet, i10, i11);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(a.f.jh);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(a.f.eh);
        TypedArray typedArrayK = c0.k(context, attributeSet, a.o.C2, i10, i11, new int[0]);
        this.f80059q = typedArrayK.getInt(a.o.D2, 0);
        this.f80060r = Math.max(com.google.android.material.resources.c.d(context, typedArrayK, a.o.H2, dimensionPixelSize), this.f80074a * 2);
        this.f80061s = com.google.android.material.resources.c.d(context, typedArrayK, a.o.G2, dimensionPixelSize2);
        this.f80062t = typedArrayK.getInt(a.o.F2, 0);
        this.f80063u = typedArrayK.getBoolean(a.o.E2, true);
        typedArrayK.recycle();
        h();
    }
}