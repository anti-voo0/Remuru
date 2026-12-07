package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.animation.a;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: SearchBarAnimationHelper.java */
/* JADX INFO: loaded from: classes4.dex */
class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f80389j = 250;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f80390k = 500;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f80391l = 750;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f80392m = 250;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f80393n = 250;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f80394o = 300;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f80395p = 75;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f80396q = 250;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f80397r = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private Animator f80401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private Animator f80402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f80403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f80404g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<SearchBar.b> f80398a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<AnimatorListenerAdapter> f80399b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<AnimatorListenerAdapter> f80400c = new LinkedHashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f80405h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Animator f80406i = null;

    /* JADX INFO: compiled from: SearchBarAnimationHelper.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h.this.k(new com.google.android.material.search.d());
        }
    }

    /* JADX INFO: compiled from: SearchBarAnimationHelper.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f80408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Animator f80409b;

        b(View view, Animator animator) {
            this.f80408a = view;
            this.f80409b = animator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f80408a.setVisibility(8);
            this.f80409b.start();
        }
    }

    /* JADX INFO: compiled from: SearchBarAnimationHelper.java */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h.this.f80406i = null;
        }
    }

    /* JADX INFO: compiled from: SearchBarAnimationHelper.java */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SearchBar f80412a;

        d(SearchBar searchBar) {
            this.f80412a = searchBar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h.this.f80403f = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f80412a.setVisibility(4);
        }
    }

    /* JADX INFO: compiled from: SearchBarAnimationHelper.java */
    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h.this.f80406i = null;
        }
    }

    /* JADX INFO: compiled from: SearchBarAnimationHelper.java */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SearchBar f80415a;

        f(SearchBar searchBar) {
            this.f80415a = searchBar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f80415a.setVisibility(0);
            h.this.f80404g = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f80415a.D2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SearchBarAnimationHelper.java */
    interface g {
        void a(SearchBar.b bVar);
    }

    h() {
    }

    public static /* synthetic */ void b(h hVar, SearchBar searchBar, View view, AppBarLayout appBarLayout, boolean z10) {
        hVar.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(hVar.t(searchBar, view), hVar.o(searchBar, view, appBarLayout));
        animatorSet.addListener(hVar.new c());
        Iterator<AnimatorListenerAdapter> it = hVar.f80399b.iterator();
        while (it.hasNext()) {
            animatorSet.addListener(it.next());
        }
        if (z10) {
            animatorSet.setDuration(0L);
        }
        animatorSet.start();
        hVar.f80406i = animatorSet;
    }

    public static /* synthetic */ void c(com.google.android.material.shape.k kVar, View view, ValueAnimator valueAnimator) {
        kVar.E0(1.0f - valueAnimator.getAnimatedFraction());
        view.setBackground(kVar);
        view.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(g gVar) {
        Iterator<SearchBar.b> it = this.f80398a.iterator();
        while (it.hasNext()) {
            gVar.a(it.next());
        }
    }

    private Animator l(SearchBar searchBar, View view, AppBarLayout appBarLayout) {
        com.google.android.material.internal.g gVarP = p(searchBar, view, appBarLayout);
        gVarP.o(250L);
        gVarP.e(new f(searchBar));
        return gVarP.h();
    }

    private Animator m(@q0 View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.f(view));
        TimeInterpolator timeInterpolator = com.google.android.material.animation.c.f77797a;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f80405h ? 250L : 0L);
        valueAnimatorOfFloat.setStartDelay(this.f80405h ? 500L : 0L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.r.f(view));
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(250L);
        valueAnimatorOfFloat2.setStartDelay(f80391l);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        return animatorSet;
    }

    private List<View> n(View view) {
        boolean zS = com.google.android.material.internal.g0.s(view);
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if ((!zS && (childAt instanceof ActionMenuView)) || (zS && !(childAt instanceof ActionMenuView))) {
                    arrayList.add(childAt);
                }
            }
        }
        return arrayList;
    }

    private Animator o(SearchBar searchBar, View view, @q0 AppBarLayout appBarLayout) {
        com.google.android.material.internal.g gVarP = p(searchBar, view, appBarLayout);
        gVarP.o(300L);
        gVarP.e(new d(searchBar));
        return gVarP.j();
    }

    private com.google.android.material.internal.g p(SearchBar searchBar, View view, @q0 AppBarLayout appBarLayout) {
        com.google.android.material.internal.g gVar = new com.google.android.material.internal.g(searchBar, view);
        gVar.m(q(searchBar, view));
        gVar.n(appBarLayout != null ? appBarLayout.getTop() : 0);
        gVar.c(n(view));
        return gVar;
    }

    private ValueAnimator.AnimatorUpdateListener q(SearchBar searchBar, final View view) {
        final com.google.android.material.shape.k kVarU = com.google.android.material.shape.k.u(view.getContext());
        kVarU.y0(searchBar.E1());
        kVarU.C0(searchBar.getElevation());
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                h.c(kVarU, view, valueAnimator);
            }
        };
    }

    private List<View> r(SearchBar searchBar) {
        List<View> listK = com.google.android.material.internal.g0.k(searchBar);
        if (searchBar.C1() != null) {
            ((ArrayList) listK).remove(searchBar.C1());
        }
        return listK;
    }

    private Animator s(SearchBar searchBar) {
        List<View> listR = r(searchBar);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.e(listR));
        valueAnimatorOfFloat.setDuration(f80397r);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.animation.c.f77797a);
        return valueAnimatorOfFloat;
    }

    private Animator t(SearchBar searchBar, final View view) {
        List<View> listR = r(searchBar);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.e(listR));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setAlpha(0.0f);
            }
        });
        valueAnimatorOfFloat.setDuration(75L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.animation.c.f77797a);
        return valueAnimatorOfFloat;
    }

    private Animator u(@q0 View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.f(view));
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.animation.c.f77797a);
        valueAnimatorOfFloat.setDuration(250L);
        return valueAnimatorOfFloat;
    }

    private Animator v(TextView textView, @q0 View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(250L);
        animatorSet.play(w(textView));
        if (view != null) {
            animatorSet.play(u(view));
        }
        return animatorSet;
    }

    private Animator w(TextView textView) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.r.f(textView));
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.animation.c.f77797a);
        valueAnimatorOfFloat.setDuration(250L);
        return valueAnimatorOfFloat;
    }

    boolean A(@o0 AnimatorListenerAdapter animatorListenerAdapter) {
        return this.f80400c.remove(animatorListenerAdapter);
    }

    boolean B(@o0 AnimatorListenerAdapter animatorListenerAdapter) {
        return this.f80399b.remove(animatorListenerAdapter);
    }

    boolean C(SearchBar.b bVar) {
        return this.f80398a.remove(bVar);
    }

    void D(boolean z10) {
        this.f80405h = z10;
    }

    void E(SearchBar searchBar, View view, @q0 AppBarLayout appBarLayout, boolean z10) {
        Animator animator;
        if (y() && (animator = this.f80406i) != null) {
            animator.cancel();
        }
        this.f80404g = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(l(searchBar, view, appBarLayout), s(searchBar));
        animatorSet.addListener(new e());
        Iterator<AnimatorListenerAdapter> it = this.f80400c.iterator();
        while (it.hasNext()) {
            animatorSet.addListener(it.next());
        }
        if (z10) {
            animatorSet.setDuration(0L);
        }
        animatorSet.start();
        this.f80406i = animatorSet;
    }

    void F(final SearchBar searchBar, final View view, @q0 final AppBarLayout appBarLayout, final boolean z10) {
        Animator animator;
        if (x() && (animator = this.f80406i) != null) {
            animator.cancel();
        }
        this.f80403f = true;
        view.setVisibility(4);
        view.post(new Runnable() { // from class: com.google.android.material.search.f
            @Override // java.lang.Runnable
            public final void run() {
                h.b(this.f80340a, searchBar, view, appBarLayout, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public void G(SearchBar searchBar) {
        k(new com.google.android.material.search.d());
        TextView textViewR1 = searchBar.R1();
        View viewC1 = searchBar.C1();
        View viewF = com.google.android.material.internal.d0.f(searchBar);
        final Animator animatorV = v(textViewR1, viewF);
        animatorV.addListener(new a());
        this.f80401d = animatorV;
        textViewR1.setAlpha(0.0f);
        if (viewF != null) {
            viewF.setAlpha(0.0f);
        }
        if (viewC1 instanceof com.google.android.material.animation.a) {
            ((com.google.android.material.animation.a) viewC1).a(new a.InterfaceC0826a() { // from class: com.google.android.material.search.e
                @Override // com.google.android.material.animation.a.InterfaceC0826a
                public final void a() {
                    animatorV.start();
                }
            });
            return;
        }
        if (viewC1 == 0) {
            animatorV.start();
            return;
        }
        viewC1.setAlpha(0.0f);
        viewC1.setVisibility(0);
        Animator animatorM = m(viewC1);
        this.f80402e = animatorM;
        animatorM.addListener(new b(viewC1, animatorV));
        animatorM.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void H(SearchBar searchBar) {
        Animator animator = this.f80401d;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.f80402e;
        if (animator2 != null) {
            animator2.end();
        }
        View viewC1 = searchBar.C1();
        if (viewC1 instanceof com.google.android.material.animation.a) {
            ((com.google.android.material.animation.a) viewC1).stopAnimation();
        }
        if (viewC1 != 0) {
            viewC1.setAlpha(0.0f);
        }
    }

    void h(@o0 AnimatorListenerAdapter animatorListenerAdapter) {
        this.f80400c.add(animatorListenerAdapter);
    }

    void i(@o0 AnimatorListenerAdapter animatorListenerAdapter) {
        this.f80399b.add(animatorListenerAdapter);
    }

    void j(SearchBar.b bVar) {
        this.f80398a.add(bVar);
    }

    boolean x() {
        return this.f80404g;
    }

    boolean y() {
        return this.f80403f;
    }

    boolean z() {
        return this.f80405h;
    }
}