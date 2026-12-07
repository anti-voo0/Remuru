package androidx.core.view.insets;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.x;
import androidx.core.graphics.m;

/* JADX INFO: compiled from: Protection.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Interpolator f44059l = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Interpolator f44060m = new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Interpolator f44061n = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Interpolator f44062o = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f44063p = 333;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f44064q = 166;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f44066b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f44067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f44068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f44069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f44070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f44071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f44072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f44073i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ValueAnimator f44074j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ValueAnimator f44075k;

    /* JADX INFO: compiled from: Protection.java */
    static class a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f44076j = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f44077a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f44078b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m f44079c = m.f43019e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f44080d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Drawable f44081e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f44082f = 0.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f44083g = 0.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f44084h = 1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private InterfaceC0373a f44085i;

        /* JADX INFO: renamed from: androidx.core.view.insets.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Protection.java */
        interface InterfaceC0373a {
            default void a(Drawable drawable) {
            }

            default void b(int i10) {
            }

            default void c(boolean z10) {
            }

            default void d(m mVar) {
            }

            default void e(float f10) {
            }

            default void f(int i10) {
            }

            default void g(float f10) {
            }

            default void h(float f10) {
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A(int i10) {
            if (this.f44077a != i10) {
                this.f44077a = i10;
                InterfaceC0373a interfaceC0373a = this.f44085i;
                if (interfaceC0373a != null) {
                    interfaceC0373a.f(i10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f10) {
            if (this.f44084h != f10) {
                this.f44084h = f10;
                InterfaceC0373a interfaceC0373a = this.f44085i;
                if (interfaceC0373a != null) {
                    interfaceC0373a.e(f10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(Drawable drawable) {
            this.f44081e = drawable;
            InterfaceC0373a interfaceC0373a = this.f44085i;
            if (interfaceC0373a != null) {
                interfaceC0373a.a(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v(int i10) {
            if (this.f44078b != i10) {
                this.f44078b = i10;
                InterfaceC0373a interfaceC0373a = this.f44085i;
                if (interfaceC0373a != null) {
                    interfaceC0373a.b(i10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(m mVar) {
            if (this.f44079c.equals(mVar)) {
                return;
            }
            this.f44079c = mVar;
            InterfaceC0373a interfaceC0373a = this.f44085i;
            if (interfaceC0373a != null) {
                interfaceC0373a.d(mVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x(float f10) {
            if (this.f44082f != f10) {
                this.f44082f = f10;
                InterfaceC0373a interfaceC0373a = this.f44085i;
                if (interfaceC0373a != null) {
                    interfaceC0373a.g(f10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(float f10) {
            if (this.f44083g != f10) {
                this.f44083g = f10;
                InterfaceC0373a interfaceC0373a = this.f44085i;
                if (interfaceC0373a != null) {
                    interfaceC0373a.h(f10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(boolean z10) {
            if (this.f44080d != z10) {
                this.f44080d = z10;
                InterfaceC0373a interfaceC0373a = this.f44085i;
                if (interfaceC0373a != null) {
                    interfaceC0373a.c(z10);
                }
            }
        }

        float k() {
            return this.f44084h;
        }

        Drawable l() {
            return this.f44081e;
        }

        int m() {
            return this.f44078b;
        }

        m n() {
            return this.f44079c;
        }

        float o() {
            return this.f44082f;
        }

        float p() {
            return this.f44083g;
        }

        int q() {
            return this.f44077a;
        }

        boolean r() {
            return this.f44080d;
        }

        void t(InterfaceC0373a interfaceC0373a) {
            if (this.f44085i != null && interfaceC0373a != null) {
                throw new IllegalStateException("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
            }
            this.f44085i = interfaceC0373a;
        }
    }

    public e(int i10) {
        m mVar = m.f43019e;
        this.f44067c = mVar;
        this.f44068d = mVar;
        this.f44069e = 1.0f;
        this.f44070f = 1.0f;
        this.f44071g = 1.0f;
        this.f44072h = 1.0f;
        this.f44073i = null;
        this.f44074j = null;
        this.f44075k = null;
        if (i10 != 1 && i10 != 2 && i10 != 4 && i10 != 8) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unexpected side: ", i10));
        }
        this.f44065a = i10;
    }

    public static /* synthetic */ void a(e eVar, ValueAnimator valueAnimator) {
        eVar.getClass();
        eVar.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void b(e eVar, ValueAnimator valueAnimator) {
        eVar.getClass();
        eVar.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void e() {
        ValueAnimator valueAnimator = this.f44074j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f44074j = null;
        }
    }

    private void f() {
        ValueAnimator valueAnimator = this.f44075k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f44075k = null;
        }
    }

    private void q(float f10) {
        this.f44070f = f10;
        y();
    }

    private void u(float f10) {
        this.f44072h = f10;
        z();
    }

    private void y() {
        this.f44066b.s(this.f44069e * this.f44070f);
    }

    private void z() {
        float f10 = this.f44072h * this.f44071g;
        int i10 = this.f44065a;
        if (i10 == 1) {
            this.f44066b.x((-(1.0f - f10)) * r1.f44077a);
            return;
        }
        if (i10 == 2) {
            this.f44066b.y((-(1.0f - f10)) * r1.f44078b);
        } else if (i10 == 4) {
            this.f44066b.x((1.0f - f10) * r1.f44077a);
        } else {
            if (i10 != 8) {
                return;
            }
            this.f44066b.y((1.0f - f10) * r1.f44078b);
        }
    }

    m A() {
        int i10;
        m mVarD = m.f43019e;
        int i11 = this.f44065a;
        if (i11 == 1) {
            i10 = this.f44067c.f43020a;
            this.f44066b.A(n(this.f44068d.f43020a));
            if (o()) {
                mVarD = m.d(n(i10), 0, 0, 0);
            }
        } else if (i11 == 2) {
            i10 = this.f44067c.f43021b;
            this.f44066b.v(n(this.f44068d.f43021b));
            if (o()) {
                mVarD = m.d(0, n(i10), 0, 0);
            }
        } else if (i11 == 4) {
            i10 = this.f44067c.f43022c;
            this.f44066b.A(n(this.f44068d.f43022c));
            if (o()) {
                mVarD = m.d(0, 0, n(i10), 0);
            }
        } else if (i11 != 8) {
            i10 = 0;
        } else {
            i10 = this.f44067c.f43023d;
            this.f44066b.v(n(this.f44068d.f43023d));
            if (o()) {
                mVarD = m.d(0, 0, 0, n(i10));
            }
        }
        x(i10 > 0);
        v(i10 > 0 ? 1.0f : 0.0f);
        w(i10 > 0 ? 1.0f : 0.0f);
        return mVarD;
    }

    public void c(float f10) {
        e();
        float f11 = this.f44070f;
        if (f10 == f11) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f10);
        this.f44074j = valueAnimatorOfFloat;
        if (this.f44070f < f10) {
            valueAnimatorOfFloat.setDuration(f44063p);
            this.f44074j.setInterpolator(f44061n);
        } else {
            valueAnimatorOfFloat.setDuration(f44064q);
            this.f44074j.setInterpolator(f44062o);
        }
        this.f44074j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.insets.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.a(this.f44058a, valueAnimator);
            }
        });
        this.f44074j.start();
    }

    public void d(float f10) {
        f();
        float f11 = this.f44072h;
        if (f10 == f11) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f10);
        this.f44075k = valueAnimatorOfFloat;
        if (this.f44072h < f10) {
            valueAnimatorOfFloat.setDuration(f44063p);
            this.f44075k.setInterpolator(f44059l);
        } else {
            valueAnimatorOfFloat.setDuration(f44064q);
            this.f44075k.setInterpolator(f44060m);
        }
        this.f44075k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.insets.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.b(this.f44057a, valueAnimator);
            }
        });
        this.f44075k.start();
    }

    void g(int i10) {
    }

    m h(m mVar, m mVar2, m mVar3) {
        this.f44067c = mVar;
        this.f44068d = mVar2;
        this.f44066b.w(mVar3);
        return A();
    }

    @x(from = 0.0d, to = 1.0d)
    public float i() {
        return this.f44070f;
    }

    a j() {
        return this.f44066b;
    }

    Object k() {
        return this.f44073i;
    }

    public float l() {
        return this.f44072h;
    }

    public int m() {
        return this.f44065a;
    }

    int n(int i10) {
        return i10;
    }

    boolean o() {
        return this instanceof androidx.core.view.insets.a;
    }

    public void p(@x(from = 0.0d, to = 1.0d) float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("Alpha must in a range of [0, 1]. Got: " + f10);
        }
        e();
        q(f10);
    }

    void r(Object obj) {
        this.f44073i = obj;
    }

    void s(Drawable drawable) {
        this.f44066b.u(drawable);
    }

    public void t(@x(from = 0.0d, to = 1.0d) float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("Inset amount must in a range of [0, 1]. Got: " + f10);
        }
        f();
        u(f10);
    }

    void v(@x(from = 0.0d, to = 1.0d) float f10) {
        this.f44069e = f10;
        y();
    }

    void w(@x(from = 0.0d, to = 1.0d) float f10) {
        this.f44071g = f10;
        z();
    }

    void x(boolean z10) {
        this.f44066b.z(z10);
    }
}