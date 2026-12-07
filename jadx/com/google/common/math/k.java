package com.google.common.math;

import com.google.common.base.j0;
import com.google.common.math.g;

/* JADX INFO: compiled from: PairedStatsAccumulator.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@e
@com.google.common.annotations.d
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f84338a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f84339b = new o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f84340c = 0.0d;

    private static double d(double value) {
        return com.google.common.primitives.d.g(value, -1.0d, 1.0d);
    }

    private double e(double value) {
        if (value > 0.0d) {
            return value;
        }
        return Double.MIN_VALUE;
    }

    public void a(double x10, double y10) {
        this.f84338a.a(x10);
        if (!com.google.common.primitives.d.o(x10) || !com.google.common.primitives.d.o(y10)) {
            this.f84340c = Double.NaN;
        } else if (this.f84338a.j() > 1) {
            this.f84340c = ((y10 - this.f84339b.l()) * (x10 - this.f84338a.l())) + this.f84340c;
        }
        this.f84339b.a(y10);
    }

    public void b(j values) {
        if (values.a() == 0) {
            return;
        }
        this.f84338a.b(values.k());
        if (this.f84339b.j() == 0) {
            this.f84340c = values.i();
        } else {
            this.f84340c = ((values.l().d() - this.f84339b.l()) * (values.k().d() - this.f84338a.l()) * values.a()) + values.i() + this.f84340c;
        }
        this.f84339b.b(values.l());
    }

    public long c() {
        return this.f84338a.j();
    }

    public final g f() {
        j0.g0(this.f84338a.j() > 1);
        if (Double.isNaN(this.f84340c)) {
            return g.c.f84315a;
        }
        double dU = this.f84338a.u();
        if (dU > 0.0d) {
            return this.f84339b.u() > 0.0d ? g.f(this.f84338a.l(), this.f84339b.l()).b(this.f84340c / dU) : g.b(this.f84339b.l());
        }
        j0.g0(this.f84339b.u() > 0.0d);
        return g.i(this.f84338a.l());
    }

    public final double g() {
        j0.g0(this.f84338a.j() > 1);
        if (Double.isNaN(this.f84340c)) {
            return Double.NaN;
        }
        double dU = this.f84338a.u();
        double dU2 = this.f84339b.u();
        j0.g0(dU > 0.0d);
        j0.g0(dU2 > 0.0d);
        return d(this.f84340c / Math.sqrt(e(dU * dU2)));
    }

    public double h() {
        j0.g0(this.f84338a.j() != 0);
        return this.f84340c / this.f84338a.j();
    }

    public final double i() {
        j0.g0(this.f84338a.j() > 1);
        return this.f84340c / (this.f84338a.j() - 1);
    }

    public j j() {
        return new j(this.f84338a.s(), this.f84339b.s(), this.f84340c);
    }

    public n k() {
        return this.f84338a.s();
    }

    public n l() {
        return this.f84339b.s();
    }
}