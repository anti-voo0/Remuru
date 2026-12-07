package com.google.android.material.loadingindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.dynamicanimation.animation.j;
import androidx.dynamicanimation.animation.n;
import androidx.dynamicanimation.animation.o;
import com.google.android.material.animation.e;
import com.google.android.material.loadingindicator.c;

/* JADX INFO: compiled from: LoadingIndicatorAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f79783i = 650;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f79784j = 50;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f79785k = 90;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f79786l = 200.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f79787m = 0.6f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Property<a, Float> f79788n = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final j<a> f79789o = new c("morphFactor");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f79791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f79792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f79793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f79794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    LoadingIndicatorSpec f79795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    com.google.android.material.loadingindicator.b f79796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    c.a f79797h = new c.a();

    /* JADX INFO: renamed from: com.google.android.material.loadingindicator.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoadingIndicatorAnimatorDelegate.java */
    class C0839a extends AnimatorListenerAdapter {
        C0839a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            a.this.f79794e.C(a.a(a.this));
        }
    }

    /* JADX INFO: compiled from: LoadingIndicatorAnimatorDelegate.java */
    class b extends Property<a, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(a aVar) {
            return Float.valueOf(a.c(aVar));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(a aVar, Float f10) {
            aVar.l(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: LoadingIndicatorAnimatorDelegate.java */
    class c extends j<a> {
        c(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(a aVar) {
            return a.d(aVar);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(a aVar, float f10) {
            aVar.m(f10);
        }
    }

    public a(@o0 LoadingIndicatorSpec loadingIndicatorSpec) {
        this.f79795f = loadingIndicatorSpec;
    }

    static /* synthetic */ int a(a aVar) {
        int i10 = aVar.f79790a + 1;
        aVar.f79790a = i10;
        return i10;
    }

    static float c(a aVar) {
        return aVar.f79791b;
    }

    static float d(a aVar) {
        return aVar.f79792c;
    }

    private float f() {
        return this.f79791b;
    }

    private float g() {
        return this.f79792c;
    }

    private void i() {
        if (this.f79794e == null) {
            n nVar = new n(this, f79789o);
            o oVar = new o();
            oVar.i(200.0f);
            oVar.g(f79787m);
            nVar.G(oVar);
            nVar.t(0.01f);
            this.f79794e = nVar;
        }
        if (this.f79793d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f79788n, 0.0f, 1.0f);
            this.f79793d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(650L);
            this.f79793d.setInterpolator(null);
            this.f79793d.setRepeatCount(-1);
            this.f79793d.addListener(new C0839a());
        }
    }

    private void p(int i10) {
        float f10 = this.f79790a - 1;
        float f11 = this.f79792c - f10;
        float f12 = i10 / 650.0f;
        if (f12 == 1.0f) {
            f12 = 0.0f;
        }
        this.f79797h.f79814c = ((f11 * 90.0f) + ((f12 * 50.0f) + (f10 * 140.0f))) % 360.0f;
    }

    private void q() {
        c.a aVar = this.f79797h;
        aVar.f79813b = this.f79792c;
        int i10 = this.f79790a - 1;
        int[] iArr = this.f79795f.f79781e;
        int length = i10 % iArr.length;
        aVar.f79812a = e.b().evaluate(o1.a.d(this.f79792c - (this.f79790a - 1), 0.0f, 1.0f), Integer.valueOf(iArr[length]), Integer.valueOf(iArr[(length + 1) % iArr.length])).intValue();
    }

    void e() {
        ObjectAnimator objectAnimator = this.f79793d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        n nVar = this.f79794e;
        if (nVar != null) {
            nVar.H();
        }
    }

    void h() {
        k();
    }

    protected void j(@o0 com.google.android.material.loadingindicator.b bVar) {
        this.f79796g = bVar;
    }

    void k() {
        this.f79790a = 1;
        m(0.0f);
        this.f79797h.f79812a = this.f79795f.f79781e[0];
    }

    @m1
    void l(float f10) {
        this.f79791b = f10;
        p((int) (f10 * 650.0f));
        com.google.android.material.loadingindicator.b bVar = this.f79796g;
        if (bVar != null) {
            bVar.invalidateSelf();
        }
    }

    @m1
    void m(float f10) {
        this.f79792c = f10;
        q();
        com.google.android.material.loadingindicator.b bVar = this.f79796g;
        if (bVar != null) {
            bVar.invalidateSelf();
        }
    }

    @m1
    void n(int i10) {
        this.f79790a = i10;
    }

    void o() {
        i();
        k();
        this.f79794e.C(this.f79790a);
        this.f79793d.start();
    }
}