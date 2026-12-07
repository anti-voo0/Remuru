package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.g1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.f0;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: compiled from: ActionBarDrawerToggle.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements DrawerLayout.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DrawerLayout f1695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.appcompat.graphics.drawable.e f1696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f1699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f1701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f1702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    View.OnClickListener f1703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1704k;

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    class ViewOnClickListenerC0005a implements View.OnClickListener {
        ViewOnClickListenerC0005a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            if (aVar.f1699f) {
                aVar.v();
                return;
            }
            View.OnClickListener onClickListener = aVar.f1703j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    public interface b {
        Drawable a();

        void b(Drawable drawable, @g1 int i10);

        void c(@g1 int i10);

        Context d();

        boolean e();
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    public interface c {
        @q0
        b getDrawerToggleDelegate();
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    private static class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f1706a;

        d(Activity activity) {
            this.f1706a = activity;
        }

        @Override // androidx.appcompat.app.a.b
        public Drawable a() {
            TypedArray typedArrayObtainStyledAttributes = d().obtainStyledAttributes(null, new int[]{R.attr.homeAsUpIndicator}, R.attr.actionBarStyle, 0);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            return drawable;
        }

        @Override // androidx.appcompat.app.a.b
        public void b(Drawable drawable, int i10) {
            android.app.ActionBar actionBar = this.f1706a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i10);
            }
        }

        @Override // androidx.appcompat.app.a.b
        public void c(int i10) {
            android.app.ActionBar actionBar = this.f1706a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeActionContentDescription(i10);
            }
        }

        @Override // androidx.appcompat.app.a.b
        public Context d() {
            android.app.ActionBar actionBar = this.f1706a.getActionBar();
            return actionBar != null ? actionBar.getThemedContext() : this.f1706a;
        }

        @Override // androidx.appcompat.app.a.b
        public boolean e() {
            android.app.ActionBar actionBar = this.f1706a.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    static class e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Toolbar f1707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Drawable f1708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f1709c;

        e(Toolbar toolbar) {
            this.f1707a = toolbar;
            this.f1708b = toolbar.N();
            this.f1709c = toolbar.M();
        }

        @Override // androidx.appcompat.app.a.b
        public Drawable a() {
            return this.f1708b;
        }

        @Override // androidx.appcompat.app.a.b
        public void b(Drawable drawable, @g1 int i10) {
            this.f1707a.L0(drawable);
            c(i10);
        }

        @Override // androidx.appcompat.app.a.b
        public void c(@g1 int i10) {
            if (i10 == 0) {
                this.f1707a.J0(this.f1709c);
            } else {
                this.f1707a.I0(i10);
            }
        }

        @Override // androidx.appcompat.app.a.b
        public Context d() {
            return this.f1707a.getContext();
        }

        @Override // androidx.appcompat.app.a.b
        public boolean e() {
            return true;
        }
    }

    public a(Activity activity, DrawerLayout drawerLayout, @g1 int i10, @g1 int i11) {
        this(activity, null, drawerLayout, null, i10, i11);
    }

    private void s(float f10) {
        if (f10 == 1.0f) {
            this.f1696c.u(true);
        } else if (f10 == 0.0f) {
            this.f1696c.u(false);
        }
        this.f1696c.s(f10);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void a(View view) {
        s(1.0f);
        if (this.f1699f) {
            l(this.f1702i);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void b(View view) {
        s(0.0f);
        if (this.f1699f) {
            l(this.f1701h);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void c(int i10) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void d(View view, float f10) {
        if (this.f1697d) {
            s(Math.min(1.0f, Math.max(0.0f, f10)));
        } else {
            s(0.0f);
        }
    }

    @o0
    public androidx.appcompat.graphics.drawable.e e() {
        return this.f1696c;
    }

    Drawable f() {
        return this.f1694a.a();
    }

    public View.OnClickListener g() {
        return this.f1703j;
    }

    public boolean h() {
        return this.f1699f;
    }

    public boolean i() {
        return this.f1697d;
    }

    public void j(Configuration configuration) {
        if (!this.f1700g) {
            this.f1698e = f();
        }
        u();
    }

    public boolean k(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.f1699f) {
            return false;
        }
        v();
        return true;
    }

    void l(int i10) {
        this.f1694a.c(i10);
    }

    void m(Drawable drawable, int i10) {
        if (!this.f1704k && !this.f1694a.e()) {
            this.f1704k = true;
        }
        this.f1694a.b(drawable, i10);
    }

    public void n(@o0 androidx.appcompat.graphics.drawable.e eVar) {
        this.f1696c = eVar;
        u();
    }

    public void o(boolean z10) {
        if (z10 != this.f1699f) {
            if (z10) {
                m(this.f1696c, this.f1695b.E(f0.f43904b) ? this.f1702i : this.f1701h);
            } else {
                m(this.f1698e, 0);
            }
            this.f1699f = z10;
        }
    }

    public void p(boolean z10) {
        this.f1697d = z10;
        if (z10) {
            return;
        }
        s(0.0f);
    }

    public void q(int i10) {
        r(i10 != 0 ? this.f1695b.getResources().getDrawable(i10) : null);
    }

    public void r(Drawable drawable) {
        if (drawable == null) {
            this.f1698e = f();
            this.f1700g = false;
        } else {
            this.f1698e = drawable;
            this.f1700g = true;
        }
        if (this.f1699f) {
            return;
        }
        m(this.f1698e, 0);
    }

    public void t(View.OnClickListener onClickListener) {
        this.f1703j = onClickListener;
    }

    public void u() {
        if (this.f1695b.E(f0.f43904b)) {
            s(1.0f);
        } else {
            s(0.0f);
        }
        if (this.f1699f) {
            m(this.f1696c, this.f1695b.E(f0.f43904b) ? this.f1702i : this.f1701h);
        }
    }

    void v() {
        int iR = this.f1695b.r(f0.f43904b);
        if (this.f1695b.H(f0.f43904b) && iR != 2) {
            this.f1695b.d(f0.f43904b);
        } else if (iR != 1) {
            this.f1695b.M(f0.f43904b);
        }
    }

    public a(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, @g1 int i10, @g1 int i11) {
        this(activity, toolbar, drawerLayout, null, i10, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    a(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, androidx.appcompat.graphics.drawable.e eVar, @g1 int i10, @g1 int i11) {
        this.f1697d = true;
        this.f1699f = true;
        this.f1704k = false;
        if (toolbar != null) {
            this.f1694a = new e(toolbar);
            toolbar.M0(new ViewOnClickListenerC0005a());
        } else if (activity instanceof c) {
            this.f1694a = ((c) activity).getDrawerToggleDelegate();
        } else {
            this.f1694a = new d(activity);
        }
        this.f1695b = drawerLayout;
        this.f1701h = i10;
        this.f1702i = i11;
        if (eVar == null) {
            this.f1696c = new androidx.appcompat.graphics.drawable.e(this.f1694a.d());
        } else {
            this.f1696c = eVar;
        }
        this.f1698e = f();
    }
}