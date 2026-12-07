package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.o0;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import java.util.ArrayList;
import java.util.List;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class BottomNavigationMenuView extends NavigationBarMenuView {
    private final int H2;
    private final int I2;
    private final int J2;
    private final int K2;
    private boolean L2;
    private final List<Integer> M2;

    public BottomNavigationMenuView(@o0 Context context) {
        super(context);
        this.M2 = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.H2 = resources.getDimensionPixelSize(a.f.f105350l);
        this.I2 = resources.getDimensionPixelSize(a.f.f105365m);
        this.J2 = resources.getDimensionPixelSize(a.f.f105260f);
        this.K2 = resources.getDimensionPixelSize(a.f.f105275g);
    }

    public boolean V0() {
        return this.L2;
    }

    public void W0(boolean z10) {
        this.L2 = z10;
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    @o0
    protected NavigationBarItemView i(@o0 Context context) {
        return new BottomNavigationItemView(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int measuredWidth = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                if (getLayoutDirection() == 1) {
                    int i17 = i14 - measuredWidth;
                    childAt.layout(i17 - childAt.getMeasuredWidth(), 0, i17, i15);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i15);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        int iMax;
        int i13;
        int i14;
        int size = View.MeasureSpec.getSize(i10);
        int iO = o();
        int childCount = getChildCount();
        this.M2.clear();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11), Integer.MIN_VALUE);
        int i15 = 0;
        if (F() == 0) {
            if (Y(O(), iO) && V0()) {
                View childAt = getChildAt(U());
                int iMax2 = this.K2;
                if (childAt.getVisibility() != 8) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(this.J2, Integer.MIN_VALUE), iMakeMeasureSpec);
                    iMax2 = Math.max(iMax2, childAt.getMeasuredWidth());
                }
                int i16 = iO - (childAt.getVisibility() != 8 ? 1 : 0);
                int iMin = Math.min(size - (this.I2 * i16), Math.min(iMax2, this.J2));
                int i17 = size - iMin;
                int iMin2 = Math.min(i17 / (i16 != 0 ? i16 : 1), this.H2);
                int i18 = i17 - (i16 * iMin2);
                int i19 = 0;
                while (i19 < childCount) {
                    if (getChildAt(i19).getVisibility() != 8) {
                        i14 = i19 == U() ? iMin : iMin2;
                        if (i18 > 0) {
                            i14++;
                            i18--;
                        }
                    } else {
                        i14 = 0;
                    }
                    this.M2.add(Integer.valueOf(i14));
                    i19++;
                }
            } else {
                int iMin3 = Math.min(size / (iO != 0 ? iO : 1), this.J2);
                int i20 = size - (iO * iMin3);
                for (int i21 = 0; i21 < childCount; i21++) {
                    if (getChildAt(i21).getVisibility() == 8) {
                        i13 = 0;
                    } else if (i20 > 0) {
                        i13 = iMin3 + 1;
                        i20--;
                    } else {
                        i13 = iMin3;
                    }
                    this.M2.add(Integer.valueOf(i13));
                }
            }
            i12 = 0;
            iMax = 0;
            while (i15 < childCount) {
                View childAt2 = getChildAt(i15);
                if (childAt2.getVisibility() != 8) {
                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.M2.get(i15).intValue(), 1073741824), iMakeMeasureSpec);
                    childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                    int measuredWidth = childAt2.getMeasuredWidth() + i12;
                    iMax = Math.max(iMax, childAt2.getMeasuredHeight());
                    i12 = measuredWidth;
                }
                i15++;
            }
        } else {
            if (iO == 0) {
                iO = 1;
            }
            float f10 = size;
            float fMin = Math.min((iO + 3) / 10.0f, 0.9f) * f10;
            float f11 = iO;
            int iRound = Math.round(fMin / f11);
            int iRound2 = Math.round(f10 / f11);
            int i22 = 0;
            int iMax3 = 0;
            while (i15 < childCount) {
                View childAt3 = getChildAt(i15);
                if (childAt3.getVisibility() != 8) {
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iRound2, Integer.MIN_VALUE), iMakeMeasureSpec);
                    if (childAt3.getMeasuredWidth() < iRound) {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(iRound, 1073741824), iMakeMeasureSpec);
                    }
                    int measuredWidth2 = childAt3.getMeasuredWidth() + i22;
                    iMax3 = Math.max(iMax3, childAt3.getMeasuredHeight());
                    i22 = measuredWidth2;
                }
                i15++;
            }
            i12 = i22;
            iMax = iMax3;
        }
        setMeasuredDimension(i12, Math.max(iMax, getSuggestedMinimumHeight()));
    }
}