package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.l;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.v;
import androidx.annotation.x;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.x0;
import androidx.core.view.y1;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import com.google.android.material.shape.k;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {
    static final int B = 0;
    static final int C = 1;
    static final int D = 2;
    static final int E = 4;
    static final int F = 8;
    private static final int G = a.n.f105987cd;
    private static final int H = -1;
    private Behavior A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f77823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f77824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f77825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private o3 f77826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<b> f77827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f77828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f77829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f77830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f77831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private ColorStateList f77832m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @d0
    private int f77833n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private WeakReference<View> f77834o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private ValueAnimator f77835p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @q0
    private ValueAnimator.AnimatorUpdateListener f77836q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List<e> f77837r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final LinkedHashSet<f> f77838s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f77839t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TimeInterpolator f77840u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int[] f77841v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @l
    private int f77842w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @q0
    private Drawable f77843x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private Integer f77844y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float f77845z;

    protected static class BaseBehavior<T extends AppBarLayout> extends HeaderBehavior<T> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final int f77846r = 600;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f77847l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f77848m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private ValueAnimator f77849n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private SavedState f77850o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @q0
        private WeakReference<View> f77851p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private c f77852q;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f77858a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f77859b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f77858a = coordinatorLayout;
                this.f77859b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
                BaseBehavior.this.e0(this.f77858a, this.f77859b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        class b extends androidx.core.view.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f77861a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f77862b;

            b(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.f77861a = appBarLayout;
                this.f77862b = coordinatorLayout;
            }

            @Override // androidx.core.view.a
            public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
                View viewU0;
                super.onInitializeAccessibilityNodeInfo(view, b0Var);
                b0Var.k1(ScrollView.class.getName());
                if (this.f77861a.y() == 0 || (viewU0 = BaseBehavior.this.u0(this.f77862b)) == null || !BaseBehavior.this.q0(this.f77861a)) {
                    return;
                }
                if (BaseBehavior.this.b0() != (-this.f77861a.y())) {
                    b0Var.b(b0.a.f43796r);
                    b0Var.Z1(true);
                }
                if (BaseBehavior.this.b0() != 0) {
                    if (!viewU0.canScrollVertically(-1)) {
                        b0Var.b(b0.a.f43797s);
                        b0Var.Z1(true);
                    } else if ((-this.f77861a.p()) != 0) {
                        b0Var.b(b0.a.f43797s);
                        b0Var.Z1(true);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // androidx.core.view.a
            public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
                if (i10 == 4096) {
                    this.f77861a.S(false);
                    return true;
                }
                if (i10 != 8192) {
                    return super.performAccessibilityAction(view, i10, bundle);
                }
                if (BaseBehavior.this.b0() != 0) {
                    View viewU0 = BaseBehavior.this.u0(this.f77862b);
                    if (!viewU0.canScrollVertically(-1)) {
                        this.f77861a.S(true);
                        return true;
                    }
                    int i11 = -this.f77861a.p();
                    if (i11 != 0) {
                        BaseBehavior.this.y(this.f77862b, this.f77861a, viewU0, 0, i11, new int[]{0, 0}, 1);
                        return true;
                    }
                }
                return false;
            }
        }

        public static abstract class c<T extends AppBarLayout> {
            public abstract boolean a(@o0 T t10);
        }

        public BaseBehavior() {
        }

        private boolean M0(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10) {
            List listE = coordinatorLayout.E(t10);
            int size = listE.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                CoordinatorLayout.Behavior behaviorF = ((CoordinatorLayout.f) ((View) listE.get(i10)).getLayoutParams()).f();
                if (!(behaviorF instanceof ScrollingViewBehavior)) {
                    i10++;
                } else if (((ScrollingViewBehavior) behaviorF).Z() != 0) {
                    return true;
                }
            }
            return false;
        }

        private void N0(CoordinatorLayout coordinatorLayout, @o0 T t10) {
            int paddingTop = t10.getPaddingTop() + t10.x();
            int iB0 = b0() - paddingTop;
            int iT0 = t0(t10, iB0);
            if (iT0 >= 0) {
                View childAt = t10.getChildAt(iT0);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int iC = layoutParams.c();
                if ((iC & 17) == 17) {
                    int iX = -childAt.getTop();
                    int minimumHeight = -childAt.getBottom();
                    if (iT0 == 0 && t10.getFitsSystemWindows() && childAt.getFitsSystemWindows()) {
                        iX -= t10.x();
                    }
                    if (p0(iC, 2)) {
                        minimumHeight += childAt.getMinimumHeight();
                    } else if (p0(iC, 5)) {
                        int minimumHeight2 = childAt.getMinimumHeight() + minimumHeight;
                        if (iB0 < minimumHeight2) {
                            iX = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if (p0(iC, 32)) {
                        iX += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    k0(coordinatorLayout, t10, o1.a.e(m0(iB0, minimumHeight, iX) + paddingTop, -t10.y(), 0), 0.0f);
                }
            }
        }

        private void O0(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10, int i10, int i11, boolean z10) {
            View viewS0 = s0(t10, i10);
            boolean zL0 = false;
            if (viewS0 != null) {
                int iC = ((LayoutParams) viewS0.getLayoutParams()).c();
                if ((iC & 1) != 0) {
                    int minimumHeight = viewS0.getMinimumHeight();
                    if (i11 <= 0 || (iC & 12) == 0 ? !((iC & 2) == 0 || (-i10) < (viewS0.getBottom() - minimumHeight) - t10.x()) : (-i10) >= (viewS0.getBottom() - minimumHeight) - t10.x()) {
                        zL0 = true;
                    }
                }
            }
            if (t10.G()) {
                zL0 = t10.l0(r0(coordinatorLayout));
            }
            boolean zD0 = t10.d0(zL0);
            if (z10 || (zD0 && M0(coordinatorLayout, t10))) {
                if (t10.getBackground() != null) {
                    t10.getBackground().jumpToCurrentState();
                }
                if (t10.getForeground() != null) {
                    t10.getForeground().jumpToCurrentState();
                }
                if (t10.getStateListAnimator() != null) {
                    t10.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        private void j0(CoordinatorLayout coordinatorLayout, @o0 T t10) {
            if (y1.L0(coordinatorLayout)) {
                return;
            }
            y1.I1(coordinatorLayout, new b(t10, coordinatorLayout));
        }

        private void k0(CoordinatorLayout coordinatorLayout, @o0 T t10, int i10, float f10) {
            int iAbs = Math.abs(b0() - i10);
            float fAbs = Math.abs(f10);
            l0(coordinatorLayout, t10, i10, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t10.getHeight()) + 1.0f) * 150.0f));
        }

        private void l0(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11) {
            int iB0 = b0();
            if (iB0 == i10) {
                ValueAnimator valueAnimator = this.f77849n;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f77849n.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f77849n;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f77849n = valueAnimator3;
                valueAnimator3.setInterpolator(com.google.android.material.animation.c.f77801e);
                this.f77849n.addUpdateListener(new a(coordinatorLayout, t10));
            } else {
                valueAnimator2.cancel();
            }
            this.f77849n.setDuration(Math.min(i11, 600));
            this.f77849n.setIntValues(iB0, i10);
            this.f77849n.start();
        }

        private int m0(int i10, int i11, int i12) {
            return i10 < (i11 + i12) / 2 ? i11 : i12;
        }

        private boolean o0(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10, @o0 View view) {
            return t10.C() && coordinatorLayout.getHeight() - view.getHeight() <= t10.getHeight();
        }

        private static boolean p0(int i10, int i11) {
            return (i10 & i11) == i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean q0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (((LayoutParams) appBarLayout.getChildAt(i10).getLayoutParams()).f77876a != 0) {
                    return true;
                }
            }
            return false;
        }

        @q0
        private View r0(@o0 CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof x0) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        @q0
        private static View s0(@o0 AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int t0(@o0 T t10, int i10) {
            int childCount = t10.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t10.getChildAt(i11);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (p0(layoutParams.c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i12 = -i10;
                if (top <= i12 && bottom >= i12) {
                    return i11;
                }
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @q0
        public View u0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.f) childAt.getLayoutParams()).f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int x0(@o0 T t10, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = t10.getChildCount();
            int iX = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= childCount) {
                    break;
                }
                View childAt = t10.getChildAt(i11);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator interpolatorD = layoutParams.d();
                if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                    i11++;
                } else if (interpolatorD != null) {
                    int iC = layoutParams.c();
                    if ((iC & 1) != 0) {
                        iX = childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        if ((iC & 2) != 0) {
                            iX -= childAt.getMinimumHeight();
                        }
                    }
                    if (childAt.getFitsSystemWindows()) {
                        iX -= t10.x();
                    }
                    if (iX > 0) {
                        float f10 = iX;
                        return (childAt.getTop() + Math.round(interpolatorD.getInterpolation((iAbs - childAt.getTop()) / f10) * f10)) * Integer.signum(i10);
                    }
                }
            }
            return i10;
        }

        public boolean A0(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10, int i10) {
            super.t(coordinatorLayout, t10, i10);
            int iU = t10.u();
            SavedState savedState = this.f77850o;
            if (savedState == null || (iU & 8) != 0) {
                if (iU != 0) {
                    boolean z10 = (iU & 4) != 0;
                    if ((iU & 2) != 0) {
                        int i11 = -t10.z();
                        if (z10) {
                            k0(coordinatorLayout, t10, i11, 0.0f);
                        } else {
                            e0(coordinatorLayout, t10, i11);
                        }
                    } else if ((iU & 1) != 0) {
                        if (z10) {
                            k0(coordinatorLayout, t10, 0, 0.0f);
                        } else {
                            e0(coordinatorLayout, t10, 0);
                        }
                    }
                }
            } else if (savedState.f77853c) {
                e0(coordinatorLayout, t10, -t10.y());
            } else if (savedState.f77854d) {
                e0(coordinatorLayout, t10, 0);
            } else {
                View childAt = t10.getChildAt(savedState.f77855e);
                e0(coordinatorLayout, t10, (this.f77850o.f77857g ? childAt.getMinimumHeight() + t10.x() : Math.round(childAt.getHeight() * this.f77850o.f77856f)) + (-childAt.getBottom()));
            }
            t10.R();
            this.f77850o = null;
            U(o1.a.e(O(), -t10.y(), 0));
            O0(coordinatorLayout, t10, O(), 0, true);
            t10.L(O());
            j0(coordinatorLayout, t10);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
        public boolean u(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10, int i10, int i11, int i12, int i13) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) t10.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.X(t10, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), i13);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void y(CoordinatorLayout coordinatorLayout, @o0 T t10, View view, int i10, int i11, int[] iArr, int i12) {
            T t11;
            int i13;
            int iP;
            if (i11 == 0) {
                t11 = t10;
            } else {
                if (i11 < 0) {
                    i13 = -t10.y();
                    iP = t10.p() + i13;
                } else {
                    i13 = -t10.z();
                    iP = 0;
                }
                int i14 = i13;
                int i15 = iP;
                if (i14 != i15) {
                    t11 = t10;
                    iArr[1] = d0(coordinatorLayout, t11, i11, i14, i15);
                }
            }
            if (t11.G()) {
                t11.d0(t11.l0(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
        public void B(CoordinatorLayout coordinatorLayout, @o0 T t10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            T t11;
            int i15;
            if (i13 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                t11 = t10;
                i15 = i13;
                iArr[1] = d0(coordinatorLayout2, t11, i15, -t10.q(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
                t11 = t10;
                i15 = i13;
            }
            if (i15 == 0) {
                j0(coordinatorLayout2, t11);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public void F(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10, Parcelable parcelable) {
            if (!(parcelable instanceof SavedState)) {
                this.f77850o = null;
            } else {
                I0((SavedState) parcelable, true);
                this.f77850o.a();
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public Parcelable G(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            SavedState savedStateJ0 = J0(absSavedState, t10);
            return savedStateJ0 == null ? absSavedState : savedStateJ0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public boolean I(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10, @o0 View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10 = (i10 & 2) != 0 && (t10.G() || t10.I() || o0(coordinatorLayout, t10, view));
            if (z10 && (valueAnimator = this.f77849n) != null) {
                valueAnimator.cancel();
            }
            this.f77851p = null;
            this.f77848m = i11;
            return z10;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public void K(CoordinatorLayout coordinatorLayout, @o0 T t10, View view, int i10) {
            if (this.f77848m == 0 || i10 == 1) {
                N0(coordinatorLayout, t10);
                if (t10.G()) {
                    t10.d0(t10.l0(view));
                }
            }
            this.f77851p = new WeakReference<>(view);
        }

        void I0(@q0 SavedState savedState, boolean z10) {
            if (this.f77850o == null || z10) {
                this.f77850o = savedState;
            }
        }

        @q0
        SavedState J0(@q0 Parcelable parcelable, @o0 T t10) {
            int iO = O();
            int childCount = t10.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t10.getChildAt(i10);
                int bottom = childAt.getBottom() + iO;
                if (childAt.getTop() + iO <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = androidx.customview.view.AbsSavedState.f44504b;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z10 = iO == 0;
                    savedState.f77854d = z10;
                    savedState.f77853c = !z10 && (-iO) >= t10.y();
                    savedState.f77855e = i10;
                    savedState.f77857g = bottom == childAt.getMinimumHeight() + t10.x();
                    savedState.f77856f = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        public void K0(@q0 c cVar) {
            this.f77852q = cVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
        public int f0(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10, int i10, int i11, int i12) {
            CoordinatorLayout coordinatorLayout2;
            T t11;
            int iB0 = b0();
            int i13 = 0;
            if (i11 == 0 || iB0 < i11 || iB0 > i12) {
                coordinatorLayout2 = coordinatorLayout;
                t11 = t10;
                this.f77847l = 0;
            } else {
                int iE = o1.a.e(i10, i11, i12);
                if (iB0 != iE) {
                    int iX0 = t10.A() ? x0(t10, iE) : iE;
                    boolean zU = U(iX0);
                    int i14 = iB0 - iE;
                    this.f77847l = iE - iX0;
                    if (zU) {
                        while (i13 < t10.getChildCount()) {
                            LayoutParams layoutParams = (LayoutParams) t10.getChildAt(i13).getLayoutParams();
                            c cVarB = layoutParams.b();
                            if (cVarB != null && (layoutParams.c() & 1) != 0) {
                                cVarB.a(t10, t10.getChildAt(i13), O());
                            }
                            i13++;
                        }
                    }
                    if (!zU && t10.A()) {
                        coordinatorLayout.m(t10);
                    }
                    t10.L(O());
                    coordinatorLayout2 = coordinatorLayout;
                    t11 = t10;
                    O0(coordinatorLayout2, t11, iE, iE < iB0 ? -1 : 1, false);
                    i13 = i14;
                } else {
                    coordinatorLayout2 = coordinatorLayout;
                    t11 = t10;
                }
            }
            j0(coordinatorLayout2, t11);
            return i13;
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        int b0() {
            return O() + this.f77847l;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public boolean W(T t10) {
            c cVar = this.f77852q;
            if (cVar != null) {
                return cVar.a(t10);
            }
            WeakReference<View> weakReference = this.f77851p;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, int i10) {
            A0(coordinatorLayout, (AppBarLayout) view, i10);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
        public int Z(@o0 T t10) {
            return (-t10.q()) + t10.x();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
        public int a0(@o0 T t10) {
            return t10.y();
        }

        @m1
        boolean y0() {
            ValueAnimator valueAnimator = this.f77849n;
            return valueAnimator != null && valueAnimator.isRunning();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public void c0(@o0 CoordinatorLayout coordinatorLayout, @o0 T t10) {
            N0(coordinatorLayout, t10);
            if (t10.G()) {
                t10.d0(t10.l0(r0(coordinatorLayout)));
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        protected static class SavedState extends androidx.customview.view.AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            boolean f77853c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f77854d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f77855e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            float f77856f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            boolean f77857g;

            class a implements Parcelable.ClassLoaderCreator<SavedState> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                @q0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(@o0 Parcel parcel) {
                    return new SavedState(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                @o0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(@o0 Parcel parcel, ClassLoader classLoader) {
                    return new SavedState(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                @o0
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i10) {
                    return new SavedState[i10];
                }
            }

            public SavedState(@o0 Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f77853c = parcel.readByte() != 0;
                this.f77854d = parcel.readByte() != 0;
                this.f77855e = parcel.readInt();
                this.f77856f = parcel.readFloat();
                this.f77857g = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(@o0 Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f77853c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f77854d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f77855e);
                parcel.writeFloat(this.f77856f);
                parcel.writeByte(this.f77857g ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {

        public static abstract class a extends BaseBehavior.c<AppBarLayout> {
        }

        public Behavior() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean A0(@o0 CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout, int i10) {
            super.A0(coordinatorLayout, appBarLayout, i10);
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: B0 */
        public /* bridge */ /* synthetic */ boolean u(@o0 CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.u(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: C0 */
        public /* bridge */ /* synthetic */ void y(CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.y(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: D0 */
        public /* bridge */ /* synthetic */ void B(CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.B(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: E0 */
        public /* bridge */ /* synthetic */ void F(@o0 CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout, Parcelable parcelable) {
            super.F(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: F0 */
        public /* bridge */ /* synthetic */ Parcelable G(@o0 CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout) {
            return super.G(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: G0 */
        public /* bridge */ /* synthetic */ boolean I(@o0 CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout, @o0 View view, View view2, int i10, int i11) {
            return super.I(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: H0 */
        public /* bridge */ /* synthetic */ void K(CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout, View view, int i10) {
            super.K(coordinatorLayout, appBarLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void K0(@q0 BaseBehavior.c cVar) {
            super.K0(cVar);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean L(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 MotionEvent motionEvent) {
            return super.L(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ int N() {
            return super.N();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ int O() {
            return super.O();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean P() {
            return super.P();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean Q() {
            return super.Q();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ void S(boolean z10) {
            super.S(z10);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean T(int i10) {
            return super.T(i10);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean U(int i10) {
            return super.U(i10);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ void V(boolean z10) {
            super.V(z10);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean s(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 MotionEvent motionEvent) {
            return super.s(coordinatorLayout, view, motionEvent);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        public ScrollingViewBehavior() {
        }

        private static int g0(@o0 AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior behaviorF = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f();
            if (behaviorF instanceof BaseBehavior) {
                return ((BaseBehavior) behaviorF).b0();
            }
            return 0;
        }

        private void h0(@o0 View view, @o0 View view2) {
            CoordinatorLayout.Behavior behaviorF = ((CoordinatorLayout.f) view2.getLayoutParams()).f();
            if (behaviorF instanceof BaseBehavior) {
                y1.k1(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) behaviorF).f77847l) + b0()) - X(view2));
            }
        }

        private void i0(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.G()) {
                    appBarLayout.d0(appBarLayout.l0(view));
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean E(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 Rect rect, boolean z10) {
            AppBarLayout appBarLayoutW = W(coordinatorLayout.C(view));
            if (appBarLayoutW != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f77933d;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutW.T(false, !z10);
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ int N() {
            return super.N();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ int O() {
            return super.O();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean P() {
            return super.P();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean Q() {
            return super.Q();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ void S(boolean z10) {
            super.S(z10);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean T(int i10) {
            return super.T(i10);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean U(int i10) {
            return super.U(i10);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ void V(boolean z10) {
            super.V(z10);
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        float Y(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int iY = appBarLayout.y();
                int iP = appBarLayout.p();
                int iG0 = g0(appBarLayout);
                if ((iP == 0 || iY + iG0 > iP) && (i10 = iY - iP) != 0) {
                    return (iG0 / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        int a0(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).y() : view.getMeasuredHeight();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        @q0
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public AppBarLayout W(@o0 List<View> list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean m(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean p(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 View view2) {
            h0(view, view2);
            i0(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void q(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 View view2) {
            if (view2 instanceof AppBarLayout) {
                y1.I1(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, int i10) {
            super.t(coordinatorLayout, view, i10);
            return true;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean u(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, int i10, int i11, int i12, int i13) {
            return super.u(coordinatorLayout, view, i10, i11, i12, i13);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.Da);
            d0(typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.Ea, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    class a implements d1 {
        a() {
        }

        @Override // androidx.core.view.d1
        public o3 onApplyWindowInsets(View view, o3 o3Var) {
            return AppBarLayout.this.M(o3Var);
        }
    }

    public interface b<T extends AppBarLayout> {
        void a(T t10, int i10);
    }

    public static abstract class c {
        public abstract void a(@o0 AppBarLayout appBarLayout, @o0 View view, float f10);
    }

    public static class d extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final float f77880c = 0.3f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f77881a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f77882b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.x());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c
        public void a(@o0 AppBarLayout appBarLayout, @o0 View view, float f10) {
            b(this.f77881a, appBarLayout, view);
            float fAbs = this.f77881a.top - Math.abs(f10);
            if (fAbs > 0.0f) {
                view.setClipBounds(null);
                view.setTranslationY(0.0f);
                view.setAlpha(1.0f);
                return;
            }
            float fD = 1.0f - o1.a.d(Math.abs(fAbs / this.f77881a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.f77881a.height() * f77880c) * (1.0f - (fD * fD)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.f77882b);
            this.f77882b.offset(0, (int) (-fHeight));
            if (fHeight >= this.f77882b.height()) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            view.setClipBounds(this.f77882b);
        }
    }

    @Deprecated
    public interface e {
        void a(@r float f10, @l int i10);
    }

    public static abstract class f {
        public abstract void a(@r float f10, @l int i10, @x(from = 0.0d, to = 1.0d) float f11);
    }

    public interface g extends b<AppBarLayout> {
        @Override // com.google.android.material.appbar.AppBarLayout.b
        void a(AppBarLayout appBarLayout, int i10);
    }

    public AppBarLayout(@o0 Context context) {
        this(context, null);
    }

    private boolean B() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((LayoutParams) getChildAt(i10).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void D(final k kVar, @o0 final ColorStateList colorStateList) {
        final Integer numF = u.f(getContext(), a.c.f104679s2);
        this.f77836q = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.b(this.f77940a, colorStateList, kVar, numF, valueAnimator);
            }
        };
    }

    private void E(Context context, final k kVar) {
        kVar.m0(context);
        this.f77836q = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.a(this.f77944a, kVar, valueAnimator);
            }
        };
    }

    private void F() {
        Behavior behavior = this.A;
        BaseBehavior.SavedState savedStateJ0 = (behavior == null || this.f77821b == -1 || this.f77825f != 0) ? null : behavior.J0(androidx.customview.view.AbsSavedState.f44504b, this);
        this.f77821b = -1;
        this.f77822c = -1;
        this.f77823d = -1;
        if (savedStateJ0 != null) {
            this.A.I0(savedStateJ0, false);
        }
    }

    private boolean H() {
        return getBackground() instanceof k;
    }

    @q0
    private k J(Drawable drawable) {
        if (drawable instanceof k) {
            return (k) drawable;
        }
        ColorStateList colorStateListG = com.google.android.material.drawable.d.g(drawable);
        if (colorStateListG == null) {
            return null;
        }
        k kVar = new k();
        kVar.D0(colorStateListG);
        return kVar;
    }

    private Drawable K(@o0 Context context, @o0 Drawable drawable) {
        k kVarJ = J(drawable);
        if (kVarJ == null || kVarJ.J() == null) {
            return drawable;
        }
        this.f77842w = kVarJ.J().getDefaultColor();
        ColorStateList colorStateList = this.f77832m;
        if (colorStateList != null) {
            D(kVarJ, colorStateList);
            return kVarJ;
        }
        E(context, kVarJ);
        return kVarJ;
    }

    private void U(boolean z10, boolean z11, boolean z12) {
        this.f77825f = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    public static /* synthetic */ void a(AppBarLayout appBarLayout, k kVar, ValueAnimator valueAnimator) {
        appBarLayout.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        kVar.C0(fFloatValue);
        Drawable drawable = appBarLayout.f77843x;
        if (drawable instanceof k) {
            ((k) drawable).C0(fFloatValue);
        }
        Iterator<e> it = appBarLayout.f77837r.iterator();
        while (it.hasNext()) {
            it.next().a(fFloatValue, kVar.P());
        }
        Iterator<f> it2 = appBarLayout.f77838s.iterator();
        while (it2.hasNext()) {
            it2.next().a(fFloatValue, kVar.P(), fFloatValue / appBarLayout.f77845z);
        }
    }

    public static /* synthetic */ void b(AppBarLayout appBarLayout, ColorStateList colorStateList, k kVar, Integer num, ValueAnimator valueAnimator) {
        Integer num2;
        appBarLayout.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int iT = u.t(appBarLayout.f77842w, colorStateList.getDefaultColor(), fFloatValue);
        kVar.D0(ColorStateList.valueOf(iT));
        if (appBarLayout.f77843x != null && (num2 = appBarLayout.f77844y) != null && num2.equals(num)) {
            appBarLayout.f77843x.setTint(iT);
        }
        if (!appBarLayout.f77837r.isEmpty()) {
            for (e eVar : appBarLayout.f77837r) {
                if (kVar.J() != null) {
                    eVar.a(0.0f, iT);
                }
            }
        }
        if (appBarLayout.f77838s.isEmpty()) {
            return;
        }
        Iterator<f> it = appBarLayout.f77838s.iterator();
        while (it.hasNext()) {
            it.next().a(0.0f, iT, fFloatValue);
        }
    }

    private boolean b0(boolean z10) {
        if (this.f77829j == z10) {
            return false;
        }
        this.f77829j = z10;
        refreshDrawableState();
        return true;
    }

    private void j() {
        WeakReference<View> weakReference = this.f77834o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f77834o = null;
    }

    @q0
    private Integer k() {
        Drawable drawable = this.f77843x;
        if (drawable instanceof k) {
            return Integer.valueOf(((k) drawable).P());
        }
        ColorStateList colorStateListG = com.google.android.material.drawable.d.g(drawable);
        if (colorStateListG != null) {
            return Integer.valueOf(colorStateListG.getDefaultColor());
        }
        return null;
    }

    private boolean k0() {
        return this.f77843x != null && x() > 0;
    }

    @q0
    private View l(@q0 View view) {
        int i10;
        if (this.f77834o == null && (i10 = this.f77833n) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f77833n);
            }
            if (viewFindViewById != null) {
                this.f77834o = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f77834o;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean m0() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                return true;
            }
        }
        return false;
    }

    private void n0(float f10, float f11) {
        ValueAnimator valueAnimator = this.f77835p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        this.f77835p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f77839t);
        this.f77835p.setInterpolator(this.f77840u);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f77836q;
        if (animatorUpdateListener != null) {
            this.f77835p.addUpdateListener(animatorUpdateListener);
        }
        this.f77835p.start();
    }

    private void o0() {
        setWillNotDraw(!k0());
    }

    boolean A() {
        return this.f77824e;
    }

    boolean C() {
        return y() != 0;
    }

    public boolean G() {
        return this.f77831l;
    }

    public boolean I() {
        return this.f77830k;
    }

    void L(int i10) {
        this.f77820a = i10;
        if (!willNotDraw()) {
            postInvalidateOnAnimation();
        }
        List<b> list = this.f77827h;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f77827h.get(i11);
                if (bVar != null) {
                    bVar.a(this, i10);
                }
            }
        }
    }

    o3 M(o3 o3Var) {
        o3 o3Var2 = getFitsSystemWindows() ? o3Var : null;
        if (!Objects.equals(this.f77826g, o3Var2)) {
            this.f77826g = o3Var2;
            o0();
            requestLayout();
        }
        return o3Var;
    }

    @Deprecated
    @y5.a
    public boolean N(@o0 e eVar) {
        return this.f77837r.remove(eVar);
    }

    @y5.a
    public boolean O(@o0 f fVar) {
        return this.f77838s.remove(fVar);
    }

    public void P(@q0 b bVar) {
        List<b> list = this.f77827h;
        if (list == null || bVar == null) {
            return;
        }
        list.remove(bVar);
    }

    public void Q(g gVar) {
        P(gVar);
    }

    void R() {
        this.f77825f = 0;
    }

    public void S(boolean z10) {
        T(z10, isLaidOut());
    }

    public void T(boolean z10, boolean z11) {
        U(z10, z11, true);
    }

    public void V(boolean z10) {
        this.f77831l = z10;
    }

    public void W(@q0 ColorStateList colorStateList) {
        if (this.f77832m != colorStateList) {
            this.f77832m = colorStateList;
            setBackground(getBackground());
        }
    }

    public void X(@q0 View view) {
        this.f77833n = -1;
        if (view == null) {
            j();
        } else {
            this.f77834o = new WeakReference<>(view);
        }
    }

    public void Y(@d0 int i10) {
        this.f77833n = i10;
        j();
    }

    public boolean Z(boolean z10) {
        this.f77828i = true;
        return b0(z10);
    }

    public void a0(boolean z10) {
        this.f77828i = z10;
    }

    @Deprecated
    public void c(@o0 e eVar) {
        this.f77837r.add(eVar);
    }

    public boolean c0(boolean z10) {
        return e0(z10, true);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @o0
    public CoordinatorLayout.Behavior<AppBarLayout> d() {
        Behavior behavior = new Behavior();
        this.A = behavior;
        return behavior;
    }

    boolean d0(boolean z10) {
        return e0(z10, !this.f77828i);
    }

    @Override // android.view.View
    public void draw(@o0 Canvas canvas) {
        super.draw(canvas);
        if (k0()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f77820a);
            this.f77843x.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f77843x;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public void e(@o0 f fVar) {
        this.f77838s.add(fVar);
    }

    boolean e0(boolean z10, boolean z11) {
        if (!z11 || this.f77830k == z10) {
            return false;
        }
        this.f77830k = z10;
        refreshDrawableState();
        if (!(getBackground() instanceof k)) {
            return true;
        }
        if (this.f77832m != null) {
            n0(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f77831l) {
            return true;
        }
        n0(z10 ? 0.0f : this.f77845z, z10 ? this.f77845z : 0.0f);
        return true;
    }

    public void f(@q0 b bVar) {
        if (this.f77827h == null) {
            this.f77827h = new ArrayList();
        }
        if (bVar == null || this.f77827h.contains(bVar)) {
            return;
        }
        this.f77827h.add(bVar);
    }

    void f0(int i10) {
        this.f77825f = i10;
    }

    public void g(g gVar) {
        f(gVar);
    }

    public void g0(@q0 Drawable drawable) {
        Drawable drawable2 = this.f77843x;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.f77843x = drawable != null ? drawable.mutate() : null;
            this.f77844y = k();
            Drawable drawable3 = this.f77843x;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f77843x.setState(getDrawableState());
                }
                this.f77843x.setLayoutDirection(getLayoutDirection());
                this.f77843x.setVisible(getVisibility() == 0, false);
                this.f77843x.setCallback(this);
            }
            o0();
            postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void h() {
        this.f77837r.clear();
    }

    public void h0(@l int i10) {
        g0(new ColorDrawable(i10));
    }

    public void i() {
        this.f77838s.clear();
    }

    public void i0(@v int i10) {
        g0(e.a.b(getContext(), i10));
    }

    @Deprecated
    public void j0(float f10) {
        com.google.android.material.appbar.d.b(this, f10);
    }

    boolean l0(@q0 View view) {
        View viewL = l(view);
        if (viewL != null) {
            view = viewL;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.l.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        if (this.f77841v == null) {
            this.f77841v = new int[4];
        }
        int[] iArr = this.f77841v;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f77829j;
        int i11 = a.c.f104569kc;
        if (!z10) {
            i11 = -i11;
        }
        iArr[0] = i11;
        iArr[1] = (z10 && this.f77830k) ? a.c.f104584lc : -a.c.f104584lc;
        int i12 = a.c.f104509gc;
        if (!z10) {
            i12 = -i12;
        }
        iArr[2] = i12;
        iArr[3] = (z10 && this.f77830k) ? a.c.f104494fc : -a.c.f104494fc;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        boolean z11 = true;
        if (getFitsSystemWindows() && m0()) {
            int iX = x();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                y1.k1(getChildAt(childCount), iX);
            }
        }
        F();
        this.f77824e = false;
        int childCount2 = getChildCount();
        int i14 = 0;
        while (true) {
            if (i14 >= childCount2) {
                break;
            }
            if (((LayoutParams) getChildAt(i14).getLayoutParams()).d() != null) {
                this.f77824e = true;
                break;
            }
            i14++;
        }
        Drawable drawable = this.f77843x;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), x());
        }
        if (this.f77828i) {
            return;
        }
        if (!this.f77831l && !B()) {
            z11 = false;
        }
        b0(z11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && getFitsSystemWindows() && m0()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = o1.a.e(getMeasuredHeight() + x(), 0, View.MeasureSpec.getSize(i11));
            } else if (mode == 0) {
                measuredHeight += x();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        F();
    }

    int p() {
        int iMin;
        int minimumHeight;
        int i10 = this.f77822c;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = layoutParams.f77876a;
                if ((i12 & 5) != 5) {
                    if (i11 > 0) {
                        break;
                    }
                } else {
                    int i13 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    if ((i12 & 8) != 0) {
                        minimumHeight = childAt.getMinimumHeight();
                    } else if ((i12 & 2) != 0) {
                        minimumHeight = measuredHeight - childAt.getMinimumHeight();
                    } else {
                        iMin = i13 + measuredHeight;
                        if (childCount == 0 && childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - x());
                        }
                        i11 += iMin;
                    }
                    iMin = minimumHeight + i13;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - x());
                    }
                    i11 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i11);
        this.f77822c = iMax;
        return iMax;
    }

    int q() {
        int i10 = this.f77823d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + childAt.getMeasuredHeight();
                int i12 = layoutParams.f77876a;
                if ((i12 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i12 & 2) != 0) {
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
            i11++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.f77823d = iMax;
        return iMax;
    }

    @d0
    public int r() {
        return this.f77833n;
    }

    @q0
    public k s() {
        Drawable background = getBackground();
        if (background instanceof k) {
            return (k) background;
        }
        return null;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(K(getContext(), drawable));
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.shape.l.d(this, f10);
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f77843x;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    public final int t() {
        int iX = x();
        int minimumHeight = getMinimumHeight();
        if (minimumHeight != 0) {
            int i10 = (minimumHeight * 2) + iX;
            return i10 < getHeight() ? i10 : minimumHeight + iX;
        }
        int childCount = getChildCount();
        int minimumHeight2 = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
        if (minimumHeight2 == 0) {
            return getHeight() / 3;
        }
        int i11 = (minimumHeight2 * 2) + iX;
        return i11 < getHeight() ? i11 : minimumHeight2 + iX;
    }

    int u() {
        return this.f77825f;
    }

    @q0
    public Drawable v() {
        return this.f77843x;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@o0 Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f77843x;
    }

    @Deprecated
    public float w() {
        return 0.0f;
    }

    @m1
    final int x() {
        o3 o3Var = this.f77826g;
        if (o3Var != null) {
            return o3Var.r();
        }
        return 0;
    }

    public final int y() {
        int i10 = this.f77821b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = layoutParams.f77876a;
                if ((i12 & 1) == 0) {
                    break;
                }
                int iX = measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + minimumHeight;
                if (i11 == 0 && childAt.getFitsSystemWindows()) {
                    iX -= x();
                }
                minimumHeight = iX;
                if ((i12 & 2) != 0) {
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
            i11++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.f77821b = iMax;
        return iMax;
    }

    int z() {
        return y();
    }

    public AppBarLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104511h);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = G;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f77821b = -1;
        this.f77822c = -1;
        this.f77823d = -1;
        this.f77825f = 0;
        this.f77837r = new ArrayList();
        this.f77838s = new LinkedHashSet<>();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            com.google.android.material.appbar.d.a(this);
        }
        com.google.android.material.appbar.d.c(this, attributeSet, i10, i11);
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.f106331a, i10, i11, new int[0]);
        this.f77832m = com.google.android.material.resources.c.a(context2, typedArrayK, a.o.f106437h);
        this.f77839t = com.google.android.material.resources.b.h(context2, a.c.O9, getResources().getInteger(a.i.f105765a));
        this.f77840u = com.google.android.material.motion.k.g(context2, a.c.f104507ga, com.google.android.material.animation.c.f77797a);
        if (typedArrayK.hasValue(a.o.f106407f)) {
            U(typedArrayK.getBoolean(a.o.f106407f, false), false, false);
        }
        if (typedArrayK.hasValue(a.o.f106392e)) {
            com.google.android.material.appbar.d.b(this, typedArrayK.getDimensionPixelSize(a.o.f106392e, 0));
        }
        setBackground(typedArrayK.getDrawable(a.o.f106346b));
        if (typedArrayK.hasValue(a.o.f106376d)) {
            setKeyboardNavigationCluster(typedArrayK.getBoolean(a.o.f106376d, false));
        }
        if (typedArrayK.hasValue(a.o.f106361c)) {
            setTouchscreenBlocksFocus(typedArrayK.getBoolean(a.o.f106361c, false));
        }
        this.f77845z = getResources().getDimension(a.f.f105245e);
        this.f77831l = typedArrayK.getBoolean(a.o.f106422g, false);
        this.f77833n = typedArrayK.getResourceId(a.o.f106452i, -1);
        g0(typedArrayK.getDrawable(a.o.f106467j));
        typedArrayK.recycle();
        y1.l2(this, new a());
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f77864d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f77865e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f77866f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f77867g = 4;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f77868h = 8;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f77869i = 16;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f77870j = 32;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final int f77871k = 5;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f77872l = 17;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f77873m = 10;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f77874n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f77875o = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f77876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f77877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Interpolator f77878c;

        @c1({c1.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        @c1({c1.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface b {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f77876a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.f106557p);
            this.f77876a = typedArrayObtainStyledAttributes.getInt(a.o.f106587r, 0);
            f(typedArrayObtainStyledAttributes.getInt(a.o.f106572q, 0));
            if (typedArrayObtainStyledAttributes.hasValue(a.o.f106602s)) {
                this.f77878c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(a.o.f106602s, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        @q0
        private c a(int i10) {
            if (i10 != 1) {
                return null;
            }
            return new d();
        }

        @q0
        public c b() {
            return this.f77877b;
        }

        public int c() {
            return this.f77876a;
        }

        public Interpolator d() {
            return this.f77878c;
        }

        boolean e() {
            int i10 = this.f77876a;
            return (i10 & 1) == 1 && (i10 & 10) != 0;
        }

        public void f(int i10) {
            this.f77877b = a(i10);
        }

        public void g(@q0 c cVar) {
            this.f77877b = cVar;
        }

        public void h(int i10) {
            this.f77876a = i10;
        }

        public void i(Interpolator interpolator) {
            this.f77878c = interpolator;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f77876a = 1;
        }

        public LayoutParams(int i10, int i11, float f10) {
            super(i10, i11, f10);
            this.f77876a = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f77876a = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f77876a = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f77876a = 1;
        }

        public LayoutParams(@o0 LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.f77876a = 1;
            this.f77876a = layoutParams.f77876a;
            this.f77877b = layoutParams.f77877b;
            this.f77878c = layoutParams.f77878c;
        }
    }
}