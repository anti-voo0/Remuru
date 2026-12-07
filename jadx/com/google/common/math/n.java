package com.google.common.math;

import com.google.common.base.b0;
import com.google.common.base.j0;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: Stats.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@e
@com.google.common.annotations.d
public final class n implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f84346f = 40;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f84347g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f84348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f84349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f84350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f84351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f84352e;

    n(long count, double mean, double sumOfSquaresOfDeltas, double min, double max) {
        this.f84348a = count;
        this.f84349b = mean;
        this.f84350c = sumOfSquaresOfDeltas;
        this.f84351d = min;
        this.f84352e = max;
    }

    public static n b(byte[] byteArray) {
        byteArray.getClass();
        j0.m(byteArray.length == 40, "Expected Stats.BYTES = %s remaining , got %s", 40, byteArray.length);
        return r(ByteBuffer.wrap(byteArray).order(ByteOrder.LITTLE_ENDIAN));
    }

    public static double e(Iterable<? extends Number> values) {
        return f(values.iterator());
    }

    public static double f(Iterator<? extends Number> values) {
        j0.d(values.hasNext());
        double dDoubleValue = values.next().doubleValue();
        long j10 = 1;
        while (values.hasNext()) {
            double dDoubleValue2 = values.next().doubleValue();
            j10++;
            dDoubleValue = (com.google.common.primitives.d.o(dDoubleValue2) && com.google.common.primitives.d.o(dDoubleValue)) ? ((dDoubleValue2 - dDoubleValue) / j10) + dDoubleValue : o.i(dDoubleValue, dDoubleValue2);
        }
        return dDoubleValue;
    }

    public static double g(double... values) {
        j0.d(values.length > 0);
        double dI = values[0];
        for (int i10 = 1; i10 < values.length; i10++) {
            double d10 = values[i10];
            dI = (com.google.common.primitives.d.o(d10) && com.google.common.primitives.d.o(dI)) ? ((d10 - dI) / ((double) (i10 + 1))) + dI : o.i(dI, d10);
        }
        return dI;
    }

    public static double h(int... values) {
        j0.d(values.length > 0);
        double dI = values[0];
        for (int i10 = 1; i10 < values.length; i10++) {
            double d10 = values[i10];
            dI = (com.google.common.primitives.d.o(d10) && com.google.common.primitives.d.o(dI)) ? ((d10 - dI) / ((double) (i10 + 1))) + dI : o.i(dI, d10);
        }
        return dI;
    }

    public static double i(long... values) {
        j0.d(values.length > 0);
        double dI = values[0];
        for (int i10 = 1; i10 < values.length; i10++) {
            double d10 = values[i10];
            dI = (com.google.common.primitives.d.o(d10) && com.google.common.primitives.d.o(dI)) ? ((d10 - dI) / ((double) (i10 + 1))) + dI : o.i(dI, d10);
        }
        return dI;
    }

    public static n k(Iterable<? extends Number> values) {
        o oVar = new o();
        oVar.d(values);
        return oVar.s();
    }

    public static n l(Iterator<? extends Number> values) {
        o oVar = new o();
        oVar.e(values);
        return oVar.s();
    }

    public static n m(double... values) {
        o oVar = new o();
        oVar.f(values);
        return oVar.s();
    }

    public static n n(int... values) {
        o oVar = new o();
        oVar.g(values);
        return oVar.s();
    }

    public static n o(long... values) {
        o oVar = new o();
        oVar.h(values);
        return oVar.s();
    }

    static n r(ByteBuffer buffer) {
        buffer.getClass();
        j0.m(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        return new n(buffer.getLong(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble());
    }

    public long a() {
        return this.f84348a;
    }

    public double c() {
        j0.g0(this.f84348a != 0);
        return this.f84352e;
    }

    public double d() {
        j0.g0(this.f84348a != 0);
        return this.f84349b;
    }

    public boolean equals(@tb.a Object obj) {
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f84348a == nVar.f84348a && Double.doubleToLongBits(this.f84349b) == Double.doubleToLongBits(nVar.f84349b) && Double.doubleToLongBits(this.f84350c) == Double.doubleToLongBits(nVar.f84350c) && Double.doubleToLongBits(this.f84351d) == Double.doubleToLongBits(nVar.f84351d) && Double.doubleToLongBits(this.f84352e) == Double.doubleToLongBits(nVar.f84352e);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f84348a), Double.valueOf(this.f84349b), Double.valueOf(this.f84350c), Double.valueOf(this.f84351d), Double.valueOf(this.f84352e)});
    }

    public double j() {
        j0.g0(this.f84348a != 0);
        return this.f84351d;
    }

    public double p() {
        return Math.sqrt(q());
    }

    public double q() {
        j0.g0(this.f84348a > 0);
        if (Double.isNaN(this.f84350c)) {
            return Double.NaN;
        }
        if (this.f84348a == 1) {
            return 0.0d;
        }
        return d.b(this.f84350c) / this.f84348a;
    }

    public double s() {
        return Math.sqrt(t());
    }

    public double t() {
        j0.g0(this.f84348a > 1);
        if (Double.isNaN(this.f84350c)) {
            return Double.NaN;
        }
        return d.b(this.f84350c) / (this.f84348a - 1);
    }

    public String toString() {
        if (this.f84348a <= 0) {
            b0.b bVarC = b0.c(this);
            bVarC.e("count", this.f84348a);
            return bVarC.toString();
        }
        b0.b bVarC2 = b0.c(this);
        bVarC2.e("count", this.f84348a);
        bVarC2.b("mean", this.f84349b);
        bVarC2.b("populationStandardDeviation", p());
        bVarC2.b("min", this.f84351d);
        bVarC2.b("max", this.f84352e);
        return bVarC2.toString();
    }

    public double u() {
        return this.f84349b * this.f84348a;
    }

    double v() {
        return this.f84350c;
    }

    public byte[] w() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        x(byteBufferOrder);
        return byteBufferOrder.array();
    }

    void x(ByteBuffer buffer) {
        buffer.getClass();
        j0.m(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        buffer.putLong(this.f84348a).putDouble(this.f84349b).putDouble(this.f84350c).putDouble(this.f84351d).putDouble(this.f84352e);
    }
}