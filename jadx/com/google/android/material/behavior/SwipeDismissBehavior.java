package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.i0;
import androidx.core.view.y1;
import androidx.customview.widget.d;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f78082l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f78083m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f78084n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f78085o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f78086p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f78087q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float f78088r = 0.5f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f78089s = 0.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f78090t = 0.5f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    androidx.customview.widget.d f78091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f78092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f78094d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f78096f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f78095e = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f78097g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f78098h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f78099i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f78100j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d.AbstractC0380d f78101k = new a();

    class a extends d.AbstractC0380d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f78102d = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f78103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78104b = -1;

        a() {
        }

        private boolean n(@o0 View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f78103a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f78098h);
            }
            boolean z10 = view.getLayoutDirection() == 1;
            int i10 = SwipeDismissBehavior.this.f78097g;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                return z10 ? f10 < 0.0f : f10 > 0.0f;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > 0.0f;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int a(@o0 View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = view.getLayoutDirection() == 1;
            int i12 = SwipeDismissBehavior.this.f78097g;
            if (i12 == 0) {
                if (z10) {
                    width = this.f78103a - view.getWidth();
                    width2 = this.f78103a;
                } else {
                    width = this.f78103a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f78103a - view.getWidth();
                width2 = view.getWidth() + this.f78103a;
            } else if (z10) {
                width = this.f78103a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f78103a - view.getWidth();
                width2 = this.f78103a;
            }
            return SwipeDismissBehavior.Q(width, i10, width2);
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int b(@o0 View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int d(@o0 View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void i(@o0 View view, int i10) {
            this.f78104b = i10;
            this.f78103a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f78094d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f78094d = false;
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void j(int i10) {
            c cVar = SwipeDismissBehavior.this.f78092b;
            if (cVar != null) {
                cVar.b(i10);
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void k(@o0 View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f78099i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f78100j;
            float fAbs = Math.abs(i10 - this.f78103a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.P(0.0f, 1.0f - SwipeDismissBehavior.S(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
        @Override // androidx.customview.widget.d.AbstractC0380d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void l(@o0 View view, float f10, float f11) {
            int i10;
            boolean z10;
            c cVar;
            this.f78104b = -1;
            int width = view.getWidth();
            if (!n(view, f10)) {
                i10 = this.f78103a;
                z10 = false;
            } else if (f10 >= 0.0f) {
                int left = view.getLeft();
                int i11 = this.f78103a;
                i10 = left < i11 ? this.f78103a - width : i11 + width;
                z10 = true;
            }
            if (SwipeDismissBehavior.this.f78091a.Y(i10, view.getTop())) {
                view.postOnAnimation(new d(view, z10));
            } else {
                if (!z10 || (cVar = SwipeDismissBehavior.this.f78092b) == null) {
                    return;
                }
                cVar.a(view);
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public boolean m(View view, int i10) {
            int i11 = this.f78104b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.O(view);
        }
    }

    class b implements i0 {
        b() {
        }

        @Override // androidx.core.view.accessibility.i0
        public boolean a(@o0 View view, @q0 i0.a aVar) {
            if (!SwipeDismissBehavior.this.O(view)) {
                return false;
            }
            boolean z10 = view.getLayoutDirection() == 1;
            int i10 = SwipeDismissBehavior.this.f78097g;
            y1.j1(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f78092b;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    public interface c {
        void a(View view);

        void b(int i10);
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f78107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f78108b;

        d(View view, boolean z10) {
            this.f78107a = view;
            this.f78108b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            androidx.customview.widget.d dVar = SwipeDismissBehavior.this.f78091a;
            if (dVar != null && dVar.p(true)) {
                this.f78107a.postOnAnimation(this);
            } else {
                if (!this.f78108b || (cVar = SwipeDismissBehavior.this.f78092b) == null) {
                    return;
                }
                cVar.a(this.f78107a);
            }
        }
    }

    static float P(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int Q(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void R(ViewGroup viewGroup) {
        if (this.f78091a == null) {
            this.f78091a = this.f78096f ? androidx.customview.widget.d.q(viewGroup, this.f78095e, this.f78101k) : androidx.customview.widget.d.r(viewGroup, this.f78101k);
        }
    }

    static float S(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void b0(View view) {
        y1.y1(view, 1048576);
        if (O(view)) {
            y1.B1(view, b0.a.f43804z, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean L(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (this.f78091a == null) {
            return false;
        }
        if (this.f78094d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f78091a.O(motionEvent);
        return true;
    }

    public boolean O(@o0 View view) {
        return true;
    }

    public int T() {
        androidx.customview.widget.d dVar = this.f78091a;
        if (dVar != null) {
            return dVar.H();
        }
        return 0;
    }

    @q0
    @m1
    public c U() {
        return this.f78092b;
    }

    public void V(float f10) {
        this.f78098h = P(0.0f, f10, 1.0f);
    }

    public void W(float f10) {
        this.f78100j = P(0.0f, f10, 1.0f);
    }

    public void X(@q0 c cVar) {
        this.f78092b = cVar;
    }

    public void Y(float f10) {
        this.f78095e = f10;
        this.f78096f = true;
    }

    public void Z(float f10) {
        this.f78099i = P(0.0f, f10, 1.0f);
    }

    public void a0(int i10) {
        this.f78097g = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean s(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 MotionEvent motionEvent) {
        boolean zP = this.f78093c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zP = coordinatorLayout.P(v10, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f78093c = zP;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f78093c = false;
        }
        if (zP) {
            R(coordinatorLayout);
            if (!this.f78094d && this.f78091a.Z(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10) {
        if (v10.getImportantForAccessibility() == 0) {
            v10.setImportantForAccessibility(1);
            b0(v10);
        }
        return false;
    }
}