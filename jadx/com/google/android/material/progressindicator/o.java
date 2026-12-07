package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.progressindicator.k;

/* JADX INFO: compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class o extends l<ObjectAnimator> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f80218i = 667;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f80219j = 333;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Property<o, Float> f80220k = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f80221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.interpolator.view.animation.b f80222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f80223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f80225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f80226h;

    /* JADX INFO: compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            o oVar = o.this;
            oVar.f80224f = (oVar.f80224f + 1) % o.this.f80223e.f80078e.length;
            o.this.f80225g = true;
        }
    }

    /* JADX INFO: compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
    class b extends Property<o, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(o oVar) {
            return Float.valueOf(o.o(oVar));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(o oVar, Float f10) {
            oVar.h(f10.floatValue());
        }
    }

    public o(@o0 LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.f80224f = 1;
        this.f80223e = linearProgressIndicatorSpec;
        this.f80222d = new androidx.interpolator.view.animation.b();
    }

    static float o(o oVar) {
        return oVar.f80226h;
    }

    private float p() {
        return this.f80226h;
    }

    private void q() {
        if (this.f80221c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f80220k, 0.0f, 1.0f);
            this.f80221c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f80223e.f80087n * 333.0f));
            this.f80221c.setInterpolator(null);
            this.f80221c.setRepeatCount(-1);
            this.f80221c.addListener(new a());
        }
    }

    private void r() {
        if (!this.f80225g || this.f80204b.get(1).f80192b >= 1.0f) {
            return;
        }
        this.f80204b.get(2).f80193c = this.f80204b.get(1).f80193c;
        this.f80204b.get(1).f80193c = this.f80204b.get(0).f80193c;
        this.f80204b.get(0).f80193c = this.f80223e.f80078e[this.f80224f];
        this.f80225g = false;
    }

    private void s() {
        q();
        this.f80221c.setDuration((long) (this.f80223e.f80087n * 333.0f));
    }

    private void t(int i10) {
        this.f80204b.get(0).f80191a = 0.0f;
        float fB = b(i10, 0, f80218i);
        k.a aVar = this.f80204b.get(0);
        k.a aVar2 = this.f80204b.get(1);
        float interpolation = this.f80222d.getInterpolation(fB);
        aVar2.f80191a = interpolation;
        aVar.f80192b = interpolation;
        k.a aVar3 = this.f80204b.get(1);
        k.a aVar4 = this.f80204b.get(2);
        float interpolation2 = this.f80222d.getInterpolation(fB + 0.49925038f);
        aVar4.f80191a = interpolation2;
        aVar3.f80192b = interpolation2;
        this.f80204b.get(2).f80192b = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.l
    public void a() {
        ObjectAnimator objectAnimator = this.f80221c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void c() {
        s();
        g();
    }

    @Override // com.google.android.material.progressindicator.l
    public void d(@q0 b.a aVar) {
    }

    @Override // com.google.android.material.progressindicator.l
    public void f() {
    }

    @Override // com.google.android.material.progressindicator.l
    @m1
    void g() {
        this.f80225g = true;
        this.f80224f = 1;
        for (k.a aVar : this.f80204b) {
            c cVar = this.f80223e;
            aVar.f80193c = cVar.f80078e[0];
            aVar.f80194d = cVar.f80082i / 2;
        }
    }

    @Override // com.google.android.material.progressindicator.l
    @m1
    void h(float f10) {
        this.f80226h = f10;
        t((int) (f10 * 333.0f));
        r();
        this.f80203a.invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.l
    public void i() {
        q();
        g();
        this.f80221c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void j() {
    }
}