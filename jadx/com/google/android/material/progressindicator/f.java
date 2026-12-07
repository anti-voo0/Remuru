package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.progressindicator.k;
import k5.a;

/* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class f extends l<ObjectAnimator> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f80129l = 6000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f80130m = 500;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f80131n = 3000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f80132o = 3000;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f80134q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f80135r = 3000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f80136s = 500;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f80137t = 100;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f80138u = 1080;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f80139v = 90;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final float f80140w = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f80144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f80145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f80146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.c f80147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f80149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f80150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    b.a f80151j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final TimeInterpolator f80128k = com.google.android.material.animation.c.f77798b;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f80133p = {0, 1500, 3000, 4500};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final float[] f80141x = {0.1f, 0.87f};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Property<f, Float> f80142y = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Property<f, Float> f80143z = new d(Float.class, "completeEndFraction");

    /* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            f fVar = f.this;
            fVar.f80148g = (fVar.f80148g + f.f80133p.length) % f.this.f80147f.f80078e.length;
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            f.this.a();
            f fVar = f.this;
            b.a aVar = fVar.f80151j;
            if (aVar != null) {
                aVar.b(fVar.f80203a);
            }
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
    class c extends Property<f, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(f fVar) {
            return Float.valueOf(f.o(fVar));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(f fVar, Float f10) {
            fVar.h(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
    class d extends Property<f, Float> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(f fVar) {
            return Float.valueOf(f.p(fVar));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(f fVar, Float f10) {
            f.q(fVar, f10.floatValue());
        }
    }

    public f(@o0 Context context, @o0 CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.f80148g = 0;
        this.f80151j = null;
        this.f80147f = circularProgressIndicatorSpec;
        this.f80146e = com.google.android.material.motion.k.g(context, a.c.f104507ga, f80128k);
    }

    static float o(f fVar) {
        return fVar.f80149h;
    }

    static float p(f fVar) {
        return fVar.f80150i;
    }

    static void q(f fVar, float f10) {
        fVar.f80150i = f10;
    }

    private float r() {
        return this.f80149h;
    }

    private float s() {
        return this.f80150i;
    }

    private void t() {
        if (this.f80144c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f80142y, 0.0f, 1.0f);
            this.f80144c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f80147f.f80087n * 6000.0f));
            this.f80144c.setInterpolator(null);
            this.f80144c.setRepeatCount(-1);
            this.f80144c.addListener(new a());
        }
        if (this.f80145d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f80143z, 0.0f, 1.0f);
            this.f80145d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f80147f.f80087n * 500.0f));
            this.f80145d.addListener(new b());
        }
    }

    private void u(int i10) {
        int i11 = 0;
        while (true) {
            int[] iArr = f80133p;
            if (i11 >= iArr.length) {
                return;
            }
            float fB = b(i10, iArr[i11], 100);
            if (fB >= 0.0f && fB <= 1.0f) {
                int i12 = i11 + this.f80148g;
                int[] iArr2 = this.f80147f.f80078e;
                int length = i12 % iArr2.length;
                int length2 = (length + 1) % iArr2.length;
                int i13 = iArr2[length];
                int i14 = iArr2[length2];
                this.f80204b.get(0).f80193c = com.google.android.material.animation.e.b().evaluate(this.f80146e.getInterpolation(fB), Integer.valueOf(i13), Integer.valueOf(i14)).intValue();
                return;
            }
            i11++;
        }
    }

    private void v(float f10) {
        this.f80150i = f10;
    }

    private void w() {
        t();
        this.f80144c.setDuration((long) (this.f80147f.f80087n * 6000.0f));
        this.f80145d.setDuration((long) (this.f80147f.f80087n * 500.0f));
    }

    private void x(int i10) {
        k.a aVar = this.f80204b.get(0);
        float f10 = this.f80149h * 1080.0f;
        float interpolation = 0.0f;
        for (int i11 : f80133p) {
            interpolation += this.f80146e.getInterpolation(b(i10, i11, 500)) * 90.0f;
        }
        aVar.f80197g = f10 + interpolation;
        float interpolation2 = this.f80146e.getInterpolation(b(i10, 0, 3000)) - this.f80146e.getInterpolation(b(i10, 3000, 3000));
        aVar.f80191a = 0.0f;
        float[] fArr = f80141x;
        float fG = p5.a.g(fArr[0], fArr[1], interpolation2);
        aVar.f80192b = fG;
        float f11 = this.f80150i;
        if (f11 > 0.0f) {
            aVar.f80192b = (1.0f - f11) * fG;
        }
    }

    @Override // com.google.android.material.progressindicator.l
    void a() {
        ObjectAnimator objectAnimator = this.f80144c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void c() {
        w();
        g();
    }

    @Override // com.google.android.material.progressindicator.l
    public void d(@o0 b.a aVar) {
        this.f80151j = aVar;
    }

    @Override // com.google.android.material.progressindicator.l
    void f() {
        ObjectAnimator objectAnimator = this.f80145d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f80203a.isVisible()) {
            this.f80145d.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    @m1
    void g() {
        this.f80148g = 0;
        this.f80204b.get(0).f80193c = this.f80147f.f80078e[0];
        this.f80150i = 0.0f;
    }

    @Override // com.google.android.material.progressindicator.l
    @m1
    void h(float f10) {
        this.f80149h = f10;
        int i10 = (int) (f10 * 6000.0f);
        x(i10);
        u(i10);
        this.f80203a.invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.l
    void i() {
        t();
        g();
        this.f80144c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void j() {
        this.f80151j = null;
    }
}