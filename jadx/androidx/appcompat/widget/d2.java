package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.n2;
import com.google.android.material.navigation.NavigationBarView;
import d.a;

/* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class d2 implements o0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f2734s = "ToolbarWidgetWrapper";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f2735t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f2736u = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f2737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f2739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Spinner f2740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f2741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f2742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f2743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f2744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    CharSequence f2746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f2747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CharSequence f2748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Window.Callback f2749m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f2750n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ActionMenuPresenter f2751o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2752p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2753q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f2754r;

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f2755a;

        a() {
            this.f2755a = new androidx.appcompat.view.menu.a(d2.this.f2737a.getContext(), 0, R.id.home, 0, 0, d2.this.f2746j);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d2 d2Var = d2.this;
            Window.Callback callback = d2Var.f2749m;
            if (callback == null || !d2Var.f2750n) {
                return;
            }
            callback.onMenuItemSelected(0, this.f2755a);
        }
    }

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class b extends n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2757a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2758b;

        b(int i10) {
            this.f2758b = i10;
        }

        @Override // androidx.core.view.n2, androidx.core.view.m2
        public void a(View view) {
            this.f2757a = true;
        }

        @Override // androidx.core.view.n2, androidx.core.view.m2
        public void b(View view) {
            if (this.f2757a) {
                return;
            }
            d2.this.f2737a.setVisibility(this.f2758b);
        }

        @Override // androidx.core.view.n2, androidx.core.view.m2
        public void c(View view) {
            d2.this.f2737a.setVisibility(0);
        }
    }

    public d2(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, a.k.f95896b, a.f.f95796v);
    }

    private int W() {
        if (this.f2737a.N() == null) {
            return 11;
        }
        this.f2754r = this.f2737a.N();
        return 15;
    }

    private void X() {
        if (this.f2740d == null) {
            this.f2740d = new AppCompatSpinner(getContext(), null, a.b.f95577m);
            this.f2740d.setLayoutParams(new Toolbar.LayoutParams(-2, -2, NavigationBarView.f79952q));
        }
    }

    private void Y(CharSequence charSequence) {
        this.f2746j = charSequence;
        if ((this.f2738b & 8) != 0) {
            this.f2737a.W0(charSequence);
            if (this.f2745i) {
                androidx.core.view.y1.L1(this.f2737a.getRootView(), charSequence);
            }
        }
    }

    private void Z() {
        if ((this.f2738b & 4) != 0) {
            if (TextUtils.isEmpty(this.f2748l)) {
                this.f2737a.I0(this.f2753q);
            } else {
                this.f2737a.J0(this.f2748l);
            }
        }
    }

    private void a0() {
        if ((this.f2738b & 4) == 0) {
            this.f2737a.L0(null);
            return;
        }
        Toolbar toolbar = this.f2737a;
        Drawable drawable = this.f2744h;
        if (drawable == null) {
            drawable = this.f2754r;
        }
        toolbar.L0(drawable);
    }

    private void b0() {
        Drawable drawable;
        int i10 = this.f2738b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f2743g) == null) {
            drawable = this.f2742f;
        }
        this.f2737a.D0(drawable);
    }

    @Override // androidx.appcompat.widget.o0
    public void A(Drawable drawable) {
        this.f2743g = drawable;
        b0();
    }

    @Override // androidx.appcompat.widget.o0
    public void B(Drawable drawable) {
        if (this.f2754r != drawable) {
            this.f2754r = drawable;
            a0();
        }
    }

    @Override // androidx.appcompat.widget.o0
    public void C(SparseArray<Parcelable> sparseArray) {
        this.f2737a.saveHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.o0
    public void D(int i10) {
        L(i10, f2736u).x();
    }

    @Override // androidx.appcompat.widget.o0
    public int E() {
        return this.f2738b;
    }

    @Override // androidx.appcompat.widget.o0
    public void F(View view) {
        View view2 = this.f2741e;
        if (view2 != null && (this.f2738b & 16) != 0) {
            this.f2737a.removeView(view2);
        }
        this.f2741e = view;
        if (view == null || (this.f2738b & 16) == 0) {
            return;
        }
        this.f2737a.addView(view);
    }

    @Override // androidx.appcompat.widget.o0
    public void G() {
    }

    @Override // androidx.appcompat.widget.o0
    public void H(Drawable drawable) {
        this.f2744h = drawable;
        a0();
    }

    @Override // androidx.appcompat.widget.o0
    public void I(CharSequence charSequence) {
        this.f2747k = charSequence;
        if ((this.f2738b & 8) != 0) {
            this.f2737a.R0(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.o0
    public void J(int i10) {
        Spinner spinner = this.f2740d;
        if (spinner == null) {
            throw new IllegalStateException("Can't set dropdown selected position without an adapter");
        }
        spinner.setSelection(i10);
    }

    @Override // androidx.appcompat.widget.o0
    public Menu K() {
        return this.f2737a.J();
    }

    @Override // androidx.appcompat.widget.o0
    public androidx.core.view.l2 L(int i10, long j10) {
        androidx.core.view.l2 l2VarH = androidx.core.view.y1.h(this.f2737a);
        l2VarH.b(i10 == 0 ? 1.0f : 0.0f);
        l2VarH.r(j10);
        l2VarH.t(new b(i10));
        return l2VarH;
    }

    @Override // androidx.appcompat.widget.o0
    public ViewGroup M() {
        return this.f2737a;
    }

    @Override // androidx.appcompat.widget.o0
    public void N(boolean z10) {
    }

    @Override // androidx.appcompat.widget.o0
    public void O(int i10) {
        if (i10 == this.f2753q) {
            return;
        }
        this.f2753q = i10;
        if (TextUtils.isEmpty(this.f2737a.M())) {
            u(this.f2753q);
        }
    }

    @Override // androidx.appcompat.widget.o0
    public void P(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f2739c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f2737a;
            if (parent == toolbar) {
                toolbar.removeView(this.f2739c);
            }
        }
        this.f2739c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f2752p != 2) {
            return;
        }
        this.f2737a.addView(scrollingTabContainerView, 0);
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f2739c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        layoutParams.f1542a = 8388691;
        scrollingTabContainerView.m(true);
    }

    @Override // androidx.appcompat.widget.o0
    public boolean Q() {
        return this.f2739c != null;
    }

    @Override // androidx.appcompat.widget.o0
    public void R(int i10) {
        H(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.o0
    public void S(o.a aVar, h.a aVar2) {
        this.f2737a.H0(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.o0
    public void T(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        X();
        this.f2740d.setAdapter(spinnerAdapter);
        this.f2740d.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // androidx.appcompat.widget.o0
    public void U(SparseArray<Parcelable> sparseArray) {
        this.f2737a.restoreHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.o0
    public CharSequence V() {
        return this.f2737a.S();
    }

    @Override // androidx.appcompat.widget.o0
    public boolean a() {
        return this.f2737a.e();
    }

    @Override // androidx.appcompat.widget.o0
    public void b(Drawable drawable) {
        this.f2737a.setBackground(drawable);
    }

    @Override // androidx.appcompat.widget.o0
    public boolean c() {
        return this.f2737a.h1();
    }

    @Override // androidx.appcompat.widget.o0
    public void collapseActionView() {
        this.f2737a.f();
    }

    @Override // androidx.appcompat.widget.o0
    public boolean d() {
        return this.f2737a.j0();
    }

    @Override // androidx.appcompat.widget.o0
    public void e(Window.Callback callback) {
        this.f2749m = callback;
    }

    @Override // androidx.appcompat.widget.o0
    public boolean f() {
        return this.f2742f != null;
    }

    @Override // androidx.appcompat.widget.o0
    public boolean g() {
        return this.f2737a.e0();
    }

    @Override // androidx.appcompat.widget.o0
    public Context getContext() {
        return this.f2737a.getContext();
    }

    @Override // androidx.appcompat.widget.o0
    public int getHeight() {
        return this.f2737a.getHeight();
    }

    @Override // androidx.appcompat.widget.o0
    public CharSequence getTitle() {
        return this.f2737a.U();
    }

    @Override // androidx.appcompat.widget.o0
    public int getVisibility() {
        return this.f2737a.getVisibility();
    }

    @Override // androidx.appcompat.widget.o0
    public void h(Menu menu, o.a aVar) {
        if (this.f2751o == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f2737a.getContext());
            this.f2751o = actionMenuPresenter;
            actionMenuPresenter.s(a.g.f95824j);
        }
        this.f2751o.j(aVar);
        this.f2737a.G0((androidx.appcompat.view.menu.h) menu, this.f2751o);
    }

    @Override // androidx.appcompat.widget.o0
    public void i(CharSequence charSequence) {
        if (this.f2745i) {
            return;
        }
        Y(charSequence);
    }

    @Override // androidx.appcompat.widget.o0
    public void j() {
        this.f2750n = true;
    }

    @Override // androidx.appcompat.widget.o0
    public void k(int i10) {
        A(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.o0
    public boolean l() {
        return this.f2743g != null;
    }

    @Override // androidx.appcompat.widget.o0
    public boolean m() {
        return this.f2737a.i0();
    }

    @Override // androidx.appcompat.widget.o0
    public boolean n() {
        return this.f2737a.d0();
    }

    @Override // androidx.appcompat.widget.o0
    public boolean o() {
        return this.f2737a.k0();
    }

    @Override // androidx.appcompat.widget.o0
    public void p(int i10) {
        View view;
        int i11 = this.f2738b ^ i10;
        this.f2738b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    Z();
                }
                a0();
            }
            if ((i11 & 3) != 0) {
                b0();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f2737a.W0(this.f2746j);
                    this.f2737a.R0(this.f2747k);
                } else {
                    this.f2737a.W0(null);
                    this.f2737a.R0(null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f2741e) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f2737a.addView(view);
            } else {
                this.f2737a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.o0
    public void q(CharSequence charSequence) {
        this.f2748l = charSequence;
        Z();
    }

    @Override // androidx.appcompat.widget.o0
    public int r() {
        return this.f2752p;
    }

    @Override // androidx.appcompat.widget.o0
    public void s(int i10) {
        View view;
        int i11 = this.f2752p;
        if (i10 != i11) {
            if (i11 == 1) {
                Spinner spinner = this.f2740d;
                if (spinner != null) {
                    ViewParent parent = spinner.getParent();
                    Toolbar toolbar = this.f2737a;
                    if (parent == toolbar) {
                        toolbar.removeView(this.f2740d);
                    }
                }
            } else if (i11 == 2 && (view = this.f2739c) != null) {
                ViewParent parent2 = view.getParent();
                Toolbar toolbar2 = this.f2737a;
                if (parent2 == toolbar2) {
                    toolbar2.removeView(this.f2739c);
                }
            }
            this.f2752p = i10;
            if (i10 != 0) {
                if (i10 == 1) {
                    X();
                    this.f2737a.addView(this.f2740d, 0);
                } else {
                    if (i10 != 2) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid navigation mode ", i10));
                    }
                    View view2 = this.f2739c;
                    if (view2 != null) {
                        this.f2737a.addView(view2, 0);
                        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f2739c.getLayoutParams();
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
                        layoutParams.f1542a = 8388691;
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.o0
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.o0
    public void setTitle(CharSequence charSequence) {
        this.f2745i = true;
        Y(charSequence);
    }

    @Override // androidx.appcompat.widget.o0
    public void setVisibility(int i10) {
        this.f2737a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.o0
    public int t() {
        Spinner spinner = this.f2740d;
        if (spinner != null) {
            return spinner.getSelectedItemPosition();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.o0
    public void u(int i10) {
        q(i10 == 0 ? null : getContext().getString(i10));
    }

    @Override // androidx.appcompat.widget.o0
    public void v() {
    }

    @Override // androidx.appcompat.widget.o0
    public int w() {
        Spinner spinner = this.f2740d;
        if (spinner != null) {
            return spinner.getCount();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.o0
    public void x(boolean z10) {
        this.f2737a.x0(z10);
    }

    @Override // androidx.appcompat.widget.o0
    public void y() {
        this.f2737a.g();
    }

    @Override // androidx.appcompat.widget.o0
    public View z() {
        return this.f2741e;
    }

    public d2(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f2752p = 0;
        this.f2753q = 0;
        this.f2737a = toolbar;
        this.f2746j = toolbar.U();
        this.f2747k = toolbar.S();
        this.f2745i = this.f2746j != null;
        this.f2744h = toolbar.N();
        w1 w1VarG = w1.G(toolbar.getContext(), null, a.m.f96103a, a.b.f95535f, 0);
        this.f2754r = w1VarG.h(a.m.f96243q);
        if (z10) {
            CharSequence charSequenceX = w1VarG.x(a.m.C);
            if (!TextUtils.isEmpty(charSequenceX)) {
                setTitle(charSequenceX);
            }
            CharSequence charSequenceX2 = w1VarG.x(a.m.A);
            if (!TextUtils.isEmpty(charSequenceX2)) {
                I(charSequenceX2);
            }
            Drawable drawableH = w1VarG.h(a.m.f96283v);
            if (drawableH != null) {
                A(drawableH);
            }
            Drawable drawableH2 = w1VarG.h(a.m.f96259s);
            if (drawableH2 != null) {
                setIcon(drawableH2);
            }
            if (this.f2744h == null && (drawable = this.f2754r) != null) {
                H(drawable);
            }
            p(w1VarG.o(a.m.f96202l, 0));
            int iU = w1VarG.u(a.m.f96193k, 0);
            if (iU != 0) {
                F(LayoutInflater.from(this.f2737a.getContext()).inflate(iU, (ViewGroup) this.f2737a, false));
                p(this.f2738b | 16);
            }
            int iQ = w1VarG.q(a.m.f96227o, 0);
            if (iQ > 0) {
                ViewGroup.LayoutParams layoutParams = this.f2737a.getLayoutParams();
                layoutParams.height = iQ;
                this.f2737a.setLayoutParams(layoutParams);
            }
            int iF = w1VarG.f(a.m.f96175i, -1);
            int iF2 = w1VarG.f(a.m.f96139e, -1);
            if (iF >= 0 || iF2 >= 0) {
                this.f2737a.B0(Math.max(iF, 0), Math.max(iF2, 0));
            }
            int iU2 = w1VarG.u(a.m.D, 0);
            if (iU2 != 0) {
                Toolbar toolbar2 = this.f2737a;
                toolbar2.c1(toolbar2.getContext(), iU2);
            }
            int iU3 = w1VarG.u(a.m.B, 0);
            if (iU3 != 0) {
                Toolbar toolbar3 = this.f2737a;
                toolbar3.S0(toolbar3.getContext(), iU3);
            }
            int iU4 = w1VarG.u(a.m.f96299x, 0);
            if (iU4 != 0) {
                this.f2737a.P0(iU4);
            }
        } else {
            this.f2738b = W();
        }
        w1VarG.I();
        O(i10);
        this.f2748l = this.f2737a.M();
        this.f2737a.M0(new a());
    }

    @Override // androidx.appcompat.widget.o0
    public void setIcon(Drawable drawable) {
        this.f2742f = drawable;
        b0();
    }
}