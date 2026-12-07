package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.h1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.annotation.x;
import androidx.annotation.x0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.y1;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.y;
import com.google.android.material.motion.k;
import com.google.android.material.navigation.NavigationBarView;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    private static final int Q = a.n.f106033fd;
    public static final int Q1 = 1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f77883p0 = 600;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final int f77884p1 = 0;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final int f77885p2 = 0;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final int f77886w2 = 1;
    private AppBarLayout.g A;
    int B;
    private int C;
    private int D;

    @q0
    o3 E;
    private int F;
    private boolean G;
    private int H;
    private int I;
    private boolean L;
    private int M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f77887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private ViewGroup f77889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private View f77890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f77891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f77892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f77893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f77894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f77895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f77896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f77897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    final com.google.android.material.internal.b f77898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @o0
    final com.google.android.material.internal.b f77899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @o0
    final n5.a f77900n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f77901o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f77902p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f77903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private Drawable f77904r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    Drawable f77905s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f77906t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f77907u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ValueAnimator f77908v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f77909w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final TimeInterpolator f77910x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final TimeInterpolator f77911y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f77912z;

    class a implements d1 {
        a() {
        }

        @Override // androidx.core.view.d1
        public o3 onApplyWindowInsets(View view, @o0 o3 o3Var) {
            return CollapsingToolbarLayout.this.Z(o3Var);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.M0(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    private class d implements AppBarLayout.g {
        d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.g, com.google.android.material.appbar.AppBarLayout.b
        public void a(AppBarLayout appBarLayout, int i10) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.B = i10;
            o3 o3Var = collapsingToolbarLayout.E;
            int iR = o3Var != null ? o3Var.r() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i11);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                com.google.android.material.appbar.c cVarQ = CollapsingToolbarLayout.Q(childAt);
                int i12 = layoutParams.f77917a;
                if (i12 == 1) {
                    cVarQ.k(o1.a.e(-i10, 0, CollapsingToolbarLayout.this.E(childAt)));
                } else if (i12 == 2) {
                    cVarQ.k(Math.round((-i10) * layoutParams.f77918b));
                }
            }
            CollapsingToolbarLayout.this.g1();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f77905s != null && iR > 0) {
                collapsingToolbarLayout2.postInvalidateOnAnimation();
            }
            int height = CollapsingToolbarLayout.this.getHeight();
            int minimumHeight = (height - CollapsingToolbarLayout.this.getMinimumHeight()) - iR;
            int iH = height - CollapsingToolbarLayout.this.H();
            int i13 = CollapsingToolbarLayout.this.B + minimumHeight;
            float f10 = minimumHeight;
            float fAbs = Math.abs(i10) / f10;
            float f11 = iH / f10;
            CollapsingToolbarLayout.this.f77898l.H0(Math.min(1.0f, f11));
            CollapsingToolbarLayout.this.f77898l.s0(i13);
            CollapsingToolbarLayout.this.f77898l.F0(fAbs);
            CollapsingToolbarLayout.this.f77899m.H0(Math.min(1.0f, f11));
            CollapsingToolbarLayout.this.f77899m.s0(i13);
            CollapsingToolbarLayout.this.f77899m.F0(fAbs);
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @x0(23)
    public interface e extends y {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    public CollapsingToolbarLayout(@o0 Context context) {
        this(context, null);
    }

    @q0
    private static CharSequence O(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).S();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getSubtitle();
        }
        return null;
    }

    @q0
    private static CharSequence P(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).U();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    @o0
    static com.google.android.material.appbar.c Q(@o0 View view) {
        com.google.android.material.appbar.c cVar = (com.google.android.material.appbar.c) view.getTag(a.h.f105679f3);
        if (cVar != null) {
            return cVar;
        }
        com.google.android.material.appbar.c cVar2 = new com.google.android.material.appbar.c(view);
        view.setTag(a.h.f105679f3, cVar2);
        return cVar2;
    }

    private boolean U() {
        return this.D == 1;
    }

    private static boolean W(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    private boolean X(View view) {
        View view2 = this.f77890d;
        return (view2 == null || view2 == this) ? view == this.f77889c : view == view2;
    }

    private void Y() {
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (appBarLayout.u() == 0) {
                appBarLayout.f0(2);
            }
        }
    }

    private void a(int i10) {
        d();
        ValueAnimator valueAnimator = this.f77908v;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f77908v = valueAnimator2;
            valueAnimator2.setInterpolator(i10 > this.f77906t ? this.f77910x : this.f77911y);
            this.f77908v.addUpdateListener(new b());
        } else if (valueAnimator.isRunning()) {
            this.f77908v.cancel();
        }
        this.f77908v.setDuration(this.f77909w);
        this.f77908v.setIntValues(this.f77906t, i10);
        this.f77908v.start();
    }

    private TextUtils.TruncateAt b(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START;
    }

    private void b1(boolean z10) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.f77890d;
        if (view == null) {
            view = this.f77889c;
        }
        int iE = E(view);
        com.google.android.material.internal.d.a(this, this.f77891e, this.f77897k);
        ViewGroup viewGroup = this.f77889c;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.X();
            titleMarginEnd = toolbar.W();
            titleMarginTop = toolbar.Y();
            titleMarginBottom = toolbar.V();
        } else if (viewGroup instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        } else {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        }
        Rect rect = this.f77897k;
        int i10 = rect.left + (z10 ? titleMarginEnd : titleMarginStart);
        int i11 = rect.right - (z10 ? titleMarginStart : titleMarginEnd);
        int i12 = rect.top + iE + titleMarginTop;
        int i13 = (rect.bottom + iE) - titleMarginBottom;
        int iM = (int) (i13 - this.f77899m.m());
        int iM2 = (int) (this.f77898l.m() + i12);
        if (TextUtils.isEmpty(this.f77899m.Q())) {
            this.f77898l.h0(i10, i12, i11, i13);
        } else {
            this.f77898l.h0(i10, i12, i11, iM);
            this.f77899m.h0(i10, iM2, i11, i13);
        }
        if (this.f77903q == 0) {
            com.google.android.material.internal.d.a(this, this, this.f77897k);
            Rect rect2 = this.f77897k;
            int i14 = rect2.left + (z10 ? titleMarginEnd : titleMarginStart);
            int i15 = rect2.right;
            if (!z10) {
                titleMarginStart = titleMarginEnd;
            }
            int i16 = i15 - titleMarginStart;
            if (TextUtils.isEmpty(this.f77899m.Q())) {
                this.f77898l.j0(i14, i12, i16, i13);
            } else {
                this.f77898l.j0(i14, i12, i16, iM);
                this.f77899m.j0(i14, iM2, i16, i13);
            }
        }
    }

    private void c(AppBarLayout appBarLayout) {
        if (U()) {
            appBarLayout.V(false);
        }
    }

    private void c1() {
        setContentDescription(K());
    }

    private void d() {
        if (this.f77887a) {
            ViewGroup viewGroup = null;
            this.f77889c = null;
            this.f77890d = null;
            int i10 = this.f77888b;
            if (i10 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i10);
                this.f77889c = viewGroup2;
                if (viewGroup2 != null) {
                    this.f77890d = e(viewGroup2);
                }
            }
            if (this.f77889c == null) {
                int childCount = getChildCount();
                int i11 = 0;
                while (true) {
                    if (i11 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i11);
                    if (W(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                    i11++;
                }
                this.f77889c = viewGroup;
            }
            f1();
            this.f77887a = false;
        }
    }

    private void d1(@o0 Drawable drawable, int i10, int i11) {
        e1(drawable, this.f77889c, i10, i11);
    }

    @o0
    private View e(@o0 View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    private void e1(@o0 Drawable drawable, @q0 View view, int i10, int i11) {
        if (U() && view != null && this.f77901o) {
            i11 = view.getBottom();
        }
        drawable.setBounds(0, 0, i10, i11);
    }

    private void f1() {
        View view;
        if (!this.f77901o && (view = this.f77891e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f77891e);
            }
        }
        if (!this.f77901o || this.f77889c == null) {
            return;
        }
        if (this.f77891e == null) {
            this.f77891e = new View(getContext());
        }
        if (this.f77891e.getParent() == null) {
            this.f77889c.addView(this.f77891e, -1, -1);
        }
    }

    private void h1(int i10, int i11, int i12, int i13, boolean z10) {
        View view;
        if (!this.f77901o || (view = this.f77891e) == null) {
            return;
        }
        boolean z11 = view.isAttachedToWindow() && this.f77891e.getVisibility() == 0;
        this.f77902p = z11;
        if (z11 || z10) {
            boolean z12 = getLayoutDirection() == 1;
            b1(z12);
            int i14 = z12 ? this.f77894h : this.f77892f;
            int i15 = this.f77897k.top + this.f77893g;
            int i16 = (i12 - i10) - (z12 ? this.f77892f : this.f77894h);
            int i17 = (i13 - i11) - this.f77895i;
            if (TextUtils.isEmpty(this.f77899m.Q())) {
                this.f77898l.u0(i14, i15, i16, i17, true);
                this.f77898l.e0(z10);
            } else {
                this.f77898l.u0(i14, i15, i16, (int) ((i17 - (this.f77899m.C() + this.I)) - this.f77896j), false);
                this.f77899m.u0(i14, (int) (this.f77898l.C() + this.H + i15 + this.f77896j), i16, i17, false);
                this.f77898l.e0(z10);
                this.f77899m.e0(z10);
            }
        }
    }

    private void i1() {
        ViewGroup viewGroup = this.f77889c;
        if (viewGroup == null || !this.f77901o) {
            return;
        }
        CharSequence charSequenceP = P(viewGroup);
        if (TextUtils.isEmpty(this.f77898l.Q()) && !TextUtils.isEmpty(charSequenceP)) {
            W0(charSequenceP);
        }
        CharSequence charSequenceO = O(this.f77889c);
        if (!TextUtils.isEmpty(this.f77899m.Q()) || TextUtils.isEmpty(charSequenceO)) {
            return;
        }
        V0(charSequenceO);
    }

    @l
    private int n() {
        ColorStateList colorStateListL = u.l(getContext(), a.c.f104709u2);
        if (colorStateListL != null) {
            return colorStateListL.getDefaultColor();
        }
        return this.f77900n.g(getResources().getDimension(a.f.f105245e));
    }

    private static int y(@o0 View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public int A() {
        return this.f77898l.L();
    }

    public void A0(int i10) {
        this.f77896j = i10;
        requestLayout();
    }

    @c1({c1.a.LIBRARY_GROUP})
    @x0(23)
    public float B() {
        return this.f77898l.M();
    }

    public void B0(@h1 int i10) {
        this.f77898l.y0(i10);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @x0(23)
    public float C() {
        return this.f77898l.N();
    }

    public void C0(@o0 ColorStateList colorStateList) {
        this.f77898l.A0(colorStateList);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public int D() {
        return this.f77898l.A();
    }

    public void D0(float f10) {
        this.f77898l.C0(f10);
    }

    final int E(@o0 View view) {
        return ((getHeight() - Q(view).c()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    public void E0(@q0 Typeface typeface) {
        this.f77898l.D0(typeface);
    }

    int F() {
        return this.f77906t;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void F0(boolean z10) {
        this.L = z10;
    }

    public long G() {
        return this.f77909w;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void G0(boolean z10) {
        this.G = z10;
    }

    public int H() {
        int i10 = this.f77912z;
        if (i10 >= 0) {
            return i10 + this.F + this.H + this.I + this.M;
        }
        o3 o3Var = this.E;
        int iR = o3Var != null ? o3Var.r() : 0;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iR, getHeight()) : getHeight() / 3;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @x0(23)
    public void H0(int i10) {
        this.f77898l.I0(i10);
    }

    @q0
    public Drawable I() {
        return this.f77905s;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @x0(23)
    public void I0(float f10) {
        this.f77898l.K0(f10);
    }

    @q0
    public CharSequence J() {
        if (this.f77901o) {
            return this.f77899m.Q();
        }
        return null;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @x0(23)
    public void J0(@x(from = 0.0d) float f10) {
        this.f77898l.L0(f10);
    }

    @q0
    public CharSequence K() {
        if (this.f77901o) {
            return this.f77898l.Q();
        }
        return null;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void K0(int i10) {
        this.f77898l.x0(i10);
        this.f77899m.x0(i10);
    }

    public int L() {
        return this.D;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void L0(boolean z10) {
        this.f77898l.N0(z10);
    }

    @q0
    public TimeInterpolator M() {
        return this.f77898l.P();
    }

    void M0(int i10) {
        ViewGroup viewGroup;
        if (i10 != this.f77906t) {
            if (this.f77904r != null && (viewGroup = this.f77889c) != null) {
                viewGroup.postInvalidateOnAnimation();
            }
            this.f77906t = i10;
            postInvalidateOnAnimation();
        }
    }

    @o0
    public TextUtils.TruncateAt N() {
        return this.f77898l.T();
    }

    public void N0(@g0(from = 0) long j10) {
        this.f77909w = j10;
    }

    public void O0(@g0(from = 0) int i10) {
        if (this.f77912z != i10) {
            this.f77912z = i10;
            g1();
        }
    }

    public void P0(boolean z10) {
        Q0(z10, isLaidOut() && !isInEditMode());
    }

    public void Q0(boolean z10, boolean z11) {
        if (this.f77907u != z10) {
            if (z11) {
                a(z10 ? 255 : 0);
            } else {
                M0(z10 ? 255 : 0);
            }
            this.f77907u = z10;
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean R() {
        return this.L;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @x0(23)
    public void R0(@q0 e eVar) {
        this.f77898l.P0(eVar);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean S() {
        return this.G;
    }

    public void S0(@q0 Drawable drawable) {
        Drawable drawable2 = this.f77905s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f77905s = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f77905s.setState(getDrawableState());
                }
                this.f77905s.setLayoutDirection(getLayoutDirection());
                this.f77905s.setVisible(getVisibility() == 0, false);
                this.f77905s.setCallback(this);
                this.f77905s.setAlpha(this.f77906t);
            }
            postInvalidateOnAnimation();
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean T() {
        return this.f77898l.X();
    }

    public void T0(@l int i10) {
        S0(new ColorDrawable(i10));
    }

    public void U0(@v int i10) {
        S0(getContext().getDrawable(i10));
    }

    public boolean V() {
        return this.f77901o;
    }

    public void V0(@q0 CharSequence charSequence) {
        this.f77899m.Q0(charSequence);
    }

    public void W0(@q0 CharSequence charSequence) {
        this.f77898l.Q0(charSequence);
        c1();
    }

    public void X0(int i10) {
        this.D = i10;
        boolean zU = U();
        this.f77898l.G0(zU);
        this.f77899m.G0(zU);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            c((AppBarLayout) parent);
        }
        if (zU && this.f77904r == null) {
            m0(n());
        }
    }

    public void Y0(@o0 TextUtils.TruncateAt truncateAt) {
        this.f77898l.S0(truncateAt);
    }

    o3 Z(@o0 o3 o3Var) {
        o3 o3Var2 = getFitsSystemWindows() ? o3Var : null;
        if (!Objects.equals(this.E, o3Var2)) {
            this.E = o3Var2;
            requestLayout();
        }
        return o3Var.c();
    }

    public void Z0(boolean z10) {
        if (z10 != this.f77901o) {
            this.f77901o = z10;
            c1();
            f1();
            requestLayout();
        }
    }

    public void a0(@h1 int i10) {
        this.f77899m.l0(i10);
    }

    public void a1(@q0 TimeInterpolator timeInterpolator) {
        this.f77898l.M0(timeInterpolator);
    }

    public void b0(@l int i10) {
        c0(ColorStateList.valueOf(i10));
    }

    public void c0(@o0 ColorStateList colorStateList) {
        this.f77899m.n0(colorStateList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void d0(float f10) {
        this.f77899m.p0(f10);
    }

    @Override // android.view.View
    public void draw(@o0 Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        d();
        if (this.f77889c == null && (drawable = this.f77904r) != null && this.f77906t > 0) {
            drawable.mutate().setAlpha(this.f77906t);
            this.f77904r.draw(canvas);
        }
        if (this.f77901o && this.f77902p) {
            if (this.f77889c == null || this.f77904r == null || this.f77906t <= 0 || !U() || this.f77898l.I() >= this.f77898l.J()) {
                this.f77898l.k(canvas);
                this.f77899m.k(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f77904r.getBounds(), Region.Op.DIFFERENCE);
                this.f77898l.k(canvas);
                this.f77899m.k(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f77905s == null || this.f77906t <= 0) {
            return;
        }
        o3 o3Var = this.E;
        int iR = o3Var != null ? o3Var.r() : 0;
        if (iR > 0) {
            this.f77905s.setBounds(0, -this.B, getWidth(), iR - this.B);
            this.f77905s.mutate().setAlpha(this.f77906t);
            this.f77905s.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        boolean z10;
        if (this.f77904r == null || this.f77906t <= 0 || !X(view)) {
            z10 = false;
        } else {
            e1(this.f77904r, view, getWidth(), getHeight());
            this.f77904r.mutate().setAlpha(this.f77906t);
            this.f77904r.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j10) || z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f77905s;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f77904r;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.b bVar = this.f77898l;
        if (bVar != null) {
            state |= bVar.O0(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public void e0(@q0 Typeface typeface) {
        this.f77899m.q0(typeface);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    public void f0(int i10) {
        this.f77898l.o0(i10);
        this.f77899m.o0(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void g0(@h1 int i10) {
        this.f77898l.l0(i10);
    }

    final void g1() {
        if (this.f77904r == null && this.f77905s == null) {
            return;
        }
        P0(getHeight() + this.B < H());
    }

    public float h() {
        return this.f77899m.u();
    }

    public void h0(@l int i10) {
        i0(ColorStateList.valueOf(i10));
    }

    @o0
    public Typeface i() {
        return this.f77899m.v();
    }

    public void i0(@o0 ColorStateList colorStateList) {
        this.f77898l.n0(colorStateList);
    }

    public int j() {
        return this.f77898l.q();
    }

    public void j0(float f10) {
        this.f77898l.p0(f10);
    }

    public float k() {
        return this.f77898l.u();
    }

    public void k0(@q0 Typeface typeface) {
        this.f77898l.q0(typeface);
    }

    @o0
    public Typeface l() {
        return this.f77898l.v();
    }

    public void l0(@q0 Drawable drawable) {
        Drawable drawable2 = this.f77904r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f77904r = drawableMutate;
            if (drawableMutate != null) {
                d1(drawableMutate, getWidth(), getHeight());
                this.f77904r.setCallback(this);
                this.f77904r.setAlpha(this.f77906t);
            }
            postInvalidateOnAnimation();
        }
    }

    @q0
    public Drawable m() {
        return this.f77904r;
    }

    public void m0(@l int i10) {
        l0(new ColorDrawable(i10));
    }

    public void n0(@v int i10) {
        l0(getContext().getDrawable(i10));
    }

    public float o() {
        return this.f77899m.G();
    }

    public void o0(@l int i10) {
        q0(ColorStateList.valueOf(i10));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            c(appBarLayout);
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.A == null) {
                this.A = new d();
            }
            appBarLayout.g(this.A);
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(@o0 Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f77898l.b0(configuration);
        if (this.C != configuration.orientation && this.L && this.f77898l.I() == 1.0f) {
            Y();
        }
        this.C = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.g gVar = this.A;
        if (gVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).Q(gVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        o3 o3Var = this.E;
        if (o3Var != null) {
            int iR = o3Var.r();
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iR) {
                    y1.k1(childAt, iR);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            Q(getChildAt(i15)).h();
        }
        h1(i10, i11, i12, i13, false);
        i1();
        g1();
        int childCount3 = getChildCount();
        for (int i16 = 0; i16 < childCount3; i16++) {
            Q(getChildAt(i16)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        d();
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        o3 o3Var = this.E;
        int iR = o3Var != null ? o3Var.r() : 0;
        if ((mode == 0 || this.G) && iR > 0) {
            this.F = iR;
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iR, 1073741824));
        }
        i1();
        if (!this.f77901o || TextUtils.isEmpty(this.f77898l.Q())) {
            collapsingToolbarLayout = this;
        } else {
            int measuredHeight = getMeasuredHeight();
            collapsingToolbarLayout = this;
            collapsingToolbarLayout.h1(0, 0, getMeasuredWidth(), measuredHeight, true);
            int iC = (int) (collapsingToolbarLayout.f77898l.C() + collapsingToolbarLayout.F + collapsingToolbarLayout.f77893g + (TextUtils.isEmpty(collapsingToolbarLayout.f77899m.Q()) ? 0.0f : collapsingToolbarLayout.f77896j + collapsingToolbarLayout.f77899m.C()) + collapsingToolbarLayout.f77895i);
            if (iC > measuredHeight) {
                collapsingToolbarLayout.M = iC - measuredHeight;
            } else {
                collapsingToolbarLayout.M = 0;
            }
            if (collapsingToolbarLayout.L) {
                if (collapsingToolbarLayout.f77898l.A() > 1) {
                    int iZ = collapsingToolbarLayout.f77898l.z();
                    if (iZ > 1) {
                        collapsingToolbarLayout.H = (iZ - 1) * Math.round(collapsingToolbarLayout.f77898l.C());
                    } else {
                        collapsingToolbarLayout.H = 0;
                    }
                }
                if (collapsingToolbarLayout.f77899m.A() > 1) {
                    int iZ2 = collapsingToolbarLayout.f77899m.z();
                    if (iZ2 > 1) {
                        collapsingToolbarLayout.I = (iZ2 - 1) * Math.round(collapsingToolbarLayout.f77899m.C());
                    } else {
                        collapsingToolbarLayout.I = 0;
                    }
                }
            }
            int i12 = collapsingToolbarLayout.M;
            int i13 = collapsingToolbarLayout.H;
            int i14 = collapsingToolbarLayout.I;
            if (i12 + i13 + i14 > 0) {
                super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(measuredHeight + i12 + i13 + i14, 1073741824));
            }
        }
        ViewGroup viewGroup = collapsingToolbarLayout.f77889c;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.f77890d;
            if (view == null || view == collapsingToolbarLayout) {
                setMinimumHeight(y(viewGroup));
            } else {
                setMinimumHeight(y(view));
            }
        }
        if (collapsingToolbarLayout.L && collapsingToolbarLayout.f77898l.A() > 1 && collapsingToolbarLayout.f77898l.I() == 1.0f) {
            Y();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Drawable drawable = this.f77904r;
        if (drawable != null) {
            d1(drawable, i10, i11);
        }
    }

    @o0
    public Typeface p() {
        return this.f77899m.H();
    }

    public void p0(@h1 int i10) {
        this.f77899m.y0(i10);
    }

    public int q() {
        return this.f77898l.D();
    }

    public void q0(@o0 ColorStateList colorStateList) {
        this.f77899m.A0(colorStateList);
    }

    public int r() {
        return this.f77895i;
    }

    public void r0(float f10) {
        this.f77899m.C0(f10);
    }

    public int s() {
        return this.f77894h;
    }

    public void s0(@q0 Typeface typeface) {
        this.f77899m.D0(typeface);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f77905s;
        if (drawable != null && drawable.isVisible() != z10) {
            this.f77905s.setVisible(z10, false);
        }
        Drawable drawable2 = this.f77904r;
        if (drawable2 == null || drawable2.isVisible() == z10) {
            return;
        }
        this.f77904r.setVisible(z10, false);
    }

    public int t() {
        return this.f77892f;
    }

    public void t0(@l int i10) {
        C0(ColorStateList.valueOf(i10));
    }

    public int u() {
        return this.f77893g;
    }

    public void u0(int i10) {
        this.f77898l.B0(i10);
        this.f77899m.B0(i10);
    }

    public int v() {
        return this.f77896j;
    }

    public void v0(int i10, int i11, int i12, int i13) {
        this.f77892f = i10;
        this.f77893g = i11;
        this.f77894h = i12;
        this.f77895i = i13;
        requestLayout();
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@o0 Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f77904r || drawable == this.f77905s;
    }

    public float w() {
        return this.f77898l.G();
    }

    public void w0(int i10) {
        this.f77895i = i10;
        requestLayout();
    }

    @o0
    public Typeface x() {
        return this.f77898l.H();
    }

    public void x0(int i10) {
        this.f77894h = i10;
        requestLayout();
    }

    public void y0(int i10) {
        this.f77892f = i10;
        requestLayout();
    }

    @c1({c1.a.LIBRARY_GROUP})
    @x0(23)
    public int z() {
        return this.f77898l.K();
    }

    public void z0(int i10) {
        this.f77893g = i10;
        requestLayout();
    }

    public CollapsingToolbarLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.E1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CollapsingToolbarLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = Q;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f77887a = true;
        this.f77897k = new Rect();
        this.f77912z = -1;
        this.F = 0;
        this.H = 0;
        this.I = 0;
        this.M = 0;
        Context context2 = getContext();
        this.C = getResources().getConfiguration().orientation;
        com.google.android.material.internal.b bVar = new com.google.android.material.internal.b(this);
        this.f77898l = bVar;
        TimeInterpolator timeInterpolator = com.google.android.material.animation.c.f77801e;
        bVar.R0(timeInterpolator);
        bVar.N0(false);
        this.f77900n = new n5.a(context2);
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.P2, i10, i11, new int[0]);
        int i12 = typedArrayK.getInt(a.o.Z2, 8388691);
        int i13 = typedArrayK.getInt(a.o.S2, NavigationBarView.f79952q);
        this.f77903q = typedArrayK.getInt(a.o.T2, 1);
        bVar.B0(i12);
        bVar.o0(i13);
        int dimensionPixelSize = typedArrayK.getDimensionPixelSize(a.o.f106335a3, 0);
        this.f77895i = dimensionPixelSize;
        this.f77894h = dimensionPixelSize;
        this.f77893g = dimensionPixelSize;
        this.f77892f = dimensionPixelSize;
        if (typedArrayK.hasValue(a.o.f106380d3)) {
            this.f77892f = typedArrayK.getDimensionPixelSize(a.o.f106380d3, 0);
        }
        if (typedArrayK.hasValue(a.o.f106365c3)) {
            this.f77894h = typedArrayK.getDimensionPixelSize(a.o.f106365c3, 0);
        }
        if (typedArrayK.hasValue(a.o.f106396e3)) {
            this.f77893g = typedArrayK.getDimensionPixelSize(a.o.f106396e3, 0);
        }
        if (typedArrayK.hasValue(a.o.f106350b3)) {
            this.f77895i = typedArrayK.getDimensionPixelSize(a.o.f106350b3, 0);
        }
        if (typedArrayK.hasValue(a.o.f106411f3)) {
            this.f77896j = typedArrayK.getDimensionPixelSize(a.o.f106411f3, 0);
        }
        this.f77901o = typedArrayK.getBoolean(a.o.f106606s3, true);
        W0(typedArrayK.getText(a.o.f106576q3));
        bVar.y0(a.n.f105994d5);
        bVar.l0(a.l.f96009m3);
        if (typedArrayK.hasValue(a.o.f106426g3)) {
            bVar.y0(typedArrayK.getResourceId(a.o.f106426g3, 0));
        }
        if (typedArrayK.hasValue(a.o.U2)) {
            bVar.l0(typedArrayK.getResourceId(a.o.U2, 0));
        }
        if (typedArrayK.hasValue(a.o.f106651v3)) {
            Y0(b(typedArrayK.getInt(a.o.f106651v3, -1)));
        }
        if (typedArrayK.hasValue(a.o.f106441h3)) {
            bVar.A0(com.google.android.material.resources.c.a(context2, typedArrayK, a.o.f106441h3));
        }
        if (typedArrayK.hasValue(a.o.V2)) {
            bVar.n0(com.google.android.material.resources.c.a(context2, typedArrayK, a.o.V2));
        }
        this.f77912z = typedArrayK.getDimensionPixelSize(a.o.f106516m3, -1);
        if (typedArrayK.hasValue(a.o.f106621t3)) {
            bVar.x0(typedArrayK.getInt(a.o.f106621t3, 1));
        } else if (typedArrayK.hasValue(a.o.f106486k3)) {
            bVar.x0(typedArrayK.getInt(a.o.f106486k3, 1));
        }
        if (typedArrayK.hasValue(a.o.f106636u3)) {
            bVar.M0(AnimationUtils.loadInterpolator(context2, typedArrayK.getResourceId(a.o.f106636u3, 0)));
        }
        com.google.android.material.internal.b bVar2 = new com.google.android.material.internal.b(this);
        this.f77899m = bVar2;
        bVar2.R0(timeInterpolator);
        bVar2.N0(false);
        if (typedArrayK.hasValue(a.o.f106546o3)) {
            V0(typedArrayK.getText(a.o.f106546o3));
        }
        bVar2.B0(i12);
        bVar2.o0(i13);
        bVar2.y0(a.l.P2);
        bVar2.l0(a.l.f95995k3);
        if (typedArrayK.hasValue(a.o.X2)) {
            bVar2.y0(typedArrayK.getResourceId(a.o.X2, 0));
        }
        if (typedArrayK.hasValue(a.o.Q2)) {
            bVar2.l0(typedArrayK.getResourceId(a.o.Q2, 0));
        }
        if (typedArrayK.hasValue(a.o.Y2)) {
            bVar2.A0(com.google.android.material.resources.c.a(context2, typedArrayK, a.o.Y2));
        }
        if (typedArrayK.hasValue(a.o.R2)) {
            bVar2.n0(com.google.android.material.resources.c.a(context2, typedArrayK, a.o.R2));
        }
        if (typedArrayK.hasValue(a.o.f106561p3)) {
            bVar2.x0(typedArrayK.getInt(a.o.f106561p3, 1));
        }
        if (typedArrayK.hasValue(a.o.f106636u3)) {
            bVar2.M0(AnimationUtils.loadInterpolator(context2, typedArrayK.getResourceId(a.o.f106636u3, 0)));
        }
        this.f77909w = typedArrayK.getInt(a.o.f106501l3, 600);
        this.f77910x = k.g(context2, a.c.f104507ga, com.google.android.material.animation.c.f77799c);
        this.f77911y = k.g(context2, a.c.f104507ga, com.google.android.material.animation.c.f77800d);
        l0(typedArrayK.getDrawable(a.o.W2));
        S0(typedArrayK.getDrawable(a.o.f106531n3));
        X0(typedArrayK.getInt(a.o.f106591r3, 0));
        this.f77888b = typedArrayK.getResourceId(a.o.f106666w3, -1);
        this.G = typedArrayK.getBoolean(a.o.f106471j3, false);
        this.L = typedArrayK.getBoolean(a.o.f106456i3, false);
        typedArrayK.recycle();
        setWillNotDraw(false);
        y1.l2(this, new a());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static class LayoutParams extends FrameLayout.LayoutParams {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final float f77913c = 0.5f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f77914d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f77915e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f77916f = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f77917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f77918b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f77917a = 0;
            this.f77918b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.f106681x3);
            this.f77917a = typedArrayObtainStyledAttributes.getInt(a.o.f106695y3, 0);
            d(typedArrayObtainStyledAttributes.getFloat(a.o.f106709z3, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        public int a() {
            return this.f77917a;
        }

        public float b() {
            return this.f77918b;
        }

        public void c(int i10) {
            this.f77917a = i10;
        }

        public void d(float f10) {
            this.f77918b = f10;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f77917a = 0;
            this.f77918b = 0.5f;
        }

        public LayoutParams(int i10, int i11, int i12) {
            super(i10, i11, i12);
            this.f77917a = 0;
            this.f77918b = 0.5f;
        }

        public LayoutParams(@o0 ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f77917a = 0;
            this.f77918b = 0.5f;
        }

        public LayoutParams(@o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f77917a = 0;
            this.f77918b = 0.5f;
        }

        public LayoutParams(@o0 FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f77917a = 0;
            this.f77918b = 0.5f;
        }

        public LayoutParams(@o0 LayoutParams layoutParams) {
            super((FrameLayout.LayoutParams) layoutParams);
            this.f77917a = 0;
            this.f77918b = 0.5f;
            this.f77917a = layoutParams.f77917a;
            this.f77918b = layoutParams.f77918b;
        }
    }
}