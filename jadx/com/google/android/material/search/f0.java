package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.dynamicanimation.animation.h;
import com.google.android.material.animation.b;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import com.google.android.material.search.f0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import k5.a;

/* JADX INFO: compiled from: SearchViewAnimationHelper.java */
/* JADX INFO: loaded from: classes4.dex */
class f0 {
    private static final long A = 50;
    private static final long B = 250;
    private static final long C = 150;
    private static final long D = 75;
    private static final long E = 300;
    private static final long F = 100;
    private static final long G = 250;
    private static final long H = 42;
    private static final long I = 0;
    private static final long J = 83;
    private static final long K = 0;
    private static final long L = 250;
    private static final float M = 0.95f;
    private static final long N = 350;
    private static final long O = 150;
    private static final long P = 300;
    private static final int Q = 100;
    private static final TimeInterpolator R = com.google.android.material.animation.c.f77797a;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final long f80345z = 300;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SearchView f80346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f80347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f80348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClippableRoundedCornerLayout f80349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FrameLayout f80350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FrameLayout f80351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Toolbar f80352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Toolbar f80353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f80354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TextView f80355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final EditText f80356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ImageButton f80357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final View f80358m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final TouchObserverFrameLayout f80359n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    @m1
    com.google.android.material.animation.b f80360o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    @m1
    AnimatorSet f80361p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.material.motion.i f80362q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private AnimatorSet f80363r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SearchBar f80364s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Context f80365t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @m1
    final e f80366u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final TimeInterpolator f80367v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final TimeInterpolator f80368w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f80369x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f80370y;

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class a implements b.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f80371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.animation.b f80372b;

        a(boolean z10, com.google.android.material.animation.b bVar) {
            this.f80371a = z10;
            this.f80372b = bVar;
        }

        @Override // com.google.android.material.animation.b.c
        public void a() {
            f0.this.f80366u.a(this.f80371a);
            f0.this.f80349d.setVisibility(0);
            f0.this.f80364s.D2();
        }

        @Override // com.google.android.material.animation.b.c
        public void b() {
            f0.this.f80366u.d(this.f80371a);
            if (!f0.this.f80346a.O()) {
                f0.this.f80346a.c0();
            }
            f0.this.f80346a.q0(SearchView.d.SHOWN);
            f0 f0Var = f0.this;
            if (f0Var.f80360o == this.f80372b) {
                f0Var.f80360o = null;
            }
        }
    }

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class b implements b.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f80374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.animation.b f80375b;

        b(boolean z10, com.google.android.material.animation.b bVar) {
            this.f80374a = z10;
            this.f80375b = bVar;
        }

        @Override // com.google.android.material.animation.b.c
        public void a() {
            f0.this.f80366u.a(this.f80374a);
            f0.this.f80346a.q0(SearchView.d.HIDING);
        }

        @Override // com.google.android.material.animation.b.c
        public void b() {
            f0.this.f80366u.d(this.f80374a);
            f0.this.f80349d.setVisibility(8);
            if (!f0.this.f80346a.O()) {
                f0.this.f80356k.clearFocus();
            }
            f0.this.f80346a.q0(SearchView.d.HIDDEN);
            f0 f0Var = f0.this;
            if (f0Var.f80360o == this.f80375b) {
                f0Var.f80360o = null;
            }
        }
    }

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AnimatorSet f80377a;

        c(AnimatorSet animatorSet) {
            this.f80377a = animatorSet;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!f0.this.f80346a.O()) {
                f0.this.f80346a.c0();
            }
            f0.this.f80346a.q0(SearchView.d.SHOWN);
            f0 f0Var = f0.this;
            if (f0Var.f80361p == this.f80377a) {
                f0Var.f80361p = null;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f0.this.f80349d.setVisibility(0);
            f0.this.f80346a.q0(SearchView.d.SHOWING);
        }
    }

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AnimatorSet f80379a;

        d(AnimatorSet animatorSet) {
            this.f80379a = animatorSet;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f0.this.f80349d.setVisibility(8);
            if (!f0.this.f80346a.O()) {
                f0.this.f80356k.clearFocus();
            }
            f0.this.f80346a.q0(SearchView.d.HIDDEN);
            f0 f0Var = f0.this;
            if (f0Var.f80361p == this.f80379a) {
                f0Var.f80361p = null;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f0.this.f80346a.q0(SearchView.d.HIDING);
        }
    }

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    private interface e {
        void a(boolean z10);

        @o0
        AnimatorSet b(boolean z10);

        @o0
        List<androidx.dynamicanimation.animation.n> c(boolean z10);

        void d(boolean z10);

        void e();

        void f();
    }

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    @m1
    class f implements e {

        /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
        class a extends androidx.dynamicanimation.animation.j<View> {
            a(String str) {
                super(str);
            }

            @Override // androidx.dynamicanimation.animation.j
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public float b(View view) {
                return view.getWidth();
            }

            @Override // androidx.dynamicanimation.animation.j
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public void c(View view, float f10) {
                f.this.N(view, (int) f10);
            }
        }

        f() {
        }

        @q0
        private View A() {
            ViewParent parent = f0.this.f80364s.getParent();
            if (parent instanceof Toolbar) {
                return com.google.android.material.internal.d0.b((Toolbar) parent);
            }
            return null;
        }

        private Animator B(boolean z10) {
            ValueAnimator valueAnimatorL = l(z10);
            valueAnimatorL.setDuration(f0.this.f80370y);
            valueAnimatorL.setInterpolator(z10 ? f0.this.f80368w : f0.this.f80367v);
            valueAnimatorL.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.h0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    f0.this.f80352g.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            return valueAnimatorL;
        }

        private androidx.dynamicanimation.animation.n C(boolean z10) {
            int iH = H();
            int i10 = z10 ? iH : 0;
            if (z10) {
                iH = 0;
            }
            return x(f0.this.f80351f, androidx.dynamicanimation.animation.h.f45388o, i10, iH);
        }

        @q0
        private View D() {
            ViewParent parent = f0.this.f80364s.getParent();
            if (parent instanceof Toolbar) {
                return com.google.android.material.internal.d0.e((Toolbar) parent);
            }
            return null;
        }

        private int E(Toolbar toolbar) {
            f0 f0Var = f0.this;
            int iW = f0Var.W(f0Var.f80364s);
            int paddingStart = f0.this.f80351f.getPaddingStart();
            int marginStart = ((ViewGroup.MarginLayoutParams) toolbar.getLayoutParams()).getMarginStart();
            return com.google.android.material.internal.g0.s(f0.this.f80364s) ? (f0.this.f80364s.getWidth() + iW) - ((f0.this.f80351f.getWidth() - paddingStart) - marginStart) : (iW - paddingStart) - marginStart;
        }

        private androidx.dynamicanimation.animation.n F(boolean z10) {
            return G(z10, f0.this.f80352g);
        }

        private androidx.dynamicanimation.animation.n G(boolean z10, Toolbar toolbar) {
            int iE = E(toolbar);
            int i10 = z10 ? iE : 0;
            if (z10) {
                iE = 0;
            }
            return x(toolbar, androidx.dynamicanimation.animation.h.f45387n, i10, iE);
        }

        private int H() {
            f0 f0Var = f0.this;
            int iX = f0Var.X(f0Var.f80364s);
            f0 f0Var2 = f0.this;
            return iX - f0Var2.X(f0Var2.f80352g);
        }

        private int I() {
            int width = f0.this.f80351f.getWidth();
            int paddingEnd = f0.this.f80351f.getPaddingEnd() + f0.this.f80351f.getPaddingStart();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) f0.this.f80352g.getLayoutParams();
            return (width - paddingEnd) - (marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart());
        }

        private androidx.dynamicanimation.animation.n J(boolean z10) {
            return K(z10, f0.this.f80352g);
        }

        private androidx.dynamicanimation.animation.n K(final boolean z10, final Toolbar toolbar) {
            int width = f0.this.f80364s.getWidth();
            int I = I();
            int i10 = z10 ? width : I;
            if (z10) {
                width = I;
            }
            androidx.dynamicanimation.animation.n nVarX = x(toolbar, L(), i10, width);
            nVarX.b(new h.q() { // from class: com.google.android.material.search.g0
                @Override // androidx.dynamicanimation.animation.h.q
                public final void a(androidx.dynamicanimation.animation.h hVar, boolean z11, float f10, float f11) {
                    f0.f.h(this.f80386a, z10, toolbar, hVar, z11, f10, f11);
                }
            });
            return nVarX;
        }

        @o0
        private androidx.dynamicanimation.animation.j<View> L() {
            return new a("width");
        }

        private void M() {
            TextView textViewR1 = f0.this.f80364s.R1();
            f0.this.f80355j.setText(textViewR1.getText());
            f0.this.f80355j.setHint(textViewR1.getHint());
            f0.this.f80355j.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void N(View view, int i10) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i10;
            view.setLayoutParams(layoutParams);
        }

        public static /* synthetic */ void h(f fVar, boolean z10, Toolbar toolbar, androidx.dynamicanimation.animation.h hVar, boolean z11, float f10, float f11) {
            if (z10) {
                fVar.N(toolbar, -1);
            } else {
                fVar.getClass();
            }
        }

        private ValueAnimator l(boolean z10) {
            return z10 ? ValueAnimator.ofFloat(0.0f, 1.0f) : ValueAnimator.ofFloat(1.0f, 0.0f);
        }

        private Animator m(boolean z10) {
            ValueAnimator valueAnimatorL = l(z10);
            valueAnimatorL.setDuration(f0.this.f80370y);
            valueAnimatorL.setStartDelay(z10 ? 0L : f0.this.f80369x);
            valueAnimatorL.setInterpolator(z10 ? f0.this.f80368w : f0.this.f80367v);
            valueAnimatorL.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.i0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    f0.this.c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            return valueAnimatorL;
        }

        private Animator n(boolean z10) {
            ValueAnimator valueAnimatorL = l(z10);
            valueAnimatorL.setDuration(f0.this.f80370y);
            valueAnimatorL.setStartDelay(z10 ? f0.this.f80369x : 0L);
            valueAnimatorL.setInterpolator(z10 ? f0.this.f80367v : f0.this.f80368w);
            valueAnimatorL.addUpdateListener(com.google.android.material.internal.r.f(f0.this.f80359n));
            return valueAnimatorL;
        }

        private androidx.dynamicanimation.animation.n o(boolean z10) {
            return z(z10, f0.this.f80355j);
        }

        private Animator p(boolean z10) {
            f0 f0Var = f0.this;
            TextView textViewR1 = z10 ? f0Var.f80364s.R1() : f0Var.f80356k;
            f0 f0Var2 = f0.this;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(textViewR1.getWidth(), (z10 ? f0Var2.f80356k : f0Var2.f80364s.R1()).getWidth());
            valueAnimatorOfInt.setDuration(f0.this.f80370y);
            valueAnimatorOfInt.setInterpolator(z10 ? f0.this.f80368w : f0.this.f80367v);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.j0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    f0.f fVar = this.f80419a;
                    fVar.N(f0.this.f80355j, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
            });
            return valueAnimatorOfInt;
        }

        private androidx.dynamicanimation.animation.n q(boolean z10) {
            return G(z10, f0.this.f80353h);
        }

        private androidx.dynamicanimation.animation.n r(boolean z10) {
            return K(z10, f0.this.f80353h);
        }

        private androidx.dynamicanimation.animation.n s(boolean z10) {
            return z(z10, f0.this.f80356k);
        }

        private Animator u(boolean z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            AppBarLayout appBarLayoutB1 = f0.this.f80364s.B1();
            if (f0.this.f80364s != null && appBarLayoutB1 != null) {
                View viewY = y(appBarLayoutB1);
                View viewT = t(appBarLayoutB1);
                boolean zS = com.google.android.material.internal.g0.s(f0.this.f80364s);
                int width = appBarLayoutB1.getWidth();
                if (viewY != null) {
                    Rect rectC = com.google.android.material.internal.g0.c(appBarLayoutB1, viewY);
                    animatorSet.playTogether(w(viewY, z10, zS ? width - rectC.left : -rectC.right));
                    animatorSet.playTogether(v(viewY, z10));
                }
                if (viewT != null) {
                    Rect rectC2 = com.google.android.material.internal.g0.c(appBarLayoutB1, viewT);
                    animatorSet.playTogether(w(viewT, z10, zS ? -rectC2.right : width - rectC2.left));
                    animatorSet.playTogether(v(viewT, z10));
                }
                animatorSet.setDuration(f0.this.f80370y);
                animatorSet.setInterpolator(com.google.android.material.animation.c.f77797a);
            }
            return animatorSet;
        }

        private Animator v(View view, boolean z10) {
            ValueAnimator valueAnimatorL = l(!z10);
            valueAnimatorL.addUpdateListener(com.google.android.material.internal.r.f(view));
            return valueAnimatorL;
        }

        private Animator w(View view, boolean z10, float f10) {
            float f11 = z10 ? 0.0f : f10;
            if (!z10) {
                f10 = 0.0f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f10);
            valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.n(view));
            return valueAnimatorOfFloat;
        }

        @o0
        private androidx.dynamicanimation.animation.n x(View view, androidx.dynamicanimation.animation.j<View> jVar, float f10, float f11) {
            androidx.dynamicanimation.animation.n nVar = new androidx.dynamicanimation.animation.n(view, jVar);
            nVar.G(com.google.android.material.motion.k.h(f0.this.f80365t, a.c.f104582la, a.n.f106142n2));
            nVar.w(f10);
            nVar.E().h(f11);
            return nVar;
        }

        private androidx.dynamicanimation.animation.n z(boolean z10, View view) {
            TextView textViewL1 = f0.this.f80364s.L1();
            if (TextUtils.isEmpty(textViewL1.getText()) || z10) {
                textViewL1 = f0.this.f80364s.R1();
            }
            float fU = f0.this.U(textViewL1, view) - E(f0.this.f80352g);
            if (com.google.android.material.internal.g0.s(f0.this.f80364s)) {
                fU += textViewL1.getWidth() - view.getWidth();
            }
            float f10 = z10 ? fU : 0.0f;
            if (z10) {
                fU = 0.0f;
            }
            return x(view, androidx.dynamicanimation.animation.h.f45387n, f10, fU);
        }

        @Override // com.google.android.material.search.f0.e
        public void a(boolean z10) {
            if (z10) {
                f0.this.c0(0.0f);
                f0.this.f80352g.setAlpha(0.0f);
                f0.this.f80359n.setAlpha(0.0f);
                f0.this.f80364s.setVisibility(4);
            } else {
                f0.this.c0(1.0f);
                f0.this.f80359n.setAlpha(1.0f);
            }
            f0.this.f80353h.setVisibility(0);
        }

        @Override // com.google.android.material.search.f0.e
        @o0
        public AnimatorSet b(boolean z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(m(z10), n(z10), B(z10), p(z10), f0.this.Q(z10), u(z10));
            return animatorSet;
        }

        @Override // com.google.android.material.search.f0.e
        @o0
        public List<androidx.dynamicanimation.animation.n> c(boolean z10) {
            return Arrays.asList(J(z10), F(z10), r(z10), q(z10), C(z10), s(z10), o(z10));
        }

        @Override // com.google.android.material.search.f0.e
        public void d(boolean z10) {
            if (z10) {
                f0.this.c0(1.0f);
                f0.this.f80359n.setAlpha(1.0f);
            } else {
                f0.this.c0(0.0f);
                f0.this.f80359n.setAlpha(0.0f);
                f0.this.f80364s.setVisibility(0);
            }
            f0.this.f80353h.setVisibility(4);
            N(f0.this.f80355j, -2);
        }

        @Override // com.google.android.material.search.f0.e
        public void e() {
        }

        @Override // com.google.android.material.search.f0.e
        public void f() {
            M();
            if (f0.this.f80364s.getBackground() != null && f0.this.f80364s.getBackground().getConstantState() != null) {
                f0.this.f80353h.setBackground(f0.this.f80364s.getBackground().getConstantState().newDrawable());
            }
            Menu menuJ = f0.this.f80353h.J();
            if (menuJ != null) {
                menuJ.clear();
            }
            if (f0.this.h0()) {
                f0.this.f80353h.f0(f0.this.f80364s.K1());
                f0 f0Var = f0.this;
                f0Var.f0(f0Var.f80353h);
            }
        }

        @q0
        @m1
        View t(@o0 AppBarLayout appBarLayout) {
            int iH1 = f0.this.f80364s.H1();
            return iH1 != -1 ? appBarLayout.findViewById(iH1) : A();
        }

        @q0
        @m1
        View y(@o0 AppBarLayout appBarLayout) {
            int iM1 = f0.this.f80364s.M1();
            return iM1 != -1 ? appBarLayout.findViewById(iM1) : D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    class g implements e {
        private g() {
        }

        private Animator A(boolean z10) {
            return D(z10, f0.this.f80354i);
        }

        private AnimatorSet B(boolean z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            m(animatorSet);
            l(animatorSet);
            animatorSet.setDuration(z10 ? 300L : 250L);
            animatorSet.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77797a));
            return animatorSet;
        }

        private Animator C(boolean z10, View view, int i10, int i11) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i10, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.n(view));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(i11, 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.r.p(view));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.setDuration(z10 ? 300L : 250L);
            animatorSet.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77798b));
            return animatorSet;
        }

        private Animator D(boolean z10, View view) {
            TextView textViewL1 = f0.this.f80364s.L1();
            if (TextUtils.isEmpty(textViewL1.getText()) || z10) {
                textViewL1 = f0.this.f80364s.R1();
            }
            int iW = f0.this.W(textViewL1) - f0.this.W(view);
            if (com.google.android.material.internal.g0.s(f0.this.f80364s)) {
                iW += textViewL1.getWidth() - view.getWidth();
            }
            return C(z10, view, iW, w());
        }

        private float[] E(float f10, float[] fArr, float f11) {
            return new float[]{com.google.android.material.animation.c.a(f10, fArr[0], f11), com.google.android.material.animation.c.a(f10, fArr[1], f11), com.google.android.material.animation.c.a(f10, fArr[2], f11), com.google.android.material.animation.c.a(f10, fArr[3], f11), com.google.android.material.animation.c.a(f10, fArr[4], f11), com.google.android.material.animation.c.a(f10, fArr[5], f11), com.google.android.material.animation.c.a(f10, fArr[6], f11), com.google.android.material.animation.c.a(f10, fArr[7], f11)};
        }

        private float[] F(float[] fArr, float[] fArr2) {
            return new float[]{Math.max(fArr[0], fArr2[0]), Math.max(fArr[1], fArr2[1]), Math.max(fArr[2], fArr2[2]), Math.max(fArr[3], fArr2[3]), Math.max(fArr[4], fArr2[4]), Math.max(fArr[5], fArr2[5]), Math.max(fArr[6], fArr2[6]), Math.max(fArr[7], fArr2[7])};
        }

        public static /* synthetic */ void g(g gVar, ValueAnimator valueAnimator) {
            f0.this.f80356k.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            f0.this.f80364s.R1().setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
        }

        public static /* synthetic */ void h(g gVar, Rect rect, ValueAnimator valueAnimator) {
            gVar.getClass();
            rect.right = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            f0.this.f80356k.setClipBounds(rect);
        }

        public static /* synthetic */ void i(g gVar, float f10, float[] fArr, Rect rect, ValueAnimator valueAnimator) {
            gVar.getClass();
            f0.this.f80349d.d(rect, gVar.E(f10, fArr, valueAnimator.getAnimatedFraction()));
        }

        private void j(AnimatorSet animatorSet) {
            ActionMenuView actionMenuViewB = com.google.android.material.internal.d0.b(f0.this.f80352g);
            if (actionMenuViewB == null) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f0.this.U(com.google.android.material.internal.d0.b(f0.this.f80364s), actionMenuViewB), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.n(actionMenuViewB));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(w(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.r.p(actionMenuViewB));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }

        private void k(AnimatorSet animatorSet) {
            ImageButton imageButtonE = com.google.android.material.internal.d0.e(f0.this.f80352g);
            if (imageButtonE == null) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f0.this.U(com.google.android.material.internal.d0.e(f0.this.f80364s), imageButtonE), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.n(imageButtonE));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(w(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.r.p(imageButtonE));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }

        private void l(AnimatorSet animatorSet) {
            if (f0.this.f80364s == null || !TextUtils.equals(f0.this.f80356k.getText(), f0.this.f80364s.P1())) {
                return;
            }
            final Rect rect = new Rect(0, 0, f0.this.f80356k.getWidth(), f0.this.f80356k.getHeight());
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(f0.this.f80364s.R1().getWidth(), f0.this.f80356k.getWidth());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.m0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    f0.g.h(this.f80428a, rect, valueAnimator);
                }
            });
            animatorSet.playTogether(valueAnimatorOfInt);
        }

        private void m(AnimatorSet animatorSet) {
            if (f0.this.f80364s == null || TextUtils.equals(f0.this.f80356k.getText(), f0.this.f80364s.P1())) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.k0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    f0.g.g(this.f80421a, valueAnimator);
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }

        private Animator n(boolean z10) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
            valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77798b));
            if (f0.this.f80346a.S()) {
                valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.internal.j(com.google.android.material.internal.d0.b(f0.this.f80353h), com.google.android.material.internal.d0.b(f0.this.f80352g)));
            }
            return valueAnimatorOfFloat;
        }

        private AnimatorSet o(boolean z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            k(animatorSet);
            j(animatorSet);
            animatorSet.setDuration(z10 ? 300L : 250L);
            animatorSet.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77798b));
            return animatorSet;
        }

        private Animator p(boolean z10) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(z10 ? 150L : f0.J);
            valueAnimatorOfFloat.setStartDelay(z10 ? 75L : 0L);
            valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77797a));
            valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.f(f0.this.f80358m, f0.this.f80359n));
            return valueAnimatorOfFloat;
        }

        private Animator q(boolean z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(p(z10), s(z10), r(z10));
            return animatorSet;
        }

        private Animator r(boolean z10) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f0.M, 1.0f);
            valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
            valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77798b));
            valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.h(f0.this.f80359n));
            return valueAnimatorOfFloat;
        }

        private Animator s(boolean z10) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((f0.this.f80359n.getHeight() * 0.050000012f) / 2.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
            valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77798b));
            valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.p(f0.this.f80358m));
            return valueAnimatorOfFloat;
        }

        private Animator t(boolean z10) {
            return C(z10, f0.this.f80353h, v(f0.this.f80353h) - (f0.this.f80364s.getPaddingEnd() - f0.this.f80353h.getPaddingEnd()), w());
        }

        private Animator u(boolean z10) {
            return D(z10, f0.this.f80356k);
        }

        private int v(View view) {
            int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
            f0 f0Var = f0.this;
            int iW = f0Var.W(f0Var.f80364s);
            return com.google.android.material.internal.g0.s(f0.this.f80364s) ? iW - marginEnd : ((f0.this.f80364s.getWidth() + iW) + marginEnd) - f0.this.f80346a.getWidth();
        }

        private int w() {
            int height = (f0.this.f80351f.getHeight() / 2) + f0.this.f80351f.getTop();
            f0 f0Var = f0.this;
            return ((f0.this.f80364s.getHeight() / 2) + f0Var.X(f0Var.f80364s)) - height;
        }

        private Animator x(boolean z10) {
            return C(z10, f0.this.f80350e, v(f0.this.f80350e), w());
        }

        private Animator y(boolean z10) {
            Rect rectP = f0.this.f80362q.p();
            Rect rectO = f0.this.f80362q.o();
            if (rectP == null) {
                rectP = com.google.android.material.internal.g0.e(f0.this.f80346a, 0);
            }
            if (rectO == null) {
                rectO = com.google.android.material.internal.g0.c(f0.this.f80349d, f0.this.f80364s);
            }
            final Rect rect = new Rect(rectO);
            final float fE1 = f0.this.f80364s.E1();
            final float[] fArrF = F(f0.this.f80349d.a(), f0.this.f80362q.n());
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new com.google.android.material.internal.v(rect), rectO, rectP);
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.l0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    f0.g.i(this.f80423a, fE1, fArrF, rect, valueAnimator);
                }
            });
            valueAnimatorOfObject.setDuration(z10 ? 300L : 250L);
            valueAnimatorOfObject.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77798b));
            return valueAnimatorOfObject;
        }

        private Animator z(boolean z10) {
            TimeInterpolator timeInterpolator = z10 ? com.google.android.material.animation.c.f77797a : com.google.android.material.animation.c.f77798b;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
            valueAnimatorOfFloat.setStartDelay(z10 ? f0.F : 0L);
            valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.w.a(z10, timeInterpolator));
            valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.f(f0.this.f80347b));
            return valueAnimatorOfFloat;
        }

        @Override // com.google.android.material.search.f0.e
        public void a(boolean z10) {
            f0.this.d0(z10 ? 0.0f : 1.0f);
        }

        @Override // com.google.android.material.search.f0.e
        @o0
        public AnimatorSet b(boolean z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            if (f0.this.f80363r == null) {
                animatorSet.playTogether(o(z10));
            }
            animatorSet.playTogether(z(z10), y(z10), f0.this.Q(z10), q(z10), x(z10), t(z10), n(z10), u(z10), A(z10), B(z10));
            return animatorSet;
        }

        @Override // com.google.android.material.search.f0.e
        @o0
        public List<androidx.dynamicanimation.animation.n> c(boolean z10) {
            return new ArrayList();
        }

        @Override // com.google.android.material.search.f0.e
        public void d(boolean z10) {
            f0.this.d0(z10 ? 1.0f : 0.0f);
            f0.this.f80356k.setAlpha(1.0f);
            if (f0.this.f80364s != null) {
                f0.this.f80364s.R1().setAlpha(1.0f);
            }
            f0.this.f80356k.setClipBounds(null);
            f0.this.f80349d.b();
            if (z10) {
                return;
            }
            f0.this.f80362q.j();
        }

        @Override // com.google.android.material.search.f0.e
        public void e() {
            o(false).start();
        }

        @Override // com.google.android.material.search.f0.e
        public void f() {
            Menu menuJ = f0.this.f80353h.J();
            if (menuJ != null) {
                menuJ.clear();
            }
            if (!f0.this.h0()) {
                f0.this.f80353h.setVisibility(8);
                return;
            }
            f0.this.f80353h.f0(f0.this.f80364s.K1());
            f0 f0Var = f0.this;
            f0Var.f0(f0Var.f80353h);
            f0.this.f80353h.setVisibility(0);
        }

        /* synthetic */ g(f0 f0Var, a aVar) {
            this();
        }
    }

    f0(Context context, SearchView searchView, boolean z10) {
        this.f80365t = context;
        this.f80346a = searchView;
        this.f80347b = searchView.f80302a;
        this.f80348c = searchView.f80304c;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.f80303b;
        this.f80349d = clippableRoundedCornerLayout;
        this.f80350e = searchView.f80306e;
        this.f80351f = searchView.f80307f;
        this.f80352g = searchView.f80308g;
        this.f80353h = searchView.f80309h;
        this.f80354i = searchView.f80310i;
        this.f80355j = searchView.f80311j;
        this.f80356k = searchView.f80313l;
        this.f80357l = searchView.f80314m;
        this.f80358m = searchView.f80315n;
        this.f80359n = searchView.f80316o;
        this.f80362q = new com.google.android.material.motion.i(clippableRoundedCornerLayout);
        int i10 = a.c.f104477ea;
        TimeInterpolator timeInterpolator = R;
        this.f80367v = com.google.android.material.motion.k.g(context, i10, timeInterpolator);
        this.f80368w = com.google.android.material.motion.k.g(context, a.c.f104492fa, timeInterpolator);
        this.f80369x = com.google.android.material.resources.b.h(context, a.c.R9, 100);
        this.f80370y = com.google.android.material.resources.b.h(context, a.c.S9, 100);
        this.f80366u = z10 ? new f() : new g(this, null);
    }

    private void H(AnimatorSet animatorSet, final ImageButton imageButton) {
        SearchBar searchBar = this.f80364s;
        if (searchBar == null || searchBar.N() != null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.e0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                imageButton.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat);
    }

    private void I(AnimatorSet animatorSet) {
        ImageButton imageButtonE = com.google.android.material.internal.d0.e(this.f80352g);
        if (imageButtonE == null) {
            return;
        }
        Drawable drawableQ = androidx.core.graphics.drawable.c.q(imageButtonE.getDrawable());
        if (!this.f80346a.P()) {
            e0(drawableQ);
            return;
        }
        J(animatorSet, drawableQ);
        K(animatorSet, drawableQ);
        H(animatorSet, imageButtonE);
    }

    private void J(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof androidx.appcompat.graphics.drawable.e) {
            final androidx.appcompat.graphics.drawable.e eVar = (androidx.appcompat.graphics.drawable.e) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.z
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    eVar.s(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    private void K(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof com.google.android.material.internal.i) {
            final com.google.android.material.internal.i iVar = (com.google.android.material.internal.i) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.b0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    iVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    private AnimatorSet P(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        I(animatorSet);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77798b));
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator Q(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? A : H);
        valueAnimatorOfFloat.setStartDelay(z10 ? 250L : 0L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77797a));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.f(this.f80357l));
        return valueAnimatorOfFloat;
    }

    private AnimatorSet R(boolean z10) {
        AnimatorSet animatorSetB = this.f80366u.b(z10);
        if (this.f80363r == null) {
            animatorSetB.playTogether(P(z10));
        }
        return animatorSetB;
    }

    private List<androidx.dynamicanimation.animation.n> S(boolean z10) {
        return this.f80366u.c(z10);
    }

    private AnimatorSet T(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(V());
        I(animatorSet);
        animatorSet.setInterpolator(com.google.android.material.internal.w.a(z10, com.google.android.material.animation.c.f77798b));
        animatorSet.setDuration(z10 ? N : 300L);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int U(@q0 View view, @o0 View view2) {
        if (view != null) {
            return W(view) - W(view2);
        }
        int marginStart = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).getMarginStart();
        int paddingStart = this.f80364s.getPaddingStart();
        int iW = W(this.f80364s);
        return com.google.android.material.internal.g0.s(this.f80364s) ? (((this.f80364s.getWidth() + iW) + marginStart) - paddingStart) - this.f80346a.getRight() : (iW - marginStart) + paddingStart;
    }

    private Animator V() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f80349d.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.p(this.f80349d));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int W(@o0 View view) {
        int left = view.getLeft();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.f80346a.getParent(); parent = parent.getParent()) {
            left += ((View) parent).getLeft();
        }
        return left;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int X(@o0 View view) {
        int top = view.getTop();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.f80346a.getParent(); parent = parent.getParent()) {
            top += ((View) parent).getTop();
        }
        return top;
    }

    private boolean Y(@q0 Menu menu) {
        if (menu == null) {
            return false;
        }
        for (int i10 = 0; i10 < menu.size(); i10++) {
            if (menu.getItem(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void a(f0 f0Var) {
        f0Var.f80349d.setTranslationY(r0.getHeight());
        AnimatorSet animatorSetT = f0Var.T(true);
        animatorSetT.addListener(f0Var.new c(animatorSetT));
        animatorSetT.start();
        f0Var.f80361p = animatorSetT;
    }

    private void b0(float f10) {
        ActionMenuView actionMenuViewB;
        if (!this.f80346a.S() || (actionMenuViewB = com.google.android.material.internal.d0.b(this.f80352g)) == null) {
            return;
        }
        actionMenuViewB.setAlpha(f10);
    }

    public static void c(f0 f0Var) {
        f0Var.getClass();
        com.google.android.material.animation.b bVar = new com.google.android.material.animation.b();
        bVar.b(f0Var.R(true));
        Iterator<androidx.dynamicanimation.animation.n> it = f0Var.f80366u.c(true).iterator();
        while (it.hasNext()) {
            bVar.c(it.next());
        }
        bVar.d(f0Var.new a(true, bVar));
        bVar.i();
        f0Var.f80360o = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(float f10) {
        this.f80348c.getBackground().mutate().setAlpha((int) (f10 * 255.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(float f10) {
        this.f80357l.setAlpha(f10);
        this.f80358m.setAlpha(f10);
        this.f80359n.setAlpha(f10);
        b0(f10);
    }

    private void e0(Drawable drawable) {
        if (drawable instanceof androidx.appcompat.graphics.drawable.e) {
            ((androidx.appcompat.graphics.drawable.e) drawable).s(1.0f);
        }
        if (drawable instanceof com.google.android.material.internal.i) {
            ((com.google.android.material.internal.i) drawable).a(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(Toolbar toolbar) {
        ActionMenuView actionMenuViewB = com.google.android.material.internal.d0.b(toolbar);
        if (actionMenuViewB != null) {
            for (int i10 = 0; i10 < actionMenuViewB.getChildCount(); i10++) {
                View childAt = actionMenuViewB.getChildAt(i10);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h0() {
        return this.f80364s.K1() != -1 && this.f80346a.S() && Y(this.f80364s.J());
    }

    private AnimatorSet k0() {
        if (this.f80346a.O()) {
            this.f80356k.clearFocus();
        }
        com.google.android.material.animation.b bVar = new com.google.android.material.animation.b();
        AnimatorSet animatorSetR = R(false);
        bVar.b(animatorSetR);
        Iterator<androidx.dynamicanimation.animation.n> it = this.f80366u.c(false).iterator();
        while (it.hasNext()) {
            bVar.c(it.next());
        }
        bVar.d(new b(false, bVar));
        bVar.i();
        this.f80360o = bVar;
        return animatorSetR;
    }

    private AnimatorSet l0() {
        if (this.f80346a.O()) {
            this.f80356k.clearFocus();
        }
        AnimatorSet animatorSetT = T(false);
        animatorSetT.addListener(new d(animatorSetT));
        animatorSetT.start();
        this.f80361p = animatorSetT;
        return animatorSetT;
    }

    private void m0() {
        if (this.f80346a.O()) {
            this.f80346a.c0();
        }
        this.f80346a.q0(SearchView.d.SHOWING);
        this.f80366u.f();
        this.f80356k.setText(this.f80364s.P1());
        EditText editText = this.f80356k;
        editText.setSelection(editText.getText().length());
        this.f80349d.setVisibility(4);
        this.f80349d.post(new Runnable() { // from class: com.google.android.material.search.a0
            @Override // java.lang.Runnable
            public final void run() {
                f0.c(this.f80332a);
            }
        });
    }

    private void n0() {
        if (this.f80346a.O()) {
            final SearchView searchView = this.f80346a;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new Runnable() { // from class: com.google.android.material.search.c0
                @Override // java.lang.Runnable
                public final void run() {
                    searchView.c0();
                }
            }, 150L);
        }
        this.f80349d.setVisibility(4);
        this.f80349d.post(new Runnable() { // from class: com.google.android.material.search.d0
            @Override // java.lang.Runnable
            public final void run() {
                f0.a(this.f80337a);
            }
        });
    }

    @x0(34)
    public void L() {
        this.f80362q.i(this.f80364s);
        AnimatorSet animatorSet = this.f80363r;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.f80363r = null;
    }

    void M() {
        com.google.android.material.animation.b bVar = this.f80360o;
        if (bVar != null) {
            bVar.e();
            this.f80360o = null;
        }
        AnimatorSet animatorSet = this.f80361p;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f80361p = null;
        }
    }

    @x0(34)
    public void N() {
        this.f80362q.m(Z().getTotalDuration(), this.f80364s);
        if (this.f80363r != null) {
            this.f80366u.e();
            this.f80363r.resume();
        }
        this.f80363r = null;
    }

    com.google.android.material.motion.i O() {
        return this.f80362q;
    }

    @y5.a
    AnimatorSet Z() {
        M();
        return this.f80364s != null ? k0() : l0();
    }

    @q0
    public androidx.activity.m a0() {
        return this.f80362q.c();
    }

    void g0(SearchBar searchBar) {
        this.f80364s = searchBar;
    }

    void i0() {
        M();
        if (this.f80364s != null) {
            m0();
        } else {
            n0();
        }
    }

    void j0(@o0 androidx.activity.m mVar) {
        this.f80362q.v(mVar, this.f80364s);
    }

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
    @x0(34)
    public void o0(@o0 androidx.activity.m mVar) {
        if (mVar.b() <= 0.0f) {
            return;
        }
        com.google.android.material.motion.i iVar = this.f80362q;
        SearchBar searchBar = this.f80364s;
        iVar.x(mVar, searchBar, searchBar.E1());
        AnimatorSet animatorSet = this.f80363r;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (mVar.b() * this.f80363r.getDuration()));
            return;
        }
        if (this.f80346a.O()) {
            this.f80356k.clearFocus();
        }
        if (this.f80346a.P()) {
            AnimatorSet animatorSetP = P(false);
            this.f80363r = animatorSetP;
            animatorSetP.start();
            this.f80363r.pause();
        }
    }
}