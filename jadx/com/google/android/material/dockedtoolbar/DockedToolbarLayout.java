package com.google.android.material.dockedtoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.f;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.w1;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.m;
import androidx.core.view.o3;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import com.google.android.material.shape.k;
import com.google.android.material.shape.r;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class DockedToolbarLayout extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f79247c = "DockedToolbarLayout";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f79248d = a.n.Pf;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f79249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f79250b;

    class a implements g0.e {
        a() {
        }

        @Override // com.google.android.material.internal.g0.e
        @o0
        public o3 a(View view, @o0 o3 o3Var, @o0 g0.f fVar) {
            if (DockedToolbarLayout.this.f79249a != null && DockedToolbarLayout.this.f79250b != null && !DockedToolbarLayout.this.f79249a.booleanValue() && !DockedToolbarLayout.this.f79250b.booleanValue()) {
                return o3Var;
            }
            m mVarF = o3Var.f(655);
            int i10 = mVarF.f43023d;
            int i11 = mVarF.f43021b;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i12 = (DockedToolbarLayout.this.d(layoutParams, 48) && DockedToolbarLayout.this.f79249a == null && DockedToolbarLayout.this.getFitsSystemWindows()) ? i11 : 0;
            int i13 = (DockedToolbarLayout.this.d(layoutParams, 80) && DockedToolbarLayout.this.f79250b == null && DockedToolbarLayout.this.getFitsSystemWindows()) ? i10 : 0;
            if (DockedToolbarLayout.this.f79250b != null) {
                if (!DockedToolbarLayout.this.f79250b.booleanValue()) {
                    i10 = 0;
                }
                i13 = i10;
            }
            if (DockedToolbarLayout.this.f79249a != null) {
                if (!DockedToolbarLayout.this.f79249a.booleanValue()) {
                    i11 = 0;
                }
                i12 = i11;
            }
            fVar.f79629b += i12;
            fVar.f79631d += i13;
            fVar.a(view);
            return o3Var;
        }
    }

    public DockedToolbarLayout(@o0 Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(ViewGroup.LayoutParams layoutParams, int i10) {
        return layoutParams instanceof CoordinatorLayout.f ? (((CoordinatorLayout.f) layoutParams).f42025c & i10) == i10 : (layoutParams instanceof FrameLayout.LayoutParams) && (((FrameLayout.LayoutParams) layoutParams).gravity & i10) == i10;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i11) != 1073741824) {
            int childCount = getChildCount();
            int iMax = Math.max(getMeasuredHeight(), getPaddingBottom() + getPaddingTop() + getSuggestedMinimumHeight());
            for (int i12 = 0; i12 < childCount; i12++) {
                measureChild(getChildAt(i12), i10, View.MeasureSpec.makeMeasureSpec(iMax, 1073741824));
            }
            setMeasuredDimension(getMeasuredWidth(), iMax);
        }
    }

    public DockedToolbarLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.P3);
    }

    public DockedToolbarLayout(@o0 Context context, @q0 AttributeSet attributeSet, @f int i10) {
        this(context, attributeSet, i10, f79248d);
    }

    public DockedToolbarLayout(@o0 Context context, @q0 AttributeSet attributeSet, @f int i10, @h1 int i11) {
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        w1 w1VarL = c0.l(context2, attributeSet, a.o.A3, i10, i11, new int[0]);
        if (w1VarL.C(a.o.B3)) {
            int iC = w1VarL.c(a.o.B3, 0);
            k kVar = new k(r.l(context2, attributeSet, i10, i11, 0).m());
            kVar.D0(ColorStateList.valueOf(iC));
            setBackground(kVar);
        }
        if (w1VarL.C(a.o.D3)) {
            this.f79249a = Boolean.valueOf(w1VarL.a(a.o.D3, true));
        }
        if (w1VarL.C(a.o.C3)) {
            this.f79250b = Boolean.valueOf(w1VarL.a(a.o.C3, true));
        }
        g0.h(this, new a());
        setImportantForAccessibility(1);
        w1VarL.I();
    }
}