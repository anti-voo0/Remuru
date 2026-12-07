package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.t;
import com.google.android.material.animation.h;
import com.google.android.material.animation.i;
import com.google.android.material.animation.j;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.shape.k;
import com.google.android.material.shape.l;
import com.google.android.material.shape.r;
import com.google.android.material.shape.v;
import java.util.ArrayList;
import k5.a;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: classes4.dex */
class e {
    static final long D = 100;
    static final long E = 100;
    static final int F = 0;
    static final int G = 1;
    static final int H = 2;
    static final float I = 1.5f;
    private static final float J = 0.0f;
    private static final float K = 0.4f;
    private static final float L = 0.4f;
    private static final float M = 1.0f;
    private static final float N = 1.0f;
    private static final float O = 1.0f;
    private static final float P = 0.0f;
    private static final float Q = 0.0f;

    @q0
    private ViewTreeObserver.OnPreDrawListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    r f79368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    k f79369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    Drawable f79370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    com.google.android.material.floatingactionbutton.c f79371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    Drawable f79372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f79373f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f79375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f79376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f79377j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f79378k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private StateListAnimator f79379l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private Animator f79380m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private j f79381n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private j f79382o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f79384q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f79386s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f79387t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<f> f79388u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final FloatingActionButton f79389v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final com.google.android.material.shadow.c f79390w;
    static final TimeInterpolator C = com.google.android.material.animation.c.f77799c;
    private static final int R = a.c.K9;
    private static final int S = a.c.f104416aa;
    private static final int T = a.c.N9;
    private static final int U = a.c.Y9;
    static final int[] V = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] W = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] X = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] Y = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] Z = {R.attr.state_enabled};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    static final int[] f79367a0 = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f79374g = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f79383p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f79385r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Rect f79391x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f79392y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f79393z = new RectF();
    private final Matrix A = new Matrix();

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f79394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f79395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f79396c;

        a(boolean z10, g gVar) {
            this.f79395b = z10;
            this.f79396c = gVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f79394a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.f79385r = 0;
            e.this.f79380m = null;
            if (this.f79394a) {
                return;
            }
            FloatingActionButton floatingActionButton = e.this.f79389v;
            boolean z10 = this.f79395b;
            floatingActionButton.o(z10 ? 8 : 4, z10);
            g gVar = this.f79396c;
            if (gVar != null) {
                gVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.f79389v.o(0, this.f79395b);
            e.this.f79385r = 1;
            e.this.f79380m = animator;
            this.f79394a = false;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f79398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f79399b;

        b(boolean z10, g gVar) {
            this.f79398a = z10;
            this.f79399b = gVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.f79385r = 0;
            e.this.f79380m = null;
            g gVar = this.f79399b;
            if (gVar != null) {
                gVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.f79389v.o(0, this.f79398a);
            e.this.f79385r = 2;
            e.this.f79380m = animator;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class c extends i {
        c() {
        }

        @Override // com.google.android.material.animation.i, android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a */
        public Matrix evaluate(float f10, @o0 Matrix matrix, @o0 Matrix matrix2) {
            e.this.f79383p = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class d implements TypeEvaluator<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final FloatEvaluator f79402a = new FloatEvaluator();

        d() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f10, Float f11, Float f12) {
            float fFloatValue = this.f79402a.evaluate(f10, (Number) f11, (Number) f12).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    static class C0836e extends k {
        C0836e(r rVar) {
            super(rVar);
        }

        @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    interface f {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    interface g {
        void a();

        void b();
    }

    e(FloatingActionButton floatingActionButton, com.google.android.material.shadow.c cVar) {
        this.f79389v = floatingActionButton;
        this.f79390w = cVar;
    }

    public static /* synthetic */ void a(e eVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix, ValueAnimator valueAnimator) {
        eVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        eVar.f79389v.setAlpha(com.google.android.material.animation.c.b(f10, f11, 0.0f, 0.2f, fFloatValue));
        eVar.f79389v.setScaleX(com.google.android.material.animation.c.a(f12, f13, fFloatValue));
        eVar.f79389v.setScaleY(com.google.android.material.animation.c.a(f14, f13, fFloatValue));
        eVar.f79383p = com.google.android.material.animation.c.a(f15, f16, fFloatValue);
        eVar.h(com.google.android.material.animation.c.a(f15, f16, fFloatValue), matrix);
        eVar.f79389v.setImageMatrix(matrix);
    }

    private boolean d0() {
        return this.f79389v.isLaidOut() && !this.f79389v.isInEditMode();
    }

    private void h(float f10, @o0 Matrix matrix) {
        matrix.reset();
        if (this.f79389v.getDrawable() == null || this.f79384q == 0) {
            return;
        }
        RectF rectF = this.f79392y;
        RectF rectF2 = this.f79393z;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i10 = this.f79384q;
        rectF2.set(0.0f, 0.0f, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.f79384q;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    @o0
    private AnimatorSet i(@o0 j jVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f79389v, (Property<FloatingActionButton, Float>) View.ALPHA, f10);
        jVar.h("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f79389v, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        jVar.h("scale").a(objectAnimatorOfFloat2);
        i0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f79389v, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        jVar.h("scale").a(objectAnimatorOfFloat3);
        i0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        h(f12, this.A);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f79389v, new h(), new c(), new Matrix(this.A));
        jVar.h("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        com.google.android.material.animation.d.a(animatorSet, arrayList);
        return animatorSet;
    }

    private void i0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new d());
    }

    private AnimatorSet k(final float f10, final float f11, final float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float alpha = this.f79389v.getAlpha();
        final float scaleX = this.f79389v.getScaleX();
        final float scaleY = this.f79389v.getScaleY();
        final float f13 = this.f79383p;
        final Matrix matrix = new Matrix(this.A);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.floatingactionbutton.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.a(this.f79358a, alpha, f10, scaleX, f11, scaleY, f13, f12, matrix, valueAnimator);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        com.google.android.material.animation.d.a(animatorSet, arrayList);
        animatorSet.setDuration(com.google.android.material.resources.b.h(this.f79389v.getContext(), i10, this.f79389v.getContext().getResources().getInteger(a.i.N)));
        animatorSet.setInterpolator(com.google.android.material.motion.k.g(this.f79389v.getContext(), i11, com.google.android.material.animation.c.f77798b));
        return animatorSet;
    }

    @o0
    private StateListAnimator l(float f10, float f11, float f12) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(V, m(f10, f12));
        stateListAnimator.addState(W, m(f10, f11));
        stateListAnimator.addState(X, m(f10, f11));
        stateListAnimator.addState(Y, m(f10, f11));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f79389v, "elevation", f10).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.f79389v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C);
        stateListAnimator.addState(Z, animatorSet);
        stateListAnimator.addState(f79367a0, m(0.0f, 0.0f));
        return stateListAnimator;
    }

    @o0
    private Animator m(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f79389v, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f79389v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(C);
        return animatorSet;
    }

    void A(ColorStateList colorStateList, @q0 PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable layerDrawable;
        k kVarN = n();
        this.f79369b = kVarN;
        kVarN.setTintList(colorStateList);
        if (mode != null) {
            this.f79369b.setTintMode(mode);
        }
        this.f79369b.m0(this.f79389v.getContext());
        if (i10 > 0) {
            this.f79371d = j(i10, colorStateList);
            com.google.android.material.floatingactionbutton.c cVar = this.f79371d;
            cVar.getClass();
            k kVar = this.f79369b;
            kVar.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{cVar, kVar});
        } else {
            this.f79371d = null;
            layerDrawable = this.f79369b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(com.google.android.material.ripple.b.e(colorStateList2), layerDrawable, null);
        this.f79370c = rippleDrawable;
        FocusRingDrawable.I(this.f79389v.getContext(), rippleDrawable, this.f79369b);
        this.f79372e = rippleDrawable;
    }

    boolean B() {
        return this.f79389v.getVisibility() == 0 ? this.f79385r == 1 : this.f79385r != 2;
    }

    boolean C() {
        return this.f79389v.getVisibility() != 0 ? this.f79385r == 2 : this.f79385r != 1;
    }

    void D() {
        k kVar = this.f79369b;
        if (kVar != null) {
            l.f(this.f79389v, kVar);
        }
    }

    void E() {
        g0();
    }

    void F() {
        ViewTreeObserver viewTreeObserver = this.f79389v.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.B;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.B = null;
        }
    }

    void G() {
        if (!this.f79389v.isEnabled()) {
            this.f79389v.setElevation(0.0f);
            this.f79389v.setTranslationZ(0.0f);
            return;
        }
        this.f79389v.setElevation(this.f79375h);
        if (this.f79389v.isPressed()) {
            this.f79389v.setTranslationZ(this.f79377j);
        } else if (this.f79389v.isFocused() || this.f79389v.isHovered()) {
            this.f79389v.setTranslationZ(this.f79376i);
        } else {
            this.f79389v.setTranslationZ(0.0f);
        }
    }

    void H(float f10, float f11, float f12) {
        if (this.f79389v.getStateListAnimator() == this.f79379l) {
            StateListAnimator stateListAnimatorL = l(f10, f11, f12);
            this.f79379l = stateListAnimatorL;
            this.f79389v.setStateListAnimator(stateListAnimatorL);
        }
        if (c0()) {
            g0();
        }
    }

    void I(@o0 Rect rect) {
        t.m(this.f79372e, "Didn't initialize content background");
        if (!c0()) {
            this.f79390w.b(this.f79372e);
        } else {
            this.f79390w.b(new InsetDrawable(this.f79372e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    void J() {
        ArrayList<f> arrayList = this.f79388u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                f fVar = arrayList.get(i10);
                i10++;
                fVar.a();
            }
        }
    }

    void K() {
        ArrayList<f> arrayList = this.f79388u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                f fVar = arrayList.get(i10);
                i10++;
                fVar.b();
            }
        }
    }

    public void L(@o0 Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f79387t;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    void M(@o0 Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f79386s;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    void N(@o0 f fVar) {
        ArrayList<f> arrayList = this.f79388u;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(fVar);
    }

    void O(@q0 ColorStateList colorStateList) {
        k kVar = this.f79369b;
        if (kVar != null) {
            kVar.setTintList(colorStateList);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.f79371d;
        if (cVar != null) {
            cVar.d(colorStateList);
        }
    }

    void P(@q0 PorterDuff.Mode mode) {
        k kVar = this.f79369b;
        if (kVar != null) {
            kVar.setTintMode(mode);
        }
    }

    final void Q(float f10) {
        if (this.f79375h != f10) {
            this.f79375h = f10;
            H(f10, this.f79376i, this.f79377j);
        }
    }

    void R(boolean z10) {
        this.f79373f = z10;
    }

    final void S(@q0 j jVar) {
        this.f79382o = jVar;
    }

    final void T(float f10) {
        if (this.f79376i != f10) {
            this.f79376i = f10;
            H(this.f79375h, f10, this.f79377j);
        }
    }

    final void U(float f10) {
        this.f79383p = f10;
        Matrix matrix = this.A;
        h(f10, matrix);
        this.f79389v.setImageMatrix(matrix);
    }

    final void V(int i10) {
        if (this.f79384q != i10) {
            this.f79384q = i10;
            f0();
        }
    }

    void W(int i10) {
        this.f79378k = i10;
    }

    final void X(float f10) {
        if (this.f79377j != f10) {
            this.f79377j = f10;
            H(this.f79375h, this.f79376i, f10);
        }
    }

    void Y(@q0 ColorStateList colorStateList) {
        Drawable drawable = this.f79370c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(com.google.android.material.ripple.b.e(colorStateList));
        } else if (drawable != null) {
            drawable.setTintList(com.google.android.material.ripple.b.e(colorStateList));
        }
    }

    void Z(boolean z10) {
        this.f79374g = z10;
        g0();
    }

    final void a0(@o0 r rVar) {
        this.f79368a = rVar;
        k kVar = this.f79369b;
        if (kVar != null) {
            kVar.n(rVar);
        }
        Object obj = this.f79370c;
        if (obj instanceof v) {
            ((v) obj).n(rVar);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.f79371d;
        if (cVar != null) {
            cVar.g(rVar);
        }
    }

    final void b0(@q0 j jVar) {
        this.f79381n = jVar;
    }

    boolean c0() {
        return this.f79390w.c() || z();
    }

    public void e(@o0 Animator.AnimatorListener animatorListener) {
        if (this.f79387t == null) {
            this.f79387t = new ArrayList<>();
        }
        this.f79387t.add(animatorListener);
    }

    void e0(@q0 g gVar, boolean z10) {
        e eVar;
        AnimatorSet animatorSetK;
        if (C()) {
            return;
        }
        Animator animator = this.f79380m;
        if (animator != null) {
            animator.cancel();
        }
        int i10 = 0;
        boolean z11 = this.f79381n == null;
        if (!d0()) {
            this.f79389v.o(0, z10);
            this.f79389v.setAlpha(1.0f);
            this.f79389v.setScaleY(1.0f);
            this.f79389v.setScaleX(1.0f);
            U(1.0f);
            if (gVar != null) {
                gVar.a();
                return;
            }
            return;
        }
        if (this.f79389v.getVisibility() != 0) {
            this.f79389v.setAlpha(0.0f);
            this.f79389v.setScaleY(z11 ? 0.4f : 0.0f);
            this.f79389v.setScaleX(z11 ? 0.4f : 0.0f);
            U(z11 ? 0.4f : 0.0f);
        }
        j jVar = this.f79381n;
        if (jVar != null) {
            animatorSetK = i(jVar, 1.0f, 1.0f, 1.0f);
            eVar = this;
        } else {
            eVar = this;
            animatorSetK = eVar.k(1.0f, 1.0f, 1.0f, R, S);
        }
        animatorSetK.addListener(new b(z10, gVar));
        ArrayList<Animator.AnimatorListener> arrayList = eVar.f79386s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i10 < size) {
                Animator.AnimatorListener animatorListener = arrayList.get(i10);
                i10++;
                animatorSetK.addListener(animatorListener);
            }
        }
        animatorSetK.start();
    }

    void f(@o0 Animator.AnimatorListener animatorListener) {
        if (this.f79386s == null) {
            this.f79386s = new ArrayList<>();
        }
        this.f79386s.add(animatorListener);
    }

    final void f0() {
        U(this.f79383p);
    }

    void g(@o0 f fVar) {
        if (this.f79388u == null) {
            this.f79388u = new ArrayList<>();
        }
        this.f79388u.add(fVar);
    }

    final void g0() {
        Rect rect = this.f79391x;
        t(rect);
        I(rect);
        this.f79390w.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    void h0(float f10) {
        k kVar = this.f79369b;
        if (kVar != null) {
            kVar.C0(f10);
        }
    }

    @o0
    com.google.android.material.floatingactionbutton.c j(int i10, ColorStateList colorStateList) {
        Context context = this.f79389v.getContext();
        r rVar = this.f79368a;
        rVar.getClass();
        com.google.android.material.floatingactionbutton.c cVar = new com.google.android.material.floatingactionbutton.c(rVar);
        cVar.f(androidx.core.content.e.getColor(context, a.e.J), androidx.core.content.e.getColor(context, a.e.I), androidx.core.content.e.getColor(context, a.e.G), androidx.core.content.e.getColor(context, a.e.H));
        cVar.e(i10);
        cVar.d(colorStateList);
        return cVar;
    }

    k n() {
        r rVar = this.f79368a;
        rVar.getClass();
        return new C0836e(rVar);
    }

    @q0
    final Drawable o() {
        return this.f79372e;
    }

    float p() {
        return this.f79389v.getElevation();
    }

    boolean q() {
        return this.f79373f;
    }

    @q0
    final j r() {
        return this.f79382o;
    }

    float s() {
        return this.f79376i;
    }

    void t(@o0 Rect rect) {
        if (this.f79390w.c()) {
            int iX = x();
            int iMax = Math.max(iX, (int) Math.ceil(this.f79374g ? p() + this.f79377j : 0.0f));
            int iMax2 = Math.max(iX, (int) Math.ceil(r1 * I));
            rect.set(iMax, iMax2, iMax, iMax2);
            return;
        }
        if (!z()) {
            rect.set(0, 0, 0, 0);
        } else {
            int iK = (this.f79378k - this.f79389v.K()) / 2;
            rect.set(iK, iK, iK, iK);
        }
    }

    float u() {
        return this.f79377j;
    }

    @q0
    final r v() {
        return this.f79368a;
    }

    @q0
    final j w() {
        return this.f79381n;
    }

    int x() {
        if (this.f79373f) {
            return Math.max((this.f79378k - this.f79389v.K()) / 2, 0);
        }
        return 0;
    }

    void y(@q0 g gVar, boolean z10) {
        e eVar;
        AnimatorSet animatorSetK;
        if (B()) {
            return;
        }
        Animator animator = this.f79380m;
        if (animator != null) {
            animator.cancel();
        }
        if (!d0()) {
            this.f79389v.o(z10 ? 8 : 4, z10);
            if (gVar != null) {
                gVar.b();
                return;
            }
            return;
        }
        j jVar = this.f79382o;
        if (jVar != null) {
            animatorSetK = i(jVar, 0.0f, 0.0f, 0.0f);
            eVar = this;
        } else {
            eVar = this;
            animatorSetK = eVar.k(0.0f, 0.4f, 0.4f, T, U);
        }
        animatorSetK.addListener(new a(z10, gVar));
        ArrayList<Animator.AnimatorListener> arrayList = eVar.f79387t;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Animator.AnimatorListener animatorListener = arrayList.get(i10);
                i10++;
                animatorSetK.addListener(animatorListener);
            }
        }
        animatorSetK.start();
    }

    final boolean z() {
        return this.f79373f && this.f79389v.K() < this.f79378k;
    }
}