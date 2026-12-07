package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class FlowLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79498d;

    public FlowLayout(@o0 Context context) {
        this(context, null);
    }

    private static int c(int i10, int i11, int i12) {
        return i11 != Integer.MIN_VALUE ? i11 != 1073741824 ? i12 : i10 : Math.min(i12, i10);
    }

    private void g(@o0 Context context, @q0 AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.o.f106562p4, 0, 0);
        this.f79495a = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.f106592r4, 0);
        this.f79496b = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.f106577q4, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    protected int a() {
        return this.f79496b;
    }

    protected int b() {
        return this.f79495a;
    }

    protected int d() {
        return this.f79498d;
    }

    public int e(@o0 View view) {
        Object tag = view.getTag(a.h.f105736s2);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    public boolean f() {
        return this.f79497c;
    }

    protected void h(int i10) {
        this.f79496b = i10;
    }

    protected void i(int i10) {
        this.f79495a = i10;
    }

    public void j(boolean z10) {
        this.f79497c = z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int marginEnd;
        int marginStart;
        boolean z11;
        if (getChildCount() == 0) {
            this.f79498d = 0;
            return;
        }
        boolean z12 = true;
        this.f79498d = 1;
        boolean z13 = getLayoutDirection() == 1;
        int paddingRight = z13 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z13 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i14 = 0;
        int measuredWidth = paddingRight;
        int i15 = paddingTop;
        while (i14 < getChildCount()) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(a.h.f105736s2, -1);
                z11 = z12;
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginStart = marginLayoutParams.getMarginStart();
                    marginEnd = marginLayoutParams.getMarginEnd();
                } else {
                    marginEnd = 0;
                    marginStart = 0;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + measuredWidth + marginStart;
                int i16 = i12 - i10;
                int i17 = i16 - paddingLeft;
                z11 = z12;
                if (!this.f79497c && measuredWidth2 > i17) {
                    measuredWidth2 = childAt.getMeasuredWidth() + paddingRight + marginStart;
                    i15 = paddingTop + this.f79495a;
                    this.f79498d++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(a.h.f105736s2, Integer.valueOf(this.f79498d - 1));
                int measuredHeight = childAt.getMeasuredHeight() + i15;
                if (z13) {
                    childAt.layout(i16 - measuredWidth2, i15, (i16 - measuredWidth) - marginStart, measuredHeight);
                } else {
                    childAt.layout(measuredWidth + marginStart, i15, measuredWidth2, measuredHeight);
                }
                measuredWidth += childAt.getMeasuredWidth() + marginStart + marginEnd + this.f79496b;
                paddingTop = measuredHeight;
            }
            i14++;
            z12 = z11;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i14 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i14 - getPaddingRight();
        int i15 = paddingTop;
        int i16 = 0;
        for (int i17 = 0; i17 < getChildCount(); i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i10, i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i12 = marginLayoutParams.leftMargin;
                    i13 = marginLayoutParams.rightMargin;
                } else {
                    i12 = 0;
                    i13 = 0;
                }
                int i18 = paddingLeft2;
                if (childAt.getMeasuredWidth() + paddingLeft2 + i12 <= paddingRight || f()) {
                    paddingLeft = i18;
                } else {
                    paddingLeft = getPaddingLeft();
                    i15 = this.f79495a + paddingTop;
                }
                int measuredWidth = childAt.getMeasuredWidth() + paddingLeft + i12;
                int measuredHeight = childAt.getMeasuredHeight() + i15;
                if (measuredWidth > i16) {
                    i16 = measuredWidth;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + i12 + i13 + this.f79496b + paddingLeft;
                if (i17 == getChildCount() - 1) {
                    i16 += i13;
                }
                paddingLeft2 = measuredWidth2;
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(c(size, mode, getPaddingRight() + i16), c(size2, mode2, getPaddingBottom() + paddingTop));
    }

    public FlowLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f79497c = false;
        g(context, attributeSet);
    }

    public FlowLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f79497c = false;
        g(context, attributeSet);
    }
}