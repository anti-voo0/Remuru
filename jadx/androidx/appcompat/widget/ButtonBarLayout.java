package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class ButtonBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2411d = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2414c;

    public ButtonBarLayout(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2414c = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.f96247q3);
        androidx.core.view.y1.G1(this, context, a.m.f96247q3, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.f2412a = typedArrayObtainStyledAttributes.getBoolean(a.m.f96255r3, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            d(this.f2412a);
        }
    }

    private int a(int i10) {
        int childCount = getChildCount();
        while (i10 < childCount) {
            if (getChildAt(i10).getVisibility() == 0) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private boolean b() {
        return this.f2413b;
    }

    private void d(boolean z10) {
        if (this.f2413b != z10) {
            if (!z10 || this.f2412a) {
                this.f2413b = z10;
                setOrientation(z10 ? 1 : 0);
                setGravity(z10 ? androidx.core.view.f0.f43905c : 80);
                View viewFindViewById = findViewById(a.g.f95823i0);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z10 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    public void c(boolean z10) {
        if (this.f2412a != z10) {
            this.f2412a = z10;
            if (!z10 && this.f2413b) {
                d(false);
            }
            requestLayout();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iMakeMeasureSpec;
        boolean z10;
        int size = View.MeasureSpec.getSize(i10);
        int paddingBottom = 0;
        if (this.f2412a) {
            if (size > this.f2414c && this.f2413b) {
                d(false);
            }
            this.f2414c = size;
        }
        if (this.f2413b || View.MeasureSpec.getMode(i10) != 1073741824) {
            iMakeMeasureSpec = i10;
            z10 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z10 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i11);
        if (this.f2412a && !this.f2413b && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            d(true);
            z10 = true;
        }
        if (z10) {
            super.onMeasure(i10, i11);
        }
        int iA = a(0);
        if (iA >= 0) {
            View childAt = getChildAt(iA);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (this.f2413b) {
                int iA2 = a(iA + 1);
                paddingBottom = iA2 >= 0 ? getChildAt(iA2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight : measuredHeight;
            } else {
                paddingBottom = getPaddingBottom() + measuredHeight;
            }
        }
        if (androidx.core.view.y1.j0(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i11 == 0) {
                super.onMeasure(i10, i11);
            }
        }
    }
}