package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.u0;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class NavigationRailMenuView extends NavigationBarMenuView {

    @u0
    private int H2;

    @u0
    private int I2;
    private final FrameLayout.LayoutParams J2;

    public NavigationRailMenuView(@o0 Context context) {
        super(context);
        this.H2 = -1;
        this.I2 = 0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.J2 = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        v0(true);
    }

    private int Y0(int i10, int i11, int i12) {
        int iMax = i11 / Math.max(1, i12);
        int size = this.H2;
        if (size == -1) {
            size = View.MeasureSpec.getSize(i10);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, iMax), 0);
    }

    private int Z0(View view, int i10, int i11) {
        view.measure(i10, i11);
        if (view.getVisibility() != 8) {
            return view.getMeasuredHeight();
        }
        return 0;
    }

    private int a1(int i10, int i11, int i12, View view) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 0);
        int childCount = getChildCount();
        int iZ0 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (!(childAt instanceof NavigationBarItemView)) {
                int iZ02 = Z0(childAt, i10, iMakeMeasureSpec);
                i11 -= iZ02;
                iZ0 += iZ02;
            }
        }
        int iY0 = view == null ? Y0(i10, Math.max(i11, 0), i12) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            if (childAt2.getVisibility() == 0) {
                i14++;
            }
            if ((childAt2 instanceof NavigationBarItemView) && childAt2 != view) {
                iZ0 += Z0(childAt2, i10, iY0);
            }
        }
        return (Math.max(0, i14 - 1) * this.I2) + iZ0;
    }

    private int b1(int i10, int i11, int i12) {
        int iZ0;
        View childAt = getChildAt(U());
        if (childAt != null) {
            iZ0 = Z0(childAt, i10, Y0(i10, i11, i12));
            i11 -= iZ0;
            i12--;
        } else {
            iZ0 = 0;
        }
        return iZ0 + a1(i10, i11, i12, childAt);
    }

    @u0
    public int V0() {
        return this.H2;
    }

    @u0
    public int W0() {
        return this.I2;
    }

    int X0() {
        return this.J2.gravity;
    }

    public void c1(@u0 int i10) {
        if (this.H2 != i10) {
            this.H2 = i10;
            requestLayout();
        }
    }

    public void d1(@u0 int i10) {
        if (this.I2 != i10) {
            this.I2 = i10;
            requestLayout();
        }
    }

    void e1(int i10) {
        FrameLayout.LayoutParams layoutParams = this.J2;
        if (layoutParams.gravity != i10) {
            layoutParams.gravity = i10;
            setLayoutParams(layoutParams);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    @o0
    protected NavigationBarItemView i(@o0 Context context) {
        return new c(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = 0;
        int measuredHeight = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                measuredHeight += childAt.getMeasuredHeight();
                i15++;
            }
        }
        int iMax = i15 <= 1 ? 0 : Math.max(0, Math.min((getMeasuredHeight() - measuredHeight) / (i15 - 1), this.I2));
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                int measuredHeight2 = childAt2.getMeasuredHeight();
                childAt2.layout(0, i17, i14, measuredHeight2 + i17);
                i17 += measuredHeight2 + iMax;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i11);
        int iO = o();
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.resolveSizeAndState((iO <= 1 || !Y(O(), iO)) ? a1(i10, size, iO, null) : b1(i10, size, iO), i11, 0));
    }
}