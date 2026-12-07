package androidx.dynamicanimation.animation;

import androidx.annotation.c1;
import androidx.annotation.x;
import androidx.compose.animation.core.s0;
import androidx.dynamicanimation.animation.h;

/* JADX INFO: compiled from: SpringForce.java */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f45425k = 10000.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f45426l = 1500.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f45427m = 200.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float f45428n = 50.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final float f45429o = 0.2f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final float f45430p = 0.5f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final float f45431q = 0.75f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final float f45432r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final double f45433s = 62.5d;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final double f45434t = Double.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f45435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f45436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f45437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f45438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f45439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f45440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f45441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f45442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f45443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h.p f45444j;

    public o() {
        this.f45435a = Math.sqrt(1500.0d);
        this.f45436b = 0.5d;
        this.f45437c = false;
        this.f45443i = Double.MAX_VALUE;
        this.f45444j = new h.p();
    }

    private void f() {
        if (this.f45437c) {
            return;
        }
        if (this.f45443i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d10 = this.f45436b;
        if (d10 > 1.0d) {
            double d11 = this.f45435a;
            this.f45440f = (Math.sqrt((d10 * d10) - 1.0d) * d11) + ((-d10) * d11);
            double d12 = this.f45436b;
            double d13 = this.f45435a;
            this.f45441g = ((-d12) * d13) - (Math.sqrt((d12 * d12) - 1.0d) * d13);
        } else if (d10 >= 0.0d && d10 < 1.0d) {
            this.f45442h = Math.sqrt(1.0d - (d10 * d10)) * this.f45435a;
        }
        this.f45437c = true;
    }

    @Override // androidx.dynamicanimation.animation.l
    @c1({c1.a.LIBRARY})
    public float a(float f10, float f11) {
        float f12 = f10 - ((float) this.f45443i);
        double d10 = this.f45435a;
        return (float) (((-(d10 * d10)) * ((double) f12)) - (((d10 * 2.0d) * this.f45436b) * ((double) f11)));
    }

    @Override // androidx.dynamicanimation.animation.l
    @c1({c1.a.LIBRARY})
    public boolean b(float f10, float f11) {
        return ((double) Math.abs(f11)) < this.f45439e && ((double) Math.abs(f10 - ((float) this.f45443i))) < this.f45438d;
    }

    public float c() {
        return (float) this.f45436b;
    }

    public float d() {
        return (float) this.f45443i;
    }

    public float e() {
        double d10 = this.f45435a;
        return (float) (d10 * d10);
    }

    public o g(@x(from = 0.0d) float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f45436b = f10;
        this.f45437c = false;
        return this;
    }

    public o h(float f10) {
        this.f45443i = f10;
        return this;
    }

    public o i(@x(from = 0.0d, fromInclusive = false) float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f45435a = Math.sqrt(f10);
        this.f45437c = false;
        return this;
    }

    void j(double d10) {
        double dAbs = Math.abs(d10);
        this.f45438d = dAbs;
        this.f45439e = dAbs * f45433s;
    }

    h.p k(double d10, double d11, long j10) {
        double dSin;
        double dCos;
        f();
        double d12 = j10 / 1000.0d;
        double d13 = d10 - this.f45443i;
        double d14 = this.f45436b;
        if (d14 > 1.0d) {
            double d15 = this.f45441g;
            double d16 = this.f45440f;
            double d17 = d13 - (((d15 * d13) - d11) / (d15 - d16));
            double d18 = ((d13 * d15) - d11) / (d15 - d16);
            dSin = (Math.pow(2.718281828459045d, this.f45440f * d12) * d18) + (Math.pow(2.718281828459045d, d15 * d12) * d17);
            double d19 = this.f45441g;
            double dPow = Math.pow(2.718281828459045d, d19 * d12) * d17 * d19;
            double d20 = this.f45440f;
            dCos = (Math.pow(2.718281828459045d, d20 * d12) * d18 * d20) + dPow;
        } else if (d14 == 1.0d) {
            double d21 = this.f45435a;
            double d22 = (d21 * d13) + d11;
            double d23 = (d22 * d12) + d13;
            double dPow2 = Math.pow(2.718281828459045d, (-d21) * d12) * d23;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f45435a) * d12) * d23;
            double d24 = this.f45435a;
            dCos = (Math.pow(2.718281828459045d, (-d24) * d12) * d22) + (dPow3 * (-d24));
            dSin = dPow2;
        } else {
            double d25 = 1.0d / this.f45442h;
            double d26 = this.f45435a;
            double d27 = ((d14 * d26 * d13) + d11) * d25;
            dSin = ((Math.sin(this.f45442h * d12) * d27) + (Math.cos(this.f45442h * d12) * d13)) * Math.pow(2.718281828459045d, (-d14) * d26 * d12);
            double d28 = this.f45435a;
            double d29 = this.f45436b;
            double d30 = (-d28) * dSin * d29;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d12);
            double d31 = this.f45442h;
            double dA = s0.a(d31, d12, (-d31) * d13);
            double d32 = this.f45442h;
            dCos = (((Math.cos(d32 * d12) * d27 * d32) + dA) * dPow4) + d30;
        }
        h.p pVar = this.f45444j;
        pVar.f45415a = (float) (dSin + this.f45443i);
        pVar.f45416b = (float) dCos;
        return pVar;
    }

    public o(float f10) {
        this.f45435a = Math.sqrt(1500.0d);
        this.f45436b = 0.5d;
        this.f45437c = false;
        this.f45444j = new h.p();
        this.f45443i = f10;
    }
}