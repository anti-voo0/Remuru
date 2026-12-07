package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import com.google.android.material.internal.c0;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public final class LinearProgressIndicatorSpec extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f80064q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f80065r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f80066s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @u0
    public int f80067t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    public Integer f80068u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @u0
    public int f80069v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f80070w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f80071x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f80072y;

    public LinearProgressIndicatorSpec(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.O7);
    }

    @Override // com.google.android.material.progressindicator.c
    public boolean g() {
        return super.g() && j() == a();
    }

    @Override // com.google.android.material.progressindicator.c
    void h() {
        super.h();
        if (this.f80067t < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.f80064q == 0) {
            if ((a() > 0 || (this.f80072y && j() > 0)) && this.f80082i == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.f80078e.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    @u0
    int i() {
        return Math.min(this.f80067t, this.f80074a);
    }

    public int j() {
        return !this.f80072y ? a() : this.f80071x ? (int) (this.f80074a * this.f80070w) : this.f80069v;
    }

    public LinearProgressIndicatorSpec(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10) {
        this(context, attributeSet, i10, LinearProgressIndicator.B);
    }

    public LinearProgressIndicatorSpec(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayK = c0.k(context, attributeSet, a.o.Q4, a.c.O7, LinearProgressIndicator.B, new int[0]);
        this.f80064q = typedArrayK.getInt(a.o.R4, 1);
        this.f80065r = typedArrayK.getInt(a.o.S4, 0);
        this.f80067t = typedArrayK.getDimensionPixelSize(a.o.V4, 0);
        if (typedArrayK.hasValue(a.o.U4)) {
            this.f80068u = Integer.valueOf(typedArrayK.getDimensionPixelSize(a.o.U4, 0));
        }
        TypedValue typedValuePeekValue = typedArrayK.peekValue(a.o.T4);
        if (typedValuePeekValue != null) {
            int i12 = typedValuePeekValue.type;
            if (i12 == 5) {
                this.f80069v = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayK.getResources().getDisplayMetrics()), this.f80074a / 2);
                this.f80071x = false;
                this.f80072y = true;
            } else if (i12 == 6) {
                this.f80070w = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.f80071x = true;
                this.f80072y = true;
            }
        }
        typedArrayK.recycle();
        h();
        this.f80066s = this.f80065r == 1;
    }
}