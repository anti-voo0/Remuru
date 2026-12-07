package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.progressindicator.k;
import java.util.Iterator;
import k5.a;

/* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class p extends l<ObjectAnimator> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f80228k = 1800;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f80229l = {533, 567, 850, 750};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f80230m = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Property<p, Float> f80231n = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f80232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f80233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Interpolator[] f80234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.c f80235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f80237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f80238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    b.a f80239j;

    /* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            p pVar = p.this;
            pVar.f80236g = (pVar.f80236g + 1) % p.this.f80235f.f80078e.length;
            p.this.f80237h = true;
        }
    }

    /* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            p.this.a();
            p pVar = p.this;
            b.a aVar = pVar.f80239j;
            if (aVar != null) {
                aVar.b(pVar.f80203a);
            }
        }
    }

    /* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    class c extends Property<p, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(p pVar) {
            return Float.valueOf(p.o(pVar));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(p pVar, Float f10) {
            pVar.h(f10.floatValue());
        }
    }

    public p(@o0 Context context, @o0 LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(2);
        this.f80236g = 0;
        this.f80239j = null;
        this.f80235f = linearProgressIndicatorSpec;
        this.f80234e = new Interpolator[]{androidx.vectordrawable.graphics.drawable.d.b(context, a.C1155a.f104364e), androidx.vectordrawable.graphics.drawable.d.b(context, a.C1155a.f104365f), androidx.vectordrawable.graphics.drawable.d.b(context, a.C1155a.f104366g), androidx.vectordrawable.graphics.drawable.d.b(context, a.C1155a.f104367h)};
    }

    static float o(p pVar) {
        return pVar.f80238i;
    }

    private float p() {
        return this.f80238i;
    }

    private void q() {
        if (this.f80232c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f80231n, 0.0f, 1.0f);
            this.f80232c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f80235f.f80087n * 1800.0f));
            this.f80232c.setInterpolator(null);
            this.f80232c.setRepeatCount(-1);
            this.f80232c.addListener(new a());
        }
        if (this.f80233d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f80231n, 1.0f);
            this.f80233d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f80235f.f80087n * 1800.0f));
            this.f80233d.setInterpolator(null);
            this.f80233d.addListener(new b());
        }
    }

    private void r() {
        if (this.f80237h) {
            Iterator<k.a> it = this.f80204b.iterator();
            while (it.hasNext()) {
                it.next().f80193c = this.f80235f.f80078e[this.f80236g];
            }
            this.f80237h = false;
        }
    }

    private void s() {
        q();
        this.f80232c.setDuration((long) (this.f80235f.f80087n * 1800.0f));
        this.f80233d.setDuration((long) (this.f80235f.f80087n * 1800.0f));
    }

    private void t(int i10) {
        for (int i11 = 0; i11 < this.f80204b.size(); i11++) {
            k.a aVar = this.f80204b.get(i11);
            int[] iArr = f80230m;
            int i12 = i11 * 2;
            int i13 = iArr[i12];
            int[] iArr2 = f80229l;
            aVar.f80191a = o1.a.d(this.f80234e[i12].getInterpolation(b(i10, i13, iArr2[i12])), 0.0f, 1.0f);
            int i14 = i12 + 1;
            aVar.f80192b = o1.a.d(this.f80234e[i14].getInterpolation(b(i10, iArr[i14], iArr2[i14])), 0.0f, 1.0f);
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void a() {
        ObjectAnimator objectAnimator = this.f80232c;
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
    public void d(@o0 b.a aVar) {
        this.f80239j = aVar;
    }

    @Override // com.google.android.material.progressindicator.l
    public void f() {
        ObjectAnimator objectAnimator = this.f80233d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        a();
        if (this.f80203a.isVisible()) {
            this.f80233d.setFloatValues(this.f80238i, 1.0f);
            this.f80233d.setDuration((long) ((1.0f - this.f80238i) * 1800.0f));
            this.f80233d.start();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    @m1
    void g() {
        this.f80236g = 0;
        Iterator<k.a> it = this.f80204b.iterator();
        while (it.hasNext()) {
            it.next().f80193c = this.f80235f.f80078e[0];
        }
    }

    @Override // com.google.android.material.progressindicator.l
    @m1
    void h(float f10) {
        this.f80238i = f10;
        t((int) (f10 * 1800.0f));
        r();
        this.f80203a.invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.l
    public void i() {
        q();
        g();
        this.f80232c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void j() {
        this.f80239j = null;
    }
}