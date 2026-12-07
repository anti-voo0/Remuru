package com.google.android.material.loadingindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.f;
import androidx.annotation.h1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import d.a;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public final class LoadingIndicatorSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f79777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @u0
    int f79778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @u0
    int f79779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @u0
    int f79780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    int[] f79781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    int f79782f;

    public LoadingIndicatorSpec(@o0 Context context, @o0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104429b8);
    }

    private void a(@o0 Context context, @o0 TypedArray typedArray) {
        if (!typedArray.hasValue(a.o.f106443h5)) {
            this.f79781e = new int[]{u.b(context, a.b.J0, -1)};
            return;
        }
        if (typedArray.peekValue(a.o.f106443h5).type != 1) {
            this.f79781e = new int[]{typedArray.getColor(a.o.f106443h5, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(a.o.f106443h5, -1));
        this.f79781e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    public void b(boolean z10) {
        this.f79777a = z10;
    }

    public LoadingIndicatorSpec(@o0 Context context, @q0 AttributeSet attributeSet, @f int i10) {
        this(context, attributeSet, i10, LoadingIndicator.f79766h);
    }

    public LoadingIndicatorSpec(@o0 Context context, @q0 AttributeSet attributeSet, @f int i10, @h1 int i11) {
        this.f79777a = false;
        this.f79781e = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(a.f.f105406oa);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(a.f.f105391na);
        TypedArray typedArrayK = c0.k(context, attributeSet, a.o.f106382d5, i10, i11, new int[0]);
        this.f79778b = typedArrayK.getDimensionPixelSize(a.o.f106458i5, dimensionPixelSize);
        this.f79779c = typedArrayK.getDimensionPixelSize(a.o.f106428g5, dimensionPixelSize2);
        this.f79780d = typedArrayK.getDimensionPixelSize(a.o.f106413f5, dimensionPixelSize2);
        a(context, typedArrayK);
        this.f79782f = typedArrayK.getColor(a.o.f106398e5, 0);
        typedArrayK.recycle();
    }
}