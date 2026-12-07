package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.MenuPopupWindow;
import d.a;

/* JADX INFO: compiled from: StandardMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
final class s extends m implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, o, View.OnKeyListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f2176v = a.j.f95888t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f2178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f2179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f2182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f2183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final MenuPopupWindow f2184i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f2187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f2188m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    View f2189n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private o.a f2190o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ViewTreeObserver f2191p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2192q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2193r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2194s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2196u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f2185j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f2186k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2195t = 0;

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!s.this.c() || s.this.f2184i.L()) {
                return;
            }
            View view = s.this.f2189n;
            if (view == null || !view.isShown()) {
                s.this.dismiss();
            } else {
                s.this.f2184i.a();
            }
        }
    }

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = s.this.f2191p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    s.this.f2191p = view.getViewTreeObserver();
                }
                s sVar = s.this;
                sVar.f2191p.removeGlobalOnLayoutListener(sVar.f2185j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public s(Context context, h hVar, View view, int i10, int i11, boolean z10) {
        this.f2177b = context;
        this.f2178c = hVar;
        this.f2180e = z10;
        this.f2179d = new g(hVar, LayoutInflater.from(context), z10, f2176v);
        this.f2182g = i10;
        this.f2183h = i11;
        Resources resources = context.getResources();
        this.f2181f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(a.e.f95748x));
        this.f2188m = view;
        this.f2184i = new MenuPopupWindow(context, null, i10, i11);
        hVar.c(this, context);
    }

    private boolean C() {
        View view;
        if (c()) {
            return true;
        }
        if (this.f2192q || (view = this.f2188m) == null) {
            return false;
        }
        this.f2189n = view;
        this.f2184i.e0(this);
        this.f2184i.f0(this);
        this.f2184i.d0(true);
        View view2 = this.f2189n;
        boolean z10 = this.f2191p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f2191p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f2185j);
        }
        view2.addOnAttachStateChangeListener(this.f2186k);
        this.f2184i.S(view2);
        this.f2184i.W(this.f2195t);
        if (!this.f2193r) {
            this.f2194s = m.r(this.f2179d, null, this.f2177b, this.f2181f);
            this.f2193r = true;
        }
        this.f2184i.U(this.f2194s);
        this.f2184i.a0(2);
        this.f2184i.X(q());
        this.f2184i.a();
        ListView listViewK = this.f2184i.k();
        listViewK.setOnKeyListener(this);
        if (this.f2196u && this.f2178c.A() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f2177b).inflate(a.j.f95887s, (ViewGroup) listViewK, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f2178c.A());
            }
            frameLayout.setEnabled(false);
            listViewK.addHeaderView(frameLayout, null, false);
        }
        this.f2184i.q(this.f2179d);
        this.f2184i.a();
        return true;
    }

    @Override // androidx.appcompat.view.menu.r
    public void a() {
        if (!C()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public void b(h hVar, boolean z10) {
        if (hVar != this.f2178c) {
            return;
        }
        dismiss();
        o.a aVar = this.f2190o;
        if (aVar != null) {
            aVar.b(hVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.r
    public boolean c() {
        return !this.f2192q && this.f2184i.c();
    }

    @Override // androidx.appcompat.view.menu.r
    public void dismiss() {
        if (c()) {
            this.f2184i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public Parcelable e() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.o
    public void f(boolean z10) {
        this.f2193r = false;
        g gVar = this.f2179d;
        if (gVar != null) {
            gVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public void j(o.a aVar) {
        this.f2190o = aVar;
    }

    @Override // androidx.appcompat.view.menu.r
    public ListView k() {
        return this.f2184i.k();
    }

    @Override // androidx.appcompat.view.menu.o
    public void l(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean m(t tVar) {
        if (tVar.hasVisibleItems()) {
            n nVar = new n(this.f2177b, tVar, this.f2189n, this.f2180e, this.f2182g, this.f2183h);
            nVar.a(this.f2190o);
            nVar.i(m.A(tVar));
            nVar.k(this.f2187l);
            this.f2187l = null;
            this.f2178c.f(false);
            int iL = this.f2184i.l();
            int i10 = this.f2184i.i();
            if ((Gravity.getAbsoluteGravity(this.f2195t, this.f2188m.getLayoutDirection()) & 7) == 5) {
                iL += this.f2188m.getWidth();
            }
            if (nVar.p(iL, i10)) {
                o.a aVar = this.f2190o;
                if (aVar == null) {
                    return true;
                }
                aVar.c(tVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void o(h hVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f2192q = true;
        this.f2178c.close();
        ViewTreeObserver viewTreeObserver = this.f2191p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f2191p = this.f2189n.getViewTreeObserver();
            }
            this.f2191p.removeGlobalOnLayoutListener(this.f2185j);
            this.f2191p = null;
        }
        this.f2189n.removeOnAttachStateChangeListener(this.f2186k);
        PopupWindow.OnDismissListener onDismissListener = this.f2187l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void s(View view) {
        this.f2188m = view;
    }

    @Override // androidx.appcompat.view.menu.m
    public void u(boolean z10) {
        this.f2179d.e(z10);
    }

    @Override // androidx.appcompat.view.menu.m
    public void v(int i10) {
        this.f2195t = i10;
    }

    @Override // androidx.appcompat.view.menu.m
    public void w(int i10) {
        this.f2184i.m(i10);
    }

    @Override // androidx.appcompat.view.menu.m
    public void x(PopupWindow.OnDismissListener onDismissListener) {
        this.f2187l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.m
    public void y(boolean z10) {
        this.f2196u = z10;
    }

    @Override // androidx.appcompat.view.menu.m
    public void z(int i10) {
        this.f2184i.f(i10);
    }
}