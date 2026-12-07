package com.google.android.material.navigation;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.p;
import androidx.core.util.s;
import androidx.core.view.accessibility.b0;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionSet;
import androidx.transition.c0;
import com.google.android.material.internal.a0;
import com.google.android.material.shape.r;
import d.a;
import java.util.HashSet;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public abstract class NavigationBarMenuView extends ViewGroup implements p {
    private static final int C2 = -1;
    private static final int[] D2 = {R.attr.state_checked};
    private static final int[] E2 = {-16842910};
    private static final int F2 = -1;
    private static final int G2 = 7;
    private boolean A;
    private boolean A2;
    private int B;
    private final Rect B2;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private r I;
    private boolean L;
    private ColorStateList M;
    private NavigationBarPresenter Q;
    private boolean Q1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final TransitionSet f79898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final View.OnClickListener f79899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private s.a<NavigationBarItemView> f79900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final SparseArray<View.OnTouchListener> f79901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private g[] f79904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f79905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f79906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private ColorStateList f79907j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.r
    private int f79908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f79909l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private final ColorStateList f79910m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @h1
    private int f79911n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @h1
    private int f79912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @h1
    private int f79913p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private f f79914p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f79915p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f79916p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @h1
    private int f79917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f79918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Drawable f79919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @q0
    private ColorStateList f79920t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f79921u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @o0
    private final SparseArray<com.google.android.material.badge.a> f79922v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f79923w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private int f79924w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f79925x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f79926x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f79927y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private MenuItem f79928y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f79929z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private int f79930z2;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            k kVarR = ((NavigationBarItemView) view).r();
            boolean zE = NavigationBarMenuView.this.f79914p0.e(kVarR, NavigationBarMenuView.this.Q, 0);
            if (kVarR == null || !kVarR.isCheckable()) {
                return;
            }
            if (!zE || kVarR.isChecked()) {
                NavigationBarMenuView.this.g0(kVarR);
            }
        }
    }

    public NavigationBarMenuView(@o0 Context context) {
        super(context);
        this.f79901d = new SparseArray<>();
        this.f79905h = -1;
        this.f79906i = -1;
        this.f79922v = new SparseArray<>();
        this.f79923w = -1;
        this.f79925x = -1;
        this.f79927y = -1;
        this.f79929z = -1;
        this.H = 49;
        this.L = false;
        this.f79916p2 = 1;
        this.f79924w2 = 0;
        this.f79928y2 = null;
        this.f79930z2 = 7;
        this.A2 = false;
        this.B2 = new Rect();
        this.f79910m = f(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.f79898a = null;
        } else {
            AutoTransition autoTransition = new AutoTransition();
            this.f79898a = autoTransition;
            autoTransition.k1(0);
            autoTransition.E(TextView.class, true);
            autoTransition.F0(com.google.android.material.resources.b.h(getContext(), a.c.Q9, getResources().getInteger(a.i.N)));
            autoTransition.H0(com.google.android.material.motion.k.g(getContext(), a.c.f104461da, com.google.android.material.animation.c.f77798b));
            autoTransition.T0(new a0());
        }
        this.f79899b = new a();
        setImportantForAccessibility(1);
    }

    private NavigationBarItemView Q() {
        s.a<NavigationBarItemView> aVar = this.f79900c;
        NavigationBarItemView navigationBarItemView = aVar != null ? (NavigationBarItemView) aVar.a() : null;
        return navigationBarItemView == null ? i(getContext()) : navigationBarItemView;
    }

    private void U0(int i10) {
        if (Z(i10)) {
            return;
        }
        throw new IllegalArgumentException(i10 + " is not a valid view id");
    }

    private boolean X() {
        f fVar;
        if (this.f79904g == null || (fVar = this.f79914p0) == null || fVar.g() != this.f79904g.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f79904g.length) {
                return true;
            }
            if ((this.f79914p0.b(i10) instanceof com.google.android.material.navigation.a) && !(this.f79904g[i10] instanceof NavigationBarDividerView)) {
                return false;
            }
            boolean z10 = this.f79914p0.b(i10).hasSubMenu() && !(this.f79904g[i10] instanceof NavigationBarSubheaderView);
            boolean z11 = (this.f79914p0.b(i10).hasSubMenu() || (this.f79904g[i10] instanceof NavigationBarItemView)) ? false : true;
            if (!(this.f79914p0.b(i10) instanceof com.google.android.material.navigation.a) && (z10 || z11)) {
                break;
            }
            i10++;
        }
        return false;
    }

    private boolean Z(int i10) {
        return i10 != -1;
    }

    private void a0() {
        g[] gVarArr = this.f79904g;
        if (gVarArr == null || this.f79900c == null) {
            return;
        }
        for (g gVar : gVarArr) {
            if (gVar instanceof NavigationBarItemView) {
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) gVar;
                this.f79900c.b(navigationBarItemView);
                navigationBarItemView.i();
            }
        }
    }

    private void c0() {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.f79914p0.g(); i10++) {
            hashSet.add(Integer.valueOf(this.f79914p0.b(i10).getItemId()));
        }
        for (int i11 = 0; i11 < this.f79922v.size(); i11++) {
            int iKeyAt = this.f79922v.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.f79922v.delete(iKeyAt);
            }
        }
    }

    private void f0(@o0 NavigationBarItemView navigationBarItemView) {
        com.google.android.material.badge.a aVar;
        int id2 = navigationBarItemView.getId();
        if (Z(id2) && (aVar = this.f79922v.get(id2)) != null) {
            navigationBarItemView.S(aVar);
        }
    }

    @q0
    private Drawable g() {
        if (this.I == null || this.M == null) {
            return null;
        }
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k(this.I);
        kVar.D0(this.M);
        return kVar;
    }

    private NavigationBarItemView h(int i10, k kVar, boolean z10, boolean z11) {
        this.Q.k(true);
        kVar.setCheckable(true);
        this.Q.k(false);
        NavigationBarItemView navigationBarItemViewQ = Q();
        navigationBarItemViewQ.o0(z10);
        navigationBarItemViewQ.i0(this.f79916p2);
        navigationBarItemViewQ.Y(this.f79907j);
        navigationBarItemViewQ.X(this.f79908k);
        navigationBarItemViewQ.u0(this.f79910m);
        navigationBarItemViewQ.s0(this.f79911n);
        navigationBarItemViewQ.p0(this.f79912o);
        navigationBarItemViewQ.V(this.f79913p);
        navigationBarItemViewQ.U(this.f79917q);
        navigationBarItemViewQ.q0(this.f79918r);
        navigationBarItemViewQ.u0(this.f79909l);
        int i11 = this.f79923w;
        if (i11 != -1) {
            navigationBarItemViewQ.e0(i11);
        }
        int i12 = this.f79925x;
        if (i12 != -1) {
            navigationBarItemViewQ.d0(i12);
        }
        navigationBarItemViewQ.n0(this.f79915p1);
        navigationBarItemViewQ.h0(this.Q1);
        int i13 = this.f79927y;
        if (i13 != -1) {
            navigationBarItemViewQ.N(i13);
        }
        int i14 = this.f79929z;
        if (i14 != -1) {
            navigationBarItemViewQ.W(i14);
        }
        navigationBarItemViewQ.R(this.B);
        navigationBarItemViewQ.M(this.C);
        navigationBarItemViewQ.L(this.D);
        navigationBarItemViewQ.I(this.E);
        navigationBarItemViewQ.O(this.F);
        navigationBarItemViewQ.b0(this.H);
        navigationBarItemViewQ.K(this.B2);
        navigationBarItemViewQ.J(this.G);
        navigationBarItemViewQ.G(g());
        navigationBarItemViewQ.Q(this.L);
        navigationBarItemViewQ.H(this.A);
        Drawable drawable = this.f79919s;
        if (drawable != null) {
            navigationBarItemViewQ.a0(drawable);
        } else {
            navigationBarItemViewQ.Z(this.f79921u);
        }
        navigationBarItemViewQ.g0(this.f79920t);
        navigationBarItemViewQ.k0(this.f79902e);
        navigationBarItemViewQ.c0(this.f79903f);
        navigationBarItemViewQ.h(z11);
        navigationBarItemViewQ.a(this.f79926x2);
        navigationBarItemViewQ.n(kVar, 0);
        navigationBarItemViewQ.f0(i10);
        int itemId = kVar.getItemId();
        navigationBarItemViewQ.setOnTouchListener(this.f79901d.get(itemId));
        navigationBarItemViewQ.setOnClickListener(this.f79899b);
        int i15 = this.f79905h;
        if (i15 != 0 && itemId == i15) {
            this.f79906i = i10;
        }
        f0(navigationBarItemViewQ);
        return navigationBarItemViewQ;
    }

    private int n() {
        return Math.min(this.f79930z2, this.f79914p0.d());
    }

    @q0
    public r A() {
        return this.I;
    }

    public void A0(int i10) {
        this.H = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).b0(i10);
                }
            }
        }
    }

    @u0
    public int B() {
        return this.B;
    }

    public void B0(int i10) {
        this.f79903f = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).c0(i10);
                }
            }
        }
    }

    @q0
    public Drawable C() {
        g[] gVarArr = this.f79904g;
        if (gVarArr != null && gVarArr.length > 0) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    return ((NavigationBarItemView) gVar).getBackground();
                }
            }
        }
        return this.f79919s;
    }

    public void C0(@androidx.annotation.r int i10) {
        this.f79908k = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).X(i10);
                }
            }
        }
    }

    @Deprecated
    public int D() {
        return this.f79921u;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void D0(int i10, @q0 View.OnTouchListener onTouchListener) {
        if (onTouchListener == null) {
            this.f79901d.remove(i10);
        } else {
            this.f79901d.put(i10, onTouchListener);
        }
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if ((gVar instanceof NavigationBarItemView) && gVar.r() != null && gVar.r().getItemId() == i10) {
                    ((NavigationBarItemView) gVar).setOnTouchListener(onTouchListener);
                }
            }
        }
    }

    public int E() {
        return this.H;
    }

    public void E0(@u0 int i10) {
        this.f79925x = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).d0(this.f79925x);
                }
            }
        }
    }

    public int F() {
        return this.f79903f;
    }

    public void F0(@u0 int i10) {
        this.f79923w = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).e0(i10);
                }
            }
        }
    }

    @androidx.annotation.r
    public int G() {
        return this.f79908k;
    }

    public void G0(@q0 ColorStateList colorStateList) {
        this.f79920t = colorStateList;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).g0(colorStateList);
                }
            }
        }
    }

    @u0
    public int H() {
        return this.f79925x;
    }

    public void H0(@h1 int i10) {
        this.f79912o = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).p0(i10);
                }
            }
        }
    }

    @u0
    public int I() {
        return this.f79923w;
    }

    public void I0(boolean z10) {
        this.f79918r = z10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).q0(z10);
                }
            }
        }
    }

    @q0
    public ColorStateList J() {
        return this.f79920t;
    }

    public void J0(@h1 int i10) {
        this.f79911n = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).s0(i10);
                }
            }
        }
    }

    @h1
    public int K() {
        return this.f79912o;
    }

    public void K0(@q0 ColorStateList colorStateList) {
        this.f79909l = colorStateList;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).u0(colorStateList);
                }
            }
        }
    }

    @h1
    public int L() {
        return this.f79911n;
    }

    public void L0(boolean z10) {
        this.Q1 = z10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).h0(z10);
                }
            }
        }
    }

    @q0
    public ColorStateList M() {
        return this.f79909l;
    }

    public void M0(int i10) {
        this.f79916p2 = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).i0(i10);
                }
            }
        }
    }

    public int N() {
        return this.f79916p2;
    }

    public void N0(int i10) {
        this.f79902e = i10;
    }

    public int O() {
        return this.f79902e;
    }

    public void O0(boolean z10) {
        this.f79915p1 = z10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).n0(z10);
                }
            }
        }
    }

    @q0
    protected f P() {
        return this.f79914p0;
    }

    public void P0(@o0 NavigationBarPresenter navigationBarPresenter) {
        this.Q = navigationBarPresenter;
    }

    public void Q0(boolean z10) {
        if (this.A2 == z10) {
            return;
        }
        this.A2 = z10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarDividerView) {
                    ((NavigationBarDividerView) gVar).c(z10);
                }
            }
        }
    }

    com.google.android.material.badge.a R(int i10) {
        U0(i10);
        com.google.android.material.badge.a aVarG = this.f79922v.get(i10);
        if (aVarG == null) {
            aVarG = com.google.android.material.badge.a.g(getContext());
            this.f79922v.put(i10, aVarG);
        }
        NavigationBarItemView navigationBarItemViewJ = j(i10);
        if (navigationBarItemViewJ != null) {
            navigationBarItemViewJ.S(aVarG);
        }
        return aVarG;
    }

    void R0(int i10) {
        int iG = this.f79914p0.g();
        for (int i11 = 0; i11 < iG; i11++) {
            MenuItem menuItemB = this.f79914p0.b(i11);
            if (i10 == menuItemB.getItemId()) {
                this.f79905h = i10;
                this.f79906i = i11;
                g0(menuItemB);
                return;
            }
        }
    }

    public boolean S() {
        return this.Q1;
    }

    public void S0(int i10) {
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).A0(i10);
                }
            }
        }
    }

    public int T() {
        return this.f79905h;
    }

    public void T0() {
        TransitionSet transitionSet;
        if (this.f79914p0 == null || this.f79904g == null) {
            return;
        }
        this.Q.k(true);
        this.f79914p0.f();
        this.Q.k(false);
        if (!X()) {
            e();
            return;
        }
        int i10 = this.f79905h;
        int iG = this.f79914p0.g();
        for (int i11 = 0; i11 < iG; i11++) {
            MenuItem menuItemB = this.f79914p0.b(i11);
            if (menuItemB.isChecked()) {
                g0(menuItemB);
                this.f79905h = menuItemB.getItemId();
                this.f79906i = i11;
            }
        }
        if (i10 != this.f79905h && (transitionSet = this.f79898a) != null) {
            c0.b(this, transitionSet);
        }
        boolean zY = Y(this.f79902e, o());
        for (int i12 = 0; i12 < iG; i12++) {
            this.Q.k(true);
            this.f79904g[i12].a(this.f79926x2);
            g gVar = this.f79904g[i12];
            if (gVar instanceof NavigationBarItemView) {
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) gVar;
                navigationBarItemView.k0(this.f79902e);
                navigationBarItemView.c0(this.f79903f);
                navigationBarItemView.b0(this.H);
                navigationBarItemView.o0(zY);
            }
            if (this.f79914p0.b(i12) instanceof k) {
                this.f79904g[i12].n((k) this.f79914p0.b(i12), 0);
            }
            this.Q.k(false);
        }
    }

    protected int U() {
        return this.f79906i;
    }

    public boolean V() {
        return this.f79926x2;
    }

    protected boolean W() {
        return this.L;
    }

    protected boolean Y(int i10, int i11) {
        return i10 == -1 ? i11 > 3 : i10 == 0;
    }

    void b0(int i10) {
        U0(i10);
        NavigationBarItemView navigationBarItemViewJ = j(i10);
        if (navigationBarItemViewJ != null) {
            navigationBarItemViewJ.F();
        }
        this.f79922v.put(i10, null);
    }

    @Override // androidx.appcompat.view.menu.p
    public void c(@o0 androidx.appcompat.view.menu.h hVar) {
        this.f79914p0 = new f(hVar);
    }

    @Override // androidx.appcompat.view.menu.p
    public int d() {
        return 0;
    }

    void d0(SparseArray<com.google.android.material.badge.a> sparseArray) {
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            if (this.f79922v.indexOfKey(iKeyAt) < 0) {
                this.f79922v.append(iKeyAt, sparseArray.get(iKeyAt));
            }
        }
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    NavigationBarItemView navigationBarItemView = (NavigationBarItemView) gVar;
                    com.google.android.material.badge.a aVar = this.f79922v.get(navigationBarItemView.getId());
                    if (aVar != null) {
                        navigationBarItemView.S(aVar);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public void e() {
        View viewH;
        removeAllViews();
        a0();
        this.Q.k(true);
        this.f79914p0.f();
        this.Q.k(false);
        int iA = this.f79914p0.a();
        if (iA == 0) {
            this.f79905h = 0;
            this.f79906i = 0;
            this.f79904g = null;
            this.f79900c = null;
            return;
        }
        if (this.f79900c == null || this.f79924w2 != iA) {
            this.f79924w2 = iA;
            this.f79900c = new s.c(iA);
        }
        c0();
        int iG = this.f79914p0.g();
        this.f79904g = new g[iG];
        boolean zY = Y(this.f79902e, o());
        int size = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iG; i11++) {
            MenuItem menuItemB = this.f79914p0.b(i11);
            boolean z10 = menuItemB instanceof com.google.android.material.navigation.a;
            if (z10) {
                NavigationBarDividerView navigationBarDividerView = new NavigationBarDividerView(getContext());
                navigationBarDividerView.h(true);
                navigationBarDividerView.c(this.A2);
                viewH = navigationBarDividerView;
            } else if (menuItemB.hasSubMenu()) {
                if (size > 0) {
                    throw new IllegalArgumentException("Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar.");
                }
                NavigationBarSubheaderView navigationBarSubheaderView = new NavigationBarSubheaderView(getContext());
                int i12 = this.f79917q;
                if (i12 == 0) {
                    i12 = this.f79912o;
                }
                navigationBarSubheaderView.c(i12);
                navigationBarSubheaderView.d(this.f79909l);
                navigationBarSubheaderView.h(true);
                navigationBarSubheaderView.n((k) menuItemB, 0);
                size = menuItemB.getSubMenu().size();
                viewH = navigationBarSubheaderView;
            } else if (size > 0) {
                size--;
                viewH = h(i11, (k) menuItemB, zY, true);
            } else {
                k kVar = (k) menuItemB;
                boolean z11 = i10 >= this.f79930z2;
                i10++;
                viewH = h(i11, kVar, zY, z11);
            }
            if (!z10 && menuItemB.isCheckable() && this.f79906i == -1) {
                this.f79906i = i11;
            }
            this.f79904g[i11] = viewH;
            addView(viewH);
        }
        int iMin = Math.min(iG - 1, this.f79906i);
        this.f79906i = iMin;
        g0(this.f79904g[iMin].r());
    }

    public void e0(@u0 int i10) {
        this.f79927y = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).N(i10);
                }
            }
        }
    }

    @q0
    public ColorStateList f(int i10) {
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
        int[] iArr = E2;
        return new ColorStateList(new int[][]{iArr, D2, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    public void g0(@o0 MenuItem menuItem) {
        if (this.f79928y2 == menuItem || !menuItem.isCheckable()) {
            return;
        }
        MenuItem menuItem2 = this.f79928y2;
        if (menuItem2 != null && menuItem2.isChecked()) {
            this.f79928y2.setChecked(false);
        }
        menuItem.setChecked(true);
        this.f79928y2 = menuItem;
    }

    public void h0(int i10) {
        this.f79930z2 = i10;
    }

    @o0
    protected abstract NavigationBarItemView i(@o0 Context context);

    public void i0(boolean z10) {
        this.f79926x2 = z10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                gVar.a(z10);
            }
        }
    }

    @q0
    public NavigationBarItemView j(int i10) {
        U0(i10);
        g[] gVarArr = this.f79904g;
        if (gVarArr == null) {
            return null;
        }
        for (g gVar : gVarArr) {
            if (gVar instanceof NavigationBarItemView) {
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) gVar;
                if (navigationBarItemView.getId() == i10) {
                    return navigationBarItemView;
                }
            }
        }
        return null;
    }

    public void j0(@h1 int i10) {
        this.f79917q = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).U(i10);
                }
            }
        }
    }

    @u0
    public int k() {
        return this.f79927y;
    }

    public void k0(@h1 int i10) {
        this.f79913p = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).V(i10);
                }
            }
        }
    }

    @q0
    public com.google.android.material.badge.a l(int i10) {
        return this.f79922v.get(i10);
    }

    public void l0(@u0 int i10) {
        this.f79929z = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).W(i10);
                }
            }
        }
    }

    SparseArray<com.google.android.material.badge.a> m() {
        return this.f79922v;
    }

    public void m0(@q0 ColorStateList colorStateList) {
        this.f79907j = colorStateList;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).Y(colorStateList);
                }
            }
        }
    }

    public void n0(@q0 ColorStateList colorStateList) {
        this.M = colorStateList;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).G(g());
                }
            }
        }
    }

    public int o() {
        return this.f79926x2 ? this.f79914p0.c() : n();
    }

    public void o0(boolean z10) {
        this.A = z10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).H(z10);
                }
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        b0.t2(accessibilityNodeInfo).m1(b0.f.h(1, o(), false, 1));
    }

    @h1
    public int p() {
        return this.f79917q;
    }

    public void p0(@u0 int i10) {
        this.E = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).I(i10);
                }
            }
        }
    }

    @h1
    public int q() {
        return this.f79913p;
    }

    public void q0(@u0 int i10) {
        this.G = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).J(i10);
                }
            }
        }
    }

    @u0
    public int r() {
        return this.f79929z;
    }

    public void r0(int i10, int i11, int i12, int i13) {
        Rect rect = this.B2;
        rect.left = i10;
        rect.top = i11;
        rect.right = i12;
        rect.bottom = i13;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).K(this.B2);
                }
            }
        }
    }

    @q0
    public ColorStateList s() {
        return this.f79907j;
    }

    public void s0(@u0 int i10) {
        this.D = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).L(i10);
                }
            }
        }
    }

    @q0
    public ColorStateList t() {
        return this.M;
    }

    public void t0(@u0 int i10) {
        this.C = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).M(i10);
                }
            }
        }
    }

    public boolean u() {
        return this.A;
    }

    public void u0(@u0 int i10) {
        this.F = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).O(i10);
                }
            }
        }
    }

    @u0
    public int v() {
        return this.E;
    }

    protected void v0(boolean z10) {
        this.L = z10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).Q(z10);
                }
            }
        }
    }

    @u0
    public int w() {
        return this.G;
    }

    public void w0(@q0 r rVar) {
        this.I = rVar;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).G(g());
                }
            }
        }
    }

    @u0
    public int x() {
        return this.D;
    }

    public void x0(@u0 int i10) {
        this.B = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).R(i10);
                }
            }
        }
    }

    @u0
    public int y() {
        return this.C;
    }

    public void y0(@q0 Drawable drawable) {
        this.f79919s = drawable;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).a0(drawable);
                }
            }
        }
    }

    @u0
    public int z() {
        return this.F;
    }

    public void z0(int i10) {
        this.f79921u = i10;
        g[] gVarArr = this.f79904g;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).Z(i10);
                }
            }
        }
    }
}