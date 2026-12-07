package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.l;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.core.content.e;
import com.google.android.material.internal.c0;
import com.google.android.material.resources.c;
import com.google.android.material.shape.k;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialDivider extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f79230f = a.n.lk;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final k f79231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private int f79233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79235e;

    public MaterialDivider(@o0 Context context) {
        this(context, null);
    }

    public int a() {
        return this.f79233c;
    }

    @u0
    public int b() {
        return this.f79235e;
    }

    @u0
    public int c() {
        return this.f79234d;
    }

    public int d() {
        return this.f79232b;
    }

    public void e(@l int i10) {
        if (this.f79233c != i10) {
            this.f79233c = i10;
            this.f79231a.D0(ColorStateList.valueOf(i10));
            invalidate();
        }
    }

    public void f(@n int i10) {
        e(e.getColor(getContext(), i10));
    }

    public void g(@u0 int i10) {
        this.f79235e = i10;
    }

    public void h(@q int i10) {
        g(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void i(@u0 int i10) {
        this.f79234d = i10;
    }

    public void j(@q int i10) {
        i(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void k(@u0 int i10) {
        if (this.f79232b != i10) {
            this.f79232b = i10;
            requestLayout();
        }
    }

    public void l(@q int i10) {
        k(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Override // android.view.View
    protected void onDraw(@o0 Canvas canvas) {
        int width;
        int i10;
        super.onDraw(canvas);
        boolean z10 = getLayoutDirection() == 1;
        int i11 = z10 ? this.f79235e : this.f79234d;
        if (z10) {
            width = getWidth();
            i10 = this.f79234d;
        } else {
            width = getWidth();
            i10 = this.f79235e;
        }
        this.f79231a.setBounds(i11, 0, width - i10, getBottom() - getTop());
        this.f79231a.draw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i12 = this.f79232b;
            if (i12 > 0 && measuredHeight != i12) {
                measuredHeight = i12;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public MaterialDivider(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.U8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f79230f;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        this.f79231a = new k();
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.F7, i10, i11, new int[0]);
        this.f79232b = typedArrayK.getDimensionPixelSize(a.o.J7, getResources().getDimensionPixelSize(a.f.Td));
        this.f79234d = typedArrayK.getDimensionPixelOffset(a.o.I7, 0);
        this.f79235e = typedArrayK.getDimensionPixelOffset(a.o.H7, 0);
        e(c.a(context2, typedArrayK, a.o.G7).getDefaultColor());
        typedArrayK.recycle();
    }
}