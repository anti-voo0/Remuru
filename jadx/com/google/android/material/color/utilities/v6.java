package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: ViewingConditions.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class v6 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final v6 f78971k = a(50.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f78972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f78973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f78974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f78975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f78976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f78977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double[] f78978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final double f78979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final double f78980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final double f78981j;

    private v6(double d10, double d11, double d12, double d13, double d14, double d15, double[] dArr, double d16, double d17, double d18) {
        this.f78977f = d10;
        this.f78972a = d11;
        this.f78973b = d12;
        this.f78974c = d13;
        this.f78975d = d14;
        this.f78976e = d15;
        this.f78978g = dArr;
        this.f78979h = d16;
        this.f78980i = d17;
        this.f78981j = d18;
    }

    public static v6 a(double d10) {
        return l(c.f78805c, (c.t(50.0d) * 63.66197723675813d) / 100.0d, d10, 2.0d, false);
    }

    public static v6 l(double[] dArr, double d10, double d11, double d12, boolean z10) {
        double d13;
        double dExp;
        double dMax = Math.max(0.1d, d11);
        double[][] dArr2 = b.f78787k;
        double d14 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d15 = dArr3[0] * d14;
        double d16 = dArr[1];
        double d17 = (dArr3[1] * d16) + d15;
        double d18 = dArr[2];
        double d19 = (dArr3[2] * d18) + d17;
        double[] dArr4 = dArr2[1];
        double d20 = (dArr4[2] * d18) + (dArr4[1] * d16) + (dArr4[0] * d14);
        double[] dArr5 = dArr2[2];
        double d21 = (d18 * dArr5[2]) + (d16 * dArr5[1]) + (d14 * dArr5[0]);
        double d22 = (d12 / 10.0d) + 0.8d;
        double d23 = d22 >= 0.9d ? u5.d(0.59d, 0.69d, (d22 - 0.9d) * 10.0d) : u5.d(0.525d, 0.59d, (d22 - 0.8d) * 10.0d);
        if (z10) {
            d13 = 0.1d;
            dExp = 1.0d;
        } else {
            d13 = 0.1d;
            dExp = (1.0d - (Math.exp(((-d10) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d22;
        }
        double dA = u5.a(0.0d, 1.0d, dExp);
        double[] dArr6 = {(((100.0d / d19) * dA) + 1.0d) - dA, (((100.0d / d20) * dA) + 1.0d) - dA, (((100.0d / d21) * dA) + 1.0d) - dA};
        double d24 = 5.0d * d10;
        double d25 = 1.0d / (d24 + 1.0d);
        double d26 = d25 * d25 * d25 * d25;
        double d27 = 1.0d - d26;
        double dCbrt = (Math.cbrt(d24) * d27 * d13 * d27) + (d26 * d10);
        double dT = c.t(dMax) / dArr[1];
        double dSqrt = Math.sqrt(dT) + 1.48d;
        double dPow = 0.725d / Math.pow(dT, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * dCbrt) * d19) / 100.0d, 0.42d), Math.pow(((dArr6[1] * dCbrt) * d20) / 100.0d, 0.42d), Math.pow(((dArr6[2] * dCbrt) * d21) / 100.0d, 0.42d)};
        double d28 = dArr7[0];
        double d29 = (d28 * 400.0d) / (d28 + 27.13d);
        double d30 = dArr7[1];
        double d31 = (d30 * 400.0d) / (d30 + 27.13d);
        double d32 = dArr7[2];
        double[] dArr8 = {d29, d31, (400.0d * d32) / (d32 + 27.13d)};
        return new v6(dT, ((dArr8[2] * 0.05d) + (dArr8[0] * 2.0d) + dArr8[1]) * dPow, dPow, dPow, d23, d22, dArr6, dCbrt, Math.pow(dCbrt, 0.25d), dSqrt);
    }

    public double b() {
        return this.f78972a;
    }

    double c() {
        return this.f78975d;
    }

    double d() {
        return this.f78979h;
    }

    public double e() {
        return this.f78980i;
    }

    public double f() {
        return this.f78977f;
    }

    public double g() {
        return this.f78973b;
    }

    double h() {
        return this.f78976e;
    }

    double i() {
        return this.f78974c;
    }

    public double[] j() {
        return this.f78978g;
    }

    double k() {
        return this.f78981j;
    }
}