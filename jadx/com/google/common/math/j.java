package com.google.common.math;

import com.google.common.base.b0;
import com.google.common.base.j0;
import com.google.common.math.g;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: PairedStats.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@e
@com.google.common.annotations.d
public final class j implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f84333d = 88;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f84334e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f84335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f84336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f84337c;

    j(n xStats, n yStats, double sumOfProductsOfDeltas) {
        this.f84335a = xStats;
        this.f84336b = yStats;
        this.f84337c = sumOfProductsOfDeltas;
    }

    private static double b(double value) {
        if (value >= 1.0d) {
            return 1.0d;
        }
        if (value <= -1.0d) {
            return -1.0d;
        }
        return value;
    }

    private static double c(double value) {
        if (value > 0.0d) {
            return value;
        }
        return Double.MIN_VALUE;
    }

    public static j d(byte[] byteArray) {
        byteArray.getClass();
        j0.m(byteArray.length == 88, "Expected PairedStats.BYTES = %s, got %s", 88, byteArray.length);
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(byteArray).order(ByteOrder.LITTLE_ENDIAN);
        return new j(n.r(byteBufferOrder), n.r(byteBufferOrder), byteBufferOrder.getDouble());
    }

    public long a() {
        return this.f84335a.a();
    }

    public g e() {
        j0.g0(this.f84335a.a() > 1);
        if (Double.isNaN(this.f84337c)) {
            return g.c.f84315a;
        }
        double dV = this.f84335a.v();
        if (dV > 0.0d) {
            return this.f84336b.v() > 0.0d ? g.f(this.f84335a.d(), this.f84336b.d()).b(this.f84337c / dV) : g.b(this.f84336b.d());
        }
        j0.g0(this.f84336b.v() > 0.0d);
        return g.i(this.f84335a.d());
    }

    public boolean equals(@tb.a Object obj) {
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f84335a.equals(jVar.f84335a) && this.f84336b.equals(jVar.f84336b) && Double.doubleToLongBits(this.f84337c) == Double.doubleToLongBits(jVar.f84337c);
    }

    public double f() {
        j0.g0(this.f84335a.a() > 1);
        if (Double.isNaN(this.f84337c)) {
            return Double.NaN;
        }
        double dV = this.f84335a.v();
        double dV2 = this.f84336b.v();
        j0.g0(dV > 0.0d);
        j0.g0(dV2 > 0.0d);
        return b(this.f84337c / Math.sqrt(c(dV * dV2)));
    }

    public double g() {
        j0.g0(this.f84335a.a() != 0);
        return this.f84337c / this.f84335a.a();
    }

    public double h() {
        j0.g0(this.f84335a.a() > 1);
        return this.f84337c / (this.f84335a.a() - 1);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f84335a, this.f84336b, Double.valueOf(this.f84337c)});
    }

    double i() {
        return this.f84337c;
    }

    public byte[] j() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
        this.f84335a.x(byteBufferOrder);
        this.f84336b.x(byteBufferOrder);
        byteBufferOrder.putDouble(this.f84337c);
        return byteBufferOrder.array();
    }

    public n k() {
        return this.f84335a;
    }

    public n l() {
        return this.f84336b;
    }

    public String toString() {
        if (this.f84335a.a() <= 0) {
            b0.b bVarC = b0.c(this);
            bVarC.f("xStats", this.f84335a);
            bVarC.f("yStats", this.f84336b);
            return bVarC.toString();
        }
        b0.b bVarC2 = b0.c(this);
        bVarC2.f("xStats", this.f84335a);
        bVarC2.f("yStats", this.f84336b);
        bVarC2.b("populationCovariance", g());
        return bVarC2.toString();
    }
}