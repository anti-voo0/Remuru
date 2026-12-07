package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.SpinnerAdapter;
import androidx.annotation.c1;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o0;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.core.view.y1;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w0;
import d.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: WindowDecorActionBar.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class a0 extends ActionBar implements ActionBarOverlayLayout.d {
    private static final String N = "WindowDecorActionBar";
    private static final Interpolator O = new AccelerateInterpolator();
    private static final Interpolator P = new DecelerateInterpolator();
    private static final int Q = -1;
    private static final long R = 100;
    private static final long S = 200;
    private boolean A;
    boolean D;
    boolean E;
    private boolean F;
    androidx.appcompat.view.i H;
    private boolean I;
    boolean J;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Context f1710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f1711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Activity f1712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ActionBarOverlayLayout f1713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ActionBarContainer f1714m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    o0 f1715n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ActionBarContextView f1716o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f1717p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ScrollingTabContainerView f1718q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f1720s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1722u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    d f1723v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    androidx.appcompat.view.b f1724w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    b.a f1725x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f1726y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ArrayList<e> f1719r = new ArrayList<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1721t = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ArrayList<ActionBar.c> f1727z = new ArrayList<>();
    private int B = 0;
    boolean C = true;
    private boolean G = true;
    final m2 K = new a();
    final m2 L = new b();
    final o2 M = new c();

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class a extends n2 {
        a() {
        }

        @Override // androidx.core.view.n2, androidx.core.view.m2
        public void b(View view) {
            View view2;
            a0 a0Var = a0.this;
            if (a0Var.C && (view2 = a0Var.f1717p) != null) {
                view2.setTranslationY(0.0f);
                a0.this.f1714m.setTranslationY(0.0f);
            }
            a0.this.f1714m.setVisibility(8);
            a0.this.f1714m.h(false);
            a0 a0Var2 = a0.this;
            a0Var2.H = null;
            a0Var2.H0();
            ActionBarOverlayLayout actionBarOverlayLayout = a0.this.f1713l;
            if (actionBarOverlayLayout != null) {
                y1.C1(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class b extends n2 {
        b() {
        }

        @Override // androidx.core.view.n2, androidx.core.view.m2
        public void b(View view) {
            a0 a0Var = a0.this;
            a0Var.H = null;
            a0Var.f1714m.requestLayout();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class c implements o2 {
        c() {
        }

        @Override // androidx.core.view.o2
        public void a(View view) {
            ((View) a0.this.f1714m.getParent()).invalidate();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public class d extends androidx.appcompat.view.b implements h.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f1731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.h f1732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b.a f1733e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<View> f1734f;

        public d(Context context, b.a aVar) {
            this.f1731c = context;
            this.f1733e = aVar;
            androidx.appcompat.view.menu.h hVar = new androidx.appcompat.view.menu.h(context);
            hVar.a0(1);
            this.f1732d = hVar;
            hVar.Y(this);
        }

        @Override // androidx.appcompat.view.menu.h.a
        public boolean a(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, @androidx.annotation.o0 MenuItem menuItem) {
            b.a aVar = this.f1733e;
            if (aVar != null) {
                return aVar.b(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.h.a
        public void b(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar) {
            if (this.f1733e == null) {
                return;
            }
            k();
            a0.this.f1716o.r();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            a0 a0Var = a0.this;
            if (a0Var.f1723v != this) {
                return;
            }
            if (a0.F0(a0Var.D, a0Var.E, false)) {
                this.f1733e.d(this);
            } else {
                a0 a0Var2 = a0.this;
                a0Var2.f1724w = this;
                a0Var2.f1725x = this.f1733e;
            }
            this.f1733e = null;
            a0.this.E0(false);
            a0.this.f1716o.s();
            a0 a0Var3 = a0.this;
            a0Var3.f1713l.P(a0Var3.J);
            a0.this.f1723v = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference<View> weakReference = this.f1734f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f1732d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.h(this.f1731c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return a0.this.f1716o.t();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return a0.this.f1716o.u();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (a0.this.f1723v != this) {
                return;
            }
            this.f1732d.n0();
            try {
                this.f1733e.c(this, this.f1732d);
            } finally {
                this.f1732d.m0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return a0.this.f1716o.x();
        }

        @Override // androidx.appcompat.view.b
        public void n(View view) {
            a0.this.f1716o.z(view);
            this.f1734f = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.b
        public void o(int i10) {
            p(a0.this.f1710i.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void p(CharSequence charSequence) {
            a0.this.f1716o.A(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void r(int i10) {
            s(a0.this.f1710i.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void s(CharSequence charSequence) {
            a0.this.f1716o.B(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void t(boolean z10) {
            super.t(z10);
            a0.this.f1716o.C(z10);
        }

        public boolean u() {
            this.f1732d.n0();
            try {
                return this.f1733e.a(this, this.f1732d);
            } finally {
                this.f1732d.m0();
            }
        }

        public void v(androidx.appcompat.view.menu.h hVar, boolean z10) {
        }

        public void w(androidx.appcompat.view.menu.t tVar) {
        }

        public boolean x(androidx.appcompat.view.menu.t tVar) {
            if (this.f1733e == null) {
                return false;
            }
            if (!tVar.hasVisibleItems()) {
                return true;
            }
            new androidx.appcompat.view.menu.n(a0.this.A(), tVar).l();
            return true;
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public class e extends ActionBar.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ActionBar.f f1736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f1737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Drawable f1738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f1739e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CharSequence f1740f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f1741g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private View f1742h;

        public e() {
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public CharSequence a() {
            return this.f1740f;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public View b() {
            return this.f1742h;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public Drawable c() {
            return this.f1738d;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public int d() {
            return this.f1741g;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public Object e() {
            return this.f1737c;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public CharSequence f() {
            return this.f1739e;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public void g() {
            a0.this.S(this);
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e h(int i10) {
            return i(a0.this.f1710i.getResources().getText(i10));
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e i(CharSequence charSequence) {
            this.f1740f = charSequence;
            int i10 = this.f1741g;
            if (i10 >= 0) {
                a0.this.f1718q.p(i10);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e j(int i10) {
            return k(LayoutInflater.from(a0.this.A()).inflate(i10, (ViewGroup) null));
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e k(View view) {
            this.f1742h = view;
            int i10 = this.f1741g;
            if (i10 >= 0) {
                a0.this.f1718q.p(i10);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e l(int i10) {
            return m(e.a.b(a0.this.f1710i, i10));
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e m(Drawable drawable) {
            this.f1738d = drawable;
            int i10 = this.f1741g;
            if (i10 >= 0) {
                a0.this.f1718q.p(i10);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e n(ActionBar.f fVar) {
            this.f1736b = fVar;
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e o(Object obj) {
            this.f1737c = obj;
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e p(int i10) {
            return q(a0.this.f1710i.getResources().getText(i10));
        }

        @Override // androidx.appcompat.app.ActionBar.e
        public ActionBar.e q(CharSequence charSequence) {
            this.f1739e = charSequence;
            int i10 = this.f1741g;
            if (i10 >= 0) {
                a0.this.f1718q.p(i10);
            }
            return this;
        }

        public ActionBar.f r() {
            return this.f1736b;
        }

        public void s(int i10) {
            this.f1741g = i10;
        }
    }

    public a0(Activity activity, boolean z10) {
        this.f1712k = activity;
        View decorView = activity.getWindow().getDecorView();
        Q0(decorView);
        if (z10) {
            return;
        }
        this.f1717p = decorView.findViewById(R.id.content);
    }

    static boolean F0(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    private void G0() {
        if (this.f1720s != null) {
            S(null);
        }
        this.f1719r.clear();
        ScrollingTabContainerView scrollingTabContainerView = this.f1718q;
        if (scrollingTabContainerView != null) {
            scrollingTabContainerView.k();
        }
        this.f1721t = -1;
    }

    private void I0(ActionBar.e eVar, int i10) {
        e eVar2 = (e) eVar;
        if (eVar2.r() == null) {
            throw new IllegalStateException("Action Bar Tab must have a Callback");
        }
        eVar2.s(i10);
        this.f1719r.add(i10, eVar2);
        int size = this.f1719r.size();
        while (true) {
            i10++;
            if (i10 >= size) {
                return;
            } else {
                this.f1719r.get(i10).s(i10);
            }
        }
    }

    private void L0() {
        if (this.f1718q != null) {
            return;
        }
        ScrollingTabContainerView scrollingTabContainerView = new ScrollingTabContainerView(this.f1710i);
        if (this.A) {
            scrollingTabContainerView.setVisibility(0);
            this.f1715n.P(scrollingTabContainerView);
        } else {
            if (u() == 2) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f1713l;
                if (actionBarOverlayLayout != null) {
                    y1.C1(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
            this.f1714m.g(scrollingTabContainerView);
        }
        this.f1718q = scrollingTabContainerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private o0 M0(View view) {
        if (view instanceof o0) {
            return (o0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).c0();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of ".concat(view != 0 ? view.getClass().getSimpleName() : "null"));
    }

    private void P0() {
        if (this.F) {
            this.F = false;
            U0(false);
        }
    }

    private void Q0(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(a.g.f95852x);
        this.f1713l = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.N(this);
        }
        this.f1715n = M0(view.findViewById(a.g.f95806a));
        this.f1716o = (ActionBarContextView) view.findViewById(a.g.f95820h);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(a.g.f95810c);
        this.f1714m = actionBarContainer;
        o0 o0Var = this.f1715n;
        if (o0Var == null || this.f1716o == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.f1710i = o0Var.getContext();
        boolean z10 = (this.f1715n.E() & 4) != 0;
        if (z10) {
            this.f1722u = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f1710i);
        m0(aVarB.a() || z10);
        R0(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f1710i.obtainStyledAttributes(null, a.m.f96103a, a.b.f95535f, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(a.m.f96235p, false)) {
            h0(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.m.f96219n, 0);
        if (dimensionPixelSize != 0) {
            f0(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void R0(boolean z10) {
        this.A = z10;
        if (z10) {
            this.f1714m.g(null);
            this.f1715n.P(this.f1718q);
        } else {
            this.f1715n.P(null);
            this.f1714m.g(this.f1718q);
        }
        boolean z11 = u() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f1718q;
        if (scrollingTabContainerView != null) {
            if (z11) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f1713l;
                if (actionBarOverlayLayout != null) {
                    y1.C1(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f1715n.x(!this.A && z11);
        this.f1713l.O(!this.A && z11);
    }

    private boolean S0() {
        return this.f1714m.isLaidOut();
    }

    private void T0() {
        if (this.F) {
            return;
        }
        this.F = true;
        U0(false);
    }

    private void U0(boolean z10) {
        if (F0(this.D, this.E, this.F)) {
            if (this.G) {
                return;
            }
            this.G = true;
            K0(z10);
            return;
        }
        if (this.G) {
            this.G = false;
            J0(z10);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context A() {
        if (this.f1711j == null) {
            TypedValue typedValue = new TypedValue();
            this.f1710i.getTheme().resolveAttribute(a.b.f95565k, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f1711j = new ContextThemeWrapper(this.f1710i, i10);
            } else {
                this.f1711j = this.f1710i;
            }
        }
        return this.f1711j;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void A0(CharSequence charSequence) {
        this.f1715n.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public CharSequence B() {
        return this.f1715n.getTitle();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void B0(CharSequence charSequence) {
        this.f1715n.i(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void C() {
        if (this.D) {
            return;
        }
        this.D = true;
        U0(false);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void C0() {
        if (this.D) {
            this.D = false;
            U0(false);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public androidx.appcompat.view.b D0(b.a aVar) {
        d dVar = this.f1723v;
        if (dVar != null) {
            dVar.c();
        }
        this.f1713l.P(false);
        this.f1716o.y();
        d dVar2 = new d(this.f1716o.getContext(), aVar);
        if (!dVar2.u()) {
            return null;
        }
        this.f1723v = dVar2;
        dVar2.k();
        this.f1716o.v(dVar2);
        E0(true);
        return dVar2;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean E() {
        return this.f1713l.G();
    }

    public void E0(boolean z10) {
        l2 l2VarL;
        l2 l2VarQ;
        if (z10) {
            T0();
        } else {
            P0();
        }
        if (!this.f1714m.isLaidOut()) {
            if (z10) {
                this.f1715n.setVisibility(4);
                this.f1716o.setVisibility(0);
                return;
            } else {
                this.f1715n.setVisibility(0);
                this.f1716o.setVisibility(8);
                return;
            }
        }
        if (z10) {
            l2VarQ = this.f1715n.L(4, R);
            l2VarL = this.f1716o.q(0, S);
        } else {
            l2VarL = this.f1715n.L(0, S);
            l2VarQ = this.f1716o.q(8, R);
        }
        androidx.appcompat.view.i iVar = new androidx.appcompat.view.i();
        iVar.d(l2VarQ, l2VarL);
        iVar.h();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean F() {
        int iR = r();
        if (this.G) {
            return iR == 0 || s() < iR;
        }
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean G() {
        o0 o0Var = this.f1715n;
        return o0Var != null && o0Var.o();
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionBar.e H() {
        return new e();
    }

    void H0() {
        b.a aVar = this.f1725x;
        if (aVar != null) {
            aVar.d(this.f1724w);
            this.f1724w = null;
            this.f1725x = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void I(Configuration configuration) {
        R0(androidx.appcompat.view.a.b(this.f1710i).g());
    }

    public void J0(boolean z10) {
        View view;
        androidx.appcompat.view.i iVar = this.H;
        if (iVar != null) {
            iVar.a();
        }
        if (this.B != 0 || (!this.I && !z10)) {
            this.K.b(null);
            return;
        }
        this.f1714m.setAlpha(1.0f);
        this.f1714m.h(true);
        androidx.appcompat.view.i iVar2 = new androidx.appcompat.view.i();
        float f10 = -this.f1714m.getHeight();
        if (z10) {
            this.f1714m.getLocationInWindow(new int[]{0, 0});
            f10 -= r5[1];
        }
        l2 l2VarH = y1.h(this.f1714m);
        l2VarH.A(f10);
        l2VarH.w(this.M);
        iVar2.c(l2VarH);
        if (this.C && (view = this.f1717p) != null) {
            l2 l2VarH2 = y1.h(view);
            l2VarH2.A(f10);
            iVar2.c(l2VarH2);
        }
        iVar2.f(O);
        iVar2.e(250L);
        iVar2.g(this.K);
        this.H = iVar2;
        iVar2.h();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean K(int i10, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f1723v;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i10, keyEvent, 0);
    }

    public void K0(boolean z10) {
        View view;
        View view2;
        androidx.appcompat.view.i iVar = this.H;
        if (iVar != null) {
            iVar.a();
        }
        this.f1714m.setVisibility(0);
        if (this.B == 0 && (this.I || z10)) {
            this.f1714m.setTranslationY(0.0f);
            float f10 = -this.f1714m.getHeight();
            if (z10) {
                this.f1714m.getLocationInWindow(new int[]{0, 0});
                f10 -= r5[1];
            }
            this.f1714m.setTranslationY(f10);
            androidx.appcompat.view.i iVar2 = new androidx.appcompat.view.i();
            l2 l2VarH = y1.h(this.f1714m);
            l2VarH.A(0.0f);
            l2VarH.w(this.M);
            iVar2.c(l2VarH);
            if (this.C && (view2 = this.f1717p) != null) {
                view2.setTranslationY(f10);
                l2 l2VarH2 = y1.h(this.f1717p);
                l2VarH2.A(0.0f);
                iVar2.c(l2VarH2);
            }
            iVar2.f(P);
            iVar2.e(250L);
            iVar2.g(this.L);
            this.H = iVar2;
            iVar2.h();
        } else {
            this.f1714m.setAlpha(1.0f);
            this.f1714m.setTranslationY(0.0f);
            if (this.C && (view = this.f1717p) != null) {
                view.setTranslationY(0.0f);
            }
            this.L.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1713l;
        if (actionBarOverlayLayout != null) {
            y1.C1(actionBarOverlayLayout);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void N() {
        G0();
    }

    public boolean N0() {
        return this.f1715n.f();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void O(ActionBar.c cVar) {
        this.f1727z.remove(cVar);
    }

    public boolean O0() {
        return this.f1715n.l();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void P(ActionBar.e eVar) {
        Q(eVar.d());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void Q(int i10) {
        if (this.f1718q == null) {
            return;
        }
        e eVar = this.f1720s;
        int iD = eVar != null ? eVar.d() : this.f1721t;
        this.f1718q.l(i10);
        e eVarRemove = this.f1719r.remove(i10);
        if (eVarRemove != null) {
            eVarRemove.s(-1);
        }
        int size = this.f1719r.size();
        for (int i11 = i10; i11 < size; i11++) {
            this.f1719r.get(i11).s(i11);
        }
        if (iD == i10) {
            S(this.f1719r.isEmpty() ? null : this.f1719r.get(Math.max(0, i10 - 1)));
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean R() {
        ViewGroup viewGroupM = this.f1715n.M();
        if (viewGroupM == null || viewGroupM.hasFocus()) {
            return false;
        }
        viewGroupM.requestFocus();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void S(ActionBar.e eVar) {
        w0 w0VarW;
        if (u() != 2) {
            this.f1721t = eVar != null ? eVar.d() : -1;
            return;
        }
        if (!(this.f1712k instanceof FragmentActivity) || this.f1715n.M().isInEditMode()) {
            w0VarW = null;
        } else {
            w0VarW = ((FragmentActivity) this.f1712k).getSupportFragmentManager().w();
            w0VarW.w();
        }
        e eVar2 = this.f1720s;
        if (eVar2 != eVar) {
            this.f1718q.o(eVar != null ? eVar.d() : -1);
            e eVar3 = this.f1720s;
            if (eVar3 != null) {
                eVar3.r().c(this.f1720s, w0VarW);
            }
            e eVar4 = (e) eVar;
            this.f1720s = eVar4;
            if (eVar4 != null) {
                eVar4.r().a(this.f1720s, w0VarW);
            }
        } else if (eVar2 != null) {
            eVar2.r().b(this.f1720s, w0VarW);
            this.f1718q.c(eVar.d());
        }
        if (w0VarW == null || w0VarW.A()) {
            return;
        }
        w0VarW.q();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void T(Drawable drawable) {
        this.f1714m.d(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void U(int i10) {
        V(LayoutInflater.from(A()).inflate(i10, this.f1715n.M(), false));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void V(View view) {
        this.f1715n.F(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void W(View view, ActionBar.LayoutParams layoutParams) {
        view.setLayoutParams(layoutParams);
        this.f1715n.F(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void X(boolean z10) {
        if (this.f1722u) {
            return;
        }
        Y(z10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void Y(boolean z10) {
        a0(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void Z(int i10) {
        if ((i10 & 4) != 0) {
            this.f1722u = true;
        }
        this.f1715n.p(i10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.E) {
            this.E = false;
            U0(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a0(int i10, int i11) {
        int iE = this.f1715n.E();
        if ((i11 & 4) != 0) {
            this.f1722u = true;
        }
        this.f1715n.p((i10 & i11) | ((~i11) & iE));
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void b0(boolean z10) {
        a0(z10 ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c() {
        if (this.E) {
            return;
        }
        this.E = true;
        U0(true);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void c0(boolean z10) {
        a0(z10 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        androidx.appcompat.view.i iVar = this.H;
        if (iVar != null) {
            iVar.a();
            this.H = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void d0(boolean z10) {
        a0(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e(int i10) {
        this.B = i10;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void e0(boolean z10) {
        a0(z10 ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f(boolean z10) {
        this.C = z10;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void f0(float f10) {
        y1.W1(this.f1714m, f10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void g(ActionBar.c cVar) {
        this.f1727z.add(cVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void g0(int i10) {
        if (i10 != 0 && !this.f1713l.H()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset");
        }
        this.f1713l.M(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(ActionBar.e eVar) {
        k(eVar, this.f1719r.isEmpty());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h0(boolean z10) {
        if (z10 && !this.f1713l.H()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.J = z10;
        this.f1713l.P(z10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void i(ActionBar.e eVar, int i10) {
        j(eVar, i10, this.f1719r.isEmpty());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void i0(int i10) {
        this.f1715n.u(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void j(ActionBar.e eVar, int i10, boolean z10) {
        L0();
        this.f1718q.a(eVar, i10, z10);
        I0(eVar, i10);
        if (z10) {
            S(eVar);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void j0(CharSequence charSequence) {
        this.f1715n.q(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void k(ActionBar.e eVar, boolean z10) {
        L0();
        this.f1718q.b(eVar, z10);
        I0(eVar, this.f1719r.size());
        if (z10) {
            S(eVar);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void k0(int i10) {
        this.f1715n.R(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l0(Drawable drawable) {
        this.f1715n.H(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean m() {
        o0 o0Var = this.f1715n;
        if (o0Var == null || !o0Var.n()) {
            return false;
        }
        this.f1715n.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void m0(boolean z10) {
        this.f1715n.getClass();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void n(boolean z10) {
        if (z10 == this.f1726y) {
            return;
        }
        this.f1726y = z10;
        int size = this.f1727z.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f1727z.get(i10).a(z10);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void n0(int i10) {
        this.f1715n.setIcon(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public View o() {
        return this.f1715n.z();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void o0(Drawable drawable) {
        this.f1715n.setIcon(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int p() {
        return this.f1715n.E();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void p0(SpinnerAdapter spinnerAdapter, ActionBar.d dVar) {
        this.f1715n.T(spinnerAdapter, new u(dVar));
    }

    @Override // androidx.appcompat.app.ActionBar
    public float q() {
        return y1.V(this.f1714m);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void q0(int i10) {
        this.f1715n.k(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int r() {
        return this.f1714m.getHeight();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void r0(Drawable drawable) {
        this.f1715n.A(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int s() {
        return this.f1713l.C();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s0(int i10) {
        ActionBarOverlayLayout actionBarOverlayLayout;
        int iR = this.f1715n.r();
        if (iR == 2) {
            this.f1721t = v();
            S(null);
            this.f1718q.setVisibility(8);
        }
        if (iR != i10 && !this.A && (actionBarOverlayLayout = this.f1713l) != null) {
            y1.C1(actionBarOverlayLayout);
        }
        this.f1715n.s(i10);
        boolean z10 = false;
        if (i10 == 2) {
            L0();
            this.f1718q.setVisibility(0);
            int i11 = this.f1721t;
            if (i11 != -1) {
                t0(i11);
                this.f1721t = -1;
            }
        }
        this.f1715n.x(i10 == 2 && !this.A);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f1713l;
        if (i10 == 2 && !this.A) {
            z10 = true;
        }
        actionBarOverlayLayout2.O(z10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int t() {
        int iR = this.f1715n.r();
        if (iR == 1) {
            return this.f1715n.w();
        }
        if (iR != 2) {
            return 0;
        }
        return this.f1719r.size();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void t0(int i10) {
        int iR = this.f1715n.r();
        if (iR == 1) {
            this.f1715n.J(i10);
        } else {
            if (iR != 2) {
                throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
            }
            S(this.f1719r.get(i10));
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public int u() {
        return this.f1715n.r();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void u0(boolean z10) {
        androidx.appcompat.view.i iVar;
        this.I = z10;
        if (z10 || (iVar = this.H) == null) {
            return;
        }
        iVar.a();
    }

    @Override // androidx.appcompat.app.ActionBar
    public int v() {
        e eVar;
        int iR = this.f1715n.r();
        if (iR == 1) {
            return this.f1715n.t();
        }
        if (iR == 2 && (eVar = this.f1720s) != null) {
            return eVar.d();
        }
        return -1;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void v0(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionBar.e w() {
        return this.f1720s;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void w0(Drawable drawable) {
        this.f1714m.f(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public CharSequence x() {
        return this.f1715n.V();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void x0(int i10) {
        y0(this.f1710i.getString(i10));
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionBar.e y(int i10) {
        return this.f1719r.get(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void y0(CharSequence charSequence) {
        this.f1715n.I(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int z() {
        return this.f1719r.size();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void z0(int i10) {
        A0(this.f1710i.getString(i10));
    }

    public a0(Dialog dialog) {
        Q0(dialog.getWindow().getDecorView());
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public a0(View view) {
        Q0(view);
    }
}