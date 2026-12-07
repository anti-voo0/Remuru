package com.google.common.math;

import com.google.common.base.j0;
import java.util.Iterator;

/* JADX INFO: compiled from: StatsAccumulator.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@e
@com.google.common.annotations.d
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f84353a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f84354b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f84355c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f84356d = Double.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f84357e = Double.NaN;

    static double i(double previousMean, double value) {
        if (com.google.common.primitives.d.o(previousMean)) {
            return value;
        }
        if (com.google.common.primitives.d.o(value) || previousMean == value) {
            return previousMean;
        }
        return Double.NaN;
    }

    private void m(long otherCount, double otherMean, double otherSumOfSquaresOfDeltas, double otherMin, double otherMax) {
        long j10 = this.f84353a;
        if (j10 == 0) {
            this.f84353a = otherCount;
            this.f84354b = otherMean;
            this.f84355c = otherSumOfSquaresOfDeltas;
            this.f84356d = otherMin;
            this.f84357e = otherMax;
            return;
        }
        this.f84353a = j10 + otherCount;
        if (com.google.common.primitives.d.o(this.f84354b) && com.google.common.primitives.d.o(otherMean)) {
            double d10 = this.f84354b;
            double d11 = otherMean - d10;
            double d12 = otherCount;
            double d13 = ((d11 * d12) / this.f84353a) + d10;
            this.f84354b = d13;
            this.f84355c = ((otherMean - d13) * d11 * d12) + otherSumOfSquaresOfDeltas + this.f84355c;
        } else {
            this.f84354b = i(this.f84354b, otherMean);
            this.f84355c = Double.NaN;
        }
        this.f84356d = Math.min(this.f84356d, otherMin);
        this.f84357e = Math.max(this.f84357e, otherMax);
    }

    public void a(double value) {
        double d10;
        long j10 = this.f84353a;
        if (j10 == 0) {
            this.f84353a = 1L;
            this.f84354b = value;
            this.f84356d = value;
            this.f84357e = value;
            if (com.google.common.primitives.d.o(value)) {
                return;
            }
            this.f84355c = Double.NaN;
            return;
        }
        this.f84353a = j10 + 1;
        if (com.google.common.primitives.d.o(value) && com.google.common.primitives.d.o(this.f84354b)) {
            double d11 = this.f84354b;
            double d12 = value - d11;
            double d13 = (d12 / this.f84353a) + d11;
            this.f84354b = d13;
            d10 = value;
            this.f84355c = b0.f.a(value, d13, d12, this.f84355c);
        } else {
            d10 = value;
            this.f84354b = i(this.f84354b, d10);
            this.f84355c = Double.NaN;
        }
        this.f84356d = Math.min(this.f84356d, d10);
        this.f84357e = Math.max(this.f84357e, d10);
    }

    public void b(n values) {
        if (values.a() == 0) {
            return;
        }
        m(values.a(), values.d(), values.v(), values.j(), values.c());
    }

    public void c(o values) {
        long j10 = values.f84353a;
        if (j10 == 0) {
            return;
        }
        m(j10, values.l(), values.f84355c, values.n(), values.k());
    }

    public void d(Iterable<? extends Number> values) {
        Iterator<? extends Number> it = values.iterator();
        while (it.hasNext()) {
            a(it.next().doubleValue());
        }
    }

    public void e(Iterator<? extends Number> values) {
        while (values.hasNext()) {
            a(values.next().doubleValue());
        }
    }

    public void f(double... values) {
        for (double d10 : values) {
            a(d10);
        }
    }

    public void g(int... values) {
        for (int i10 : values) {
            a(i10);
        }
    }

    public void h(long... values) {
        for (long j10 : values) {
            a(j10);
        }
    }

    public long j() {
        return this.f84353a;
    }

    public double k() {
        j0.g0(this.f84353a != 0);
        return this.f84357e;
    }

    public double l() {
        j0.g0(this.f84353a != 0);
        return this.f84354b;
    }

    public double n() {
        j0.g0(this.f84353a != 0);
        return this.f84356d;
    }

    public final double o() {
        return Math.sqrt(p());
    }

    public final double p() {
        j0.g0(this.f84353a != 0);
        if (Double.isNaN(this.f84355c)) {
            return Double.NaN;
        }
        if (this.f84353a == 1) {
            return 0.0d;
        }
        return d.b(this.f84355c) / this.f84353a;
    }

    public final double q() {
        return Math.sqrt(r());
    }

    public final double r() {
        j0.g0(this.f84353a > 1);
        if (Double.isNaN(this.f84355c)) {
            return Double.NaN;
        }
        return d.b(this.f84355c) / (this.f84353a - 1);
    }

    public n s() {
        return new n(this.f84353a, this.f84354b, this.f84355c, this.f84356d, this.f84357e);
    }

    public final double t() {
        return this.f84354b * this.f84353a;
    }

    double u() {
        return this.f84355c;
    }
}