package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.x;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import d.a;
import k5.a;

/* JADX INFO: compiled from: BaseProgressIndicatorSpec.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @u0
    public int f80074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @u0
    public int f80075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f80076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f80077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public int[] f80078e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.l
    public int f80079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f80080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f80081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @u0
    public int f80082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @u0
    public int f80083j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @u0
    public int f80084k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @u0
    public int f80085l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @u0
    public int f80086m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @x(from = 0.10000000149011612d, to = 10.0d)
    public float f80087n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @x(from = 0.0d, to = 1.0d)
    public float f80088o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @x(from = 0.0d, to = 1.0d)
    public float f80089p;

    protected c(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(a.f.ph);
        TypedArray typedArrayK = c0.k(context, attributeSet, a.o.W, i10, i11, new int[0]);
        this.f80074a = com.google.android.material.resources.c.d(context, typedArrayK, a.o.f106438h0, dimensionPixelSize);
        TypedValue typedValuePeekValue = typedArrayK.peekValue(a.o.f106423g0);
        if (typedValuePeekValue != null) {
            int i12 = typedValuePeekValue.type;
            if (i12 == 5) {
                this.f80075b = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayK.getResources().getDisplayMetrics()), this.f80074a / 2);
                this.f80077d = false;
            } else if (i12 == 6) {
                this.f80076c = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.f80077d = true;
            }
        }
        this.f80080g = typedArrayK.getInt(a.o.f106377d0, 0);
        this.f80081h = typedArrayK.getInt(a.o.Y, 0);
        this.f80082i = typedArrayK.getDimensionPixelSize(a.o.f106347b0, 0);
        int iAbs = Math.abs(typedArrayK.getDimensionPixelSize(a.o.f106513m0, 0));
        this.f80083j = Math.abs(typedArrayK.getDimensionPixelSize(a.o.f106528n0, iAbs));
        this.f80084k = Math.abs(typedArrayK.getDimensionPixelSize(a.o.f106543o0, iAbs));
        this.f80085l = Math.abs(typedArrayK.getDimensionPixelSize(a.o.f106453i0, 0));
        this.f80086m = typedArrayK.getDimensionPixelSize(a.o.f106498l0, 0);
        this.f80087n = typedArrayK.getFloat(a.o.Z, 1.0f);
        this.f80088o = typedArrayK.getFloat(a.o.f106483k0, 0.1f);
        this.f80089p = typedArrayK.getFloat(a.o.f106468j0, 0.9f);
        e(context, typedArrayK);
        f(context, typedArrayK);
        typedArrayK.recycle();
    }

    private void e(@o0 Context context, @o0 TypedArray typedArray) {
        if (!typedArray.hasValue(a.o.f106332a0)) {
            this.f80078e = new int[]{u.b(context, a.b.J0, -1)};
            return;
        }
        if (typedArray.peekValue(a.o.f106332a0).type != 1) {
            this.f80078e = new int[]{typedArray.getColor(a.o.f106332a0, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(a.o.f106332a0, -1));
        this.f80078e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void f(@o0 Context context, @o0 TypedArray typedArray) {
        if (typedArray.hasValue(a.o.f106408f0)) {
            this.f80079f = typedArray.getColor(a.o.f106408f0, -1);
            return;
        }
        this.f80079f = this.f80078e[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f10 = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f80079f = u.a(this.f80079f, (int) (f10 * 255.0f));
    }

    public int a() {
        return this.f80077d ? (int) (this.f80074a * this.f80076c) : this.f80075b;
    }

    public boolean b(boolean z10) {
        if (this.f80085l <= 0) {
            return false;
        }
        if (z10 || this.f80084k <= 0) {
            return z10 && this.f80083j > 0;
        }
        return true;
    }

    public boolean c() {
        return this.f80081h != 0;
    }

    public boolean d() {
        return this.f80080g != 0;
    }

    public boolean g() {
        return this.f80077d && this.f80076c == 0.5f;
    }

    @androidx.annotation.i
    void h() {
        if (this.f80082i < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}