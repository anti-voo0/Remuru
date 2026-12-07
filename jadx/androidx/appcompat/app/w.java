package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.SpinnerAdapter;
import androidx.annotation.q0;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d2;
import androidx.appcompat.widget.o0;
import androidx.core.view.y1;
import java.util.ArrayList;

/* JADX INFO: compiled from: ToolbarActionBar.java */
/* JADX INFO: loaded from: classes.dex */
class w extends ActionBar {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final o0 f1807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Window.Callback f1808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final AppCompatDelegateImpl.i f1809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f1810l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1811m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1812n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<ActionBar.c> f1813o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Runnable f1814p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Toolbar.g f1815q;

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w.this.F0();
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class b implements Toolbar.g {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.g
        public boolean onMenuItemClick(MenuItem menuItem) {
            return w.this.f1808j.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class c implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1818a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.o.a
        public void b(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, boolean z10) {
            if (this.f1818a) {
                return;
            }
            this.f1818a = true;
            w.this.f1807i.y();
            w.this.f1808j.onPanelClosed(108, hVar);
            this.f1818a = false;
        }

        @Override // androidx.appcompat.view.menu.o.a
        public boolean c(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar) {
            w.this.f1808j.onMenuOpened(108, hVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class d implements h.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.h.a
        public boolean a(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, @androidx.annotation.o0 MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.h.a
        public void b(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar) {
            if (w.this.f1807i.d()) {
                w.this.f1808j.onPanelClosed(108, hVar);
            } else if (w.this.f1808j.onPreparePanel(0, null, hVar)) {
                w.this.f1808j.onMenuOpened(108, hVar);
            }
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private class e implements AppCompatDelegateImpl.i {
        e() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.i
        public boolean a(int i10) {
            if (i10 != 0) {
                return false;
            }
            w wVar = w.this;
            if (wVar.f1810l) {
                return false;
            }
            wVar.f1807i.j();
            w.this.f1810l = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.i
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(w.this.f1807i.getContext());
            }
            return null;
        }
    }

    w(@androidx.annotation.o0 Toolbar toolbar, @q0 CharSequence charSequence, @androidx.annotation.o0 Window.Callback callback) {
        b bVar = new b();
        this.f1815q = bVar;
        toolbar.getClass();
        d2 d2Var = new d2(toolbar, false);
        this.f1807i = d2Var;
        callback.getClass();
        this.f1808j = callback;
        d2Var.e(callback);
        toolbar.N0(bVar);
        d2Var.i(charSequence);
        this.f1809k = new e();
    }

    private Menu E0() {
        if (!this.f1811m) {
            this.f1807i.S(new c(), new d());
            this.f1811m = true;
        }
        return this.f1807i.K();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context A() {
        return this.f1807i.getContext();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void A0(CharSequence charSequence) {
        this.f1807i.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public CharSequence B() {
        return this.f1807i.getTitle();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void B0(CharSequence charSequence) {
        this.f1807i.i(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void C() {
        this.f1807i.setVisibility(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void C0() {
        this.f1807i.setVisibility(0);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean D() {
        this.f1807i.M().removeCallbacks(this.f1814p);
        y1.w1(this.f1807i.M(), this.f1814p);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean F() {
        return this.f1807i.getVisibility() == 0;
    }

    void F0() {
        Menu menuE0 = E0();
        androidx.appcompat.view.menu.h hVar = menuE0 instanceof androidx.appcompat.view.menu.h ? (androidx.appcompat.view.menu.h) menuE0 : null;
        if (hVar != null) {
            hVar.n0();
        }
        try {
            menuE0.clear();
            if (!this.f1808j.onCreatePanelMenu(0, menuE0) || !this.f1808j.onPreparePanel(0, null, menuE0)) {
                menuE0.clear();
            }
            if (hVar != null) {
                hVar.m0();
            }
        } catch (Throwable th) {
            if (hVar != null) {
                hVar.m0();
            }
            throw th;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean G() {
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionBar.e H() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void I(Configuration configuration) {
    }

    @Override // androidx.appcompat.app.ActionBar
    void J() {
        this.f1807i.M().removeCallbacks(this.f1814p);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean K(int i10, KeyEvent keyEvent) {
        Menu menuE0 = E0();
        if (menuE0 == null) {
            return false;
        }
        menuE0.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE0.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean L(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            M();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean M() {
        return this.f1807i.c();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void N() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void O(ActionBar.c cVar) {
        this.f1813o.remove(cVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void P(ActionBar.e eVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void Q(int i10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean R() {
        ViewGroup viewGroupM = this.f1807i.M();
        if (viewGroupM == null || viewGroupM.hasFocus()) {
            return false;
        }
        viewGroupM.requestFocus();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void S(ActionBar.e eVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void T(@q0 Drawable drawable) {
        this.f1807i.b(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void U(int i10) {
        V(LayoutInflater.from(this.f1807i.getContext()).inflate(i10, this.f1807i.M(), false));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void V(View view) {
        W(view, new ActionBar.LayoutParams(-2, -2));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void W(View view, ActionBar.LayoutParams layoutParams) {
        if (view != null) {
            view.setLayoutParams(layoutParams);
        }
        this.f1807i.F(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void X(boolean z10) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void Y(boolean z10) {
        a0(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    @SuppressLint({"WrongConstant"})
    public void Z(int i10) {
        a0(i10, -1);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void a0(int i10, int i11) {
        this.f1807i.p((i10 & i11) | ((~i11) & this.f1807i.E()));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void b0(boolean z10) {
        a0(z10 ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void c0(boolean z10) {
        a0(z10 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void d0(boolean z10) {
        a0(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void e0(boolean z10) {
        a0(z10 ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void f0(float f10) {
        y1.W1(this.f1807i.M(), f10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void g(ActionBar.c cVar) {
        this.f1813o.add(cVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(ActionBar.e eVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void i(ActionBar.e eVar, int i10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void i0(int i10) {
        this.f1807i.u(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void j(ActionBar.e eVar, int i10, boolean z10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void j0(CharSequence charSequence) {
        this.f1807i.q(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void k(ActionBar.e eVar, boolean z10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void k0(int i10) {
        this.f1807i.R(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean l() {
        return this.f1807i.g();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l0(Drawable drawable) {
        this.f1807i.H(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean m() {
        if (!this.f1807i.n()) {
            return false;
        }
        this.f1807i.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void m0(boolean z10) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void n(boolean z10) {
        if (z10 == this.f1812n) {
            return;
        }
        this.f1812n = z10;
        int size = this.f1813o.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f1813o.get(i10).a(z10);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void n0(int i10) {
        this.f1807i.setIcon(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public View o() {
        return this.f1807i.z();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void o0(Drawable drawable) {
        this.f1807i.setIcon(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int p() {
        return this.f1807i.E();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void p0(SpinnerAdapter spinnerAdapter, ActionBar.d dVar) {
        this.f1807i.T(spinnerAdapter, new u(dVar));
    }

    @Override // androidx.appcompat.app.ActionBar
    public float q() {
        return y1.V(this.f1807i.M());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void q0(int i10) {
        this.f1807i.k(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int r() {
        return this.f1807i.getHeight();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void r0(Drawable drawable) {
        this.f1807i.A(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s0(int i10) {
        if (i10 == 2) {
            throw new IllegalArgumentException("Tabs not supported in this configuration");
        }
        this.f1807i.s(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int t() {
        return 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void t0(int i10) {
        if (this.f1807i.r() != 1) {
            throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
        }
        this.f1807i.J(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int u() {
        return 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void u0(boolean z10) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public int v() {
        return -1;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void v0(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionBar.e w() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void w0(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public CharSequence x() {
        return this.f1807i.V();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void x0(int i10) {
        o0 o0Var = this.f1807i;
        o0Var.I(i10 != 0 ? o0Var.getContext().getText(i10) : null);
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionBar.e y(int i10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    public void y0(CharSequence charSequence) {
        this.f1807i.I(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int z() {
        return 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void z0(int i10) {
        o0 o0Var = this.f1807i;
        o0Var.setTitle(i10 != 0 ? o0Var.getContext().getText(i10) : null);
    }
}