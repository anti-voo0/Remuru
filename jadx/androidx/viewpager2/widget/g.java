package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: compiled from: ScrollEventAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
final class g extends RecyclerView.s {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f64109n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f64110o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f64111p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f64112q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f64113r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f64114s = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager2.j f64115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final ViewPager2 f64116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final RecyclerView f64117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final LinearLayoutManager f64118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f64121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f64122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f64124j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f64125k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f64126l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f64127m;

    /* JADX INFO: compiled from: ScrollEventAdapter.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f64129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64130c;

        a() {
        }

        void a() {
            this.f64128a = -1;
            this.f64129b = 0.0f;
            this.f64130c = 0;
        }
    }

    g(@o0 ViewPager2 viewPager2) {
        this.f64116b = viewPager2;
        RecyclerView recyclerView = viewPager2.f64063j;
        this.f64117c = recyclerView;
        this.f64118d = (LinearLayoutManager) recyclerView.M0();
        this.f64121g = new a();
        o();
    }

    private void a(int i10, float f10, int i11) {
        ViewPager2.j jVar = this.f64115a;
        if (jVar != null) {
            jVar.onPageScrolled(i10, f10, i11);
        }
    }

    private void b(int i10) {
        ViewPager2.j jVar = this.f64115a;
        if (jVar != null) {
            jVar.onPageSelected(i10);
        }
    }

    private void c(int i10) {
        if ((this.f64119e == 3 && this.f64120f == 0) || this.f64120f == i10) {
            return;
        }
        this.f64120f = i10;
        ViewPager2.j jVar = this.f64115a;
        if (jVar != null) {
            jVar.onPageScrollStateChanged(i10);
        }
    }

    private int d() {
        return this.f64118d.B2();
    }

    private boolean j() {
        int i10 = this.f64119e;
        return i10 == 1 || i10 == 4;
    }

    private void o() {
        this.f64119e = 0;
        this.f64120f = 0;
        this.f64121g.a();
        this.f64122h = -1;
        this.f64123i = -1;
        this.f64124j = false;
        this.f64125k = false;
        this.f64127m = false;
        this.f64126l = false;
    }

    private void q(boolean z10) {
        this.f64127m = z10;
        this.f64119e = z10 ? 4 : 1;
        int i10 = this.f64123i;
        if (i10 != -1) {
            this.f64122h = i10;
            this.f64123i = -1;
        } else if (this.f64122h == -1) {
            this.f64122h = this.f64118d.B2();
        }
        c(1);
    }

    private void r() {
        int top;
        a aVar = this.f64121g;
        int iB2 = this.f64118d.B2();
        aVar.f64128a = iB2;
        if (iB2 == -1) {
            aVar.a();
            return;
        }
        View viewO = this.f64118d.O(iB2);
        if (viewO == null) {
            aVar.a();
            return;
        }
        int iN0 = this.f64118d.n0(viewO);
        int iY0 = this.f64118d.y0(viewO);
        int iB0 = this.f64118d.B0(viewO);
        int iT = this.f64118d.T(viewO);
        ViewGroup.LayoutParams layoutParams = viewO.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iN0 += marginLayoutParams.leftMargin;
            iY0 += marginLayoutParams.rightMargin;
            iB0 += marginLayoutParams.topMargin;
            iT += marginLayoutParams.bottomMargin;
        }
        int height = viewO.getHeight() + iB0 + iT;
        int width = viewO.getWidth() + iN0 + iY0;
        if (this.f64118d.Q2() == 0) {
            top = (viewO.getLeft() - iN0) - this.f64117c.getPaddingLeft();
            if (this.f64116b.r()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewO.getTop() - iB0) - this.f64117c.getPaddingTop();
        }
        int i10 = -top;
        aVar.f64130c = i10;
        if (i10 >= 0) {
            aVar.f64129b = height == 0 ? 0.0f : i10 / height;
        } else {
            if (!new androidx.viewpager2.widget.a(this.f64118d).d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f64130c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    double e() {
        r();
        a aVar = this.f64121g;
        return ((double) aVar.f64128a) + ((double) aVar.f64129b);
    }

    int f() {
        return this.f64120f;
    }

    boolean g() {
        return this.f64120f == 1;
    }

    boolean h() {
        return this.f64127m;
    }

    boolean i() {
        return this.f64120f == 0;
    }

    void k() {
        this.f64119e = 4;
        q(true);
    }

    void l() {
        this.f64126l = true;
    }

    void m() {
        if (!g() || this.f64127m) {
            this.f64127m = false;
            r();
            a aVar = this.f64121g;
            if (aVar.f64130c != 0) {
                c(2);
                return;
            }
            int i10 = aVar.f64128a;
            if (i10 != this.f64122h) {
                b(i10);
            }
            c(0);
            o();
        }
    }

    void n(int i10, boolean z10) {
        this.f64119e = z10 ? 2 : 3;
        this.f64127m = false;
        boolean z11 = this.f64123i != i10;
        this.f64123i = i10;
        c(2);
        if (z11) {
            b(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void onScrollStateChanged(@o0 RecyclerView recyclerView, int i10) {
        if (!(this.f64119e == 1 && this.f64120f == 1) && i10 == 1) {
            q(false);
            return;
        }
        if (j() && i10 == 2) {
            if (this.f64125k) {
                c(2);
                this.f64124j = true;
                return;
            }
            return;
        }
        if (j() && i10 == 0) {
            r();
            if (this.f64125k) {
                a aVar = this.f64121g;
                if (aVar.f64130c == 0) {
                    int i11 = this.f64122h;
                    int i12 = aVar.f64128a;
                    if (i11 != i12) {
                        b(i12);
                    }
                }
            } else {
                int i13 = this.f64121g.f64128a;
                if (i13 != -1) {
                    a(i13, 0.0f, 0);
                }
            }
            c(0);
            o();
        }
        if (this.f64119e == 2 && i10 == 0 && this.f64126l) {
            r();
            a aVar2 = this.f64121g;
            if (aVar2.f64130c == 0) {
                int i14 = this.f64123i;
                int i15 = aVar2.f64128a;
                if (i14 != i15) {
                    if (i15 == -1) {
                        i15 = 0;
                    }
                    b(i15);
                }
                c(0);
                o();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // androidx.recyclerview.widget.RecyclerView.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onScrolled(@o0 RecyclerView recyclerView, int i10, int i11) {
        int i12;
        this.f64125k = true;
        r();
        if (this.f64124j) {
            this.f64124j = false;
            if (i11 > 0) {
                a aVar = this.f64121g;
                i12 = aVar.f64130c != 0 ? aVar.f64128a + 1 : this.f64121g.f64128a;
                this.f64123i = i12;
                if (this.f64122h != i12) {
                    b(i12);
                }
            } else {
                if (i11 == 0) {
                    if ((i10 < 0) == this.f64116b.r()) {
                    }
                }
                this.f64123i = i12;
                if (this.f64122h != i12) {
                }
            }
        } else if (this.f64119e == 0) {
            int i13 = this.f64121g.f64128a;
            if (i13 == -1) {
                i13 = 0;
            }
            b(i13);
        }
        a aVar2 = this.f64121g;
        int i14 = aVar2.f64128a;
        if (i14 == -1) {
            i14 = 0;
        }
        a(i14, aVar2.f64129b, aVar2.f64130c);
        a aVar3 = this.f64121g;
        int i15 = aVar3.f64128a;
        int i16 = this.f64123i;
        if ((i15 == i16 || i16 == -1) && aVar3.f64130c == 0 && this.f64120f != 1) {
            c(0);
            o();
        }
    }

    void p(ViewPager2.j jVar) {
        this.f64115a = jVar;
    }
}