package androidx.media3.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.media3.ui.u0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
/* JADX INFO: loaded from: classes3.dex */
final class g0 {
    private static final long E = 2000;
    private static final long F = 250;
    private static final long G = 250;
    private static final int H = 0;
    private static final int I = 1;
    private static final int J = 2;
    private static final int K = 3;
    private static final int L = 4;
    private boolean B;
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PlayerControlView f58106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f58107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final ViewGroup f58108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final ViewGroup f58109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private final ViewGroup f58110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final ViewGroup f58111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private final ViewGroup f58112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private final ViewGroup f58113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private final ViewGroup f58114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private final ViewGroup f58115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f58116k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f58117l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AnimatorSet f58118m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AnimatorSet f58119n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AnimatorSet f58120o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AnimatorSet f58121p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AnimatorSet f58122q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ValueAnimator f58123r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ValueAnimator f58124s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f58125t = new Runnable() { // from class: androidx.media3.ui.y
        @Override // java.lang.Runnable
        public final void run() {
            this.f58565a.a0();
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f58126u = new Runnable() { // from class: androidx.media3.ui.b0
        @Override // java.lang.Runnable
        public final void run() {
            this.f58081a.E();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f58127v = new Runnable() { // from class: androidx.media3.ui.c0
        @Override // java.lang.Runnable
        public final void run() {
            this.f58095a.I();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f58128w = new Runnable() { // from class: androidx.media3.ui.d0
        @Override // java.lang.Runnable
        public final void run() {
            this.f58097a.H();
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f58129x = new Runnable() { // from class: androidx.media3.ui.e0
        @Override // java.lang.Runnable
        public final void run() {
            g0.h(this.f58098a);
        }
    };

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final View.OnLayoutChangeListener f58130y = new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.f0
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f58102a.P(view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };
    private boolean D = true;
    private int A = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List<View> f58131z = new ArrayList();

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (g0.this.f58107b != null) {
                g0.this.f58107b.setVisibility(4);
            }
            if (g0.this.f58108c != null) {
                g0.this.f58108c.setVisibility(4);
            }
            if (g0.this.f58109d != null) {
                g0.this.f58109d.setVisibility(4);
            }
            if (g0.this.f58111f != null) {
                g0.this.f58111f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(g0.this.f58116k instanceof DefaultTimeBar) || g0.this.B) {
                return;
            }
            ((DefaultTimeBar) g0.this.f58116k).r(250L);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (g0.this.f58107b != null) {
                g0.this.f58107b.setVisibility(0);
            }
            if (g0.this.f58108c != null) {
                g0.this.f58108c.setVisibility(0);
            }
            if (g0.this.f58109d != null) {
                g0.this.f58109d.setVisibility(0);
            }
            if (g0.this.f58111f != null) {
                g0.this.f58111f.setVisibility(g0.this.B ? 0 : 4);
            }
            if (!(g0.this.f58116k instanceof DefaultTimeBar) || g0.this.B) {
                return;
            }
            ((DefaultTimeBar) g0.this.f58116k).G(250L);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PlayerControlView f58134a;

        c(PlayerControlView playerControlView) {
            this.f58134a = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g0.this.X(1);
            if (g0.this.C) {
                this.f58134a.post(g0.this.f58125t);
                g0.this.C = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g0.this.X(3);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PlayerControlView f58136a;

        d(PlayerControlView playerControlView) {
            this.f58136a = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g0.this.X(2);
            if (g0.this.C) {
                this.f58136a.post(g0.this.f58125t);
                g0.this.C = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g0.this.X(3);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PlayerControlView f58138a;

        e(PlayerControlView playerControlView) {
            this.f58138a = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g0.this.X(2);
            if (g0.this.C) {
                this.f58138a.post(g0.this.f58125t);
                g0.this.C = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g0.this.X(3);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g0.this.X(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g0.this.X(4);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g0.this.X(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g0.this.X(4);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (g0.this.f58112g != null) {
                g0.this.f58112g.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (g0.this.f58114i != null) {
                g0.this.f58114i.setVisibility(0);
                g0.this.f58114i.setTranslationX(g0.this.f58114i.getWidth());
                g0.this.f58114i.scrollTo(g0.this.f58114i.getWidth(), 0);
            }
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (g0.this.f58114i != null) {
                g0.this.f58114i.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (g0.this.f58112g != null) {
                g0.this.f58112g.setVisibility(0);
            }
        }
    }

    public g0(PlayerControlView playerControlView) {
        this.f58106a = playerControlView;
        this.f58108c = (ViewGroup) playerControlView.findViewById(u0.g.f58366a0);
        this.f58107b = playerControlView.findViewById(u0.g.f58393o);
        this.f58109d = (ViewGroup) playerControlView.findViewById(u0.g.f58383j);
        this.f58111f = (ViewGroup) playerControlView.findViewById(u0.g.A);
        ViewGroup viewGroup = (ViewGroup) playerControlView.findViewById(u0.g.f58379h);
        this.f58110e = viewGroup;
        this.f58115j = (ViewGroup) playerControlView.findViewById(u0.g.Z);
        View viewFindViewById = playerControlView.findViewById(u0.g.M);
        this.f58116k = viewFindViewById;
        this.f58112g = (ViewGroup) playerControlView.findViewById(u0.g.f58377g);
        this.f58113h = (ViewGroup) playerControlView.findViewById(u0.g.f58398r);
        this.f58114i = (ViewGroup) playerControlView.findViewById(u0.g.f58399s);
        View viewFindViewById2 = playerControlView.findViewById(u0.g.E);
        this.f58117l = viewFindViewById2;
        View viewFindViewById3 = playerControlView.findViewById(u0.g.D);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f58245a.R(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f58245a.R(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g0.d(this.f58551a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g0.f(this.f58563a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = playerControlView.getResources();
        float dimension = resources.getDimension(u0.d.f58310y) - resources.getDimension(u0.d.D);
        float dimension2 = resources.getDimension(u0.d.f58310y);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f58118m = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(playerControlView));
        animatorSet.play(valueAnimatorOfFloat).with(L(0.0f, dimension, viewFindViewById)).with(L(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f58119n = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(playerControlView));
        animatorSet2.play(L(dimension, dimension2, viewFindViewById)).with(L(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f58120o = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(playerControlView));
        animatorSet3.play(valueAnimatorOfFloat).with(L(0.0f, dimension2, viewFindViewById)).with(L(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f58121p = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(L(dimension, 0.0f, viewFindViewById)).with(L(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f58122q = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(L(dimension2, 0.0f, viewFindViewById)).with(L(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f58123r = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.z
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g0.a(this.f58592a, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f58124s = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g0.l(this.f58076a, valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new i());
    }

    private static int A(@androidx.annotation.q0 View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + height;
    }

    private static int C(@androidx.annotation.q0 View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.f58120o.start();
    }

    private void F() {
        X(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        this.f58118m.start();
        S(this.f58127v, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        this.f58119n.start();
    }

    private static ObjectAnimator L(float f10, float f11, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean zC0 = c0();
        if (this.B != zC0) {
            this.B = zC0;
            view.post(new Runnable() { // from class: androidx.media3.ui.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58241a.b0();
                }
            });
        }
        boolean z10 = i12 - i10 != i16 - i14;
        if (this.B || !z10) {
            return;
        }
        view.post(new Runnable() { // from class: androidx.media3.ui.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f58564a.Q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        int i10;
        if (this.f58112g == null || this.f58113h == null) {
            return;
        }
        int width = (this.f58106a.getWidth() - this.f58106a.getPaddingLeft()) - this.f58106a.getPaddingRight();
        while (true) {
            if (this.f58113h.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f58113h.getChildCount() - 2;
            View childAt = this.f58113h.getChildAt(childCount);
            this.f58113h.removeViewAt(childCount);
            this.f58112g.addView(childAt, 0);
        }
        View view = this.f58117l;
        if (view != null) {
            view.setVisibility(8);
        }
        int iC = C(this.f58115j);
        int childCount2 = this.f58112g.getChildCount() - 1;
        for (int i11 = 0; i11 < childCount2; i11++) {
            iC += C(this.f58112g.getChildAt(i11));
        }
        if (iC <= width) {
            ViewGroup viewGroup = this.f58114i;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f58124s.isStarted()) {
                return;
            }
            this.f58123r.cancel();
            this.f58124s.start();
            return;
        }
        View view2 = this.f58117l;
        if (view2 != null) {
            view2.setVisibility(0);
            iC += C(this.f58117l);
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = this.f58112g.getChildAt(i12);
            iC -= C(childAt2);
            arrayList.add(childAt2);
            if (iC <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f58112g.removeViews(0, arrayList.size());
        for (i10 = 0; i10 < arrayList.size(); i10++) {
            this.f58113h.addView((View) arrayList.get(i10), this.f58113h.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(View view) {
        U();
        if (view.getId() == u0.g.E) {
            this.f58123r.start();
        } else if (view.getId() == u0.g.D) {
            this.f58124s.start();
        }
    }

    private void S(Runnable runnable, long j10) {
        if (j10 >= 0) {
            this.f58106a.postDelayed(runnable, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(int i10) {
        int i11 = this.A;
        this.A = i10;
        if (i10 == 2) {
            this.f58106a.setVisibility(8);
        } else if (i11 == 2) {
            this.f58106a.setVisibility(0);
        }
        if (i11 != i10) {
            this.f58106a.v0();
        }
    }

    private boolean Y(View view) {
        int id2 = view.getId();
        return id2 == u0.g.f58379h || id2 == u0.g.f58406z || id2 == u0.g.L || id2 == u0.g.C || id2 == u0.g.P || id2 == u0.g.Q || id2 == u0.g.f58400t || id2 == u0.g.f58401u;
    }

    public static /* synthetic */ void a(g0 g0Var, ValueAnimator valueAnimator) {
        g0Var.getClass();
        g0Var.z(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        if (!this.D) {
            X(0);
            U();
            return;
        }
        int i10 = this.A;
        if (i10 == 1) {
            this.f58121p.start();
        } else if (i10 == 2) {
            this.f58122q.start();
        } else if (i10 == 3) {
            this.C = true;
        } else if (i10 == 4) {
            return;
        }
        U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        ViewGroup viewGroup = this.f58111f;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.B ? 0 : 4);
        }
        if (this.f58116k != null) {
            int dimensionPixelSize = this.f58106a.getResources().getDimensionPixelSize(u0.d.H);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f58116k.getLayoutParams();
            if (marginLayoutParams != null) {
                if (this.B) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                this.f58116k.setLayoutParams(marginLayoutParams);
            }
            View view = this.f58116k;
            if (view instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                if (this.B) {
                    defaultTimeBar.s(true);
                } else {
                    int i10 = this.A;
                    if (i10 == 1) {
                        defaultTimeBar.s(false);
                    } else if (i10 != 3) {
                        defaultTimeBar.F();
                    }
                }
            }
        }
        for (View view2 : this.f58131z) {
            view2.setVisibility((this.B && Y(view2)) ? 4 : 0);
        }
    }

    private boolean c0() {
        int width = (this.f58106a.getWidth() - this.f58106a.getPaddingLeft()) - this.f58106a.getPaddingRight();
        int height = (this.f58106a.getHeight() - this.f58106a.getPaddingBottom()) - this.f58106a.getPaddingTop();
        int iC = C(this.f58109d);
        ViewGroup viewGroup = this.f58109d;
        int paddingRight = iC - (viewGroup != null ? this.f58109d.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
        int iA = A(this.f58109d);
        ViewGroup viewGroup2 = this.f58109d;
        return width <= Math.max(paddingRight, C(this.f58115j) + C(this.f58117l)) || height <= (A(this.f58110e) * 2) + (iA - (viewGroup2 != null ? this.f58109d.getPaddingBottom() + viewGroup2.getPaddingTop() : 0));
    }

    public static /* synthetic */ void d(g0 g0Var, ValueAnimator valueAnimator) {
        g0Var.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = g0Var.f58107b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = g0Var.f58108c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = g0Var.f58109d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup3 = g0Var.f58111f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void f(g0 g0Var, ValueAnimator valueAnimator) {
        g0Var.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = g0Var.f58107b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = g0Var.f58108c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = g0Var.f58109d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup3 = g0Var.f58111f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(fFloatValue);
        }
    }

    public static void h(g0 g0Var) {
        g0Var.X(2);
    }

    public static /* synthetic */ void l(g0 g0Var, ValueAnimator valueAnimator) {
        g0Var.getClass();
        g0Var.z(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void z(float f10) {
        if (this.f58114i != null) {
            this.f58114i.setTranslationX((int) ((1.0f - f10) * r0.getWidth()));
        }
        ViewGroup viewGroup = this.f58115j;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f - f10);
        }
        ViewGroup viewGroup2 = this.f58112g;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f10);
        }
    }

    public boolean B(@androidx.annotation.q0 View view) {
        return view != null && this.f58131z.contains(view);
    }

    public void D() {
        int i10 = this.A;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        T();
        if (!this.D) {
            X(2);
        } else if (this.A == 1) {
            I();
        } else {
            E();
        }
    }

    public void G() {
        int i10 = this.A;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        T();
        X(2);
    }

    public boolean J() {
        return this.D;
    }

    public boolean K() {
        return this.A == 0 && this.f58106a.u0();
    }

    public void M() {
        this.f58106a.addOnLayoutChangeListener(this.f58130y);
    }

    public void N() {
        this.f58106a.removeOnLayoutChangeListener(this.f58130y);
    }

    public void O(boolean z10, int i10, int i11, int i12, int i13) {
        View view = this.f58107b;
        if (view != null) {
            view.layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    public void T() {
        this.f58106a.removeCallbacks(this.f58129x);
        this.f58106a.removeCallbacks(this.f58126u);
        this.f58106a.removeCallbacks(this.f58128w);
        this.f58106a.removeCallbacks(this.f58127v);
    }

    public void U() {
        if (this.A == 3) {
            return;
        }
        T();
        int iI0 = this.f58106a.i0();
        if (iI0 > 0) {
            if (!this.D) {
                S(this.f58129x, iI0);
            } else if (this.A == 1) {
                S(this.f58127v, 2000L);
            } else {
                S(this.f58128w, iI0);
            }
        }
    }

    public void V(boolean z10) {
        this.D = z10;
    }

    public void W(@androidx.annotation.q0 View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (!z10) {
            view.setVisibility(8);
            this.f58131z.remove(view);
            return;
        }
        if (this.B && Y(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f58131z.add(view);
    }

    public void Z() {
        if (!this.f58106a.u0()) {
            this.f58106a.setVisibility(0);
            this.f58106a.Y0();
            this.f58106a.A0();
        }
        a0();
    }
}