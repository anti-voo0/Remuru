package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.motion.k;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f78029o = 225;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f78030p = 175;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f78031q = a.c.K9;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f78032r = a.c.Q9;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f78033s = a.c.f104416aa;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f78034t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f78035u = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final LinkedHashSet<c> f78036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f78038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f78039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeInterpolator f78040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f78041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AccessibilityManager f78042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AccessibilityManager.TouchExplorationStateChangeListener f78043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f78044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f78045j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f78046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private ViewPropertyAnimator f78047l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f78048m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f78049n;

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@o0 View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@o0 View view) {
            if (HideBottomViewOnScrollBehavior.this.f78043h == null || HideBottomViewOnScrollBehavior.this.f78042g == null) {
                return;
            }
            HideBottomViewOnScrollBehavior.this.f78042g.removeTouchExplorationStateChangeListener(HideBottomViewOnScrollBehavior.this.f78043h);
            HideBottomViewOnScrollBehavior.this.f78043h = null;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f78051a;

        b(View view) {
            this.f78051a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f78047l = null;
            if (HideBottomViewOnScrollBehavior.this.f78045j == 1 && this.f78051a.getVisibility() == 0) {
                this.f78051a.setVisibility(4);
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

    public HideBottomViewOnScrollBehavior() {
        this.f78036a = new LinkedHashSet<>();
        this.f78041f = 0;
        this.f78044i = true;
        this.f78045j = 2;
        this.f78046k = 0;
        this.f78048m = 0;
        this.f78049n = 0;
    }

    public static /* synthetic */ void N(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior, View view, boolean z10) {
        if (!z10) {
            hideBottomViewOnScrollBehavior.getClass();
        } else if (hideBottomViewOnScrollBehavior.Z()) {
            hideBottomViewOnScrollBehavior.f0(view);
        }
    }

    private void U(@o0 V v10, int i10, long j10, @o0 TimeInterpolator timeInterpolator) {
        this.f78047l = v10.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new b(v10));
    }

    private void W(final V v10) {
        if (this.f78042g == null) {
            this.f78042g = (AccessibilityManager) androidx.core.content.e.getSystemService(v10.getContext(), AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.f78042g;
        if (accessibilityManager == null || this.f78043h != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.google.android.material.behavior.a
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                HideBottomViewOnScrollBehavior.N(this.f78110a, v10, z10);
            }
        };
        this.f78043h = touchExplorationStateChangeListener;
        accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        v10.addOnAttachStateChangeListener(new a());
    }

    private void h0(@o0 V v10, int i10) {
        this.f78045j = i10;
        i0(v10, i10);
        Iterator<c> it = this.f78036a.iterator();
        while (it.hasNext()) {
            it.next().a(v10, this.f78045j);
        }
    }

    private void i0(@o0 V v10, int i10) {
        if (i10 == 1) {
            if (v10.hasFocus()) {
                v10.clearFocus();
            }
            if (v10.getImportantForAccessibility() != 4) {
                this.f78048m = v10.getImportantForAccessibility();
            }
            if (v10.getVisibility() != 4) {
                this.f78049n = v10.getVisibility();
            }
            v10.setImportantForAccessibility(4);
            return;
        }
        if (i10 == 2) {
            if (v10.getImportantForAccessibility() == 4) {
                v10.setImportantForAccessibility(this.f78048m);
            }
            if (v10.getVisibility() == 4) {
                v10.setVisibility(this.f78049n);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void B(CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10, int i11, int i12, int i13, int i14, @o0 int[] iArr) {
        if (i11 > 0) {
            d0(v10);
        } else if (i11 < 0) {
            f0(v10);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean I(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, @o0 View view2, int i10, int i11) {
        return i10 == 2;
    }

    public void T(@o0 c cVar) {
        this.f78036a.add(cVar);
    }

    public void V() {
        this.f78036a.clear();
    }

    public void X(boolean z10) {
        this.f78044i = z10;
    }

    public boolean Y() {
        return this.f78044i;
    }

    public boolean Z() {
        return this.f78045j == 1;
    }

    public boolean a0() {
        return this.f78045j == 2;
    }

    public void b0(@o0 c cVar) {
        this.f78036a.remove(cVar);
    }

    public void c0(@o0 V v10, @r int i10) {
        this.f78046k = i10;
        if (this.f78045j == 1) {
            v10.setTranslationY(this.f78041f + i10);
        }
    }

    public void d0(@o0 V v10) {
        e0(v10, true);
    }

    public void e0(@o0 V v10, boolean z10) {
        AccessibilityManager accessibilityManager;
        if (Z()) {
            return;
        }
        if (this.f78044i && (accessibilityManager = this.f78042g) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f78047l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        h0(v10, 1);
        int i10 = this.f78041f + this.f78046k;
        if (z10) {
            U(v10, i10, this.f78038c, this.f78040e);
            return;
        }
        v10.setTranslationY(i10);
        if (v10.getVisibility() == 0) {
            v10.setVisibility(4);
        }
    }

    public void f0(@o0 V v10) {
        g0(v10, true);
    }

    public void g0(@o0 V v10, boolean z10) {
        if (a0()) {
            return;
        }
        h0(v10, 2);
        ViewPropertyAnimator viewPropertyAnimator = this.f78047l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        if (z10) {
            U(v10, 0, this.f78037b, this.f78039d);
        } else {
            v10.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10) {
        this.f78041f = v10.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v10.getLayoutParams()).bottomMargin;
        this.f78037b = com.google.android.material.resources.b.h(v10.getContext(), f78031q, f78029o);
        this.f78038c = com.google.android.material.resources.b.h(v10.getContext(), f78032r, 175);
        Context context = v10.getContext();
        int i11 = f78033s;
        this.f78039d = k.g(context, i11, com.google.android.material.animation.c.f77800d);
        this.f78040e = k.g(v10.getContext(), i11, com.google.android.material.animation.c.f77799c);
        W(v10);
        return false;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78036a = new LinkedHashSet<>();
        this.f78041f = 0;
        this.f78044i = true;
        this.f78045j = 2;
        this.f78046k = 0;
        this.f78048m = 0;
        this.f78049n = 0;
    }
}