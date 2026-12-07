package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.camera.camera2.internal.y4;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.motion.k;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class HideViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f78053q = 225;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f78054r = 175;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f78055s = a.c.K9;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f78056t = a.c.Q9;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f78057u = a.c.f104416aa;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f78058v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f78059w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f78060x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f78061y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f78062z = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f78063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AccessibilityManager f78064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AccessibilityManager.TouchExplorationStateChangeListener f78065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f78066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final LinkedHashSet<c> f78067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f78068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f78069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private TimeInterpolator f78070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private TimeInterpolator f78071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f78072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f78073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f78074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private ViewPropertyAnimator f78075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f78076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f78077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f78078p;

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@o0 View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@o0 View view) {
            if (HideViewOnScrollBehavior.this.f78065c == null || HideViewOnScrollBehavior.this.f78064b == null) {
                return;
            }
            HideViewOnScrollBehavior.this.f78064b.removeTouchExplorationStateChangeListener(HideViewOnScrollBehavior.this.f78065c);
            HideViewOnScrollBehavior.this.f78065c = null;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f78080a;

        b(View view) {
            this.f78080a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideViewOnScrollBehavior.this.f78075m = null;
            if (HideViewOnScrollBehavior.this.f78073k == 1 && this.f78080a.getVisibility() == 0) {
                this.f78080a.setVisibility(4);
            }
        }
    }

    public interface c {
        void a(@o0 View view, int i10);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public HideViewOnScrollBehavior() {
        this.f78066d = true;
        this.f78067e = new LinkedHashSet<>();
        this.f78072j = 0;
        this.f78073k = 2;
        this.f78074l = 0;
        this.f78076n = 0;
        this.f78077o = 0;
        this.f78078p = false;
    }

    public static /* synthetic */ void N(HideViewOnScrollBehavior hideViewOnScrollBehavior, View view, boolean z10) {
        if (hideViewOnScrollBehavior.f78066d && z10 && hideViewOnScrollBehavior.d0()) {
            hideViewOnScrollBehavior.j0(view);
        }
    }

    private void U(@o0 V v10, int i10, long j10, @o0 TimeInterpolator timeInterpolator) {
        this.f78075m = this.f78063a.d(v10, i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new b(v10));
    }

    private void W(final V v10) {
        if (this.f78064b == null) {
            this.f78064b = (AccessibilityManager) androidx.core.content.e.getSystemService(v10.getContext(), AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.f78064b;
        if (accessibilityManager == null || this.f78065c != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.google.android.material.behavior.e
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                HideViewOnScrollBehavior.N(this.f78112a, v10, z10);
            }
        };
        this.f78065c = touchExplorationStateChangeListener;
        accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        v10.addOnAttachStateChangeListener(new a());
    }

    @o0
    public static <V extends View> HideViewOnScrollBehavior<V> Y(@o0 V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behaviorF = ((CoordinatorLayout.f) layoutParams).f();
        if (behaviorF instanceof HideViewOnScrollBehavior) {
            return (HideViewOnScrollBehavior) behaviorF;
        }
        throw new IllegalArgumentException("The view is not associated with HideViewOnScrollBehavior");
    }

    private boolean a0(int i10) {
        return i10 == 80 || i10 == 81;
    }

    private boolean b0(int i10) {
        return i10 == 3 || i10 == 19;
    }

    private void h0(@o0 V v10, int i10) {
        if (this.f78078p) {
            return;
        }
        int i11 = ((CoordinatorLayout.f) v10.getLayoutParams()).f42025c;
        if (a0(i11)) {
            i0(1);
        } else {
            i0(b0(Gravity.getAbsoluteGravity(i11, i10)) ? 2 : 0);
        }
    }

    private void i0(int i10) {
        f fVar = this.f78063a;
        if (fVar == null || fVar.c() != i10) {
            if (i10 == 0) {
                this.f78063a = new com.google.android.material.behavior.d();
            } else if (i10 == 1) {
                this.f78063a = new com.google.android.material.behavior.b();
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException(y4.a("Invalid view edge position value: ", i10, ". Must be 0, 1 or 2."));
                }
                this.f78063a = new com.google.android.material.behavior.c();
            }
        }
    }

    private void n0(@o0 V v10, int i10) {
        this.f78073k = i10;
        o0(v10, i10);
        Iterator<c> it = this.f78067e.iterator();
        while (it.hasNext()) {
            it.next().a(v10, this.f78073k);
        }
    }

    private void o0(@o0 V v10, int i10) {
        if (i10 == 1) {
            if (v10.hasFocus()) {
                v10.clearFocus();
            }
            if (v10.getImportantForAccessibility() != 4) {
                this.f78076n = v10.getImportantForAccessibility();
            }
            if (v10.getVisibility() != 4) {
                this.f78077o = v10.getVisibility();
            }
            v10.setImportantForAccessibility(4);
            return;
        }
        if (i10 == 2) {
            if (v10.getImportantForAccessibility() == 4) {
                v10.setImportantForAccessibility(this.f78076n);
            }
            if (v10.getVisibility() == 4) {
                v10.setVisibility(this.f78077o);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void B(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10, int i11, int i12, int i13, int i14, @o0 int[] iArr) {
        if (i11 > 0) {
            l0(v10);
        } else if (i11 < 0) {
            j0(v10);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean I(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, @o0 View view2, int i10, int i11) {
        return i10 == 2;
    }

    public void T(@o0 c cVar) {
        this.f78067e.add(cVar);
    }

    public void V() {
        this.f78067e.clear();
    }

    public void X(boolean z10) {
        this.f78066d = z10;
    }

    public boolean Z() {
        return this.f78066d;
    }

    public boolean c0() {
        return this.f78073k == 2;
    }

    public boolean d0() {
        return this.f78073k == 1;
    }

    public void e0(@o0 c cVar) {
        this.f78067e.remove(cVar);
    }

    public void f0(@o0 V v10, @r int i10) {
        this.f78074l = i10;
        if (this.f78073k == 1) {
            this.f78063a.e(v10, this.f78072j, i10);
        }
    }

    public void g0(int i10) {
        this.f78078p = true;
        i0(i10);
    }

    public void j0(@o0 V v10) {
        k0(v10, true);
    }

    public void k0(@o0 V v10, boolean z10) {
        if (c0()) {
            return;
        }
        n0(v10, 2);
        ViewPropertyAnimator viewPropertyAnimator = this.f78075m;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        this.f78063a.getClass();
        if (z10) {
            U(v10, 0, this.f78068f, this.f78070h);
        } else {
            this.f78063a.f(v10, 0);
        }
    }

    public void l0(@o0 V v10) {
        m0(v10, true);
    }

    public void m0(@o0 V v10, boolean z10) {
        AccessibilityManager accessibilityManager;
        if (d0() || (this.f78066d && (accessibilityManager = this.f78064b) != null && accessibilityManager.isTouchExplorationEnabled())) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f78075m;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        n0(v10, 1);
        int i10 = this.f78072j + this.f78074l;
        if (z10) {
            U(v10, i10, this.f78069g, this.f78071i);
            return;
        }
        this.f78063a.f(v10, i10);
        if (v10.getVisibility() == 0) {
            v10.setVisibility(4);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10) {
        W(v10);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        h0(v10, i10);
        this.f78072j = this.f78063a.a(v10, marginLayoutParams);
        this.f78068f = com.google.android.material.resources.b.h(v10.getContext(), f78055s, f78053q);
        this.f78069g = com.google.android.material.resources.b.h(v10.getContext(), f78056t, 175);
        Context context = v10.getContext();
        int i11 = f78057u;
        this.f78070h = k.g(context, i11, com.google.android.material.animation.c.f77800d);
        this.f78071i = k.g(v10.getContext(), i11, com.google.android.material.animation.c.f77799c);
        return false;
    }

    public HideViewOnScrollBehavior(int i10) {
        this();
        g0(i10);
    }

    public HideViewOnScrollBehavior(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78066d = true;
        this.f78067e = new LinkedHashSet<>();
        this.f78072j = 0;
        this.f78073k = 2;
        this.f78074l = 0;
        this.f78076n = 0;
        this.f78077o = 0;
        this.f78078p = false;
    }
}