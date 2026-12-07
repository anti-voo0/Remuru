package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: Cam16.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final double[][] f78787k = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final double[][] f78788l = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f78789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f78790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f78791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f78792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f78793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f78794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f78795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final double f78796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final double f78797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final double[] f78798j = {0.0d, 0.0d, 0.0d};

    private b(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18) {
        this.f78789a = d10;
        this.f78790b = d11;
        this.f78791c = d12;
        this.f78792d = d13;
        this.f78793e = d14;
        this.f78794f = d15;
        this.f78795g = d16;
        this.f78796h = d17;
        this.f78797i = d18;
    }

    public static b b(int i10) {
        return c(i10, v6.f78971k);
    }

    static b c(int i10, v6 v6Var) {
        double dN = c.n((16711680 & i10) >> 16);
        double dN2 = c.n((65280 & i10) >> 8);
        double dN3 = c.n(i10 & 255);
        return h((0.18051042d * dN3) + (0.35762064d * dN2) + (0.41233895d * dN), (0.0722d * dN3) + (0.7152d * dN2) + (0.2126d * dN), (dN3 * 0.95034478d) + (dN2 * 0.11916382d) + (dN * 0.01932141d), v6Var);
    }

    static b d(double d10, double d11, double d12) {
        return e(d10, d11, d12, v6.f78971k);
    }

    private static b e(double d10, double d11, double d12, v6 v6Var) {
        double d13 = d10 / 100.0d;
        double dE = v6Var.e() * (v6Var.b() + 4.0d) * Math.sqrt(d13) * (4.0d / v6Var.c());
        double dE2 = v6Var.e() * d11;
        double dSqrt = Math.sqrt(((d11 / Math.sqrt(d13)) * v6Var.c()) / (v6Var.b() + 4.0d)) * 50.0d;
        double radians = Math.toRadians(d12);
        double d14 = (1.7000000000000002d * d10) / ((0.007d * d10) + 1.0d);
        double dLog1p = Math.log1p(0.0228d * dE2) * 43.859649122807014d;
        return new b(d12, d11, d10, dE, dE2, dSqrt, d14, Math.cos(radians) * dLog1p, Math.sin(radians) * dLog1p);
    }

    public static b f(double d10, double d11, double d12) {
        return g(d10, d11, d12, v6.f78971k);
    }

    public static b g(double d10, double d11, double d12, v6 v6Var) {
        double dExpm1 = (Math.expm1(Math.hypot(d11, d12) * 0.0228d) / 0.0228d) / v6Var.e();
        double dAtan2 = Math.atan2(d12, d11) * 57.29577951308232d;
        if (dAtan2 < 0.0d) {
            dAtan2 += 360.0d;
        }
        return e(d10 / (1.0d - ((d10 - 100.0d) * 0.007d)), dExpm1, dAtan2, v6Var);
    }

    static b h(double d10, double d11, double d12, v6 v6Var) {
        double[][] dArr = f78787k;
        double[] dArr2 = dArr[0];
        double d13 = (dArr2[2] * d12) + (dArr2[1] * d11) + (dArr2[0] * d10);
        double[] dArr3 = dArr[1];
        double d14 = (dArr3[2] * d12) + (dArr3[1] * d11) + (dArr3[0] * d10);
        double[] dArr4 = dArr[2];
        double d15 = (dArr4[2] * d12) + (dArr4[1] * d11) + (dArr4[0] * d10);
        double d16 = v6Var.j()[0] * d13;
        double d17 = v6Var.j()[1] * d14;
        double d18 = v6Var.j()[2] * d15;
        double dPow = Math.pow((Math.abs(d16) * v6Var.d()) / 100.0d, 0.42d);
        double dPow2 = Math.pow((Math.abs(d17) * v6Var.d()) / 100.0d, 0.42d);
        double dPow3 = Math.pow((Math.abs(d18) * v6Var.d()) / 100.0d, 0.42d);
        double dSignum = ((Math.signum(d16) * 400.0d) * dPow) / (dPow + 27.13d);
        double dSignum2 = ((Math.signum(d17) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double dSignum3 = ((Math.signum(d18) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d19 = ((((-12.0d) * dSignum2) + (dSignum * 11.0d)) + dSignum3) / 11.0d;
        double dA = androidx.compose.animation.core.o2.a(dSignum3, 2.0d, dSignum + dSignum2, 9.0d);
        double d20 = dSignum2 * 20.0d;
        double d21 = ((21.0d * dSignum3) + ((dSignum * 20.0d) + d20)) / 20.0d;
        double d22 = (((dSignum * 40.0d) + d20) + dSignum3) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(dA, d19));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double d23 = degrees;
        double radians = Math.toRadians(d23);
        double dPow4 = Math.pow((v6Var.g() * d22) / v6Var.b(), v6Var.c() * v6Var.k()) * 100.0d;
        double d24 = dPow4 / 100.0d;
        double dE = v6Var.e() * (v6Var.b() + 4.0d) * Math.sqrt(d24) * (4.0d / v6Var.c());
        double dPow5 = Math.pow((Math.hypot(d19, dA) * (((((Math.cos(Math.toRadians(d23 < 20.14d ? d23 + 360.0d : d23) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * v6Var.h()) * v6Var.i())) / (d21 + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, v6Var.f()), 0.73d);
        double dSqrt = Math.sqrt(d24) * dPow5;
        double dE2 = v6Var.e() * dSqrt;
        double dSqrt2 = Math.sqrt((dPow5 * v6Var.c()) / (v6Var.b() + 4.0d)) * 50.0d;
        double d25 = (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d);
        double dLog1p = Math.log1p(0.0228d * dE2) * 43.859649122807014d;
        return new b(d23, dSqrt, dPow4, dE, dE2, dSqrt2, d25, Math.cos(radians) * dLog1p, Math.sin(radians) * dLog1p);
    }

    public double a(@androidx.annotation.o0 b bVar) {
        double d10 = this.f78795g - bVar.f78795g;
        double d11 = this.f78796h - bVar.f78796h;
        double d12 = this.f78797i - bVar.f78797i;
        return Math.pow(Math.sqrt((d12 * d12) + (d11 * d11) + (d10 * d10)), 0.63d) * 1.41d;
    }

    public double i() {
        return this.f78796h;
    }

    public double j() {
        return this.f78797i;
    }

    public double k() {
        return this.f78790b;
    }

    public double l() {
        return this.f78789a;
    }

    public double m() {
        return this.f78791c;
    }

    public double n() {
        return this.f78795g;
    }

    public double o() {
        return this.f78793e;
    }

    public double p() {
        return this.f78792d;
    }

    public double q() {
        return this.f78794f;
    }

    public int r() {
        return s(v6.f78971k);
    }

    int s(v6 v6Var) {
        double[] dArrT = t(v6Var, this.f78798j);
        return c.f(dArrT[0], dArrT[1], dArrT[2]);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    double[] t(v6 v6Var, double[] dArr) {
        double dSqrt;
        double d10 = this.f78790b;
        if (d10 != 0.0d) {
            double d11 = this.f78791c;
            dSqrt = d11 == 0.0d ? 0.0d : d10 / Math.sqrt(d11 / 100.0d);
        }
        double dPow = Math.pow(dSqrt / Math.pow(1.64d - Math.pow(0.29d, v6Var.f()), 0.73d), 1.1111111111111112d);
        double radians = Math.toRadians(this.f78789a);
        double dCos = (Math.cos(2.0d + radians) + 3.8d) * 0.25d;
        double dPow2 = Math.pow(this.f78791c / 100.0d, (1.0d / v6Var.c()) / v6Var.k()) * v6Var.b();
        double dH = dCos * 3846.153846153846d * v6Var.h() * v6Var.i();
        double dG = dPow2 / v6Var.g();
        double dSin = Math.sin(radians);
        double dCos2 = Math.cos(radians);
        double dA = (((0.305d + dG) * 23.0d) * dPow) / (((dPow * 108.0d) * dSin) + b0.g.a(dPow, 11.0d, dCos2, 23.0d * dH));
        double d12 = dCos2 * dA;
        double d13 = dA * dSin;
        double d14 = dG * 460.0d;
        double d15 = ((288.0d * d13) + ((451.0d * d12) + d14)) / 1403.0d;
        double dA2 = androidx.compose.animation.core.o2.a(d13, 261.0d, d14 - (891.0d * d12), 1403.0d);
        double dA3 = androidx.compose.animation.core.o2.a(d13, 6300.0d, d14 - (d12 * 220.0d), 1403.0d);
        double dPow3 = Math.pow(Math.max(0.0d, (Math.abs(d15) * 27.13d) / (400.0d - Math.abs(d15))), 2.380952380952381d) * (100.0d / v6Var.d()) * Math.signum(d15);
        double dPow4 = Math.pow(Math.max(0.0d, (Math.abs(dA2) * 27.13d) / (400.0d - Math.abs(dA2))), 2.380952380952381d) * (100.0d / v6Var.d()) * Math.signum(dA2);
        double dPow5 = Math.pow(Math.max(0.0d, (Math.abs(dA3) * 27.13d) / (400.0d - Math.abs(dA3))), 2.380952380952381d) * (100.0d / v6Var.d()) * Math.signum(dA3);
        double d16 = dPow3 / v6Var.j()[0];
        double d17 = dPow4 / v6Var.j()[1];
        double d18 = dPow5 / v6Var.j()[2];
        double[][] dArr2 = f78788l;
        double[] dArr3 = dArr2[0];
        double d19 = (dArr3[2] * d18) + (dArr3[1] * d17) + (dArr3[0] * d16);
        double[] dArr4 = dArr2[1];
        double d20 = (dArr4[2] * d18) + (dArr4[1] * d17) + (dArr4[0] * d16);
        double[] dArr5 = dArr2[2];
        double d21 = (d18 * dArr5[2]) + (d17 * dArr5[1]) + (d16 * dArr5[0]);
        if (dArr == null) {
            return new double[]{d19, d20, d21};
        }
        dArr[0] = d19;
        dArr[1] = d20;
        dArr[2] = d21;
        return dArr;
    }
}