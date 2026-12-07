package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.o3;
import com.google.android.material.search.SearchBar;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Rect f77933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Rect f77934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f77935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f77936g;

    public HeaderScrollingViewBehavior() {
        this.f77933d = new Rect();
        this.f77934e = new Rect();
        this.f77935f = 0;
    }

    private static int c0(int i10) {
        if (i10 == 0) {
            return 8388659;
        }
        return i10;
    }

    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    protected void R(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, int i10) {
        View viewW = W(coordinatorLayout.C(view));
        if (viewW == null) {
            coordinatorLayout.W(view, i10);
            this.f77935f = 0;
            return;
        }
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        Rect rect = this.f77933d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, viewW.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((viewW.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        o3 o3VarK = coordinatorLayout.K();
        if (o3VarK != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left = o3VarK.p() + rect.left;
            rect.right -= o3VarK.q();
        }
        Rect rect2 = this.f77934e;
        int i11 = fVar.f42025c;
        if (i11 == 0) {
            i11 = 8388659;
        }
        Gravity.apply(i11, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
        int iX = X(viewW);
        view.layout(rect2.left, rect2.top - iX, rect2.right, rect2.bottom - iX);
        this.f77935f = rect2.top - viewW.getBottom();
    }

    @q0
    abstract View W(List<View> list);

    final int X(View view) {
        if (this.f77936g == 0) {
            return 0;
        }
        float fY = Y(view);
        int i10 = this.f77936g;
        return o1.a.e((int) (fY * i10), 0, i10);
    }

    float Y(View view) {
        return 1.0f;
    }

    public final int Z() {
        return this.f77936g;
    }

    int a0(@o0 View view) {
        return view.getMeasuredHeight();
    }

    final int b0() {
        return this.f77935f;
    }

    public final void d0(int i10) {
        this.f77936g = i10;
    }

    protected boolean e0() {
        return this instanceof SearchBar.ScrollingViewBehavior;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean u(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, int i10, int i11, int i12, int i13) {
        View viewW;
        o3 o3VarK;
        int i14 = view.getLayoutParams().height;
        if ((i14 != -1 && i14 != -2) || (viewW = W(coordinatorLayout.C(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (viewW.getFitsSystemWindows() && (o3VarK = coordinatorLayout.K()) != null) {
            size += o3VarK.o() + o3VarK.r();
        }
        int iA0 = size + a0(viewW);
        int measuredHeight = viewW.getMeasuredHeight();
        if (e0()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iA0 -= measuredHeight;
        }
        coordinatorLayout.X(view, i10, i11, View.MeasureSpec.makeMeasureSpec(iA0, i14 == -1 ? 1073741824 : Integer.MIN_VALUE), i13);
        return true;
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f77933d = new Rect();
        this.f77934e = new Rect();
        this.f77935f = 0;
    }
}