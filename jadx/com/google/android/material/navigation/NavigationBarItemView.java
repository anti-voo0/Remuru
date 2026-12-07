package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.annotation.x;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.e2;
import androidx.core.view.accessibility.b0;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.BaselineLayout;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public abstract class NavigationBarItemView extends FrameLayout implements g {
    private static final int M2 = -1;
    private static final int[] N2 = {R.attr.state_checked};
    private static final c O2 = new c();
    private static final c P2 = new d();
    private BaselineLayout A;
    private boolean A2;
    private int B;
    private int B2;

    @h1
    private int C;
    private int C2;

    @h1
    private int D;

    @q0
    private com.google.android.material.badge.a D2;

    @h1
    private int E;
    private int E2;

    @h1
    private int F;
    private int F2;

    @q0
    private ColorStateList G;
    private int G2;
    private boolean H;
    private boolean H2;

    @q0
    private k I;
    private boolean I2;
    private boolean J2;
    private boolean K2;

    @q0
    private ColorStateList L;
    private Rect L2;

    @q0
    private Drawable M;

    @q0
    private Drawable Q;
    private float Q1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f79858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f79859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    Drawable f79860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f79865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f79866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f79867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f79868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f79869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f79870m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f79871n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f79872o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @o0
    private final LinearLayout f79873p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ValueAnimator f79874p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private c f79875p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f79876p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @o0
    private final LinearLayout f79877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @o0
    private final View f79878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @o0
    private final FrameLayout f79879s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ImageView f79880t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final BaselineLayout f79881u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final TextView f79882v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final TextView f79883w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private int f79884w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BaselineLayout f79885x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f79886x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f79887y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f79888y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f79889z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private int f79890z2;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f79891a;

        a(int i10) {
            this.f79891a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            NavigationBarItemView.this.A0(this.f79891a);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f79893a;

        b(float f10) {
            this.f79893a = f10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            NavigationBarItemView.this.P(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f79893a);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final float f79895a = 0.4f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final float f79896b = 1.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final float f79897c = 0.2f;

        private c() {
        }

        protected float a(@x(from = 0.0d, to = 1.0d) float f10, @x(from = 0.0d, to = 1.0d) float f11) {
            return com.google.android.material.animation.c.b(0.0f, 1.0f, f11 == 0.0f ? 0.8f : 0.0f, f11 == 0.0f ? 1.0f : 0.2f, f10);
        }

        protected float b(@x(from = 0.0d, to = 1.0d) float f10) {
            return com.google.android.material.animation.c.a(f79895a, 1.0f, f10);
        }

        protected float c(@x(from = 0.0d, to = 1.0d) float f10) {
            return 1.0f;
        }

        public void d(@x(from = 0.0d, to = 1.0d) float f10, @x(from = 0.0d, to = 1.0d) float f11, @o0 View view) {
            view.setScaleX(b(f10));
            view.setScaleY(c(f10));
            view.setAlpha(a(f10, f11));
        }

        c(a aVar) {
        }
    }

    private static class d extends c {
        private d() {
        }

        @Override // com.google.android.material.navigation.NavigationBarItemView.c
        protected float c(float f10) {
            return b(f10);
        }

        d(a aVar) {
        }
    }

    public NavigationBarItemView(@o0 Context context) {
        super(context);
        this.f79858a = false;
        this.B = -1;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.H = false;
        this.f79875p1 = O2;
        this.Q1 = 0.0f;
        this.f79876p2 = false;
        this.f79884w2 = 0;
        this.f79886x2 = 0;
        this.f79888y2 = -2;
        this.f79890z2 = 0;
        this.A2 = false;
        this.B2 = 0;
        this.C2 = 0;
        this.F2 = 0;
        this.G2 = 49;
        this.H2 = false;
        this.I2 = false;
        this.J2 = false;
        this.K2 = false;
        this.L2 = new Rect();
        LayoutInflater.from(context).inflate(t(), (ViewGroup) this, true);
        this.f79873p = (LinearLayout) findViewById(a.h.D1);
        LinearLayout linearLayout = (LinearLayout) findViewById(a.h.G1);
        this.f79877q = linearLayout;
        this.f79878r = findViewById(a.h.C1);
        this.f79879s = (FrameLayout) findViewById(a.h.E1);
        this.f79880t = (ImageView) findViewById(a.h.F1);
        BaselineLayout baselineLayout = (BaselineLayout) findViewById(a.h.H1);
        this.f79881u = baselineLayout;
        TextView textView = (TextView) findViewById(a.h.J1);
        this.f79882v = textView;
        TextView textView2 = (TextView) findViewById(a.h.I1);
        this.f79883w = textView2;
        A();
        this.A = baselineLayout;
        setBackgroundResource(p());
        this.f79861d = getResources().getDimensionPixelSize(s());
        this.f79862e = baselineLayout.getPaddingBottom();
        this.f79863f = 0;
        this.f79864g = 0;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        this.f79887y.setImportantForAccessibility(2);
        this.f79889z.setImportantForAccessibility(2);
        setFocusable(true);
        g();
        this.f79890z2 = getResources().getDimensionPixelSize(a.f.f105541xa);
        linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.material.navigation.d
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                NavigationBarItemView.c(this.f79992a, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
    }

    private void A() {
        float dimension = getResources().getDimension(a.f.f105229d);
        float dimension2 = getResources().getDimension(a.f.f105214c);
        BaselineLayout baselineLayout = new BaselineLayout(getContext());
        this.f79885x = baselineLayout;
        baselineLayout.setVisibility(8);
        this.f79885x.setDuplicateParentStateEnabled(true);
        this.f79885x.a(this.J2);
        TextView textView = new TextView(getContext());
        this.f79887y = textView;
        textView.setMaxLines(1);
        TextView textView2 = this.f79887y;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f79887y.setDuplicateParentStateEnabled(true);
        this.f79887y.setIncludeFontPadding(false);
        this.f79887y.setGravity(16);
        this.f79887y.setTextSize(dimension);
        TextView textView3 = new TextView(getContext());
        this.f79889z = textView3;
        textView3.setMaxLines(1);
        this.f79889z.setEllipsize(truncateAt);
        this.f79889z.setDuplicateParentStateEnabled(true);
        this.f79889z.setVisibility(4);
        this.f79889z.setIncludeFontPadding(false);
        this.f79889z.setGravity(16);
        this.f79889z.setTextSize(dimension2);
        this.f79885x.addView(this.f79887y);
        this.f79885x.addView(this.f79889z);
    }

    private boolean B() {
        return this.A2 && this.f79871n == 2;
    }

    private void B0() {
        if (B()) {
            this.f79875p1 = P2;
        } else {
            this.f79875p1 = O2;
        }
    }

    private void C(@x(from = 0.0d, to = 1.0d) float f10) {
        if (!this.f79876p2 || !this.f79858a || !isAttachedToWindow()) {
            P(f10, f10);
            return;
        }
        ValueAnimator valueAnimator = this.f79874p0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f79874p0 = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.Q1, f10);
        this.f79874p0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new b(f10));
        this.f79874p0.setInterpolator(com.google.android.material.motion.k.g(getContext(), a.c.f104416aa, com.google.android.material.animation.c.f77798b));
        this.f79874p0.setDuration(com.google.android.material.resources.b.h(getContext(), a.c.K9, getResources().getInteger(a.i.N)));
        this.f79874p0.start();
    }

    private void C0() {
        TextView textView = this.f79883w;
        textView.setTypeface(textView.getTypeface(), this.H ? 1 : 0);
        TextView textView2 = this.f79889z;
        textView2.setTypeface(textView2.getTypeface(), this.H ? 1 : 0);
    }

    private void D() {
        k kVar = this.I;
        if (kVar != null) {
            setChecked(kVar.isChecked());
        }
    }

    private void D0(@q0 TextView textView, @h1 int i10) {
        if (textView == null) {
            return;
        }
        r0(textView, i10);
        g();
        textView.setMinimumHeight(com.google.android.material.resources.c.i(textView.getContext(), i10, 0));
        ColorStateList colorStateList = this.G;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        C0();
    }

    private void E() {
        Drawable drawableJ = this.f79860c;
        Drawable drawable = null;
        drawable = null;
        drawable = null;
        boolean z10 = true;
        if (this.f79859b != null) {
            Drawable drawableK = k();
            if (this.f79876p2 && drawableK != null) {
                RippleDrawable rippleDrawable = new RippleDrawable(com.google.android.material.ripple.b.e(this.f79859b), null, drawableK);
                FocusRingDrawable.I(getContext(), rippleDrawable, drawableK instanceof com.google.android.material.shape.k ? (com.google.android.material.shape.k) drawableK : null);
                drawable = rippleDrawable;
                z10 = false;
            } else if (drawableJ == null) {
                drawableJ = j(this.f79859b);
            }
        }
        this.f79879s.setPadding(0, 0, 0, 0);
        this.f79879s.setForeground(drawable);
        setBackground(drawableJ);
        setDefaultFocusHighlightEnabled(z10);
    }

    private void E0(@q0 TextView textView, @h1 int i10) {
        if (textView == null) {
            return;
        }
        r0(textView, i10);
        g();
        textView.setMinimumHeight(com.google.android.material.resources.c.i(textView.getContext(), i10, 0));
        ColorStateList colorStateList = this.G;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    private void F0() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        this.F2 = 0;
        this.A = this.f79881u;
        int i16 = 8;
        if (this.E2 == 1) {
            if (this.f79885x.getParent() == null) {
                e();
            }
            Rect rect = this.L2;
            int i17 = rect.left;
            int i18 = rect.right;
            int i19 = rect.top;
            i10 = rect.bottom;
            this.F2 = 1;
            int i20 = this.C2;
            this.A = this.f79885x;
            i14 = i19;
            i13 = i18;
            i12 = i17;
            i11 = i20;
            i15 = 0;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 8;
            i16 = 0;
        }
        this.f79881u.setVisibility(i16);
        this.f79885x.setVisibility(i15);
        ((FrameLayout.LayoutParams) this.f79873p.getLayoutParams()).gravity = this.G2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f79877q.getLayoutParams();
        layoutParams.leftMargin = i12;
        layoutParams.rightMargin = i13;
        layoutParams.topMargin = i14;
        layoutParams.bottomMargin = i10;
        setPadding(i11, 0, i11, 0);
        A0(getWidth());
    }

    private static void G0(@o0 View view, int i10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    private void H0() {
        k kVar = this.I;
        if (kVar != null) {
            setVisibility((!kVar.isVisible() || (!this.H2 && this.I2)) ? 8 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(@x(from = 0.0d, to = 1.0d) float f10, float f11) {
        this.f79875p1.d(f10, f11, this.f79878r);
        this.Q1 = f10;
    }

    private void T() {
        int i10 = this.f79880t.getLayoutParams().width > 0 ? this.f79864g : 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f79885x.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = getLayoutDirection() == 1 ? i10 : 0;
            layoutParams.leftMargin = getLayoutDirection() != 1 ? i10 : 0;
        }
    }

    public static /* synthetic */ void c(NavigationBarItemView navigationBarItemView, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean z10;
        if (navigationBarItemView.f79880t.getVisibility() == 0) {
            navigationBarItemView.z0(navigationBarItemView.f79880t);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) navigationBarItemView.f79877q.getLayoutParams();
        int i18 = (i12 - i10) + layoutParams.rightMargin + layoutParams.leftMargin;
        int i19 = (i13 - i11) + layoutParams.topMargin + layoutParams.bottomMargin;
        boolean z11 = true;
        if (navigationBarItemView.E2 == 1 && navigationBarItemView.f79888y2 == -2) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) navigationBarItemView.f79878r.getLayoutParams();
            if (navigationBarItemView.f79888y2 != -2 || navigationBarItemView.f79878r.getMeasuredWidth() == i18) {
                z10 = false;
            } else {
                layoutParams2.width = Math.max(i18, Math.min(navigationBarItemView.f79884w2, navigationBarItemView.getMeasuredWidth() - (navigationBarItemView.B2 * 2)));
                z10 = true;
            }
            if (navigationBarItemView.f79878r.getMeasuredHeight() < i19) {
                layoutParams2.height = i19;
            } else {
                z11 = z10;
            }
            if (z11) {
                navigationBarItemView.f79878r.setLayoutParams(layoutParams2);
            }
        }
    }

    private void e() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.f79877q.addView(this.f79885x, layoutParams);
        T();
    }

    private void g() {
        float textSize = this.f79882v.getTextSize();
        float textSize2 = this.f79883w.getTextSize();
        this.f79865h = textSize - textSize2;
        this.f79866i = (textSize2 * 1.0f) / textSize;
        this.f79867j = (textSize * 1.0f) / textSize2;
        float textSize3 = this.f79887y.getTextSize();
        float textSize4 = this.f79889z.getTextSize();
        this.f79868k = textSize3 - textSize4;
        this.f79869l = (textSize4 * 1.0f) / textSize3;
        this.f79870m = (textSize3 * 1.0f) / textSize4;
    }

    private Drawable j(@o0 ColorStateList colorStateList) {
        return FocusRingDrawable.i0(getContext(), new RippleDrawable(com.google.android.material.ripple.b.a(colorStateList), null, null));
    }

    private void j0(TextView textView) {
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
    }

    private void l0(View view, View view2, float f10, float f11) {
        v0(this.f79873p, this.E2 == 0 ? (int) (this.f79861d + f11) : 0, 0, this.G2);
        LinearLayout linearLayout = this.f79877q;
        int i10 = this.E2;
        v0(linearLayout, i10 == 0 ? 0 : this.L2.top, i10 == 0 ? 0 : this.L2.bottom, i10 == 0 ? 17 : NavigationBarView.f79952q);
        G0(this.f79881u, this.f79862e);
        this.A.setVisibility(0);
        w0(view, 1.0f, 1.0f, 0);
        w0(view2, f10, f10, 4);
    }

    private void m0() {
        LinearLayout linearLayout = this.f79873p;
        int i10 = this.f79861d;
        v0(linearLayout, i10, i10, this.E2 == 0 ? 17 : this.G2);
        v0(this.f79877q, 0, 0, 17);
        G0(this.f79881u, 0);
        this.A.setVisibility(8);
    }

    private void r0(TextView textView, int i10) {
        if (this.K2) {
            textView.setTextAppearance(i10);
        } else {
            t0(textView, i10);
        }
    }

    private static void t0(TextView textView, @h1 int i10) {
        textView.setTextAppearance(i10);
        int iJ = com.google.android.material.resources.c.j(textView.getContext(), i10, 0);
        if (iJ != 0) {
            textView.setTextSize(0, iJ);
        }
    }

    private static void v0(@o0 View view, int i10, int i11, int i12) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i11;
        layoutParams.gravity = i12;
        view.setLayoutParams(layoutParams);
    }

    private int w() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < iIndexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private static void w0(@o0 View view, float f10, float f11, int i10) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i10);
    }

    private void x0(@q0 View view) {
        if (z() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            com.google.android.material.badge.c.e(this.D2, view, null);
        }
    }

    private int y() {
        com.google.android.material.badge.a aVar = this.D2;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.D2.v();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f79879s.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f79880t.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    private void y0(@q0 View view) {
        if (z()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                com.google.android.material.badge.c.k(this.D2, view);
            }
            this.D2 = null;
        }
    }

    private boolean z() {
        return this.D2 != null;
    }

    private void z0(View view) {
        if (z()) {
            com.google.android.material.badge.c.o(this.D2, view, null);
        }
    }

    public void A0(int i10) {
        if (i10 > 0 || getVisibility() != 0) {
            int iMin = Math.min(this.f79884w2, i10 - (this.B2 * 2));
            int iMax = this.f79886x2;
            if (this.E2 == 1) {
                int measuredWidth = i10 - (this.C2 * 2);
                int i11 = this.f79888y2;
                if (i11 != -1) {
                    measuredWidth = i11 == -2 ? this.f79873p.getMeasuredWidth() : Math.min(i11, measuredWidth);
                }
                iMin = measuredWidth;
                iMax = Math.max(this.f79890z2, this.f79877q.getMeasuredHeight());
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f79878r.getLayoutParams();
            if (B()) {
                iMax = iMin;
            }
            layoutParams.height = iMax;
            layoutParams.width = Math.max(0, iMin);
            this.f79878r.setLayoutParams(layoutParams);
        }
    }

    void F() {
        y0(this.f79880t);
    }

    public void G(@q0 Drawable drawable) {
        this.f79878r.setBackground(drawable);
        E();
    }

    public void H(boolean z10) {
        this.f79876p2 = z10;
        E();
        this.f79878r.setVisibility(z10 ? 0 : 8);
        requestLayout();
    }

    public void I(int i10) {
        this.f79890z2 = i10;
        A0(getWidth());
    }

    public void J(@u0 int i10) {
        this.C2 = i10;
        if (this.E2 == 1) {
            setPadding(i10, 0, i10, 0);
        }
        A0(getWidth());
    }

    public void K(@o0 Rect rect) {
        this.L2 = rect;
    }

    public void L(int i10) {
        this.f79888y2 = i10;
        A0(getWidth());
    }

    public void M(int i10) {
        this.f79886x2 = i10;
        A0(getWidth());
    }

    public void N(int i10) {
        if (this.f79863f != i10) {
            this.f79863f = i10;
            ((LinearLayout.LayoutParams) this.f79881u.getLayoutParams()).topMargin = i10;
            if (this.f79885x.getLayoutParams() != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f79885x.getLayoutParams();
                layoutParams.rightMargin = getLayoutDirection() == 1 ? i10 : 0;
                if (getLayoutDirection() == 1) {
                    i10 = 0;
                }
                layoutParams.leftMargin = i10;
                requestLayout();
            }
        }
    }

    public void O(@u0 int i10) {
        this.B2 = i10;
        A0(getWidth());
    }

    public void Q(boolean z10) {
        this.A2 = z10;
    }

    public void R(int i10) {
        this.f79884w2 = i10;
        A0(getWidth());
    }

    void S(@o0 com.google.android.material.badge.a aVar) {
        ImageView imageView;
        if (this.D2 == aVar) {
            return;
        }
        if (z() && (imageView = this.f79880t) != null) {
            y0(imageView);
        }
        this.D2 = aVar;
        aVar.l0(this.F2);
        ImageView imageView2 = this.f79880t;
        if (imageView2 != null) {
            x0(imageView2);
        }
    }

    public void U(@h1 int i10) {
        this.E = i10;
        TextView textView = this.f79889z;
        if (i10 == 0) {
            i10 = this.C;
        }
        D0(textView, i10);
    }

    public void V(@h1 int i10) {
        this.F = i10;
        TextView textView = this.f79887y;
        if (i10 == 0) {
            i10 = this.D;
        }
        E0(textView, i10);
    }

    public void W(int i10) {
        if (this.f79864g != i10) {
            this.f79864g = i10;
            T();
            requestLayout();
        }
    }

    public void X(int i10) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f79880t.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        this.f79880t.setLayoutParams(layoutParams);
        T();
    }

    public void Y(@q0 ColorStateList colorStateList) {
        Drawable drawable;
        this.L = colorStateList;
        if (this.I == null || (drawable = this.Q) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.Q.invalidateSelf();
    }

    public void Z(int i10) {
        a0(i10 == 0 ? null : getContext().getDrawable(i10));
    }

    @Override // com.google.android.material.navigation.g
    public void a(boolean z10) {
        this.H2 = z10;
        H0();
    }

    public void a0(@q0 Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f79860c = drawable;
        E();
    }

    @Override // com.google.android.material.navigation.g
    public boolean b() {
        return this.H2;
    }

    public void b0(int i10) {
        this.G2 = i10;
        requestLayout();
    }

    public void c0(int i10) {
        if (this.E2 != i10) {
            this.E2 = i10;
            F0();
            E();
        }
    }

    public void d0(int i10) {
        if (this.f79862e != i10) {
            this.f79862e = i10;
            D();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f79876p2) {
            this.f79879s.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e0(int i10) {
        if (this.f79861d != i10) {
            this.f79861d = i10;
            D();
        }
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean f() {
        return false;
    }

    public void f0(int i10) {
        this.B = i10;
    }

    public void g0(@q0 ColorStateList colorStateList) {
        this.f79859b = colorStateList;
        E();
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f79873p.getLayoutParams();
        return this.f79873p.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        if (this.E2 == 1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f79877q.getLayoutParams();
            return this.f79877q.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f79881u.getLayoutParams();
        return Math.max(y(), this.f79881u.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
    }

    @Override // com.google.android.material.navigation.g
    public void h(boolean z10) {
        this.I2 = z10;
        H0();
    }

    public void h0(boolean z10) {
        this.K2 = z10;
        p0(this.C);
        s0(this.D);
        U(this.E);
        V(this.F);
    }

    void i() {
        F();
        this.I = null;
        this.Q1 = 0.0f;
        this.f79858a = false;
    }

    public void i0(int i10) {
        this.f79882v.setMaxLines(i10);
        this.f79883w.setMaxLines(i10);
        this.f79887y.setMaxLines(i10);
        this.f79889z.setMaxLines(i10);
        if (Build.VERSION.SDK_INT > 34) {
            this.f79882v.setGravity(17);
            this.f79883w.setGravity(17);
        } else if (i10 > 1) {
            this.f79882v.setEllipsize(null);
            this.f79883w.setEllipsize(null);
            this.f79882v.setGravity(17);
            this.f79883w.setGravity(17);
        } else {
            this.f79882v.setGravity(16);
            this.f79883w.setGravity(16);
        }
        requestLayout();
    }

    @q0
    public Drawable k() {
        return this.f79878r.getBackground();
    }

    public void k0(int i10) {
        if (this.f79871n != i10) {
            this.f79871n = i10;
            B0();
            A0(getWidth());
            D();
        }
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void l(boolean z10, char c10) {
    }

    @q0
    public com.google.android.material.badge.a m() {
        return this.D2;
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void n(@o0 k kVar, int i10) {
        this.I = kVar;
        setCheckable(kVar.isCheckable());
        setChecked(kVar.isChecked());
        setEnabled(kVar.isEnabled());
        setIcon(kVar.getIcon());
        setTitle(kVar.getTitle());
        setId(kVar.getItemId());
        if (!TextUtils.isEmpty(kVar.getContentDescription())) {
            setContentDescription(kVar.getContentDescription());
        }
        e2.a(this, !TextUtils.isEmpty(kVar.getTooltipText()) ? kVar.getTooltipText() : kVar.getTitle());
        H0();
        this.f79858a = true;
    }

    public void n0(boolean z10) {
        this.J2 = z10;
        this.f79881u.a(z10);
        this.f79882v.setIncludeFontPadding(z10);
        this.f79883w.setIncludeFontPadding(z10);
        this.f79885x.a(z10);
        this.f79887y.setIncludeFontPadding(z10);
        this.f79889z.setIncludeFontPadding(z10);
        requestLayout();
    }

    @o0
    public BaselineLayout o() {
        return this.f79885x;
    }

    public void o0(boolean z10) {
        if (this.f79872o != z10) {
            this.f79872o = z10;
            D();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @o0
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        k kVar = this.I;
        if (kVar != null && kVar.isCheckable() && this.I.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, N2);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        com.google.android.material.badge.a aVar = this.D2;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.I.getTitle();
            if (!TextUtils.isEmpty(this.I.getContentDescription())) {
                title = this.I.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.D2.s()));
        }
        b0 b0VarT2 = b0.t2(accessibilityNodeInfo);
        b0VarT2.n1(b0.g.j(0, 1, w(), 1, false, isSelected()));
        if (isSelected()) {
            b0VarT2.l1(false);
            b0VarT2.W0(b0.a.f43788j);
        }
        b0VarT2.X1(getResources().getString(a.m.f105934x));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new a(i10));
    }

    @v
    protected int p() {
        return a.g.f105634u1;
    }

    public void p0(@h1 int i10) {
        this.C = i10;
        D0(this.f79883w, i10);
    }

    @Override // com.google.android.material.navigation.g
    public boolean q() {
        return this.I2;
    }

    public void q0(boolean z10) {
        this.H = z10;
        p0(this.C);
        U(this.E);
        C0();
    }

    @Override // androidx.appcompat.view.menu.p.a
    @q0
    public k r() {
        return this.I;
    }

    @q
    protected int s() {
        return a.f.Mg;
    }

    public void s0(@h1 int i10) {
        this.D = i10;
        E0(this.f79882v, i10);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setChecked(boolean z10) {
        j0(this.f79883w);
        j0(this.f79882v);
        j0(this.f79889z);
        j0(this.f79887y);
        C(z10 ? 1.0f : 0.0f);
        TextView textView = this.f79883w;
        TextView textView2 = this.f79882v;
        float f10 = this.f79865h;
        float f11 = this.f79866i;
        float f12 = this.f79867j;
        if (this.E2 == 1) {
            textView = this.f79889z;
            textView2 = this.f79887y;
            f10 = this.f79868k;
            f11 = this.f79869l;
            f12 = this.f79870m;
        }
        int i10 = this.f79871n;
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        m0();
                    }
                } else if (z10) {
                    l0(textView, textView2, f11, f10);
                } else {
                    l0(textView2, textView, f12, 0.0f);
                }
            } else if (z10) {
                l0(textView, textView2, f11, 0.0f);
            } else {
                m0();
            }
        } else if (this.f79872o) {
            if (z10) {
                l0(textView, textView2, f11, 0.0f);
            } else {
                m0();
            }
        } else if (z10) {
            l0(textView, textView2, f11, f10);
        } else {
            l0(textView2, textView, f12, 0.0f);
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View, androidx.appcompat.view.menu.p.a
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f79882v.setEnabled(z10);
        this.f79883w.setEnabled(z10);
        this.f79887y.setEnabled(z10);
        this.f79889z.setEnabled(z10);
        this.f79880t.setEnabled(z10);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setIcon(@q0 Drawable drawable) {
        if (drawable == this.M) {
            return;
        }
        this.M = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.Q = drawable;
            ColorStateList colorStateList = this.L;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.f79880t.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setTitle(@q0 CharSequence charSequence) {
        this.f79882v.setText(charSequence);
        this.f79883w.setText(charSequence);
        this.f79887y.setText(charSequence);
        this.f79889z.setText(charSequence);
        k kVar = this.I;
        if (kVar == null || TextUtils.isEmpty(kVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
        k kVar2 = this.I;
        if (kVar2 != null && !TextUtils.isEmpty(kVar2.getTooltipText())) {
            charSequence = this.I.getTooltipText();
        }
        e2.a(this, charSequence);
    }

    @j0
    protected abstract int t();

    @Override // androidx.appcompat.view.menu.p.a
    public boolean u() {
        return true;
    }

    public void u0(@q0 ColorStateList colorStateList) {
        this.G = colorStateList;
        if (colorStateList != null) {
            this.f79882v.setTextColor(colorStateList);
            this.f79883w.setTextColor(colorStateList);
            this.f79887y.setTextColor(colorStateList);
            this.f79889z.setTextColor(colorStateList);
        }
    }

    public int v() {
        return this.B;
    }

    @o0
    public BaselineLayout x() {
        return this.f79881u;
    }
}