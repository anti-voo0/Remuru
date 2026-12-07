package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.appcompat.widget.h1;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends m implements o, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = a.j.f95880l;
    static final int C = 0;
    static final int D = 1;
    static final int E = 200;
    boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f2063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Handler f2064g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f2072o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f2073p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2075r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2076s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2077t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2078u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f2080w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private o.a f2081x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ViewTreeObserver f2082y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f2083z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<h> f2065h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List<d> f2066i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f2067j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f2068k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final h1 f2069l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2070m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2071n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f2079v = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2074q = G();

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!e.this.c() || e.this.f2066i.size() <= 0 || e.this.f2066i.get(0).f2091a.L()) {
                return;
            }
            View view = e.this.f2073p;
            if (view == null || !view.isShown()) {
                e.this.dismiss();
                return;
            }
            Iterator<d> it = e.this.f2066i.iterator();
            while (it.hasNext()) {
                it.next().f2091a.a();
            }
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = e.this.f2082y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    e.this.f2082y = view.getViewTreeObserver();
                }
                e eVar = e.this;
                eVar.f2082y.removeGlobalOnLayoutListener(eVar.f2067j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class c implements h1 {

        /* JADX INFO: compiled from: CascadingMenuPopup.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f2087a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f2088b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h f2089c;

            a(d dVar, MenuItem menuItem, h hVar) {
                this.f2087a = dVar;
                this.f2088b = menuItem;
                this.f2089c = hVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f2087a;
                if (dVar != null) {
                    e.this.A = true;
                    dVar.f2092b.f(false);
                    e.this.A = false;
                }
                if (this.f2088b.isEnabled() && this.f2088b.hasSubMenu()) {
                    this.f2089c.P(this.f2088b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.h1
        public void d(@o0 h hVar, @o0 MenuItem menuItem) {
            e.this.f2064g.removeCallbacksAndMessages(null);
            int size = e.this.f2066i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (hVar == e.this.f2066i.get(i10).f2092b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            e.this.f2064g.postAtTime(new a(i11 < e.this.f2066i.size() ? e.this.f2066i.get(i11) : null, menuItem, hVar), hVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.h1
        public void j(@o0 h hVar, @o0 MenuItem menuItem) {
            e.this.f2064g.removeCallbacksAndMessages(hVar);
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MenuPopupWindow f2091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h f2092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2093c;

        public d(@o0 MenuPopupWindow menuPopupWindow, @o0 h hVar, int i10) {
            this.f2091a = menuPopupWindow;
            this.f2092b = hVar;
            this.f2093c = i10;
        }

        public ListView a() {
            return this.f2091a.k();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0008e {
    }

    public e(@o0 Context context, @o0 View view, @androidx.annotation.f int i10, @androidx.annotation.h1 int i11, boolean z10) {
        this.f2059b = context;
        this.f2072o = view;
        this.f2061d = i10;
        this.f2062e = i11;
        this.f2063f = z10;
        Resources resources = context.getResources();
        this.f2060c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(a.e.f95748x));
        this.f2064g = new Handler();
    }

    private MenuPopupWindow C() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f2059b, null, this.f2061d, this.f2062e);
        menuPopupWindow.r0(this.f2069l);
        menuPopupWindow.f0(this);
        menuPopupWindow.e0(this);
        menuPopupWindow.S(this.f2072o);
        menuPopupWindow.W(this.f2071n);
        menuPopupWindow.d0(true);
        menuPopupWindow.a0(2);
        return menuPopupWindow;
    }

    private int D(@o0 h hVar) {
        int size = this.f2066i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (hVar == this.f2066i.get(i10).f2092b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem E(@o0 h hVar, @o0 h hVar2) {
        int size = hVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = hVar.getItem(i10);
            if (item.hasSubMenu() && hVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @q0
    private View F(@o0 d dVar, @o0 h hVar) {
        g gVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemE = E(dVar.f2092b, hVar);
        if (menuItemE == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            gVar = (g) headerViewListAdapter.getWrappedAdapter();
        } else {
            gVar = (g) adapter;
            headersCount = 0;
        }
        int count = gVar.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemE == gVar.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int G() {
        return this.f2072o.getLayoutDirection() == 1 ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int H(int i10) {
        ListView listViewA = ((d) androidx.appcompat.view.menu.d.a(this.f2066i, 1)).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f2073p.getWindowVisibleDisplayFrame(rect);
        if (this.f2074q == 1) {
            return (listViewA.getWidth() + iArr[0]) + i10 > rect.right ? 0 : 1;
        }
        if (iArr[0] - i10 < 0) {
        }
    }

    private void I(@o0 h hVar) {
        d dVar;
        View viewF;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2059b);
        g gVar = new g(hVar, layoutInflaterFrom, this.f2063f, B);
        if (!c() && this.f2079v) {
            gVar.e(true);
        } else if (c()) {
            gVar.e(m.A(hVar));
        }
        int iR = m.r(gVar, null, this.f2059b, this.f2060c);
        MenuPopupWindow menuPopupWindowC = C();
        menuPopupWindowC.q(gVar);
        menuPopupWindowC.U(iR);
        menuPopupWindowC.W(this.f2071n);
        if (this.f2066i.size() > 0) {
            dVar = (d) androidx.appcompat.view.menu.d.a(this.f2066i, 1);
            viewF = F(dVar, hVar);
        } else {
            dVar = null;
            viewF = null;
        }
        if (viewF != null) {
            menuPopupWindowC.s0(false);
            menuPopupWindowC.p0(null);
            int iH = H(iR);
            boolean z10 = iH == 1;
            this.f2074q = iH;
            menuPopupWindowC.S(viewF);
            if ((this.f2071n & 5) != 5) {
                iR = z10 ? viewF.getWidth() : 0 - iR;
            } else if (!z10) {
                iR = 0 - viewF.getWidth();
            }
            menuPopupWindowC.m(iR);
            menuPopupWindowC.h0(true);
            menuPopupWindowC.f(0);
        } else {
            if (this.f2075r) {
                menuPopupWindowC.m(this.f2077t);
            }
            if (this.f2076s) {
                menuPopupWindowC.f(this.f2078u);
            }
            menuPopupWindowC.X(q());
        }
        this.f2066i.add(new d(menuPopupWindowC, hVar, this.f2074q));
        menuPopupWindowC.a();
        ListView listViewK = menuPopupWindowC.k();
        listViewK.setOnKeyListener(this);
        if (dVar == null && this.f2080w && hVar.A() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(a.j.f95887s, (ViewGroup) listViewK, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(hVar.A());
            listViewK.addHeaderView(frameLayout, null, false);
            menuPopupWindowC.a();
        }
    }

    @Override // androidx.appcompat.view.menu.r
    public void a() {
        if (c()) {
            return;
        }
        Iterator<h> it = this.f2065h.iterator();
        while (it.hasNext()) {
            I(it.next());
        }
        this.f2065h.clear();
        View view = this.f2072o;
        this.f2073p = view;
        if (view != null) {
            boolean z10 = this.f2082y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f2082y = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f2067j);
            }
            this.f2073p.addOnAttachStateChangeListener(this.f2068k);
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public void b(h hVar, boolean z10) {
        int iD = D(hVar);
        if (iD < 0) {
            return;
        }
        int i10 = iD + 1;
        if (i10 < this.f2066i.size()) {
            this.f2066i.get(i10).f2092b.f(false);
        }
        d dVarRemove = this.f2066i.remove(iD);
        dVarRemove.f2092b.T(this);
        if (this.A) {
            dVarRemove.f2091a.q0(null);
            dVarRemove.f2091a.T(0);
        }
        dVarRemove.f2091a.dismiss();
        int size = this.f2066i.size();
        if (size > 0) {
            this.f2074q = this.f2066i.get(size - 1).f2093c;
        } else {
            this.f2074q = G();
        }
        if (size != 0) {
            if (z10) {
                this.f2066i.get(0).f2092b.f(false);
                return;
            }
            return;
        }
        dismiss();
        o.a aVar = this.f2081x;
        if (aVar != null) {
            aVar.b(hVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f2082y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f2082y.removeGlobalOnLayoutListener(this.f2067j);
            }
            this.f2082y = null;
        }
        this.f2073p.removeOnAttachStateChangeListener(this.f2068k);
        this.f2083z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.r
    public boolean c() {
        return this.f2066i.size() > 0 && this.f2066i.get(0).f2091a.c();
    }

    @Override // androidx.appcompat.view.menu.r
    public void dismiss() {
        int size = this.f2066i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f2066i.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f2091a.c()) {
                    dVar.f2091a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public Parcelable e() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.o
    public void f(boolean z10) {
        Iterator<d> it = this.f2066i.iterator();
        while (it.hasNext()) {
            m.B(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public void j(o.a aVar) {
        this.f2081x = aVar;
    }

    @Override // androidx.appcompat.view.menu.r
    public ListView k() {
        if (this.f2066i.isEmpty()) {
            return null;
        }
        return ((d) androidx.appcompat.view.menu.d.a(this.f2066i, 1)).a();
    }

    @Override // androidx.appcompat.view.menu.o
    public void l(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean m(t tVar) {
        for (d dVar : this.f2066i) {
            if (tVar == dVar.f2092b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!tVar.hasVisibleItems()) {
            return false;
        }
        o(tVar);
        o.a aVar = this.f2081x;
        if (aVar != null) {
            aVar.c(tVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void o(h hVar) {
        hVar.c(this, this.f2059b);
        if (c()) {
            I(hVar);
        } else {
            this.f2065h.add(hVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f2066i.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f2066i.get(i10);
            if (!dVar.f2091a.c()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f2092b.f(false);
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
    public void s(@o0 View view) {
        if (this.f2072o != view) {
            this.f2072o = view;
            this.f2071n = Gravity.getAbsoluteGravity(this.f2070m, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void u(boolean z10) {
        this.f2079v = z10;
    }

    @Override // androidx.appcompat.view.menu.m
    public void v(int i10) {
        if (this.f2070m != i10) {
            this.f2070m = i10;
            this.f2071n = Gravity.getAbsoluteGravity(i10, this.f2072o.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void w(int i10) {
        this.f2075r = true;
        this.f2077t = i10;
    }

    @Override // androidx.appcompat.view.menu.m
    public void x(PopupWindow.OnDismissListener onDismissListener) {
        this.f2083z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.m
    public void y(boolean z10) {
        this.f2080w = z10;
    }

    @Override // androidx.appcompat.view.menu.m
    public void z(int i10) {
        this.f2076s = true;
        this.f2078u = i10;
    }
}