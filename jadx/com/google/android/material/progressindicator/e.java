package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.progressindicator.k;

/* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class e extends l<ObjectAnimator> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f80104k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f80105l = 5400;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f80106m = 667;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f80107n = 667;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f80108o = 333;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f80109p = 333;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f80113t = -20;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f80114u = 250;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f80115v = 1520;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f80118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f80119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.interpolator.view.animation.b f80120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.c f80121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f80123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f80124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    b.a f80125j;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f80110q = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f80111r = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f80112s = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Property<e, Float> f80116w = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Property<e, Float> f80117x = new d(Float.class, "completeEndFraction");

    /* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            e eVar = e.this;
            eVar.f80122g = (eVar.f80122g + 4) % e.this.f80121f.f80078e.length;
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            e.this.a();
            e eVar = e.this;
            b.a aVar = eVar.f80125j;
            if (aVar != null) {
                aVar.b(eVar.f80203a);
            }
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
    class c extends Property<e, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(e eVar) {
            return Float.valueOf(e.n(eVar));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f10) {
            eVar.h(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
    class d extends Property<e, Float> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(e eVar) {
            return Float.valueOf(e.o(eVar));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f10) {
            e.p(eVar, f10.floatValue());
        }
    }

    public e(@o0 CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.f80122g = 0;
        this.f80125j = null;
        this.f80121f = circularProgressIndicatorSpec;
        this.f80120e = new androidx.interpolator.view.animation.b();
    }

    static float n(e eVar) {
        return eVar.f80123h;
    }

    static float o(e eVar) {
        return eVar.f80124i;
    }

    static void p(e eVar, float f10) {
        eVar.f80124i = f10;
    }

    private float q() {
        return this.f80123h;
    }

    private float r() {
        return this.f80124i;
    }

    private void s() {
        if (this.f80118c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f80116w, 0.0f, 1.0f);
            this.f80118c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f80121f.f80087n * 5400.0f));
            this.f80118c.setInterpolator(null);
            this.f80118c.setRepeatCount(-1);
            this.f80118c.addListener(new a());
        }
        if (this.f80119d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f80117x, 0.0f, 1.0f);
            this.f80119d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f80121f.f80087n * 333.0f));
            this.f80119d.setInterpolator(this.f80120e);
            this.f80119d.addListener(new b());
        }
    }

    private void t(int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            float fB = b(i10, f80112s[i11], 333);
            if (fB > 0.0f && fB < 1.0f) {
                int i12 = i11 + this.f80122g;
                int[] iArr = this.f80121f.f80078e;
                int length = i12 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int i13 = iArr[length];
                int i14 = iArr[length2];
                this.f80204b.get(0).f80193c = com.google.android.material.animation.e.b().evaluate(this.f80120e.getInterpolation(fB), Integer.valueOf(i13), Integer.valueOf(i14)).intValue();
                return;
            }
        }
    }

    private void u(float f10) {
        this.f80124i = f10;
    }

    private void v() {
        s();
        this.f80118c.setDuration((long) (this.f80121f.f80087n * 5400.0f));
        this.f80119d.setDuration((long) (this.f80121f.f80087n * 333.0f));
    }

    private void w(int i10) {
        k.a aVar = this.f80204b.get(0);
        float f10 = this.f80123h * 1520.0f;
        aVar.f80191a = (-20.0f) + f10;
        aVar.f80192b = f10;
        for (int i11 = 0; i11 < 4; i11++) {
            float fB = b(i10, f80110q[i11], 667);
            aVar.f80192b = (this.f80120e.getInterpolation(fB) * 250.0f) + aVar.f80192b;
            float fB2 = b(i10, f80111r[i11], 667);
            aVar.f80191a = (this.f80120e.getInterpolation(fB2) * 250.0f) + aVar.f80191a;
        }
        float f11 = aVar.f80191a;
        float f12 = aVar.f80192b;
        aVar.f80191a = (((f12 - f11) * this.f80124i) + f11) / 360.0f;
        aVar.f80192b = f12 / 360.0f;
    }

    @Override // com.google.android.material.progressindicator.l
    void a() {
        ObjectAnimator objectAnimator = this.f80118c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void c() {
        v();
        g();
    }

    @Override // com.google.android.material.progressindicator.l
    public void d(@o0 b.a aVar) {
        this.f80125j = aVar;
    }

    @Override // com.google.android.material.progressindicator.l
    void f() {
        ObjectAnimator objectAnimator = this.f80119d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f80203a.isVisible()) {
            this.f80119d.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    @m1
    void g() {
        this.f80122g = 0;
        this.f80204b.get(0).f80193c = this.f80121f.f80078e[0];
        this.f80124i = 0.0f;
    }

    @Override // com.google.android.material.progressindicator.l
    @m1
    void h(float f10) {
        this.f80123h = f10;
        int i10 = (int) (f10 * 5400.0f);
        w(i10);
        t(i10);
        this.f80203a.invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.l
    void i() {
        s();
        g();
        this.f80118c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void j() {
        this.f80125j = null;
    }
}