package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.h;
import d.a;

/* JADX INFO: compiled from: PopupMenu.java */
/* JADX INFO: loaded from: classes.dex */
public class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.view.menu.h f2848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f2849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.appcompat.view.menu.n f2850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    e f2851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d f2852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnTouchListener f2853g;

    /* JADX INFO: compiled from: PopupMenu.java */
    class a implements h.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.h.a
        public boolean a(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, @androidx.annotation.o0 MenuItem menuItem) {
            e eVar = i1.this.f2851e;
            if (eVar != null) {
                return eVar.onMenuItemClick(menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.h.a
        public void b(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar) {
        }
    }

    /* JADX INFO: compiled from: PopupMenu.java */
    class b implements PopupWindow.OnDismissListener {
        b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i1 i1Var = i1.this;
            d dVar = i1Var.f2852f;
            if (dVar != null) {
                dVar.a(i1Var);
            }
        }
    }

    /* JADX INFO: compiled from: PopupMenu.java */
    class c extends x0 {
        c(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.x0
        public androidx.appcompat.view.menu.r b() {
            return i1.this.f2850d.e();
        }

        @Override // androidx.appcompat.widget.x0
        protected boolean c() {
            i1.this.l();
            return true;
        }

        @Override // androidx.appcompat.widget.x0
        protected boolean d() {
            i1.this.a();
            return true;
        }
    }

    /* JADX INFO: compiled from: PopupMenu.java */
    public interface d {
        void a(i1 i1Var);
    }

    /* JADX INFO: compiled from: PopupMenu.java */
    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public i1(@androidx.annotation.o0 Context context, @androidx.annotation.o0 View view) {
        this(context, view, 0);
    }

    public void a() {
        this.f2850d.dismiss();
    }

    @androidx.annotation.o0
    public View.OnTouchListener b() {
        if (this.f2853g == null) {
            this.f2853g = new c(this.f2849c);
        }
        return this.f2853g;
    }

    public int c() {
        return this.f2850d.c();
    }

    @androidx.annotation.o0
    public Menu d() {
        return this.f2848b;
    }

    @androidx.annotation.o0
    public MenuInflater e() {
        return new androidx.appcompat.view.h(this.f2847a);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    ListView f() {
        if (this.f2850d.f()) {
            return this.f2850d.d();
        }
        return null;
    }

    public void g(@androidx.annotation.m0 int i10) {
        e().inflate(i10, this.f2848b);
    }

    public void h(boolean z10) {
        this.f2850d.i(z10);
    }

    public void i(int i10) {
        this.f2850d.j(i10);
    }

    public void j(@androidx.annotation.q0 d dVar) {
        this.f2852f = dVar;
    }

    public void k(@androidx.annotation.q0 e eVar) {
        this.f2851e = eVar;
    }

    public void l() {
        this.f2850d.l();
    }

    public i1(@androidx.annotation.o0 Context context, @androidx.annotation.o0 View view, int i10) {
        this(context, view, i10, a.b.f95646z2, 0);
    }

    public i1(@androidx.annotation.o0 Context context, @androidx.annotation.o0 View view, int i10, @androidx.annotation.f int i11, @androidx.annotation.h1 int i12) {
        this.f2847a = context;
        this.f2849c = view;
        androidx.appcompat.view.menu.h hVar = new androidx.appcompat.view.menu.h(context);
        this.f2848b = hVar;
        hVar.Y(new a());
        androidx.appcompat.view.menu.n nVar = new androidx.appcompat.view.menu.n(context, hVar, view, false, i11, i12);
        this.f2850d = nVar;
        nVar.j(i10);
        nVar.k(new b());
    }
}