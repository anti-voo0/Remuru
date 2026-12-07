package com.google.android.material.listitem;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.widget.w1;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.c0;
import java.lang.ref.WeakReference;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class ListItemRevealLayout extends ViewGroup implements e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f79741k = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f79744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f79745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f79746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private WeakReference<View> f79747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f79749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f79750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f79751j;

    public ListItemRevealLayout(Context context) {
        this(context, null);
    }

    private int e() {
        WeakReference<View> weakReference = this.f79747f;
        return (weakReference == null || weakReference.get() == null) ? getParent() instanceof View ? ((View) getParent()).getMeasuredWidth() : this.f79742a : this.f79747f.get().getMeasuredWidth();
    }

    @q0
    private Integer f() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).getVisibility() != 8) {
                return Integer.valueOf(i10);
            }
        }
        return null;
    }

    @q0
    private Integer g() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (getChildAt(childCount).getVisibility() != 8) {
                return Integer.valueOf(childCount);
            }
        }
        return null;
    }

    @q0
    private View h() {
        if (!(getParent() instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof f) {
                return childAt;
            }
        }
        return null;
    }

    private void j(int i10) {
        Integer numF = c.a(this) == (getLayoutDirection() == 1) ? f() : g();
        if (numF != null) {
            int paddingEnd = getPaddingEnd() + getPaddingStart();
            int i11 = this.f79744c;
            int i12 = this.f79742a;
            float fMax = Math.max(0.0f, Math.min(1.0f, (i11 - i12) / (i10 - i12)));
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (childAt.getVisibility() != 8 && i13 != numF.intValue()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(com.google.android.material.animation.c.c(Math.max(this.f79745d[i13], this.f79748g), this.f79748g, fMax), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f79746e[i13], 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                    int i14 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + this.f79748g + paddingEnd;
                    if (childAt instanceof MaterialButton) {
                        MaterialButton materialButton = (MaterialButton) childAt;
                        if (materialButton.L() != null) {
                            materialButton.L().setAlpha(com.google.android.material.animation.c.c(255, 0, fMax));
                        }
                    }
                    paddingEnd = i14;
                }
            }
            View childAt2 = getChildAt(numF.intValue());
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
            childAt2.measure(View.MeasureSpec.makeMeasureSpec(com.google.android.material.animation.c.c(this.f79745d[numF.intValue()], ((i10 - paddingEnd) - marginLayoutParams2.rightMargin) - marginLayoutParams2.leftMargin, fMax) + Math.max(this.f79744c - i10, 0), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f79746e[numF.intValue()], 1073741824));
            if (childAt2 instanceof MaterialButton) {
                MaterialButton materialButton2 = (MaterialButton) childAt2;
                if (materialButton2.L() != null) {
                    materialButton2.L().setAlpha(255);
                }
            }
        }
        setMeasuredDimension(this.f79744c, this.f79743b);
    }

    private void k(int i10) {
        float f10 = this.f79742a;
        int iB = (int) com.google.android.material.animation.c.b(0.0f, 255.0f, f10 / 4.0f, f10 / 2.0f, this.f79744c);
        float f11 = this.f79744c / this.f79742a;
        int paddingLeft = (int) (getPaddingLeft() * f11);
        int paddingRight = (int) (getPaddingRight() * f11);
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                int iMax = Math.max(this.f79748g, (int) (this.f79745d[i12] * f11));
                childAt.measure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f79746e[i12], 1073741824));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int i13 = iMax + ((int) (marginLayoutParams.leftMargin * f11)) + ((int) (marginLayoutParams.rightMargin * f11)) + i11;
                if (childAt instanceof MaterialButton) {
                    MaterialButton materialButton = (MaterialButton) childAt;
                    if (materialButton.L() != null) {
                        materialButton.L().setAlpha(iB);
                    }
                }
                i11 = i13;
            }
        }
        setMeasuredDimension(Math.max(this.f79744c, i11 + paddingLeft + paddingRight), this.f79743b);
    }

    private void n(int i10) {
        this.f79745d = new int[i10];
        this.f79746e = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                this.f79745d[i11] = childAt.getMeasuredWidth();
                this.f79746e[i11] = childAt.getMeasuredHeight();
                if (((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).height == -1) {
                    this.f79746e[i11] = this.f79743b;
                }
            }
        }
    }

    private boolean p(int i10, int i11, int i12) {
        int mode;
        if (i12 == -1) {
            return true;
        }
        return (i10 == i11 || (mode = View.MeasureSpec.getMode(i11)) == 0 || (mode == 1073741824 && View.MeasureSpec.getSize(i11) == i12)) ? false : true;
    }

    @Override // com.google.android.material.listitem.e
    public void a(int i10) {
        this.f79751j = i10;
    }

    @Override // com.google.android.material.listitem.e
    @u0
    public int b() {
        int i10 = this.f79742a;
        if (i10 != -1) {
            return i10;
        }
        return 0;
    }

    @Override // com.google.android.material.listitem.e
    public int c() {
        return this.f79751j;
    }

    @Override // com.google.android.material.listitem.e
    public void d(int i10) {
        int iMax = Math.max(0, i10);
        if (this.f79744c == iMax) {
            return;
        }
        this.f79744c = iMax;
        requestLayout();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @u0
    public int i() {
        return this.f79748g;
    }

    void l(int i10, int i11) {
        int i12;
        int i13;
        int childCount = getChildCount();
        int i14 = 0;
        int measuredWidth = 0;
        int iMax = 0;
        int iCombineMeasuredStates = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 8) {
                i12 = i10;
                i13 = i11;
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                i12 = i10;
                i13 = i11;
                measureChildWithMargins(childAt, i12, measuredWidth, i13, 0);
                measuredWidth += childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
            i14++;
            i10 = i12;
            i11 = i13;
        }
        int i15 = i10;
        int i16 = i11;
        int iMax2 = Math.max(getPaddingRight() + getPaddingLeft() + measuredWidth, getSuggestedMinimumWidth());
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax, getSuggestedMinimumHeight()), i16, 0) & 16777215;
        this.f79742a = View.resolveSizeAndState(iMax2, i15, 0);
        this.f79743b = View.resolveSizeAndState(iResolveSizeAndState, i16, iCombineMeasuredStates << 16);
    }

    public void m() {
        this.f79742a = -1;
        requestLayout();
    }

    public void o(@u0 int i10) {
        if (this.f79748g == i10) {
            return;
        }
        this.f79748g = i10;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = this.f79744c;
        int i16 = this.f79742a;
        float f10 = i15 >= i16 ? 1.0f : i15 / i16;
        int paddingLeft = (int) (getPaddingLeft() * f10);
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        int i17 = 1;
        if (getLayoutDirection() == 1) {
            i14 = childCount - 1;
            i17 = -1;
        } else {
            i14 = 0;
        }
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt((i17 * i18) + i14);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i19 = marginLayoutParams.topMargin + paddingTop;
                int i20 = (int) (marginLayoutParams.leftMargin * f10);
                int i21 = paddingLeft + i20;
                childAt.layout(i21, i19, i21 + measuredWidth, measuredHeight + i19);
                paddingLeft = i20 + measuredWidth + ((int) (marginLayoutParams.rightMargin * f10)) + paddingLeft;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int childCount = getChildCount();
        if (p(this.f79750i, i11, this.f79743b) || p(this.f79749h, i10, this.f79742a)) {
            this.f79750i = i11;
            this.f79749h = i10;
            l(i10, i11);
            n(childCount);
        }
        WeakReference<View> weakReference = this.f79747f;
        if (weakReference == null || weakReference.get() == null) {
            this.f79747f = new WeakReference<>(h());
        }
        int iD = this.f79747f.get() != null ? ((f) this.f79747f.get()).d() : 0;
        int iE = e();
        setVisibility(this.f79744c == 0 ? 4 : 0);
        int i12 = this.f79744c;
        if (i12 == 0) {
            setMeasuredDimension(0, this.f79743b);
            return;
        }
        if (childCount == 0) {
            setMeasuredDimension(i12, this.f79743b);
            return;
        }
        if (this.f79751j != 0) {
            int i13 = this.f79742a;
            if (i12 > iD + i13 && iE > i13) {
                j(iE);
                return;
            }
        }
        k(childCount);
    }

    public ListItemRevealLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.c.S7);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public ListItemRevealLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, a.n.Mg);
    }

    public ListItemRevealLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f79742a = -1;
        this.f79743b = -1;
        this.f79744c = 0;
        this.f79749h = -1;
        this.f79750i = -1;
        Context context2 = getContext();
        setClipToPadding(false);
        w1 w1VarL = c0.l(context2, attributeSet, a.o.f106337a5, i10, i11, new int[0]);
        this.f79748g = w1VarL.g(a.o.f106352b5, getResources().getDimensionPixelSize(a.f.f105376ma));
        this.f79751j = w1VarL.o(a.o.f106367c5, 0);
        w1VarL.I();
    }
}