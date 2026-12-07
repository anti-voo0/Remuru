package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.appcompat.widget.s0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.d1;
import androidx.core.view.d4;
import androidx.core.view.o3;
import androidx.core.view.y1;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import com.google.android.material.internal.h0;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = -2;
    public static final int D = -1;
    public static final int E = 0;
    static final int F = 250;
    static final int G = 180;
    private static final int I = 150;
    private static final int J = 75;
    private static final float M = 0.8f;
    static final int O = 0;
    static final int P = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f80887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f80888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f80889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f80890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f80891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f80892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final ViewGroup f80893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f80894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    protected final SnackbarBaseLayout f80895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    private final com.google.android.material.snackbar.a f80896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f80897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f80898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private q f80899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f80900n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @x0(29)
    private final Runnable f80901o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f80902p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f80903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f80904r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f80905s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f80906t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f80907u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f80908v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<s<B>> f80909w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Behavior f80910x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private final AccessibilityManager f80911y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @o0
    d.b f80912z;
    private static final TimeInterpolator H = com.google.android.material.animation.c.f77798b;
    private static final TimeInterpolator K = com.google.android.material.animation.c.f77797a;
    private static final TimeInterpolator L = com.google.android.material.animation.c.f77800d;
    private static final int[] Q = {a.c.Ub};
    private static final String R = BaseTransientBottomBar.class.getSimpleName();

    @o0
    static final Handler N = new Handler(Looper.getMainLooper(), new h());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @o0
        private final t f80913u = new t(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void d0(@o0 BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f80913u.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean O(View view) {
            return this.f80913u.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean s(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 MotionEvent motionEvent) {
            this.f80913u.b(coordinatorLayout, view, motionEvent);
            return super.s(coordinatorLayout, view, motionEvent);
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    protected static class SnackbarBaseLayout extends FrameLayout {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final View.OnTouchListener f80914m = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private BaseTransientBottomBar<?> f80915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        com.google.android.material.shape.r f80916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f80917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f80918d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f80919e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f80920f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f80921g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ColorStateList f80922h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private PorterDuff.Mode f80923i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @q0
        private Rect f80924j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f80925k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f80926l;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected SnackbarBaseLayout(@o0 Context context) {
            this(context, null);
        }

        static void b(SnackbarBaseLayout snackbarBaseLayout, BaseTransientBottomBar baseTransientBottomBar) {
            snackbarBaseLayout.f80915a = baseTransientBottomBar;
        }

        @o0
        private Drawable d() {
            int iV = com.google.android.material.color.u.v(this, a.c.f104679s2, a.c.Y1, g());
            com.google.android.material.shape.r rVar = this.f80916b;
            Drawable drawableY = rVar != null ? BaseTransientBottomBar.y(iV, rVar) : BaseTransientBottomBar.x(iV, getResources());
            ColorStateList colorStateList = this.f80922h;
            if (colorStateList != null) {
                drawableY.setTintList(colorStateList);
            }
            return drawableY;
        }

        private void l(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f80915a = baseTransientBottomBar;
        }

        private void m(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f80924j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        void c(ViewGroup viewGroup) {
            this.f80925k = true;
            viewGroup.addView(this);
            this.f80925k = false;
        }

        float e() {
            return this.f80919e;
        }

        int f() {
            return this.f80917c;
        }

        float g() {
            return this.f80918d;
        }

        int h() {
            return this.f80921g;
        }

        int i() {
            return this.f80920f;
        }

        void j(boolean z10) {
            setPaddingRelative(getPaddingStart(), getPaddingTop(), z10 ? 0 : this.f80926l, getPaddingBottom());
        }

        void k(int i10) {
            this.f80917c = i10;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f80915a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.U();
            }
            requestApplyInsets();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f80915a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.V();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f80915a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.W();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f80920f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f80920f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        @Override // android.view.View
        public void setBackground(@q0 Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@q0 Drawable drawable) {
            if (drawable != null && this.f80922h != null) {
                drawable = drawable.mutate();
                drawable.setTintList(this.f80922h);
                drawable.setTintMode(this.f80923i);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(@q0 ColorStateList colorStateList) {
            this.f80922h = colorStateList;
            if (getBackground() != null) {
                Drawable drawableMutate = getBackground().mutate();
                drawableMutate.setTintList(colorStateList);
                drawableMutate.setTintMode(this.f80923i);
                if (drawableMutate != getBackground()) {
                    super.setBackgroundDrawable(drawableMutate);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@q0 PorterDuff.Mode mode) {
            this.f80923i = mode;
            if (getBackground() != null) {
                Drawable drawableMutate = getBackground().mutate();
                drawableMutate.setTintMode(mode);
                if (drawableMutate != getBackground()) {
                    super.setBackgroundDrawable(drawableMutate);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f80925k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f80915a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.s0();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(@q0 View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f80914m);
            super.setOnClickListener(onClickListener);
        }

        protected SnackbarBaseLayout(@o0 Context context, AttributeSet attributeSet) {
            super(q5.a.d(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, a.o.f106466id);
            if (typedArrayObtainStyledAttributes.hasValue(a.o.f106571pd)) {
                setElevation(typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.f106571pd, 0));
            }
            this.f80917c = typedArrayObtainStyledAttributes.getInt(a.o.f106511ld, 0);
            if (typedArrayObtainStyledAttributes.hasValue(a.o.f106601rd) || typedArrayObtainStyledAttributes.hasValue(a.o.f106616sd)) {
                this.f80916b = com.google.android.material.shape.r.l(context2, attributeSet, 0, 0, 0).m();
            }
            this.f80918d = typedArrayObtainStyledAttributes.getFloat(a.o.f106526md, 1.0f);
            setBackgroundTintList(com.google.android.material.resources.c.a(context2, typedArrayObtainStyledAttributes, a.o.f106541nd));
            setBackgroundTintMode(g0.t(typedArrayObtainStyledAttributes.getInt(a.o.f106556od, -1), PorterDuff.Mode.SRC_IN));
            this.f80919e = typedArrayObtainStyledAttributes.getFloat(a.o.f106496kd, 1.0f);
            this.f80920f = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.f106481jd, -1);
            this.f80921g = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.f106586qd, -1);
            typedArrayObtainStyledAttributes.recycle();
            this.f80926l = getPaddingEnd();
            setOnTouchListener(f80914m);
            setFocusable(true);
            if (getBackground() == null) {
                setBackground(d());
            }
        }
    }

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80927a;

        a(int i10) {
            this.f80927a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.X(this.f80927a);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f80895i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f80895i.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f80895i.setScaleY(fFloatValue);
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.Y();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f80896j.a(BaseTransientBottomBar.this.f80889c - BaseTransientBottomBar.this.f80887a, BaseTransientBottomBar.this.f80887a);
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f80895i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80933a;

        f(int i10) {
            this.f80933a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.X(this.f80933a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f80896j.b(0, BaseTransientBottomBar.this.f80888b);
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f80895i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    class h implements Handler.Callback {
        h() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@o0 Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).m0();
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).O(message.arg1);
            return true;
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f80895i == null || baseTransientBottomBar.f80894h == null) {
                return;
            }
            int iHeight = (h0.a(BaseTransientBottomBar.this.f80894h).height() - BaseTransientBottomBar.this.M()) + ((int) BaseTransientBottomBar.this.f80895i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.f80906t) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.f80907u = baseTransientBottomBar2.f80906t;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f80895i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                String unused = BaseTransientBottomBar.R;
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.f80907u = baseTransientBottomBar3.f80906t;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (BaseTransientBottomBar.this.f80906t - iHeight) + marginLayoutParams.bottomMargin;
            BaseTransientBottomBar.this.f80895i.requestLayout();
        }
    }

    class j implements d1 {
        j() {
        }

        @Override // androidx.core.view.d1
        @o0
        public o3 onApplyWindowInsets(View view, @o0 o3 o3Var) {
            BaseTransientBottomBar.this.f80902p = o3Var.o();
            BaseTransientBottomBar.this.f80903q = o3Var.p();
            BaseTransientBottomBar.this.f80904r = o3Var.q();
            BaseTransientBottomBar.this.s0();
            return o3Var;
        }
    }

    class k extends androidx.core.view.a {
        k() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.a(1048576);
            b0Var.s1(true);
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (i10 != 1048576) {
                return super.performAccessibilityAction(view, i10, bundle);
            }
            BaseTransientBottomBar.this.z();
            return true;
        }
    }

    class l implements d.b {
        l() {
        }

        @Override // com.google.android.material.snackbar.d.b
        public void a() {
            Handler handler = BaseTransientBottomBar.N;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.d.b
        public void b(int i10) {
            Handler handler = BaseTransientBottomBar.N;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }
    }

    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.X(3);
        }
    }

    class n implements SwipeDismissBehavior.c {
        n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(@o0 View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.A(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i10) {
            if (i10 == 0) {
                com.google.android.material.snackbar.d.c().l(BaseTransientBottomBar.this.f80912z);
            } else if (i10 == 1 || i10 == 2) {
                com.google.android.material.snackbar.d.c().k(BaseTransientBottomBar.this.f80912z);
            }
        }
    }

    class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f80895i;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.f80895i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f80895i.f() == 1) {
                BaseTransientBottomBar.this.o0();
            } else {
                BaseTransientBottomBar.this.q0();
            }
        }
    }

    class p extends AnimatorListenerAdapter {
        p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.Y();
        }
    }

    static class q implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final WeakReference<BaseTransientBottomBar> f80944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private final WeakReference<View> f80945b;

        private q(@o0 BaseTransientBottomBar baseTransientBottomBar, @o0 View view) {
            this.f80944a = new WeakReference<>(baseTransientBottomBar);
            this.f80945b = new WeakReference<>(view);
        }

        static q a(@o0 BaseTransientBottomBar baseTransientBottomBar, @o0 View view) {
            q qVar = new q(baseTransientBottomBar, view);
            if (view.isAttachedToWindow()) {
                g0.b(view, qVar);
            }
            view.addOnAttachStateChangeListener(qVar);
            return qVar;
        }

        private boolean d() {
            if (this.f80944a.get() != null) {
                return false;
            }
            c();
            return true;
        }

        @q0
        View b() {
            return this.f80945b.get();
        }

        void c() {
            if (this.f80945b.get() != null) {
                this.f80945b.get().removeOnAttachStateChangeListener(this);
                g0.u(this.f80945b.get(), this);
            }
            this.f80945b.clear();
            this.f80944a.clear();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (d() || !this.f80944a.get().f80900n) {
                return;
            }
            this.f80944a.get().Z();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (d()) {
                return;
            }
            g0.b(view, this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (d()) {
                return;
            }
            g0.u(view, this);
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface r {
    }

    public static abstract class s<B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f80946a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f80947b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f80948c = 2;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f80949d = 3;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f80950e = 4;

        @c1({c1.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public void a(B b10, int i10) {
        }

        public void b(B b10) {
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d.b f80951a;

        public t(@o0 SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.Z(0.1f);
            swipeDismissBehavior.W(0.6f);
            swipeDismissBehavior.a0(0);
        }

        public boolean a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        public void b(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.P(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.d.c().k(this.f80951a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.d.c().l(this.f80951a);
            }
        }

        public void c(@o0 BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f80951a = baseTransientBottomBar.f80912z;
        }
    }

    @Deprecated
    public interface u extends com.google.android.material.snackbar.a {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.g0(from = -2)
    @Retention(RetentionPolicy.SOURCE)
    public @interface v {
    }

    protected BaseTransientBottomBar(@o0 ViewGroup viewGroup, @o0 View view, @o0 com.google.android.material.snackbar.a aVar) {
        this(viewGroup.getContext(), viewGroup, view, aVar);
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f80890d);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    private ValueAnimator I(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f80892f);
        valueAnimatorOfFloat.addUpdateListener(new c());
        return valueAnimatorOfFloat;
    }

    private int K() {
        int height = this.f80895i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f80895i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int M() {
        int[] iArr = new int[2];
        this.f80895i.getLocationInWindow(iArr);
        return this.f80895i.getHeight() + iArr[1];
    }

    private boolean T() {
        ViewGroup.LayoutParams layoutParams = this.f80895i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams).f() instanceof SwipeDismissBehavior);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        this.f80905s = w();
        s0();
    }

    private void i0(CoordinatorLayout.f fVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorH = this.f80910x;
        if (swipeDismissBehaviorH == null) {
            swipeDismissBehaviorH = H();
        }
        if (swipeDismissBehaviorH instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorH).d0(this);
        }
        swipeDismissBehaviorH.X(new n());
        fVar.q(swipeDismissBehaviorH);
        if (C() == null) {
            fVar.f42029g = 80;
        }
    }

    private boolean k0() {
        return this.f80906t > 0 && !this.f80898l && T() && C() == null;
    }

    private void n0() {
        if (j0()) {
            u();
            return;
        }
        if (this.f80895i.getParent() != null) {
            this.f80895i.setVisibility(0);
        }
        Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        ValueAnimator valueAnimatorB = B(0.0f, 1.0f);
        ValueAnimator valueAnimatorI = I(M, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorB, valueAnimatorI);
        animatorSet.setDuration(this.f80887a);
        animatorSet.addListener(new p());
        animatorSet.start();
    }

    private void p0(int i10) {
        ValueAnimator valueAnimatorB = B(1.0f, 0.0f);
        valueAnimatorB.setDuration(this.f80888b);
        valueAnimatorB.addListener(new a(i10));
        valueAnimatorB.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        int iK = K();
        this.f80895i.setTranslationY(iK);
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iK, 0);
        valueAnimator.setInterpolator(this.f80891e);
        valueAnimator.setDuration(this.f80889c);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e());
        valueAnimator.start();
    }

    private void r0(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, K());
        valueAnimator.setInterpolator(this.f80891e);
        valueAnimator.setDuration(this.f80889c);
        valueAnimator.addListener(new f(i10));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0() {
        ViewGroup.LayoutParams layoutParams = this.f80895i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || this.f80895i.f80924j == null || this.f80895i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i10 = this.f80895i.f80924j.bottom + (C() != null ? this.f80905s : this.f80902p);
        int i11 = this.f80895i.f80924j.left + this.f80903q;
        int i12 = this.f80895i.f80924j.right + this.f80904r;
        int i13 = this.f80895i.f80924j.top;
        boolean z10 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
        if (z10) {
            marginLayoutParams.bottomMargin = i10;
            marginLayoutParams.leftMargin = i11;
            marginLayoutParams.rightMargin = i12;
            marginLayoutParams.topMargin = i13;
            this.f80895i.requestLayout();
        }
        if ((z10 || this.f80907u != this.f80906t) && Build.VERSION.SDK_INT >= 29 && k0()) {
            this.f80895i.removeCallbacks(this.f80901o);
            this.f80895i.post(this.f80901o);
        }
    }

    private void v(int i10) {
        if (this.f80895i.f() == 1) {
            p0(i10);
        } else {
            r0(i10);
        }
    }

    private int w() {
        if (C() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        C().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f80893g.getLocationOnScreen(iArr2);
        return (this.f80893g.getHeight() + iArr2[1]) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static GradientDrawable x(@androidx.annotation.l int i10, @o0 Resources resources) {
        float dimension = resources.getDimension(a.f.Fh);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static com.google.android.material.shape.k y(@androidx.annotation.l int i10, @o0 com.google.android.material.shape.r rVar) {
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k(rVar);
        kVar.D0(ColorStateList.valueOf(i10));
        return kVar;
    }

    protected void A(int i10) {
        com.google.android.material.snackbar.d.c().b(this.f80912z, i10);
    }

    @q0
    public View C() {
        q qVar = this.f80899m;
        if (qVar == null) {
            return null;
        }
        return qVar.b();
    }

    public int D() {
        return this.f80895i.f();
    }

    public Behavior E() {
        return this.f80910x;
    }

    @o0
    public Context F() {
        return this.f80894h;
    }

    public int G() {
        return this.f80897k;
    }

    @o0
    protected SwipeDismissBehavior<? extends View> H() {
        return new Behavior();
    }

    @j0
    protected int J() {
        return N() ? a.k.f105829f0 : a.k.f105822c;
    }

    @o0
    public View L() {
        return this.f80895i;
    }

    protected boolean N() {
        TypedArray typedArrayObtainStyledAttributes = this.f80894h.obtainStyledAttributes(Q);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    final void O(int i10) {
        if (j0() && this.f80895i.getVisibility() == 0) {
            v(i10);
        } else {
            X(i10);
        }
    }

    public boolean P() {
        return this.f80900n;
    }

    public boolean Q() {
        return this.f80898l;
    }

    public boolean R() {
        return com.google.android.material.snackbar.d.c().e(this.f80912z);
    }

    public boolean S() {
        return com.google.android.material.snackbar.d.c().f(this.f80912z);
    }

    void U() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f80895i.getRootWindowInsets()) == null) {
            return;
        }
        this.f80906t = s0.a(d4.a(rootWindowInsets));
        s0();
    }

    void V() {
        if (S()) {
            N.post(new m());
        }
    }

    void W() {
        if (this.f80908v) {
            n0();
            this.f80908v = false;
        }
    }

    void X(int i10) {
        com.google.android.material.snackbar.d.c().i(this.f80912z);
        List<s<B>> list = this.f80909w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f80909w.get(size).a(this, i10);
            }
        }
        ViewParent parent = this.f80895i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f80895i);
        }
    }

    void Y() {
        com.google.android.material.snackbar.d.c().j(this.f80912z);
        List<s<B>> list = this.f80909w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f80909w.get(size).b(this);
            }
        }
    }

    @o0
    public B a0(@q0 s<B> sVar) {
        List<s<B>> list;
        if (sVar == null || (list = this.f80909w) == null) {
            return this;
        }
        list.remove(sVar);
        return this;
    }

    @o0
    public B b0(@d0 int i10) {
        View viewFindViewById = this.f80893g.findViewById(i10);
        if (viewFindViewById != null) {
            return (B) c0(viewFindViewById);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Unable to find anchor view with id: ", i10));
    }

    @o0
    public B c0(@q0 View view) {
        q qVar = this.f80899m;
        if (qVar != null) {
            qVar.c();
        }
        this.f80899m = view == null ? null : q.a(this, view);
        return this;
    }

    public void d0(boolean z10) {
        this.f80900n = z10;
    }

    @o0
    public B e0(int i10) {
        this.f80895i.k(i10);
        return this;
    }

    @o0
    public B f0(Behavior behavior) {
        this.f80910x = behavior;
        return this;
    }

    @o0
    public B g0(int i10) {
        this.f80897k = i10;
        return this;
    }

    @o0
    public B h0(boolean z10) {
        this.f80898l = z10;
        return this;
    }

    boolean j0() {
        AccessibilityManager accessibilityManager = this.f80911y;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public void l0() {
        com.google.android.material.snackbar.d.c().n(G(), this.f80912z);
    }

    final void m0() {
        if (this.f80895i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f80895i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                i0((CoordinatorLayout.f) layoutParams);
            }
            this.f80895i.c(this.f80893g);
            Z();
            this.f80895i.setVisibility(4);
        }
        if (this.f80895i.isLaidOut()) {
            n0();
        } else {
            this.f80908v = true;
        }
    }

    @o0
    public B t(@q0 s<B> sVar) {
        if (sVar == null) {
            return this;
        }
        if (this.f80909w == null) {
            this.f80909w = new ArrayList();
        }
        this.f80909w.add(sVar);
        return this;
    }

    void u() {
        this.f80895i.post(new o());
    }

    public void z() {
        A(3);
    }

    protected BaseTransientBottomBar(@o0 Context context, @o0 ViewGroup viewGroup, @o0 View view, @o0 com.google.android.material.snackbar.a aVar) {
        this.f80900n = false;
        this.f80901o = new i();
        this.f80912z = new l();
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f80893g = viewGroup;
        this.f80896j = aVar;
        this.f80894h = context;
        c0.a(context);
        SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(J(), viewGroup, false);
        this.f80895i = snackbarBaseLayout;
        SnackbarBaseLayout.b(snackbarBaseLayout, this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.g(snackbarBaseLayout.e());
            snackbarContentLayout.f(snackbarBaseLayout.h());
        }
        snackbarBaseLayout.addView(view);
        snackbarBaseLayout.setAccessibilityLiveRegion(1);
        snackbarBaseLayout.setImportantForAccessibility(1);
        snackbarBaseLayout.setFitsSystemWindows(true);
        y1.l2(snackbarBaseLayout, new j());
        y1.I1(snackbarBaseLayout, new k());
        this.f80911y = (AccessibilityManager) context.getSystemService("accessibility");
        this.f80889c = com.google.android.material.resources.b.i(context.getTheme(), a.c.K9, 250);
        this.f80887a = com.google.android.material.resources.b.i(context.getTheme(), a.c.K9, 150);
        this.f80888b = com.google.android.material.resources.b.i(context.getTheme(), a.c.N9, 75);
        this.f80890d = com.google.android.material.motion.k.g(context, a.c.f104416aa, K);
        this.f80892f = com.google.android.material.motion.k.g(context, a.c.f104416aa, L);
        this.f80891e = com.google.android.material.motion.k.g(context, a.c.f104416aa, H);
    }
}