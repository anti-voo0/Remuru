package com.google.android.material.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.w1;
import androidx.core.view.o3;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class BottomNavigationView extends NavigationBarView {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f78167s = 6;

    class a implements g0.e {
        a() {
        }

        @Override // com.google.android.material.internal.g0.e
        @o0
        public o3 a(View view, @o0 o3 o3Var, @o0 g0.f fVar) {
            fVar.f79631d = o3Var.o() + fVar.f79631d;
            boolean z10 = view.getLayoutDirection() == 1;
            int iP = o3Var.p();
            int iQ = o3Var.q();
            fVar.f79628a += z10 ? iQ : iP;
            int i10 = fVar.f79630c;
            if (!z10) {
                iP = iQ;
            }
            fVar.f79630c = i10 + iP;
            fVar.a(view);
            return o3Var;
        }
    }

    @Deprecated
    public interface b extends NavigationBarView.e {
    }

    @Deprecated
    public interface c extends NavigationBarView.f {
    }

    public BottomNavigationView(@o0 Context context) {
        this(context, null);
    }

    private void D0() {
        g0.h(this, new a());
    }

    private int F0(int i10) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i10) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i10), getPaddingBottom() + getPaddingTop() + suggestedMinimumHeight), Integer.MIN_VALUE);
    }

    public boolean E0() {
        return ((BottomNavigationMenuView) I()).V0();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int F() {
        return 6;
    }

    public void G0(boolean z10) {
        BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) I();
        if (bottomNavigationMenuView.V0() != z10) {
            bottomNavigationMenuView.W0(z10);
            L().f(false);
        }
    }

    @Deprecated
    public void H0(@q0 b bVar) {
        z0(bVar);
    }

    @Deprecated
    public void I0(@q0 c cVar) {
        A0(cVar);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    @c1({c1.a.LIBRARY_GROUP})
    @o0
    protected NavigationBarMenuView c(@o0 Context context) {
        return new BottomNavigationMenuView(context);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, F0(i11));
        if (View.MeasureSpec.getMode(i11) != 1073741824) {
            setMeasuredDimension(getMeasuredWidth(), Math.max(getMeasuredHeight(), getPaddingBottom() + getPaddingTop() + getSuggestedMinimumHeight()));
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@o0 MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public BottomNavigationView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104451d0);
    }

    public BottomNavigationView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, a.n.f106002dd);
    }

    public BottomNavigationView(@o0 Context context, @q0 AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        w1 w1VarL = c0.l(getContext(), attributeSet, a.o.H0, i10, i11, new int[0]);
        G0(w1VarL.a(a.o.K0, true));
        if (w1VarL.C(a.o.I0)) {
            setMinimumHeight(w1VarL.g(a.o.I0, 0));
        }
        w1VarL.I();
        D0();
    }
}