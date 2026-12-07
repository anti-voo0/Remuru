package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.d0;
import com.google.android.material.shape.k;
import com.google.android.material.shape.r;
import d.a;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialToolbar extends Toolbar {
    private static final int G2 = a.n.cl;
    private static final ImageView.ScaleType[] H2 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    @q0
    private Integer B2;
    private boolean C2;
    private boolean D2;

    @q0
    private ImageView.ScaleType E2;

    @q0
    private Boolean F2;

    public MaterialToolbar(@o0 Context context) {
        this(context, null);
    }

    private Pair<Integer, Integer> j1(@q0 TextView textView, @q0 TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void n1(Context context, r rVar) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : com.google.android.material.drawable.d.g(background);
        if (colorStateListValueOf != null) {
            k kVar = new k(rVar);
            kVar.D0(colorStateListValueOf);
            kVar.m0(context);
            kVar.C0(getElevation());
            setBackground(kVar);
        }
    }

    private void r1(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    private void s1() {
        if (this.C2 || this.D2) {
            TextView textViewI = d0.i(this);
            TextView textViewG = d0.g(this);
            if (textViewI == null && textViewG == null) {
                return;
            }
            Pair<Integer, Integer> pairJ1 = j1(textViewI, textViewG);
            if (this.C2 && textViewI != null) {
                r1(textViewI, pairJ1);
            }
            if (!this.D2 || textViewG == null) {
                return;
            }
            r1(textViewG, pairJ1);
        }
    }

    @q0
    private Drawable t1(@q0 Drawable drawable) {
        if (drawable == null || this.B2 == null) {
            return drawable;
        }
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTint(this.B2.intValue());
        return drawableMutate;
    }

    private void z1() {
        ImageView imageViewD = d0.d(this);
        if (imageViewD != null) {
            Boolean bool = this.F2;
            if (bool != null) {
                imageViewD.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.E2;
            if (scaleType != null) {
                imageViewD.setScaleType(scaleType);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void L0(@q0 Drawable drawable) {
        super.L0(t1(drawable));
    }

    public void k1() {
        this.B2 = null;
        Drawable drawableN = N();
        if (drawableN != null) {
            drawableN.mutate().setTintList(null);
            L0(drawableN);
        }
    }

    @q0
    public ImageView.ScaleType l1() {
        return this.E2;
    }

    @l
    @q0
    public Integer m1() {
        return this.B2;
    }

    public boolean o1() {
        Boolean bool = this.F2;
        return bool != null && bool.booleanValue();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.l.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        s1();
        z1();
    }

    public boolean p1() {
        return this.D2;
    }

    public boolean q1() {
        return this.C2;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.shape.l.d(this, f10);
    }

    public void u1(boolean z10) {
        Boolean bool = this.F2;
        if (bool == null || bool.booleanValue() != z10) {
            this.F2 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void v1(@o0 ImageView.ScaleType scaleType) {
        if (this.E2 != scaleType) {
            this.E2 = scaleType;
            requestLayout();
        }
    }

    public void w1(@l int i10) {
        this.B2 = Integer.valueOf(i10);
        Drawable drawableN = N();
        if (drawableN != null) {
            L0(drawableN);
        }
    }

    public void x1(boolean z10) {
        if (this.D2 != z10) {
            this.D2 = z10;
            requestLayout();
        }
    }

    public void y1(boolean z10) {
        if (this.C2 != z10) {
            this.C2 = z10;
            requestLayout();
        }
    }

    public MaterialToolbar(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.U3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = G2;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.f106596r8, i10, i11, new int[0]);
        if (typedArrayK.hasValue(a.o.f106641u8)) {
            w1(typedArrayK.getColor(a.o.f106641u8, -1));
        }
        this.C2 = typedArrayK.getBoolean(a.o.f106700y8, false);
        this.D2 = typedArrayK.getBoolean(a.o.f106686x8, false);
        int i12 = typedArrayK.getInt(a.o.f106626t8, -1);
        if (i12 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = H2;
            if (i12 < scaleTypeArr.length) {
                this.E2 = scaleTypeArr[i12];
            }
        }
        if (typedArrayK.hasValue(a.o.f106611s8)) {
            this.F2 = Boolean.valueOf(typedArrayK.getBoolean(a.o.f106611s8, false));
        }
        typedArrayK.recycle();
        n1(context2, r.l(context2, attributeSet, i10, i11, 0).m());
    }
}