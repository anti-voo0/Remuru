package com.google.android.material.navigation;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.activity.m;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.widget.w1;
import androidx.core.view.o3;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.h0;
import com.google.android.material.internal.s;
import com.google.android.material.internal.t;
import com.google.android.material.shape.k;
import com.google.android.material.shape.l;
import com.google.android.material.shape.r;
import com.google.android.material.shape.w;
import d.a;
import java.lang.ref.WeakReference;
import java.util.Objects;
import k5.a;
import l5.a;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationView extends ScrimInsetsFrameLayout implements com.google.android.material.motion.b {
    private static final int[] B = {R.attr.state_checked};
    private static final int[] C = {-16842910};
    private static final int D = a.n.f106063hd;
    private static final int E = 1;
    private final d A;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private final s f79962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f79963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    e f79964j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f79965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int[] f79966l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuInflater f79967m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f79968n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f79969o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f79970p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f79971q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f79972r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @u0
    private int f79973s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f79974t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @u0
    private final int f79975u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final w f79976v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @q0
    private r f79977w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.material.motion.j f79978x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.material.motion.c f79979y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final DrawerLayout.e f79980z;

    class a extends DrawerLayout.f {
        a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.f, androidx.drawerlayout.widget.DrawerLayout.e
        public void a(@o0 View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                final com.google.android.material.motion.c cVar = navigationView.f79979y;
                Objects.requireNonNull(cVar);
                view.post(new Runnable() { // from class: com.google.android.material.navigation.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.e();
                    }
                });
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.f, androidx.drawerlayout.widget.DrawerLayout.e
        public void b(@o0 View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                navigationView.f79979y.f();
                NavigationView.this.U();
            }
        }
    }

    class b implements h.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.h.a
        public boolean a(androidx.appcompat.view.menu.h hVar, MenuItem menuItem) {
            e eVar = NavigationView.this.f79964j;
            return eVar != null && eVar.a(menuItem);
        }

        @Override // androidx.appcompat.view.menu.h.a
        public void b(androidx.appcompat.view.menu.h hVar) {
        }
    }

    class c implements ViewTreeObserver.OnGlobalLayoutListener {
        c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onGlobalLayout() {
            boolean z10;
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f79966l);
            boolean z11 = true;
            boolean z12 = NavigationView.this.f79966l[1] == 0;
            NavigationView.this.f79963i.G(z12);
            NavigationView navigationView2 = NavigationView.this;
            navigationView2.l(z12 && navigationView2.T());
            boolean z13 = NavigationView.this.getLayoutDirection() == 1;
            if (NavigationView.this.f79966l[0] != 0) {
                z10 = NavigationView.this.getWidth() + NavigationView.this.f79966l[0] == 0;
            }
            NavigationView navigationView3 = NavigationView.this;
            navigationView3.j(z10 && (!z13 ? !navigationView3.S() : !navigationView3.R()));
            Activity activityA = com.google.android.material.internal.c.a(NavigationView.this.getContext());
            if (activityA != null) {
                Rect rectA = h0.a(activityA);
                boolean z14 = rectA.height() - NavigationView.this.getHeight() == NavigationView.this.f79966l[1];
                boolean z15 = Color.alpha(com.google.android.material.internal.e.d(activityA.getWindow())) != 0;
                NavigationView navigationView4 = NavigationView.this;
                navigationView4.i(z14 && z15 && navigationView4.Q());
                boolean z16 = rectA.width() == NavigationView.this.f79966l[0] || rectA.width() - NavigationView.this.getWidth() == NavigationView.this.f79966l[0];
                NavigationView navigationView5 = NavigationView.this;
                if (!z16 || (!z13 ? !navigationView5.R() : !navigationView5.S())) {
                    z11 = false;
                }
                navigationView5.k(z11);
            }
        }
    }

    public interface e {
        boolean a(@o0 MenuItem menuItem);
    }

    public NavigationView(@o0 Context context) {
        this(context, null);
    }

    private MenuInflater K() {
        if (this.f79967m == null) {
            this.f79967m = new androidx.appcompat.view.h(getContext());
        }
        return this.f79967m;
    }

    private boolean N(@o0 w1 w1Var) {
        return w1Var.C(a.o.X9) || w1Var.C(a.o.Y9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (!this.f79974t || this.f79973s == 0) {
            return;
        }
        this.f79973s = 0;
        V(getWidth(), getHeight());
    }

    private void V(@u0 int i10, @u0 int i11) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.LayoutParams)) {
            if ((this.f79973s > 0 || this.f79974t) && (getBackground() instanceof k)) {
                boolean z10 = Gravity.getAbsoluteGravity(((DrawerLayout.LayoutParams) getLayoutParams()).f45351a, getLayoutDirection()) == 3;
                k kVar = (k) getBackground();
                r.b bVarF = kVar.f().F();
                bVarF.o(this.f79973s);
                if (z10) {
                    bVarF.L(0.0f);
                    bVarF.x(0.0f);
                } else {
                    bVarF.Q(0.0f);
                    bVarF.C(0.0f);
                }
                r rVarM = bVarF.m();
                kVar.n(rVarM);
                this.f79976v.g(this, rVarM);
                this.f79976v.f(this, new RectF(0.0f, 0.0f, i10, i11));
                this.f79976v.i(this, true);
            }
        }
    }

    @y5.a
    private Pair<DrawerLayout, DrawerLayout.LayoutParams> X() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.LayoutParams)) {
            return new Pair<>((DrawerLayout) parent, (DrawerLayout.LayoutParams) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    @q0
    private ColorStateList t(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = androidx.core.content.e.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(a.b.J0, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = C;
        return new ColorStateList(new int[][]{iArr, B, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    @o0
    private Drawable u(@o0 w1 w1Var) {
        return v(w1Var, com.google.android.material.resources.c.b(getContext(), w1Var, a.o.Z9));
    }

    @o0
    private Drawable v(@o0 w1 w1Var, @q0 ColorStateList colorStateList) {
        this.f79977w = r.h(getContext(), w1Var.u(a.o.X9, 0), w1Var.u(a.o.Y9, 0)).m();
        k kVar = new k(this.f79977w);
        kVar.D0(colorStateList);
        return new InsetDrawable((Drawable) kVar, w1Var.g(a.o.f106372ca, 0), w1Var.g(a.o.f106387da, 0), w1Var.g(a.o.f106357ba, 0), w1Var.g(a.o.f106342aa, 0));
    }

    private void y0() {
        this.f79968n = new c();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f79968n);
    }

    public int A() {
        return this.f79963i.r();
    }

    public View B(int i10) {
        return this.f79963i.s(i10);
    }

    @q0
    public Drawable C() {
        return this.f79963i.t();
    }

    @androidx.annotation.r
    public int D() {
        return this.f79963i.u();
    }

    @androidx.annotation.r
    public int E() {
        return this.f79963i.v();
    }

    @q0
    public ColorStateList F() {
        return this.f79963i.y();
    }

    public int G() {
        return this.f79963i.w();
    }

    @q0
    public ColorStateList H() {
        return this.f79963i.x();
    }

    @u0
    public int I() {
        return this.f79963i.z();
    }

    @o0
    public Menu J() {
        return this.f79962h;
    }

    @u0
    public int L() {
        return this.f79963i.A();
    }

    @u0
    public int M() {
        return this.f79963i.B();
    }

    public View O(@j0 int i10) {
        return this.f79963i.D(i10);
    }

    public void P(int i10) {
        this.f79963i.b0(true);
        K().inflate(i10, this.f79962h);
        this.f79963i.b0(false);
        this.f79963i.f(false);
    }

    public boolean Q() {
        return this.f79970p;
    }

    public boolean R() {
        return this.f79972r;
    }

    public boolean S() {
        return this.f79971q;
    }

    public boolean T() {
        return this.f79969o;
    }

    public void W(@o0 View view) {
        this.f79963i.F(view);
    }

    public void Y(boolean z10) {
        this.f79970p = z10;
    }

    public void Z(@d0 int i10) {
        MenuItem menuItemFindItem = this.f79962h.findItem(i10);
        if (menuItemFindItem != null) {
            this.f79963i.H((androidx.appcompat.view.menu.k) menuItemFindItem);
        }
    }

    public void a0(@o0 MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f79962h.findItem(menuItem.getItemId());
        if (menuItemFindItem == null) {
            throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
        }
        this.f79963i.H((androidx.appcompat.view.menu.k) menuItemFindItem);
    }

    @Override // com.google.android.material.motion.b
    public void b(@o0 m mVar) {
        X();
        this.f79978x.j(mVar);
    }

    public void b0(@u0 int i10) {
        this.f79963i.I(i10);
    }

    @Override // com.google.android.material.motion.b
    public void c(@o0 m mVar) {
        this.f79978x.l(mVar, ((DrawerLayout.LayoutParams) X().second).f45351a);
        if (this.f79974t) {
            this.f79973s = com.google.android.material.animation.c.c(0, this.f79975u, this.f79978x.a(mVar.b()));
            V(getWidth(), getHeight());
        }
    }

    public void c0(@u0 int i10) {
        this.f79963i.J(i10);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    @c1({c1.a.LIBRARY_GROUP})
    protected void d(@o0 o3 o3Var) {
        this.f79963i.k(o3Var);
    }

    public void d0(boolean z10) {
        this.f79972r = z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@o0 Canvas canvas) {
        this.f79976v.e(canvas, new a.InterfaceC1207a() { // from class: com.google.android.material.navigation.i
            @Override // l5.a.InterfaceC1207a
            public final void a(Canvas canvas2) {
                super/*android.view.View*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // com.google.android.material.motion.b
    public void e() {
        Pair<DrawerLayout, DrawerLayout.LayoutParams> pairX = X();
        DrawerLayout drawerLayout = (DrawerLayout) pairX.first;
        m mVarC = this.f79978x.c();
        if (mVarC == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.f(this);
            return;
        }
        this.f79978x.h(mVarC, ((DrawerLayout.LayoutParams) pairX.second).f45351a, com.google.android.material.navigation.c.b(drawerLayout, this), new com.google.android.material.navigation.b(drawerLayout));
    }

    @c1({c1.a.LIBRARY_GROUP})
    @m1
    public void e0(boolean z10) {
        this.f79976v.h(this, z10);
    }

    public void f0(@q0 Drawable drawable) {
        this.f79963i.L(drawable);
    }

    @Override // com.google.android.material.motion.b
    public void g() {
        X();
        this.f79978x.f();
        U();
    }

    public void g0(@v int i10) {
        f0(getContext().getDrawable(i10));
    }

    public void h0(@androidx.annotation.r int i10) {
        this.f79963i.N(i10);
    }

    public void i0(@q int i10) {
        this.f79963i.N(getResources().getDimensionPixelSize(i10));
    }

    public void j0(@androidx.annotation.r int i10) {
        this.f79963i.O(i10);
    }

    public void k0(int i10) {
        this.f79963i.O(getResources().getDimensionPixelSize(i10));
    }

    public void l0(@androidx.annotation.r int i10) {
        this.f79963i.P(i10);
    }

    public void m0(@q0 ColorStateList colorStateList) {
        this.f79963i.Q(colorStateList);
    }

    public void n0(int i10) {
        this.f79963i.R(i10);
    }

    public void o0(@h1 int i10) {
        this.f79963i.S(i10);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        l.e(this);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            this.A.e();
            drawerLayout.Q(this.A);
            drawerLayout.a(this.A);
            if (this.f79979y.b()) {
                drawerLayout.Q(this.f79980z);
                drawerLayout.a(this.f79980z);
                if (drawerLayout.F(this)) {
                    this.f79979y.e();
                }
            }
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f79968n);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            drawerLayout.Q(this.f79980z);
            drawerLayout.Q(this.A);
        }
        this.f79979y.f();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), this.f79965k), 1073741824);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(this.f79965k, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.f79962h.V(savedState.f79981c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f79981c = bundle;
        this.f79962h.X(bundle);
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        V(i10, i11);
    }

    public void p0(boolean z10) {
        this.f79963i.T(z10);
    }

    public void q0(@q0 ColorStateList colorStateList) {
        this.f79963i.U(colorStateList);
    }

    public void r0(@u0 int i10) {
        this.f79963i.V(i10);
    }

    public void s(@o0 View view) {
        this.f79963i.c(view);
    }

    public void s0(@q int i10) {
        this.f79963i.V(getResources().getDimensionPixelSize(i10));
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        l.d(this, f10);
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        t tVar = this.f79963i;
        if (tVar != null) {
            tVar.W(i10);
        }
    }

    public void t0(@q0 e eVar) {
        this.f79964j = eVar;
    }

    public void u0(boolean z10) {
        this.f79971q = z10;
    }

    public void v0(@u0 int i10) {
        this.f79963i.Y(i10);
    }

    @m1
    com.google.android.material.motion.j w() {
        return this.f79978x;
    }

    public void w0(@u0 int i10) {
        this.f79963i.Z(i10);
    }

    @q0
    public MenuItem x() {
        return this.f79963i.o();
    }

    public void x0(boolean z10) {
        this.f79969o = z10;
    }

    @u0
    public int y() {
        return this.f79963i.p();
    }

    @u0
    public int z() {
        return this.f79963i.q();
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        public Bundle f79981c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @q0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@o0 Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @o0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@o0 Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(@o0 Parcel parcel, @q0 ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f79981c = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@o0 Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f79981c);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104657qa);
    }

    private class d extends DrawerLayout.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private WeakReference<View> f79985a;

        private d() {
            this.f79985a = null;
        }

        @q0
        private View f() {
            Activity activityA;
            if (NavigationView.this.hasFocus() || (activityA = com.google.android.material.internal.c.a(NavigationView.this.getContext())) == null) {
                return null;
            }
            return activityA.getCurrentFocus();
        }

        private void g() {
            if (this.f79985a == null) {
                this.f79985a = new WeakReference<>(f());
            }
        }

        private boolean h(@o0 View view) {
            return view.isAttachedToWindow() && !view.isInTouchMode();
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.f, androidx.drawerlayout.widget.DrawerLayout.e
        public void a(@o0 View view) {
            if (view != NavigationView.this) {
                return;
            }
            g();
            if (h(view)) {
                view.requestFocus();
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.f, androidx.drawerlayout.widget.DrawerLayout.e
        public void b(@o0 View view) {
            WeakReference<View> weakReference;
            if (view == NavigationView.this && (weakReference = this.f79985a) != null) {
                View view2 = weakReference.get();
                if (view2 == null || !h(view2)) {
                    e();
                } else {
                    view2.requestFocus();
                    e();
                }
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.f, androidx.drawerlayout.widget.DrawerLayout.e
        public void d(@o0 View view, float f10) {
            if (view != NavigationView.this) {
                return;
            }
            if ((view.getParent() instanceof DrawerLayout) && ((DrawerLayout) view.getParent()).F(view)) {
                return;
            }
            g();
        }

        void e() {
            this.f79985a = null;
        }

        /* synthetic */ d(NavigationView navigationView, a aVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListT;
        int i11;
        int i12;
        int i13 = D;
        super(q5.a.d(context, attributeSet, i10, i13), attributeSet, i10);
        t tVar = new t();
        this.f79963i = tVar;
        this.f79966l = new int[2];
        this.f79969o = true;
        this.f79970p = true;
        this.f79971q = true;
        this.f79972r = true;
        this.f79973s = 0;
        this.f79976v = w.a(this);
        this.f79978x = new com.google.android.material.motion.j(this);
        this.f79979y = new com.google.android.material.motion.c(this, this);
        this.f79980z = new a();
        this.A = new d(this, null);
        Context context2 = getContext();
        s sVar = new s(context2);
        this.f79962h = sVar;
        w1 w1VarL = c0.l(context2, attributeSet, a.o.E9, i10, i13, new int[0]);
        if (w1VarL.C(a.o.G9)) {
            setBackground(w1VarL.h(a.o.G9));
        }
        int iG = w1VarL.g(a.o.M9, 0);
        this.f79973s = iG;
        this.f79974t = iG == 0;
        this.f79975u = getResources().getDimensionPixelSize(a.f.f105511va);
        Drawable background = getBackground();
        ColorStateList colorStateListG = com.google.android.material.drawable.d.g(background);
        if (background == null || colorStateListG != null) {
            k kVar = new k(r.l(context2, attributeSet, i10, i13, 0).m());
            if (colorStateListG != null) {
                kVar.D0(colorStateListG);
            }
            kVar.m0(context2);
            setBackground(kVar);
        }
        if (w1VarL.C(a.o.N9)) {
            setElevation(w1VarL.g(a.o.N9, 0));
        }
        setFitsSystemWindows(w1VarL.a(a.o.H9, false));
        this.f79965k = w1VarL.g(a.o.I9, 0);
        ColorStateList colorStateListD = w1VarL.C(a.o.f106523ma) ? w1VarL.d(a.o.f106523ma) : null;
        int iU = w1VarL.C(a.o.f106568pa) ? w1VarL.u(a.o.f106568pa, 0) : 0;
        if (iU == 0 && colorStateListD == null) {
            colorStateListD = t(R.attr.textColorSecondary);
        }
        if (w1VarL.C(a.o.U9)) {
            colorStateListT = w1VarL.d(a.o.U9);
        } else {
            colorStateListT = t(R.attr.textColorSecondary);
        }
        int iU2 = w1VarL.C(a.o.f106403ea) ? w1VarL.u(a.o.f106403ea, 0) : 0;
        boolean zA = w1VarL.a(a.o.f106418fa, true);
        if (w1VarL.C(a.o.T9)) {
            l0(w1VarL.g(a.o.T9, 0));
        }
        ColorStateList colorStateListD2 = w1VarL.C(a.o.f106433ga) ? w1VarL.d(a.o.f106433ga) : null;
        if (iU2 == 0 && colorStateListD2 == null) {
            colorStateListD2 = t(R.attr.textColorPrimary);
        }
        Drawable drawableH = w1VarL.h(a.o.Q9);
        if (drawableH == null && N(w1VarL)) {
            drawableH = u(w1VarL);
            ColorStateList colorStateListB = com.google.android.material.resources.c.b(context2, w1VarL, a.o.W9);
            if (colorStateListB != null) {
                RippleDrawable rippleDrawable = new RippleDrawable(com.google.android.material.ripple.b.e(colorStateListB), null, v(w1VarL, null));
                FocusRingDrawable focusRingDrawableH = FocusRingDrawable.H(context2, rippleDrawable);
                if (focusRingDrawableH != null) {
                    focusRingDrawableH.X(this.f79977w);
                }
                tVar.M(rippleDrawable);
            }
        }
        if (w1VarL.C(a.o.R9)) {
            i11 = 0;
            h0(w1VarL.g(a.o.R9, 0));
        } else {
            i11 = 0;
        }
        if (w1VarL.C(a.o.f106448ha)) {
            r0(w1VarL.g(a.o.f106448ha, i11));
        }
        c0(w1VarL.g(a.o.L9, i11));
        b0(w1VarL.g(a.o.K9, i11));
        w0(w1VarL.g(a.o.f106553oa, i11));
        v0(w1VarL.g(a.o.f106538na, i11));
        x0(w1VarL.a(a.o.f106583qa, this.f79969o));
        Y(w1VarL.a(a.o.J9, this.f79970p));
        u0(w1VarL.a(a.o.f106508la, this.f79971q));
        d0(w1VarL.a(a.o.O9, this.f79972r));
        int iG2 = w1VarL.g(a.o.S9, 0);
        n0(w1VarL.o(a.o.V9, 1));
        sVar.Y(new b());
        tVar.K(1);
        tVar.i(context2, sVar);
        if (iU != 0) {
            tVar.a0(iU);
        }
        tVar.X(colorStateListD);
        tVar.Q(colorStateListT);
        tVar.W(getOverScrollMode());
        if (iU2 != 0) {
            tVar.S(iU2);
        }
        tVar.T(zA);
        tVar.U(colorStateListD2);
        tVar.L(drawableH);
        tVar.O(iG2);
        sVar.b(tVar);
        addView((View) tVar.n(this));
        if (w1VarL.C(a.o.f106463ia)) {
            i12 = 0;
            P(w1VarL.u(a.o.f106463ia, 0));
        } else {
            i12 = 0;
        }
        if (w1VarL.C(a.o.P9)) {
            O(w1VarL.u(a.o.P9, i12));
        }
        w1VarL.I();
        y0();
    }
}