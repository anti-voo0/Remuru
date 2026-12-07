package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.x0;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.i0;
import androidx.core.view.y1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a0;
import c4.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewPager2 extends ViewGroup {
    static boolean A = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f64048u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f64049v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f64050w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f64051x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f64052y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f64053z = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f64054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f64055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.viewpager2.widget.b f64056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f64057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f64058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.j f64059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    LinearLayoutManager f64060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f64061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Parcelable f64062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    RecyclerView f64063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a0 f64064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    androidx.viewpager2.widget.g f64065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.viewpager2.widget.b f64066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private androidx.viewpager2.widget.d f64067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private androidx.viewpager2.widget.f f64068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private RecyclerView.m f64069p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f64070q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f64071r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f64072s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    e f64073t;

    class a extends g {
        a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f64058e = true;
            viewPager2.f64065l.l();
        }
    }

    class b extends j {
        b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.j
        public void onPageScrollStateChanged(int i10) {
            if (i10 == 0) {
                ViewPager2.this.L();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.j
        public void onPageSelected(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f64057d != i10) {
                viewPager2.f64057d = i10;
                viewPager2.f64073t.r();
            }
        }
    }

    class c extends j {
        c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.j
        public void onPageSelected(int i10) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f64063j.requestFocus(2);
            }
        }
    }

    class d implements RecyclerView.p {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void b(@o0 View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void d(@o0 View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    private abstract class e {
        private e() {
        }

        boolean a() {
            return this instanceof l;
        }

        boolean b(int i10) {
            return false;
        }

        boolean c(int i10, Bundle bundle) {
            return false;
        }

        boolean d() {
            return this instanceof f;
        }

        void e(@q0 RecyclerView.h<?> hVar) {
        }

        void f(@q0 RecyclerView.h<?> hVar) {
        }

        String g() {
            throw new IllegalStateException("Not implemented.");
        }

        void h(@o0 androidx.viewpager2.widget.b bVar, @o0 RecyclerView recyclerView) {
        }

        void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        void j(@o0 b0 b0Var) {
        }

        void k(@o0 View view, @o0 b0 b0Var) {
        }

        boolean l(int i10) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean m(int i10, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        void n() {
        }

        CharSequence o() {
            throw new IllegalStateException("Not implemented.");
        }

        void p(@o0 AccessibilityEvent accessibilityEvent) {
        }

        void q() {
        }

        void r() {
        }

        void s() {
        }

        void t() {
        }

        /* synthetic */ e(ViewPager2 viewPager2, a aVar) {
            this();
        }
    }

    class f extends e {
        f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean b(int i10) {
            return (i10 == 8192 || i10 == 4096) && !ViewPager2.this.s();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void j(@o0 b0 b0Var) {
            if (ViewPager2.this.s()) {
                return;
            }
            b0Var.W0(b0.a.f43797s);
            b0Var.W0(b0.a.f43796r);
            b0Var.Z1(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean l(int i10) {
            if (b(i10)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public CharSequence o() {
            if (d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    private static abstract class g extends RecyclerView.j {
        private g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void b(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void c(int i10, int i11, @q0 Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void e(int i10, int i11, int i12) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void f(int i10, int i11) {
            a();
        }

        g(a aVar) {
        }
    }

    private class h extends LinearLayoutManager {
        h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean C1(@o0 RecyclerView.v vVar, @o0 RecyclerView.a0 a0Var, int i10, @q0 Bundle bundle) {
            return ViewPager2.this.f64073t.b(i10) ? ViewPager2.this.f64073t.l(i10) : super.C1(vVar, a0Var, i10, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean Q1(@o0 RecyclerView recyclerView, @o0 View view, @o0 Rect rect, boolean z10, boolean z11) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void i1(@o0 RecyclerView.v vVar, @o0 RecyclerView.a0 a0Var, @o0 b0 b0Var) {
            super.i1(vVar, a0Var, b0Var);
            ViewPager2.this.f64073t.j(b0Var);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void k1(@o0 RecyclerView.v vVar, @o0 RecyclerView.a0 a0Var, @o0 View view, @o0 b0 b0Var) {
            ViewPager2.this.f64073t.k(view, b0Var);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void o2(@o0 RecyclerView.a0 a0Var, @o0 int[] iArr) {
            int iK = ViewPager2.this.k();
            if (iK == -1) {
                super.o2(a0Var, iArr);
                return;
            }
            int iM = ViewPager2.this.m() * iK;
            iArr[0] = iM;
            iArr[1] = iM;
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @g0(from = 1)
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    public static abstract class j {
        public void onPageScrollStateChanged(int i10) {
        }

        public void onPageScrolled(int i10, float f10, @u0 int i11) {
        }

        public void onPageSelected(int i10) {
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    class l extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i0 f64083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final i0 f64084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RecyclerView.j f64085d;

        class a implements i0 {
            a() {
            }

            @Override // androidx.core.view.accessibility.i0
            public boolean a(@o0 View view, @q0 i0.a aVar) {
                l.this.x(((ViewPager2) view).f64057d + 1);
                return true;
            }
        }

        class b implements i0 {
            b() {
            }

            @Override // androidx.core.view.accessibility.i0
            public boolean a(@o0 View view, @q0 i0.a aVar) {
                l.this.x(((ViewPager2) view).f64057d - 1);
                return true;
            }
        }

        class c extends g {
            c() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.j
            public void a() {
                l.this.y();
            }
        }

        l() {
            super(ViewPager2.this, null);
            this.f64083b = new a();
            this.f64084c = new b();
        }

        private void u(b0 b0Var) {
            int itemCount;
            int itemCount2;
            if (ViewPager2.this.f64063j.t0() != null) {
                itemCount2 = 1;
                if (ViewPager2.this.l() == 1) {
                    itemCount2 = ViewPager2.this.f64063j.t0().getItemCount();
                    itemCount = 1;
                } else {
                    itemCount = ViewPager2.this.f64063j.t0().getItemCount();
                }
            } else {
                itemCount = 0;
                itemCount2 = 0;
            }
            b0Var.m1(b0.f.h(itemCount2, itemCount, false, 0));
        }

        private void v(View view, b0 b0Var) {
            b0Var.n1(b0.g.j(ViewPager2.this.l() == 1 ? ViewPager2.this.f64060g.w0(view) : 0, 1, ViewPager2.this.l() == 0 ? ViewPager2.this.f64060g.w0(view) : 0, 1, false, false));
        }

        private void w(b0 b0Var) {
            int itemCount;
            RecyclerView.h hVarT0 = ViewPager2.this.f64063j.t0();
            if (hVarT0 == null || (itemCount = hVarT0.getItemCount()) == 0 || !ViewPager2.this.s()) {
                return;
            }
            if (ViewPager2.this.f64057d > 0) {
                b0Var.a(8192);
            }
            if (ViewPager2.this.f64057d < itemCount - 1) {
                b0Var.a(4096);
            }
            b0Var.Z1(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean c(int i10, Bundle bundle) {
            return i10 == 8192 || i10 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void e(@q0 RecyclerView.h<?> hVar) {
            y();
            if (hVar != null) {
                hVar.registerAdapterDataObserver(this.f64085d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void f(@q0 RecyclerView.h<?> hVar) {
            if (hVar != null) {
                hVar.unregisterAdapterDataObserver(this.f64085d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public String g() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void h(@o0 androidx.viewpager2.widget.b bVar, @o0 RecyclerView recyclerView) {
            recyclerView.setImportantForAccessibility(2);
            this.f64085d = new c();
            if (ViewPager2.this.getImportantForAccessibility() == 0) {
                ViewPager2.this.setImportantForAccessibility(1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
            b0 b0VarT2 = b0.t2(accessibilityNodeInfo);
            u(b0VarT2);
            w(b0VarT2);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        void k(@o0 View view, @o0 b0 b0Var) {
            v(view, b0Var);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean m(int i10, Bundle bundle) {
            if (!c(i10, bundle)) {
                throw new IllegalStateException();
            }
            x(i10 == 8192 ? ViewPager2.this.f64057d - 1 : ViewPager2.this.f64057d + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void n() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void p(@o0 AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            g();
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void q() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void r() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void s() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void t() {
            y();
        }

        void x(int i10) {
            if (ViewPager2.this.s()) {
                ViewPager2.this.C(i10, true);
            }
        }

        void y() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i10 = R.id.accessibilityActionPageLeft;
            y1.y1(viewPager2, R.id.accessibilityActionPageLeft);
            y1.y1(viewPager2, R.id.accessibilityActionPageRight);
            y1.y1(viewPager2, R.id.accessibilityActionPageUp);
            y1.y1(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.f64063j.t0() == null || (itemCount = ViewPager2.this.f64063j.t0().getItemCount()) == 0 || !ViewPager2.this.s()) {
                return;
            }
            if (ViewPager2.this.l() != 0) {
                if (ViewPager2.this.f64057d < itemCount - 1) {
                    y1.B1(viewPager2, new b0.a(R.id.accessibilityActionPageDown, null), null, this.f64083b);
                }
                if (ViewPager2.this.f64057d > 0) {
                    y1.B1(viewPager2, new b0.a(R.id.accessibilityActionPageUp, null), null, this.f64084c);
                    return;
                }
                return;
            }
            boolean zR = ViewPager2.this.r();
            int i11 = zR ? 16908360 : 16908361;
            if (zR) {
                i10 = 16908361;
            }
            if (ViewPager2.this.f64057d < itemCount - 1) {
                y1.B1(viewPager2, new b0.a(i11, null), null, this.f64083b);
            }
            if (ViewPager2.this.f64057d > 0) {
                y1.B1(viewPager2, new b0.a(i10, null), null, this.f64084c);
            }
        }
    }

    public interface m {
        void a(@o0 View view, float f10);
    }

    private class n extends a0 {
        n() {
        }

        @Override // androidx.recyclerview.widget.a0, androidx.recyclerview.widget.e0
        @q0
        public View h(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.q()) {
                return null;
            }
            return super.h(layoutManager);
        }
    }

    private class o extends RecyclerView {
        o(@o0 Context context) {
            super(context, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        @x0(23)
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f64073t.d() ? ViewPager2.this.f64073t.o() : "androidx.recyclerview.widget.RecyclerView";
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@o0 AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f64057d);
            accessibilityEvent.setToIndex(ViewPager2.this.f64057d);
            ViewPager2.this.f64073t.p(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.s() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.s() && super.onTouchEvent(motionEvent);
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface p {
    }

    private static class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RecyclerView f64092b;

        q(int i10, RecyclerView recyclerView) {
            this.f64091a = i10;
            this.f64092b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f64092b.F2(this.f64091a);
        }
    }

    public ViewPager2(@o0 Context context) {
        super(context);
        this.f64054a = new Rect();
        this.f64055b = new Rect();
        this.f64056c = new androidx.viewpager2.widget.b(3);
        this.f64058e = false;
        this.f64059f = new a();
        this.f64061h = -1;
        this.f64069p = null;
        this.f64070q = false;
        this.f64071r = true;
        this.f64072s = -1;
        o(context, null);
    }

    private void F(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.C0682a.f68566a);
        y1.G1(this, context, a.C0682a.f68566a, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            E(typedArrayObtainStyledAttributes.getInt(a.C0682a.f68567b, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void J(@q0 RecyclerView.h<?> hVar) {
        if (hVar != null) {
            hVar.unregisterAdapterDataObserver(this.f64059f);
        }
    }

    private RecyclerView.p e() {
        return new d();
    }

    private void o(Context context, AttributeSet attributeSet) {
        this.f64073t = A ? new l() : new f();
        o oVar = new o(context);
        this.f64063j = oVar;
        oVar.setId(View.generateViewId());
        this.f64063j.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.f64060g = hVar;
        this.f64063j.p2(hVar);
        this.f64063j.w2(1);
        F(context, attributeSet);
        this.f64063j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f64063j.s(new d());
        androidx.viewpager2.widget.g gVar = new androidx.viewpager2.widget.g(this);
        this.f64065l = gVar;
        this.f64067n = new androidx.viewpager2.widget.d(this, gVar, this.f64063j);
        n nVar = new n();
        this.f64064k = nVar;
        nVar.b(this.f64063j);
        this.f64063j.u(this.f64065l);
        androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(3);
        this.f64066m = bVar;
        this.f64065l.p(bVar);
        b bVar2 = new b();
        c cVar = new c();
        this.f64066m.a(bVar2);
        this.f64066m.a(cVar);
        this.f64073t.h(this.f64066m, this.f64063j);
        this.f64066m.a(this.f64056c);
        androidx.viewpager2.widget.f fVar = new androidx.viewpager2.widget.f(this.f64060g);
        this.f64068o = fVar;
        this.f64066m.a(fVar);
        RecyclerView recyclerView = this.f64063j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private void t(@q0 RecyclerView.h<?> hVar) {
        if (hVar != null) {
            hVar.registerAdapterDataObserver(this.f64059f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y() {
        RecyclerView.h hVarT0;
        if (this.f64061h == -1 || (hVarT0 = this.f64063j.t0()) == 0) {
            return;
        }
        Parcelable parcelable = this.f64062i;
        if (parcelable != null) {
            if (hVarT0 instanceof androidx.viewpager2.adapter.c) {
                ((androidx.viewpager2.adapter.c) hVarT0).restoreState(parcelable);
            }
            this.f64062i = null;
        }
        int iMax = Math.max(0, Math.min(this.f64061h, hVarT0.getItemCount() - 1));
        this.f64057d = iMax;
        this.f64061h = -1;
        this.f64063j.d2(iMax);
        this.f64073t.n();
    }

    public void A(int i10) {
        B(i10, true);
    }

    public void B(int i10, boolean z10) {
        if (this.f64067n.f()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        C(i10, z10);
    }

    void C(int i10, boolean z10) {
        RecyclerView.h hVarT0 = this.f64063j.t0();
        if (hVarT0 == null) {
            if (this.f64061h != -1) {
                this.f64061h = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (hVarT0.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), hVarT0.getItemCount() - 1);
        if (iMin == this.f64057d && this.f64065l.i()) {
            return;
        }
        int i11 = this.f64057d;
        if (iMin == i11 && z10) {
            return;
        }
        double dE = i11;
        this.f64057d = iMin;
        this.f64073t.r();
        if (!this.f64065l.i()) {
            dE = this.f64065l.e();
        }
        this.f64065l.n(iMin, z10);
        if (!z10) {
            this.f64063j.d2(iMin);
            return;
        }
        double d10 = iMin;
        if (Math.abs(d10 - dE) <= 3.0d) {
            this.f64063j.F2(iMin);
            return;
        }
        this.f64063j.d2(d10 > dE ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f64063j;
        recyclerView.post(new q(iMin, recyclerView));
    }

    public void D(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f64072s = i10;
        this.f64063j.requestLayout();
    }

    public void E(int i10) {
        this.f64060g.j3(i10);
        this.f64073t.s();
    }

    public void G(@q0 m mVar) {
        if (mVar != null) {
            if (!this.f64070q) {
                this.f64069p = this.f64063j.I0();
                this.f64070q = true;
            }
            this.f64063j.m2(null);
        } else if (this.f64070q) {
            this.f64063j.m2(this.f64069p);
            this.f64069p = null;
            this.f64070q = false;
        }
        if (mVar == this.f64068o.a()) {
            return;
        }
        this.f64068o.b(mVar);
        x();
    }

    public void H(boolean z10) {
        this.f64071r = z10;
        this.f64073t.t();
    }

    void I() {
        View viewH = this.f64064k.h(this.f64060g);
        if (viewH == null) {
            return;
        }
        int[] iArrC = this.f64064k.c(this.f64060g, viewH);
        int i10 = iArrC[0];
        if (i10 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f64063j.B2(i10, iArrC[1]);
    }

    public void K(@o0 j jVar) {
        this.f64056c.b(jVar);
    }

    void L() {
        a0 a0Var = this.f64064k;
        if (a0Var == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewH = a0Var.h(this.f64060g);
        if (viewH == null) {
            return;
        }
        int iW0 = this.f64060g.w0(viewH);
        if (iW0 != this.f64057d && this.f64065l.f() == 0) {
            this.f64066m.onPageSelected(iW0);
        }
        this.f64058e = false;
    }

    public void a(@o0 RecyclerView.o oVar) {
        this.f64063j.q(oVar);
    }

    public void b(@o0 RecyclerView.o oVar, int i10) {
        this.f64063j.r(oVar, i10);
    }

    public boolean c() {
        return this.f64067n.b();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f64063j.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.f64063j.canScrollVertically(i10);
    }

    public boolean d() {
        return this.f64067n.d();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i10 = ((SavedState) parcelable).f64074a;
            sparseArray.put(this.f64063j.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        y();
    }

    public boolean f(@u0 @SuppressLint({"SupportAnnotationUsage"}) float f10) {
        return this.f64067n.e(f10);
    }

    @q0
    public RecyclerView.h g() {
        return this.f64063j.t0();
    }

    @Override // android.view.ViewGroup, android.view.View
    @x0(23)
    public CharSequence getAccessibilityClassName() {
        return this.f64073t.a() ? this.f64073t.g() : super.getAccessibilityClassName();
    }

    public int h() {
        return this.f64057d;
    }

    @o0
    public RecyclerView.o i(int i10) {
        return this.f64063j.K0(i10);
    }

    public int j() {
        return this.f64063j.L0();
    }

    public int k() {
        return this.f64072s;
    }

    public int l() {
        return this.f64060g.Q2() == 1 ? 1 : 0;
    }

    int m() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f64063j;
        if (l() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int n() {
        return this.f64065l.f();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f64073t.i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f64063j.getMeasuredWidth();
        int measuredHeight = this.f64063j.getMeasuredHeight();
        this.f64054a.left = getPaddingLeft();
        this.f64054a.right = (i12 - i10) - getPaddingRight();
        this.f64054a.top = getPaddingTop();
        this.f64054a.bottom = (i13 - i11) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f64054a, this.f64055b);
        RecyclerView recyclerView = this.f64063j;
        Rect rect = this.f64055b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f64058e) {
            L();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        measureChild(this.f64063j, i10, i11);
        int measuredWidth = this.f64063j.getMeasuredWidth();
        int measuredHeight = this.f64063j.getMeasuredHeight();
        int measuredState = this.f64063j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f64061h = savedState.f64075b;
        this.f64062i = savedState.f64076c;
    }

    @Override // android.view.View
    @q0
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f64074a = this.f64063j.getId();
        int i10 = this.f64061h;
        if (i10 == -1) {
            i10 = this.f64057d;
        }
        savedState.f64075b = i10;
        Parcelable parcelable = this.f64062i;
        if (parcelable != null) {
            savedState.f64076c = parcelable;
            return savedState;
        }
        Object objT0 = this.f64063j.t0();
        if (objT0 instanceof androidx.viewpager2.adapter.c) {
            savedState.f64076c = ((androidx.viewpager2.adapter.c) objT0).saveState();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    public void p() {
        this.f64063j.f1();
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, @q0 Bundle bundle) {
        return this.f64073t.c(i10, bundle) ? this.f64073t.m(i10, bundle) : super.performAccessibilityAction(i10, bundle);
    }

    public boolean q() {
        return this.f64067n.f();
    }

    boolean r() {
        return this.f64060g.m0() == 1;
    }

    public boolean s() {
        return this.f64071r;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f64073t.q();
    }

    public void u(@o0 j jVar) {
        this.f64056c.a(jVar);
    }

    public void v(@o0 RecyclerView.o oVar) {
        this.f64063j.P1(oVar);
    }

    public void w(int i10) {
        this.f64063j.Q1(i10);
    }

    public void x() {
        if (this.f64068o.a() == null) {
            return;
        }
        double dE = this.f64065l.e();
        int i10 = (int) dE;
        float f10 = (float) (dE - ((double) i10));
        this.f64068o.onPageScrolled(i10, f10, Math.round(m() * f10));
    }

    public void z(@q0 RecyclerView.h hVar) {
        RecyclerView.h hVarT0 = this.f64063j.t0();
        this.f64073t.f(hVarT0);
        J(hVarT0);
        this.f64063j.f2(hVar);
        this.f64057d = 0;
        y();
        this.f64073t.e(hVar);
        t(hVar);
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f64075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f64076c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @SuppressLint({"ClassVerificationFailure"})
        @x0(24)
        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader);
        }

        private void a(Parcel parcel, ClassLoader classLoader) {
            this.f64074a = parcel.readInt();
            this.f64075b = parcel.readInt();
            this.f64076c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f64074a);
            parcel.writeInt(this.f64075b);
            parcel.writeParcelable(this.f64076c, i10);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            a(parcel, null);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ViewPager2(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64054a = new Rect();
        this.f64055b = new Rect();
        this.f64056c = new androidx.viewpager2.widget.b(3);
        this.f64058e = false;
        this.f64059f = new a();
        this.f64061h = -1;
        this.f64069p = null;
        this.f64070q = false;
        this.f64071r = true;
        this.f64072s = -1;
        o(context, attributeSet);
    }

    public ViewPager2(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f64054a = new Rect();
        this.f64055b = new Rect();
        this.f64056c = new androidx.viewpager2.widget.b(3);
        this.f64058e = false;
        this.f64059f = new a();
        this.f64061h = -1;
        this.f64069p = null;
        this.f64070q = false;
        this.f64071r = true;
        this.f64072s = -1;
        o(context, attributeSet);
    }

    @SuppressLint({"ClassVerificationFailure"})
    @x0(21)
    public ViewPager2(@o0 Context context, @q0 AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f64054a = new Rect();
        this.f64055b = new Rect();
        this.f64056c = new androidx.viewpager2.widget.b(3);
        this.f64058e = false;
        this.f64059f = new a();
        this.f64061h = -1;
        this.f64069p = null;
        this.f64070q = false;
        this.f64071r = true;
        this.f64072s = -1;
        o(context, attributeSet);
    }
}