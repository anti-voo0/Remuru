package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.widget.w1;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.c0;
import com.google.android.material.navigationrail.NavigationRailView;
import com.google.android.material.shape.k;
import com.google.android.material.shape.l;
import com.google.android.material.shape.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NavigationBarView extends FrameLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f79942g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f79943h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f79944i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f79945j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f79946k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f79947l = -2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f79948m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f79949n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f79950o = 49;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f79951p = 17;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f79952q = 8388627;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f79953r = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final com.google.android.material.navigation.e f79954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final NavigationBarMenuView f79955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final NavigationBarPresenter f79956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuInflater f79957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f79958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f79959f;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        Bundle f79960c;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(@o0 Parcel parcel, ClassLoader classLoader) {
            this.f79960c = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@o0 Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f79960c);
        }

        public SavedState(@o0 Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f79960c = parcel.readBundle(classLoader == null ? getClass().getClassLoader() : classLoader);
        }
    }

    class a implements h.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.h.a
        public boolean a(androidx.appcompat.view.menu.h hVar, @o0 MenuItem menuItem) {
            if (NavigationBarView.this.f79959f == null || menuItem.getItemId() != NavigationBarView.this.N()) {
                return (NavigationBarView.this.f79958e == null || NavigationBarView.this.f79958e.a(menuItem)) ? false : true;
            }
            NavigationBarView.this.f79959f.a(menuItem);
            return true;
        }

        @Override // androidx.appcompat.view.menu.h.a
        public void b(androidx.appcompat.view.menu.h hVar) {
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public interface e {
        void a(@o0 MenuItem menuItem);
    }

    public interface f {
        boolean a(@o0 MenuItem menuItem);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NavigationBarView(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11) {
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        NavigationBarPresenter navigationBarPresenter = new NavigationBarPresenter();
        this.f79956c = navigationBarPresenter;
        Context context2 = getContext();
        w1 w1VarL = c0.l(context2, attributeSet, a.o.M8, i10, i11, a.o.f106402e9, a.o.f106371c9);
        com.google.android.material.navigation.e eVar = new com.google.android.material.navigation.e(context2, getClass(), F(), Q());
        this.f79954a = eVar;
        NavigationBarMenuView navigationBarMenuViewC = c(context2);
        this.f79955b = navigationBarMenuViewC;
        navigationBarMenuViewC.setMinimumHeight(getSuggestedMinimumHeight());
        navigationBarMenuViewC.h0(f());
        navigationBarPresenter.c(navigationBarMenuViewC);
        navigationBarPresenter.a(1);
        navigationBarMenuViewC.P0(navigationBarPresenter);
        eVar.b(navigationBarPresenter);
        navigationBarPresenter.i(getContext(), eVar);
        if (w1VarL.C(a.o.Y8)) {
            navigationBarMenuViewC.m0(w1VarL.d(a.o.Y8));
        } else {
            navigationBarMenuViewC.m0(navigationBarMenuViewC.f(R.attr.textColorSecondary));
        }
        k0(w1VarL.g(a.o.X8, getResources().getDimensionPixelSize(a.f.Lg)));
        if (w1VarL.C(a.o.f106402e9)) {
            t0(w1VarL.u(a.o.f106402e9, 0));
        }
        if (w1VarL.C(a.o.f106371c9)) {
            r0(w1VarL.u(a.o.f106371c9, 0));
        }
        if (w1VarL.C(a.o.R8)) {
            U(w1VarL.u(a.o.R8, 0));
        }
        if (w1VarL.C(a.o.Q8)) {
            T(w1VarL.u(a.o.Q8, 0));
        }
        s0(w1VarL.a(a.o.f106386d9, true));
        if (w1VarL.C(a.o.f106417f9)) {
            u0(w1VarL.d(a.o.f106417f9));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListG = com.google.android.material.drawable.d.g(background);
        if (background == null || colorStateListG != null) {
            k kVar = new k(r.l(context2, attributeSet, i10, i11, 0).m());
            if (colorStateListG != null) {
                kVar.D0(colorStateListG);
            }
            kVar.m0(context2);
            setBackground(kVar);
        }
        if (w1VarL.C(a.o.f106341a9)) {
            p0(w1VarL.g(a.o.f106341a9, 0));
        }
        if (w1VarL.C(a.o.Z8)) {
            o0(w1VarL.g(a.o.Z8, 0));
        }
        if (w1VarL.C(a.o.N8)) {
            S(w1VarL.g(a.o.N8, 0));
        }
        if (w1VarL.C(a.o.S8)) {
            V(w1VarL.g(a.o.S8, 0));
        }
        if (w1VarL.C(a.o.P8)) {
            setElevation(w1VarL.g(a.o.P8, 0));
        }
        getBackground().mutate().setTintList(com.google.android.material.resources.c.b(context2, w1VarL, a.o.O8));
        int dimensionPixelSize = -1;
        x0(w1VarL.p(a.o.f106462i9, -1));
        j0(w1VarL.p(a.o.W8, 0));
        i0(w1VarL.p(a.o.V8, 49));
        int iU = w1VarL.u(a.o.U8, 0);
        if (iU != 0) {
            navigationBarMenuViewC.z0(iU);
        } else {
            q0(com.google.android.material.resources.c.b(context2, w1VarL, a.o.f106356b9));
        }
        y0(w1VarL.a(a.o.f106477j9, true));
        v0(w1VarL.a(a.o.f106432g9, false));
        w0(w1VarL.p(a.o.f106447h9, 1));
        int iU2 = w1VarL.u(a.o.T8, 0);
        if (iU2 != 0) {
            X(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iU2, a.o.f106714z8);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.B8, 0);
            f0(dimensionPixelSize2);
            c0(typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.A8, 0));
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.K8, 0);
            d0(dimensionPixelOffset);
            String string = typedArrayObtainStyledAttributes.getString(a.o.J8);
            if (string == null) {
                dimensionPixelSize = -2;
                b0(dimensionPixelSize);
                Y(typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.H8, dimensionPixelSize2));
                Z(typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.I8, dimensionPixelOffset));
                int dimensionPixelSize3 = getResources().getDimensionPixelSize(a.f.Aa);
                int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.F8, dimensionPixelSize3);
                int dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.E8, dimensionPixelSize3);
                a0(getLayoutDirection() != 1 ? dimensionPixelOffset3 : dimensionPixelOffset2, typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.G8, 0), getLayoutDirection() != 1 ? dimensionPixelOffset3 : dimensionPixelOffset2, typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.D8, 0));
                W(com.google.android.material.resources.c.a(context2, typedArrayObtainStyledAttributes, a.o.C8));
                e0(r.h(context2, typedArrayObtainStyledAttributes.getResourceId(a.o.L8, 0), 0).m());
                typedArrayObtainStyledAttributes.recycle();
            } else {
                if (!String.valueOf(-1).equals(string)) {
                    if (!String.valueOf(-2).equals(string)) {
                        dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.J8, -2);
                    }
                }
                b0(dimensionPixelSize);
                Y(typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.H8, dimensionPixelSize2));
                Z(typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.I8, dimensionPixelOffset));
                int dimensionPixelSize32 = getResources().getDimensionPixelSize(a.f.Aa);
                int dimensionPixelOffset22 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.F8, dimensionPixelSize32);
                int dimensionPixelOffset32 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.E8, dimensionPixelSize32);
                a0(getLayoutDirection() != 1 ? dimensionPixelOffset32 : dimensionPixelOffset22, typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.G8, 0), getLayoutDirection() != 1 ? dimensionPixelOffset32 : dimensionPixelOffset22, typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.D8, 0));
                W(com.google.android.material.resources.c.a(context2, typedArrayObtainStyledAttributes, a.o.C8));
                e0(r.h(context2, typedArrayObtainStyledAttributes.getResourceId(a.o.L8, 0), 0).m());
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        if (w1VarL.C(a.o.f106492k9)) {
            O(w1VarL.u(a.o.f106492k9, 0));
        }
        w1VarL.I();
        if (!C0()) {
            addView(navigationBarMenuViewC);
        }
        eVar.Y(new a());
    }

    private MenuInflater H() {
        if (this.f79957d == null) {
            this.f79957d = new androidx.appcompat.view.h(getContext());
        }
        return this.f79957d;
    }

    private void y0(boolean z10) {
        this.f79955b.O0(z10);
    }

    @h1
    public int A() {
        return this.f79955b.K();
    }

    public void A0(@q0 f fVar) {
        this.f79958e = fVar;
    }

    @h1
    public int B() {
        return this.f79955b.L();
    }

    public void B0(@d0 int i10) {
        MenuItem menuItemFindItem = this.f79954a.findItem(i10);
        if (menuItemFindItem != null) {
            boolean zQ = this.f79954a.Q(menuItemFindItem, this.f79956c, 0);
            if (menuItemFindItem.isCheckable()) {
                if (!zQ || menuItemFindItem.isChecked()) {
                    this.f79955b.g0(menuItemFindItem);
                }
            }
        }
    }

    @q0
    public ColorStateList C() {
        return this.f79955b.M();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean C0() {
        return this instanceof NavigationRailView;
    }

    public int D(int i10) {
        return this.f79955b.N();
    }

    public int E() {
        return this.f79955b.O();
    }

    public abstract int F();

    @o0
    public Menu G() {
        return this.f79954a;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public p I() {
        return this.f79955b;
    }

    @o0
    public ViewGroup J() {
        return this.f79955b;
    }

    @o0
    public com.google.android.material.badge.a K(int i10) {
        return this.f79955b.R(i10);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public NavigationBarPresenter L() {
        return this.f79956c;
    }

    public boolean M() {
        return this.f79955b.S();
    }

    @d0
    public int N() {
        return this.f79955b.T();
    }

    public void O(int i10) {
        this.f79956c.k(true);
        H().inflate(i10, this.f79954a);
        this.f79956c.k(false);
        this.f79956c.f(true);
    }

    public boolean P() {
        return this.f79955b.u();
    }

    protected boolean Q() {
        return this instanceof NavigationRailView;
    }

    public void R(int i10) {
        this.f79955b.b0(i10);
    }

    public void S(@u0 int i10) {
        this.f79955b.e0(i10);
    }

    public void T(@h1 int i10) {
        this.f79955b.j0(i10);
    }

    public void U(@h1 int i10) {
        this.f79955b.k0(i10);
    }

    public void V(@u0 int i10) {
        this.f79955b.l0(i10);
    }

    public void W(@q0 ColorStateList colorStateList) {
        this.f79955b.n0(colorStateList);
    }

    public void X(boolean z10) {
        this.f79955b.o0(z10);
    }

    public void Y(@u0 int i10) {
        this.f79955b.p0(i10);
    }

    public void Z(@u0 int i10) {
        this.f79955b.q0(i10);
    }

    public void a0(@u0 int i10, @u0 int i11, @u0 int i12, @u0 int i13) {
        this.f79955b.r0(i10, i11, i12, i13);
    }

    public void b0(@u0 int i10) {
        this.f79955b.s0(i10);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    protected abstract NavigationBarMenuView c(@o0 Context context);

    public void c0(@u0 int i10) {
        this.f79955b.t0(i10);
    }

    @u0
    public int d() {
        return this.f79955b.k();
    }

    public void d0(@u0 int i10) {
        this.f79955b.u0(i10);
    }

    @q0
    public com.google.android.material.badge.a e(int i10) {
        return this.f79955b.l(i10);
    }

    public void e0(@q0 r rVar) {
        this.f79955b.w0(rVar);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public int f() {
        return F();
    }

    public void f0(@u0 int i10) {
        this.f79955b.x0(i10);
    }

    @h1
    public int g() {
        return this.f79955b.p();
    }

    public void g0(@q0 Drawable drawable) {
        this.f79955b.y0(drawable);
    }

    @h1
    public int h() {
        return this.f79955b.q();
    }

    public void h0(@v int i10) {
        this.f79955b.z0(i10);
    }

    @u0
    public int i() {
        return this.f79955b.r();
    }

    public void i0(int i10) {
        if (this.f79955b.E() != i10) {
            this.f79955b.A0(i10);
            this.f79956c.f(false);
        }
    }

    @q0
    public ColorStateList j() {
        return this.f79955b.t();
    }

    public void j0(int i10) {
        if (this.f79955b.F() != i10) {
            this.f79955b.B0(i10);
            this.f79956c.f(false);
        }
    }

    @u0
    public int k() {
        return this.f79955b.v();
    }

    public void k0(@androidx.annotation.r int i10) {
        this.f79955b.C0(i10);
    }

    @u0
    public int l() {
        return this.f79955b.w();
    }

    public void l0(@q int i10) {
        k0(getResources().getDimensionPixelSize(i10));
    }

    @u0
    public int m() {
        return this.f79955b.x();
    }

    public void m0(@q0 ColorStateList colorStateList) {
        this.f79955b.m0(colorStateList);
    }

    @u0
    public int n() {
        return this.f79955b.y();
    }

    public void n0(int i10, @q0 View.OnTouchListener onTouchListener) {
        this.f79955b.D0(i10, onTouchListener);
    }

    @u0
    public int o() {
        return this.f79955b.z();
    }

    public void o0(@u0 int i10) {
        this.f79955b.E0(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        l.e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(@q0 Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.f79954a.V(savedState.f79960c);
    }

    @Override // android.view.View
    @o0
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f79960c = bundle;
        this.f79954a.X(bundle);
        return savedState;
    }

    @q0
    public r p() {
        return this.f79955b.A();
    }

    public void p0(@u0 int i10) {
        this.f79955b.F0(i10);
    }

    @u0
    public int q() {
        return this.f79955b.B();
    }

    public void q0(@q0 ColorStateList colorStateList) {
        this.f79955b.G0(colorStateList);
    }

    @q0
    public Drawable r() {
        return this.f79955b.C();
    }

    public void r0(@h1 int i10) {
        this.f79955b.H0(i10);
    }

    @v
    @Deprecated
    public int s() {
        return this.f79955b.D();
    }

    public void s0(boolean z10) {
        this.f79955b.I0(z10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        l.d(this, f10);
    }

    public int t() {
        return this.f79955b.E();
    }

    public void t0(@h1 int i10) {
        this.f79955b.J0(i10);
    }

    public int u() {
        return this.f79955b.F();
    }

    public void u0(@q0 ColorStateList colorStateList) {
        this.f79955b.K0(colorStateList);
    }

    @androidx.annotation.r
    public int v() {
        return this.f79955b.G();
    }

    public void v0(boolean z10) {
        this.f79955b.L0(z10);
    }

    @q0
    public ColorStateList w() {
        return this.f79955b.s();
    }

    public void w0(int i10) {
        this.f79955b.M0(i10);
    }

    @u0
    public int x() {
        return this.f79955b.H();
    }

    public void x0(int i10) {
        if (this.f79955b.O() != i10) {
            this.f79955b.N0(i10);
            this.f79956c.f(false);
        }
    }

    @u0
    public int y() {
        return this.f79955b.I();
    }

    @q0
    public ColorStateList z() {
        return this.f79955b.J();
    }

    public void z0(@q0 e eVar) {
        this.f79959f = eVar;
    }
}