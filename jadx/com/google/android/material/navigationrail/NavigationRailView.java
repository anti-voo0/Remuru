package com.google.android.material.navigationrail;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.annotation.c1;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.widget.w1;
import androidx.core.graphics.m;
import androidx.core.view.o3;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.TransitionSet;
import androidx.transition.c0;
import com.google.android.material.internal.g0;
import com.google.android.material.navigation.NavigationBarDividerView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarView;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationRailView extends NavigationBarView {
    private static final int Q1 = 49;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    static final int f80002p0 = 49;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    static final int f80003p1 = 7;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    static final int f80004p2 = -1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final int f80005w2 = 500;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final TimeInterpolator f80006x2 = new PathInterpolator(0.38f, 1.21f, 0.22f, 1.0f);

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final int f80007y2 = 100;

    @q0
    private Boolean A;

    @q0
    private Boolean B;
    private boolean C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int L;
    private int M;
    private NavigationRailFrameLayout Q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f80008s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f80009t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f80010u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f80011v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f80012w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f80013x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private View f80014y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @q0
    private Boolean f80015z;

    class a implements g0.e {
        a() {
        }

        @Override // com.google.android.material.internal.g0.e
        @o0
        public o3 a(View view, @o0 o3 o3Var, @o0 g0.f fVar) {
            m mVarF = o3Var.f(519);
            m mVarF2 = o3Var.f(128);
            NavigationRailView navigationRailView = NavigationRailView.this;
            if (navigationRailView.j1(navigationRailView.f80015z)) {
                fVar.f79629b += mVarF.f43021b;
            }
            NavigationRailView navigationRailView2 = NavigationRailView.this;
            if (navigationRailView2.j1(navigationRailView2.A)) {
                fVar.f79631d += mVarF.f43023d;
            }
            NavigationRailView navigationRailView3 = NavigationRailView.this;
            if (navigationRailView3.j1(navigationRailView3.B)) {
                if (g0.s(view)) {
                    fVar.f79628a = Math.max(mVarF.f43022c, mVarF2.f43022c) + fVar.f79628a;
                } else {
                    fVar.f79628a = Math.max(mVarF.f43020a, mVarF2.f43020a) + fVar.f79628a;
                }
            }
            fVar.a(view);
            return o3Var;
        }
    }

    public NavigationRailView(@o0 Context context) {
        this(context, null);
    }

    private void H0() {
        View view = (View) I();
        NavigationRailFrameLayout navigationRailFrameLayout = new NavigationRailFrameLayout(getContext());
        this.Q = navigationRailFrameLayout;
        navigationRailFrameLayout.f80000a = this.f80008s;
        navigationRailFrameLayout.b(this.f80012w);
        this.Q.setClipChildren(false);
        this.Q.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.Q.addView(view);
        if (!this.f80012w) {
            addView(this.Q);
            return;
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(this.Q);
        scrollView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(scrollView);
    }

    private void K0() {
        g0.h(this, new a());
    }

    private int T0() {
        int childCount = ((NavigationRailMenuView) I()).getChildCount();
        int iMax = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = ((NavigationRailMenuView) I()).getChildAt(i10);
            if (childAt.getVisibility() != 8 && !(childAt instanceof NavigationBarDividerView)) {
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
        }
        return iMax;
    }

    private NavigationRailMenuView V0() {
        return (NavigationRailMenuView) I();
    }

    private int Y0(int i10, int i11) {
        int iMin = Math.min(this.f80010u, View.MeasureSpec.getSize(i10));
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            return i10;
        }
        int iMax = Math.max(i11, iMin);
        View view = this.f80014y;
        if (view != null) {
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(getSuggestedMinimumWidth(), Math.min(iMax, this.f80011v)), 1073741824);
    }

    private int Z0(int i10) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i10) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), getPaddingRight() + getPaddingLeft() + suggestedMinimumWidth), 1073741824);
    }

    private void d1(boolean z10) {
        if (this.C == z10) {
            return;
        }
        k1();
        this.C = z10;
        int i10 = this.F;
        int i11 = this.D;
        int i12 = this.E;
        int i13 = this.G;
        if (z10) {
            i10 = this.I;
            i11 = this.M;
            i12 = this.H;
            i13 = this.L;
        }
        ((NavigationRailMenuView) I()).A0(i13);
        super.j0(i10);
        ((NavigationRailMenuView) I()).d1(i11);
        ((NavigationRailMenuView) I()).c1(i12);
        ((NavigationRailMenuView) I()).i0(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j1(Boolean bool) {
        return bool != null ? bool.booleanValue() : getFitsSystemWindows();
    }

    private void k1() {
        if (isLaidOut()) {
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.F0(500L);
            changeBounds.H0(f80006x2);
            Fade fade = new Fade();
            fade.F0(100L);
            Fade fade2 = new Fade();
            fade2.F0(100L);
            b bVar = new b();
            Fade fade3 = new Fade();
            fade3.F0(100L);
            int childCount = ((NavigationRailMenuView) I()).getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = ((NavigationRailMenuView) I()).getChildAt(i10);
                if (childAt instanceof NavigationBarItemView) {
                    NavigationBarItemView navigationBarItemView = (NavigationBarItemView) childAt;
                    changeBounds.D(navigationBarItemView.x(), true);
                    changeBounds.D(navigationBarItemView.o(), true);
                    if (this.C) {
                        fade2.e(navigationBarItemView.o());
                        fade.e(navigationBarItemView.x());
                    } else {
                        fade2.e(navigationBarItemView.x());
                        fade.e(navigationBarItemView.o());
                    }
                    bVar.e(navigationBarItemView.o());
                }
                fade3.e(childAt);
            }
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.k1(0);
            transitionSet.T0(changeBounds);
            transitionSet.T0(fade);
            transitionSet.T0(bVar);
            if (!this.C) {
                transitionSet.T0(fade3);
            }
            TransitionSet transitionSet2 = new TransitionSet();
            transitionSet2.k1(0);
            transitionSet2.T0(fade2);
            if (this.C) {
                transitionSet2.T0(fade3);
            }
            TransitionSet transitionSet3 = new TransitionSet();
            transitionSet3.k1(1);
            transitionSet3.T0(transitionSet2);
            transitionSet3.T0(transitionSet);
            c0.b((ViewGroup) getParent(), transitionSet3);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int F() {
        return Integer.MAX_VALUE;
    }

    public void I0(@j0 int i10) {
        J0(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this, false));
    }

    public void J0(@o0 View view) {
        a1();
        this.f80014y = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.bottomMargin = this.f80009t;
        this.Q.addView(view, 0, layoutParams);
    }

    public void L0() {
        if (this.C) {
            d1(false);
            announceForAccessibility(getResources().getString(a.m.M1));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.navigation.NavigationBarView
    @c1({c1.a.LIBRARY_GROUP})
    @o0
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public NavigationRailMenuView c(@o0 Context context) {
        return new NavigationRailMenuView(context);
    }

    public void N0() {
        if (this.C) {
            return;
        }
        d1(true);
        announceForAccessibility(getResources().getString(a.m.N1));
    }

    public int O0() {
        return this.E;
    }

    public int P0() {
        return this.H;
    }

    @q0
    public View Q0() {
        return this.f80014y;
    }

    public int R0() {
        return ((NavigationRailMenuView) I()).V0();
    }

    public int S0() {
        return ((NavigationRailMenuView) I()).W0();
    }

    public int U0() {
        return ((NavigationRailMenuView) I()).X0();
    }

    public boolean W0() {
        return this.f80013x;
    }

    public boolean X0() {
        return this.C;
    }

    public void a1() {
        View view = this.f80014y;
        if (view != null) {
            this.Q.removeView(view);
            this.f80014y = null;
        }
    }

    public void b1(@u0 int i10) {
        this.E = i10;
        if (this.C) {
            return;
        }
        ((NavigationRailMenuView) I()).c1(i10);
    }

    public void c1(@u0 int i10) {
        this.D = i10;
        if (this.C) {
            return;
        }
        ((NavigationRailMenuView) I()).d1(i10);
    }

    public void e1(@u0 int i10) {
        this.H = i10;
        if (this.C) {
            ((NavigationRailMenuView) I()).c1(i10);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    @c1({c1.a.LIBRARY_GROUP})
    public int f() {
        return 7;
    }

    public void f1(@u0 int i10) {
        this.E = i10;
        this.H = i10;
        ((NavigationRailMenuView) I()).c1(i10);
    }

    public void g1(@u0 int i10) {
        this.D = i10;
        this.M = i10;
        ((NavigationRailMenuView) I()).d1(i10);
    }

    public void h1(int i10) {
        ((NavigationRailMenuView) I()).e1(i10);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void i0(int i10) {
        this.G = i10;
        this.L = i10;
        super.i0(i10);
    }

    public void i1(boolean z10) {
        if (this.f80013x == z10) {
            return;
        }
        this.f80013x = z10;
        ((NavigationRailMenuView) I()).Q0(z10);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void j0(int i10) {
        this.F = i10;
        this.I = i10;
        super.j0(i10);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iZ0 = Z0(i10);
        if (this.C) {
            measureChild((NavigationRailMenuView) I(), i10, i11);
            View view = this.f80014y;
            if (view != null) {
                measureChild(view, i10, i11);
            }
            iZ0 = Y0(i10, T0());
            if (m() == -1) {
                ((NavigationRailMenuView) I()).S0(View.MeasureSpec.getSize(iZ0));
            }
        }
        super.onMeasure(iZ0, i11);
        if (this.Q.getMeasuredHeight() < getMeasuredHeight()) {
            measureChild(this.Q, iZ0, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@o0 MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int t() {
        return ((NavigationRailMenuView) I()).E();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int u() {
        return ((NavigationRailMenuView) I()).F();
    }

    public NavigationRailView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104642pa);
    }

    public NavigationRailView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, a.n.mk);
    }

    public NavigationRailView(@o0 Context context, @q0 AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f80015z = null;
        this.A = null;
        this.B = null;
        this.C = false;
        this.E = -1;
        this.F = 0;
        this.G = 49;
        Context context2 = getContext();
        this.M = getContext().getResources().getDimensionPixelSize(a.f.La);
        this.L = NavigationBarView.f79952q;
        this.I = 1;
        w1 w1VarL = com.google.android.material.internal.c0.l(context2, attributeSet, a.o.f106507l9, i10, i11, new int[0]);
        this.f80008s = w1VarL.g(a.o.f106537n9, getResources().getDimensionPixelSize(a.f.Zg));
        this.f80009t = w1VarL.g(a.o.f106627t9, getResources().getDimensionPixelSize(a.f.Zg));
        this.f80012w = w1VarL.a(a.o.A9, false);
        i1(w1VarL.a(a.o.D9, false));
        H0();
        int iU = w1VarL.u(a.o.f106612s9, 0);
        if (iU != 0) {
            I0(iU);
        }
        h1(w1VarL.o(a.o.f106672w9, 49));
        int iG = w1VarL.g(a.o.f106642u9, -1);
        int iG2 = w1VarL.g(a.o.f106642u9, -1);
        iG = w1VarL.C(a.o.f106522m9) ? w1VarL.g(a.o.f106522m9, -1) : iG;
        iG2 = w1VarL.C(a.o.f106567p9) ? w1VarL.g(a.o.f106567p9, -1) : iG2;
        b1(iG);
        e1(iG2);
        this.f80010u = w1VarL.g(a.o.f106597r9, context2.getResources().getDimensionPixelSize(a.f.f105196ab));
        this.f80011v = w1VarL.g(a.o.f106582q9, context2.getResources().getDimensionPixelSize(a.f.Za));
        if (w1VarL.C(a.o.f106715z9)) {
            this.f80015z = Boolean.valueOf(w1VarL.a(a.o.f106715z9, false));
        }
        if (w1VarL.C(a.o.f106687x9)) {
            this.A = Boolean.valueOf(w1VarL.a(a.o.f106687x9, false));
        }
        if (w1VarL.C(a.o.f106701y9)) {
            this.B = Boolean.valueOf(w1VarL.a(a.o.f106701y9, false));
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(a.f.Xa);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(a.f.Va);
        float fB = com.google.android.material.animation.c.b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f);
        float fC = com.google.android.material.animation.c.c(y(), dimensionPixelOffset, fB);
        float fC2 = com.google.android.material.animation.c.c(x(), dimensionPixelOffset2, fB);
        p0(Math.round(fC));
        o0(Math.round(fC2));
        c1(w1VarL.g(a.o.f106657v9, 0));
        d1(w1VarL.a(a.o.f106552o9, false));
        w1VarL.I();
        K0();
    }
}