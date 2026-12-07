package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class f extends u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f81172n = 100;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f81173o = 150;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f81174p = 0.8f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f81175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f81176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final TimeInterpolator f81177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private final TimeInterpolator f81178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private EditText f81179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f81180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnFocusChangeListener f81181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AnimatorSet f81182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ValueAnimator f81183m;

    /* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.f81245b.h0(true);
        }
    }

    /* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f81245b.h0(false);
        }
    }

    f(@o0 t tVar) {
        super(tVar);
        this.f81180j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.v(this.f81155a, view);
            }
        };
        this.f81181k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                f fVar = this.f81157a;
                fVar.A(fVar.E());
            }
        };
        this.f81175e = com.google.android.material.resources.b.h(tVar.getContext(), a.c.T9, 100);
        this.f81176f = com.google.android.material.resources.b.h(tVar.getContext(), a.c.T9, 150);
        this.f81177g = com.google.android.material.motion.k.g(tVar.getContext(), a.c.f104446ca, com.google.android.material.animation.c.f77797a);
        this.f81178h = com.google.android.material.motion.k.g(tVar.getContext(), a.c.f104416aa, com.google.android.material.animation.c.f77800d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z10) {
        boolean z11 = this.f81245b.K() == z10;
        if (z10 && !this.f81182l.isRunning()) {
            this.f81183m.cancel();
            this.f81182l.start();
            if (z11) {
                this.f81182l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f81182l.cancel();
        this.f81183m.start();
        if (z11) {
            this.f81183m.end();
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f81177g);
        valueAnimatorOfFloat.setDuration(this.f81175e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.x(this.f81168a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private ValueAnimator C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f81174p, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f81178h);
        valueAnimatorOfFloat.setDuration(this.f81176f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.y(this.f81171a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void D() {
        ValueAnimator valueAnimatorC = C();
        ValueAnimator valueAnimatorB = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f81182l = animatorSet;
        animatorSet.playTogether(valueAnimatorC, valueAnimatorB);
        this.f81182l.addListener(new a());
        ValueAnimator valueAnimatorB2 = B(1.0f, 0.0f);
        this.f81183m = valueAnimatorB2;
        valueAnimatorB2.addListener(new b());
    }

    private boolean E() {
        EditText editText = this.f81179i;
        if (editText != null) {
            boolean z10 = editText.hasFocus() || this.f81247d.hasFocus();
            boolean z11 = this.f81179i.getText().length() > 0;
            boolean z12 = this.f81245b.A() != null;
            if (z10 && (z11 || z12)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void v(f fVar, View view) {
        EditText editText = fVar.f81179i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (view.hasFocus()) {
            fVar.f81179i.requestFocus();
        }
        if (text != null) {
            text.clear();
        }
        fVar.r();
    }

    public static /* synthetic */ void x(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        fVar.f81247d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        fVar.f81247d.setScaleX(fFloatValue);
        fVar.f81247d.setScaleY(fFloatValue);
    }

    @Override // com.google.android.material.textfield.u
    void a(@o0 Editable editable) {
        if (this.f81245b.A() != null) {
            return;
        }
        A(E());
    }

    @Override // com.google.android.material.textfield.u
    int c() {
        return a.m.f105910p;
    }

    @Override // com.google.android.material.textfield.u
    int d() {
        return a.g.f105616o1;
    }

    @Override // com.google.android.material.textfield.u
    View.OnFocusChangeListener e() {
        return this.f81181k;
    }

    @Override // com.google.android.material.textfield.u
    View.OnClickListener f() {
        return this.f81180j;
    }

    @Override // com.google.android.material.textfield.u
    View.OnFocusChangeListener g() {
        return this.f81181k;
    }

    @Override // com.google.android.material.textfield.u
    public void n(@q0 EditText editText) {
        this.f81179i = editText;
        this.f81244a.r2(E());
    }

    @Override // com.google.android.material.textfield.u
    void q(boolean z10) {
        if (this.f81245b.A() == null) {
            return;
        }
        A(z10);
    }

    @Override // com.google.android.material.textfield.u
    void s() {
        D();
    }

    @Override // com.google.android.material.textfield.u
    void u() {
        EditText editText = this.f81179i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81169a.A(true);
                }
            });
        }
    }
}