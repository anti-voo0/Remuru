package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.t;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: StandaloneActionMode.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class e extends b implements h.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f1933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionBarContextView f1934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f1935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference<View> f1936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.h f1939i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f1933c = context;
        this.f1934d = actionBarContextView;
        this.f1935e = aVar;
        androidx.appcompat.view.menu.h hVar = new androidx.appcompat.view.menu.h(actionBarContextView.getContext());
        hVar.a0(1);
        this.f1939i = hVar;
        hVar.Y(this);
        this.f1938h = z10;
    }

    @Override // androidx.appcompat.view.menu.h.a
    public boolean a(@o0 androidx.appcompat.view.menu.h hVar, @o0 MenuItem menuItem) {
        return this.f1935e.b(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.h.a
    public void b(@o0 androidx.appcompat.view.menu.h hVar) {
        k();
        this.f1934d.r();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f1937g) {
            return;
        }
        this.f1937g = true;
        this.f1935e.d(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference<View> weakReference = this.f1936f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f1939i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new h(this.f1934d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f1934d.t();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f1934d.u();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f1935e.c(this, this.f1939i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f1934d.x();
    }

    @Override // androidx.appcompat.view.b
    public boolean m() {
        return this.f1938h;
    }

    @Override // androidx.appcompat.view.b
    public void n(View view) {
        this.f1934d.z(view);
        this.f1936f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void o(int i10) {
        p(this.f1933c.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void p(CharSequence charSequence) {
        this.f1934d.A(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void r(int i10) {
        s(this.f1933c.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void s(CharSequence charSequence) {
        this.f1934d.B(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void t(boolean z10) {
        super.t(z10);
        this.f1934d.C(z10);
    }

    public void u(androidx.appcompat.view.menu.h hVar, boolean z10) {
    }

    public void v(t tVar) {
    }

    public boolean w(t tVar) {
        if (!tVar.hasVisibleItems()) {
            return true;
        }
        new n(this.f1934d.getContext(), tVar).l();
        return true;
    }
}